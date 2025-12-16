package com.library;

import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BorrowManagement extends BookManagement{
    private final Scanner scanner = new Scanner(System.in);
    private List<BorrowRecord> borrowList = new ArrayList<>();
    private final Utils utils = new Utils();
    private final String BORROW_FILE_PATH = "borrow.json";

    public BorrowManagement(){
        super();
        File borrow_file = new File(BORROW_FILE_PATH);
        if(!borrow_file.exists()){
            try{
                borrow_file.createNewFile();
                borrowList = new ArrayList<>();
            } catch (IOException e){
                System.out.println("借阅列表创建失败：" + e);
            }
        }
        try(FileReader reader = new FileReader(borrow_file)){
            Type borrowListType = new TypeToken<List<BorrowRecord>>() {}.getType();
            borrowList = gson.fromJson(reader, borrowListType);
            if(borrowList == null){
                borrowList = new ArrayList<>();
                System.out.println("借阅列表为空，已创建");
            }
        } catch (IOException e){
            System.out.println("文件读取失败：" + e);
        }
    }

//    public static void main(String[] args) {
//        BorrowManagement borrowManagement = new BorrowManagement();
//        borrowManagement.borrowBook();
//        borrowManagement.returnBook();
//        borrowManagement.viewBookList();
//        borrowManagement.viewBorrowList();
//    }

    /**
     * 把借阅信息写入 JSON 文件
     */
    public void saveBorrowList(){
        if(borrowList == null){
            System.out.println("还未创建书单！");
        }
        try(FileWriter writer = new FileWriter(BORROW_FILE_PATH)){
            gson.toJson(borrowList, writer);
        } catch(IOException e) {
            System.out.println("保存失败：" + e);
        }
    }

    /**
     * 图书借阅
     */
    public void borrowBook(){
        System.out.println("===== 借阅图书 =====");
        viewBookList();
        System.out.println("输入要借阅的图书 ID：");
        String thisBookId = scanner.next();
        for(Book e : bookList){
            if(e.getBookId().equals(thisBookId)){
                if(e.getBorrowed()){
                    System.out.println("该书已被借出，暂时无法借阅");
                    break;
                }
                e.changeBorrowed();
                String nowTime = utils.getTime();
//                System.out.println("请输入借阅编号：");
//                String borrowIndex = scanner.next();
                String borrowIndex = Integer.toString(borrowList.size() + 1);

                BorrowRecord borrowRecord = new BorrowRecord(borrowIndex, e, nowTime);
                System.out.println("借阅成功！请按时归还");
                borrowList.add(borrowRecord);
                saveBorrowList();
                saveBookList();
            }
        }
    }

    /**
     * 还书
     */
    public void returnBook(){
        System.out.println("===== 归还图书 =====");
        System.out.println("请输入要归还的图书 ID：");
        String thisBookId = scanner.next();
        boolean found = false;
        for(BorrowRecord br : borrowList){
            if(br.getBorrowBook().getBookId().equals(thisBookId) && br.getReturnTime() == null){
                found = true;
                br.setReturnTime(utils.getTime());
                saveBorrowList();
                for(Book e : bookList){
                    if(e.getBookId().equals(thisBookId)){
                        e.changeBorrowed();
                        break;
                    }
                }
                saveBookList();
                System.out.println("已成功归还");
                break;
            }
        }
        if(!found){
            System.out.println("未找到借阅记录");
        }
    }

    /**
     * 查看借阅记录
     */
    public void viewBorrowList(){
        System.out.println("===== 查看借阅列表 =====");
        for(BorrowRecord br : borrowList){
            System.out.println(br.borrowInfo());
        }
    }
}
