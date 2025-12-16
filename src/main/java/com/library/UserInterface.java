package com.library;

import java.util.Scanner;

import static java.lang.System.exit;

public class UserInterface {
    private String indentity = "-1"; // -1: 未定义 0: 用户 1: 管理员
    private final Scanner scanner = new Scanner(System.in);
    private BookManagement bookManagement = new BookManagement();
    private BorrowManagement borrowManagement = new BorrowManagement();

    public UserInterface(){
        System.out.println("===== 基于 Java 的命令行图书管理系统 =====");
        System.out.println("请进行身份验证\n" +
                "- 用户登录：0\n" +
                "- 管理员登录：1\n" +
                "- 退出系统：q\n");
        while (scanner.hasNext()){
            switch (scanner.next()){
                case "0":
                    System.out.println("===== 用户登录 =====");
                    System.out.println("===== 功能列表 =====\n" +
                            "1. 查看图书信息\n" +
                            "2. 借阅图书\n" +
                            "3. 归还图书\n" +
                            "4. 图书查询\n" +
                            "退出系统：q");
                    while(scanner.hasNext()){
                        switch (scanner.next()){
                            case "1":
                                bookManagement.viewBookList();
                                break;
                            case "2":
                                borrowManagement.borrowBook();
                                break;
                            case "3":
                                borrowManagement.returnBook();
                                break;
                            case "4":
                                bookManagement.queryBook();
                                break;
                            case "q":
                                exit(0);
                                break;
                            default:
                                System.out.println("只能输入选项中的数字！");
                        }
                    }
                    break;
                case "1":
                    System.out.println("===== 管理员登录 =====");
                    System.out.println("===== 功能列表 =====\n" +
                            "1. 查看图书列表\n" +
                            "2. 查看借阅列表\n" +
                            "3. 新增图书\n" +
                            "4. 修改图书信息\n" +
                            "5. 删除图书\n" +
                            "退出系统：q");
                    while(scanner.hasNext()){
                        switch (scanner.next()){
                            case "1":
                                bookManagement.viewBookList();
                                break;
                            case "2":
                                borrowManagement.viewBorrowList();
                                break;
                            case "3":
                                bookManagement.addBook();
                                break;
                            case "4":
                                bookManagement.modifyBookInfo();
                                break;
                            case "5":
                                bookManagement.deleteBook();
                                break;
                            case "q":
                                exit(0);
                                break;
                            default:
                                System.out.println("只能输入选项中的数字！");
                        }
                    }
                    break;
                case "q":
                    System.out.println("===== 退出系统 =====");
                    exit(0);
                    break;
                default:
                    System.out.println("只能输入选项中的数字！");
            }
        }


    }

    public static void main(String[] args) {
        UserInterface userInterface = new UserInterface();
    }
}
