package com.library;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Utils {
    public Utils(){}

    /**
     * 检查图书编号有没有重复
     * @param bookList 图书列表
     * @param thisBookId 待检查的图书编号
     * @return 编号合法无重复则返回 true 反之返回 false
     */
    public boolean checkBookId(List<Book> bookList, String thisBookId){
        if(bookList == null){
            return true;
        }
        for(Book e : bookList){
            if(e.getBookId().equals(thisBookId)){
                return false;
            }
        }
        return true;
    }

    /**
     * 获取当前时间
     */
    public String getTime(){
        SimpleDateFormat sdf = new SimpleDateFormat();
        sdf.applyPattern("yyyy-MM-dd HH:mm:ss a");
        Date date = new Date();// 获取当前时间
        return sdf.format(date);
    }

//    public static void main(String[] args) {
//        Utils utils = new Utils();
//        String timeNow = utils.getTime();
//        System.out.println(timeNow);
//    }
}
