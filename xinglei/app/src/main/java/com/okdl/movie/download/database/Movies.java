package com.okdl.movie.download.database;

import android.database.Cursor;
import com.alipay.sdk.util.i;
import com.slzhibo.library.utils.ConstantUtils;
import kotlin.text.Typography;

/* loaded from: classes7.dex */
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
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(LocalMoviesDB.TABLE_STUDENT);
        stringBuffer.append("(md5,file_total,ts_number,info_path,add_time,is_finish)");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("VALUES");
        stringBuffer.append("(");
        stringBuffer.append("'");
        stringBuffer.append(this.md5);
        stringBuffer.append("'");
        stringBuffer.append(",");
        stringBuffer.append("'");
        stringBuffer.append(this.fileTotal);
        stringBuffer.append("'");
        stringBuffer.append(",");
        stringBuffer.append("'");
        stringBuffer.append(this.tsNumber);
        stringBuffer.append("'");
        stringBuffer.append(",");
        stringBuffer.append("'");
        stringBuffer.append(this.infoPath);
        stringBuffer.append("'");
        stringBuffer.append(",");
        stringBuffer.append("'");
        stringBuffer.append(this.addTime);
        stringBuffer.append("'");
        stringBuffer.append(",");
        stringBuffer.append("'");
        stringBuffer.append(this.isFinish);
        stringBuffer.append("'");
        stringBuffer.append(");");
        return stringBuffer.toString();
    }

    public String delete() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DELETE FROM");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(LocalMoviesDB.TABLE_STUDENT);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("WHERE");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("id");
        stringBuffer.append("=");
        stringBuffer.append(this.id);
        stringBuffer.append(i.b);
        return stringBuffer.toString();
    }

    public String update() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("UPDATE");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append(LocalMoviesDB.TABLE_STUDENT);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("SET");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("file_total");
        stringBuffer.append("=");
        stringBuffer.append(this.fileTotal);
        stringBuffer.append(",");
        stringBuffer.append("ts_number");
        stringBuffer.append("=");
        stringBuffer.append(this.tsNumber);
        stringBuffer.append(",");
        stringBuffer.append("is_finish");
        stringBuffer.append("=");
        stringBuffer.append(this.isFinish);
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("WHERE");
        stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuffer.append("id");
        stringBuffer.append("=");
        stringBuffer.append(this.id);
        stringBuffer.append(i.b);
        return stringBuffer.toString();
    }

    public String toString() {
        return "{\"id\":" + this.id + ",\"md5\":\"" + this.md5 + Typography.quote + ",\"fileTotal\":" + this.fileTotal + ",\"tsNumber\":" + this.tsNumber + ",\"infoPath\":\"" + this.infoPath + Typography.quote + ",\"addTime\":" + this.addTime + ",\"isFinish\":" + this.isFinish + '}';
    }
}
