package com.library;

// 借阅记录
public class BorrowRecord {
    private String borrowId; // 借阅编号
    private Book borrowBook; // 借阅的书
    private String borrowTime; // 借阅时间
    private String returnTime; // 归还时间

    public BorrowRecord(String borrowId, Book borrowBook, String borrowTime){
        this.borrowId = borrowId;
        this.borrowBook = borrowBook;
        this.borrowTime = borrowTime;
        this.returnTime = null;
    }

    public String getBorrowId(){
        return this.borrowId;
    }

    public void setBorrowId(String borrowId){
        this.borrowId = borrowId;
    }

    public String getBorrowTime(){
        return this.borrowTime;
    }

    public void setBorrowTime(String borrowTime){
        this.borrowTime = borrowTime;
    }

    public String getReturnTime(){
        return this.returnTime;
    }

    public void setReturnTime(String returnTime){
        this.returnTime = returnTime;
    }

    public Book getBorrowBook(){
        return this.borrowBook;
    }

    public void setBorrowBook(Book borrowBook){
        this.borrowBook = borrowBook;
    }

    public String borrowInfo(){
        return "借阅信息： " +
                "借阅编号：" + this.borrowId + " | " +
                "借阅图书名称：" + this.borrowBook.getBookName() + " | " +
                "借阅时间：" + this.borrowTime + " | " +
                "归还状态：" + (this.borrowTime == null ? "未归还" : this.returnTime);
    }
}
