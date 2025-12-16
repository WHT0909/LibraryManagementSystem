package com.library;

//图书类
public class Book {
    private String bookId;
    private String bookName;
    private String bookType; // 书的类型
    private String authorName;
    private String publishingName; // 出版社名称
    private boolean isBorrowed; // 是否借出

    public Book(String bookId, String bookName, String bookType, String authorName, String publishingName){
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookType = bookType;
        this.authorName = authorName;
        this.publishingName = publishingName;
        this.isBorrowed = false;
    }

    public String getBookName(){
        return this.bookName;
    }
    public void setBookName(String bookName){
        this.bookName = bookName;
    }

    public String getBookId(){
        return this.bookId;
    }

    public void setBookId(String bookId){
        this.bookId = bookId;
    }

    public String getAuthorName(){
        return this.authorName;
    }

    public void setAuthorName(String authorName){
        this.authorName = authorName;
    }

    public String getPublishingName(){
        return this.publishingName;
    }

    public void setPublishingName(String publishingName){
        this.publishingName = publishingName;
    }

    public String getBookType(){
        return this.bookType;
    }

    public void setBookType(String bookType){
        this.bookType = bookType;
    }
     public boolean getBorrowed(){
        // 查看借阅状态
        return this.isBorrowed;
     }

     public void changeBorrowed(){
        // 修改借阅状态
        this.isBorrowed = !this.isBorrowed;
     }

    public String bookInfo(){
        return "图书信息： " +
                "图书编号：" + this.bookId + " | " +
                "图书名称：" + this.bookName + " | " +
                "图书类型：" + this.bookType + " | " +
                "作者名称：" + this.authorName + " | " +
                "出版社名称：" + this.publishingName + " | " +
                "当前状态：" + (this.isBorrowed ? "已借出" : "未借出");
    }
}
