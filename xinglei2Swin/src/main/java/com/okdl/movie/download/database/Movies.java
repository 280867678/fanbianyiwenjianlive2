package com.okdl.movie.download.database;

import android.database.Cursor;
import com.alipay.sdk.util.i;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.text.Typography;

public class Movies {
    public static final int IS_FINISH_NO = 0;
    public static final int IS_FINISH_YES = 1;
    private long addTime;
    private int fileTotal;
    private int id;
    private String infoPath;
    private int isFinish = 0;
    private String md5;
    private int tsNumber;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public int getFileTotal() {
        return this.fileTotal;
    }

    public void setFileTotal(int i) {
        this.fileTotal = i;
    }

    public int getTsNumber() {
        return this.tsNumber;
    }

    public void setTsNumber(int i) {
        this.tsNumber = i;
    }

    public String getInfoPath() {
        return this.infoPath;
    }

    public void setInfoPath(String str) {
        this.infoPath = str;
    }

    public long getAddTime() {
        return this.addTime;
    }

    public void setAddTime(long j) {
        this.addTime = j;
    }

    public int getIsFinish() {
        return this.isFinish;
    }

    public void setIsFinish(int i) {
        this.isFinish = i;
    }

    public void setDBData(Cursor cursor) {
        this.id = cursor.getInt(cursor.getColumnIndex("id"));
        this.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        this.fileTotal = cursor.getInt(cursor.getColumnIndex("file_total"));
        this.tsNumber = cursor.getInt(cursor.getColumnIndex("ts_number"));
        this.infoPath = cursor.getString(cursor.getColumnIndex("info_path"));
        this.addTime = cursor.getLong(cursor.getColumnIndex("add_time"));
        this.isFinish = cursor.getInt(cursor.getColumnIndex("is_finish"));
    }

    public String insert() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("INSERT INTO");
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuffer.append(str);
        stringBuffer.append(LocalMoviesDB.TABLE_STUDENT);
        stringBuffer.append("(md5,file_total,ts_number,info_path,add_time,is_finish)");
        stringBuffer.append(str);
        stringBuffer.append("VALUES");
        stringBuffer.append("(");
        str = "'";
        stringBuffer.append(str);
        stringBuffer.append(this.md5);
        stringBuffer.append(str);
        String str2 = ",";
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(this.fileTotal);
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(this.tsNumber);
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(this.infoPath);
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(this.addTime);
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(str);
        stringBuffer.append(this.isFinish);
        stringBuffer.append(str);
        stringBuffer.append(");");
        return stringBuffer.toString();
    }

    public String delete() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DELETE FROM");
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuffer.append(str);
        stringBuffer.append(LocalMoviesDB.TABLE_STUDENT);
        stringBuffer.append(str);
        stringBuffer.append("WHERE");
        stringBuffer.append(str);
        stringBuffer.append("id");
        stringBuffer.append("=");
        stringBuffer.append(this.id);
        stringBuffer.append(i.b);
        return stringBuffer.toString();
    }

    public String update() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("UPDATE");
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuffer.append(str);
        stringBuffer.append(LocalMoviesDB.TABLE_STUDENT);
        stringBuffer.append(str);
        stringBuffer.append("SET");
        stringBuffer.append(str);
        stringBuffer.append("file_total");
        String str2 = "=";
        stringBuffer.append(str2);
        stringBuffer.append(this.fileTotal);
        String str3 = ",";
        stringBuffer.append(str3);
        stringBuffer.append("ts_number");
        stringBuffer.append(str2);
        stringBuffer.append(this.tsNumber);
        stringBuffer.append(str3);
        stringBuffer.append("is_finish");
        stringBuffer.append(str2);
        stringBuffer.append(this.isFinish);
        stringBuffer.append(str);
        stringBuffer.append("WHERE");
        stringBuffer.append(str);
        stringBuffer.append("id");
        stringBuffer.append(str2);
        stringBuffer.append(this.id);
        stringBuffer.append(i.b);
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"id\":");
        stringBuilder.append(this.id);
        stringBuilder.append(",\"md5\":\"");
        stringBuilder.append(this.md5);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"fileTotal\":");
        stringBuilder.append(this.fileTotal);
        stringBuilder.append(",\"tsNumber\":");
        stringBuilder.append(this.tsNumber);
        stringBuilder.append(",\"infoPath\":\"");
        stringBuilder.append(this.infoPath);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"addTime\":");
        stringBuilder.append(this.addTime);
        stringBuilder.append(",\"isFinish\":");
        stringBuilder.append(this.isFinish);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
