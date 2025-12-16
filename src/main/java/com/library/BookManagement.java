package com.library;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class BookManagement {
    protected List<Book> bookList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    protected final String BOOK_FILE_PATH = "books.json";
    Gson gson = new Gson();

//    public static void main(String[] args) {
//        BookManagement bookManagement = new BookManagement();
//        bookManagement.addBook();
//        bookManagement.modifyBookInfo();
//        bookManagement.viewBookList();
//        bookManagement.queryBook();
//    }

    /**
     * 从 JSON 中读取图书信息
     */
    public BookManagement(){
        File book_file = new File(BOOK_FILE_PATH);
        if(!book_file.exists()){
            try {
                book_file.createNewFile();
                bookList = new ArrayList<>();
            } catch (IOException e){
                System.out.println("创建文件失败：" + e);
            }
        }
        try(FileReader reader = new FileReader(book_file)){
            Type bookListType = new TypeToken<List<Book>>() {}.getType();
            bookList = gson.fromJson(reader, bookListType);
            if(bookList == null){
                bookList = new ArrayList<>();
                System.out.println("图书列表为空，已创建");
            }
        } catch (IOException e){
            System.out.println("加载失败：" + e);
        }
    }

    /**
     * 把图书信息写入 JSON 文件
     */
    public void saveBookList(){
        if(bookList == null){
            System.out.println("还未创建书单！");
        }
        try(FileWriter writer = new FileWriter(BOOK_FILE_PATH)){
            gson.toJson(bookList, writer);
        } catch(IOException e) {
            System.out.println("保存失败：" + e);
        }
    }

    /**
     * 新增图书
     */
    public void addBook(){
        System.out.println("===== 新增图书 =====");
        System.out.println("请输入图书编号：");
        String bookId = scanner.next();
        Utils util = new Utils();
        while(!util.checkBookId(bookList, bookId)){
            System.out.println("该编号重复，请重新输入编号：");
            bookId = scanner.next();
        }
        System.out.println("请输入图书名称：");
        String bookName = scanner.next();
        System.out.println("请输入图书类型：");
        String bookType = scanner.next();
        System.out.println("请输入作者：");
        String authorName = scanner.next();
        System.out.println("请输入出版社：");
        String publishingName = scanner.next();
        Book book = new Book(bookId, bookName, bookType, authorName, publishingName);
        System.out.println("添加成功，图书信息如下：");
        System.out.println(book.bookInfo());
        bookList.add(book);
        saveBookList();
    }

    /**
     * 查看图书列表
     */
    public void viewBookList(){
        System.out.println("===== 查看图书列表 =====");
        for(Book e : bookList){
            System.out.println(e.bookInfo());
        }
    }

    /**
     * 修改图书信息
     */
    public void modifyBookInfo(){
        if(bookList == null){
            System.out.println("当前图书列表为空，不能修改图书信息");
            return;
        }
        System.out.println("===== 修改图书信息 =====");
        System.out.println("请输入要修改的图书 id：");
        String thisBookId = scanner.next();
        // 在 bookList 中查找
        boolean found = false;
        for(Book e : bookList){
            if(e.getBookId().equals(thisBookId)){
                found = true;
                System.out.println("请输入要修改的信息：\n" +
                        "1. 图书编号\n" +
                        "2. 图书名称\n" +
                        "3. 图书类型\n" +
                        "4. 作者名称\n" +
                        "5. 出版社名称\n" +
                        "6. 当前借阅状态\n" +
                        "按 q 退出");
                switch (scanner.next()){
                    case "1":
                        System.out.println("请输入要修改的编号：");
                        String newBookId = scanner.next();
                        e.setBookId(newBookId);
                        System.out.println("修改完成！");
                        break;
                    case "2":
                        System.out.println("请输入要修改的书名：");
                        String newBookName = scanner.next();
                        e.setBookName(newBookName);
                        System.out.println("修改完成！");
                        break;
                    case "3":
                        System.out.println("请输入要修改的图书类型：");
                        String newBookType = scanner.next();
                        e.setBookType(newBookType);
                        System.out.println("修改完成！");
                        break;
                    case "4":
                        System.out.println("请输入要修改的作者名称：");
                        String newAuthorName = scanner.next();
                        e.setAuthorName(newAuthorName);
                        System.out.println("修改完成！");
                        break;
                    case "5":
                        System.out.println("请输入要修改的出版社名称：");
                        String newPublishingName = scanner.next();
                        e.setPublishingName(newPublishingName);
                        System.out.println("修改完成！");
                        break;
                    case "6":
                        System.out.println("当前借阅状态为：" + (!e.getBorrowed() ? "未借出" : "已借出"));
                        System.out.println("若确定修改借阅状态，请输入 'yes' :");
                        if(Objects.equals(scanner.next(), "yes")){
                            e.changeBorrowed();
                        }
                        System.out.println("修改完成！");
                        break;
                    case "q":
                        break;
                    default:
                        System.out.println("只能输入 1-6 ，请检查编号是否正确");
                }
                saveBookList();
                break;
            }
        }
        if(!found){
            System.out.println("未找到对应图书，请检查图书 ID");
            return;
        }
    }

    /**
     * 删除图书
     */
    public void deleteBook(){
        System.out.println("===== 删除图书记录 =====");
        System.out.println("请输入要删除的图书 ID：");
        String thisBookId = scanner.next();
        boolean found = false;
        for(Book e : bookList){
            if(e.getBookId().equals(thisBookId)){
                found = true;
                bookList.remove(e);
                System.out.println("已删除");
                break;
            }
        }
        if(!found){
            System.out.println("请检查图书编号，未找到要删除的图书");
        }
        saveBookList();
    }

    /**
     * 图书查询
     */
    public void queryBook(){
        System.out.println("===== 查询图书信息 =====");
        System.out.println("请选择查询选项：\n" +
                "1. 图书编号\n" +
                "2. 图书名称\n" +
                "3. 图书类型\n" +
                "4. 作者名称\n" +
                "5. 出版社名称\n" +
                "按 q 返回\n");
        boolean found = false;
        switch(scanner.next()){
            case "1":
                System.out.println("请输入查询信息：");
                String searchBookId = scanner.next();
                for(Book e : bookList){
                    if(e.getBookId().equals(searchBookId)){
                        found = true;
                        System.out.println("已查询到图书：\n" + e.bookInfo());
                    }
                }
                if(!found){
                    System.out.println("未找到图书");
                }
                break;
            case "2":
                System.out.println("请输入查询信息：");
                String searchBookName = scanner.next();
                for(Book e : bookList){
                    if(e.getBookName().equals(searchBookName)){
                        found = true;
                        System.out.println("已查询到图书：\n" + e.bookInfo());
                    }
                }
                if(!found){
                    System.out.println("未找到图书");
                }
                break;
            case "3":
                System.out.println("请输入查询信息：");
                String searchBookType = scanner.next();
                for(Book e : bookList){
                    if(e.getBookType().equals(searchBookType)){
                        found = true;
                        System.out.println("已查询到图书：\n" + e.bookInfo());
                    }
                }
                if(!found){
                    System.out.println("未找到图书");
                }
                break;
            case "4":
                System.out.println("请输入查询信息：");
                String searchAuthorName = scanner.next();
                for(Book e : bookList){
                    if(e.getAuthorName().equals(searchAuthorName)){
                        found = true;
                        System.out.println("已查询到图书：\n" + e.bookInfo());
                    }
                }
                if(!found){
                    System.out.println("未找到图书");
                }
                break;
            case "5":
                System.out.println("请输入查询信息：");
                String searchPublishingName = scanner.next();
                for(Book e : bookList){
                    if(e.getPublishingName().equals(searchPublishingName)){
                        found = true;
                        System.out.println("已查询到图书：\n" + e.bookInfo());
                    }
                }
                if(!found){
                    System.out.println("未找到图书");
                }
                break;
            case "q":
                break;
            default:
                System.out.println("只能输入 1-5 之间的整数");
                break;
        }
    }
}
