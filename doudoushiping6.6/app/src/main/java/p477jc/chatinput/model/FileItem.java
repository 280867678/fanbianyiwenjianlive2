package p477jc.chatinput.model;

import android.support.annotation.AbstractC0208af;
import com.alipay.sdk.util.C2794j;
import java.text.NumberFormat;

/* renamed from: jc.chatinput.model.FileItem */
/* loaded from: classes.dex */
public class FileItem implements Comparable<FileItem> {
    private String mDate;
    private String mFileName;
    private String mFilePath;
    private String mSize;
    private Type mType;

    public FileItem(@AbstractC0208af String str, String str2, String str3, String str4) {
        this.mFilePath = str;
        this.mFileName = str2;
        this.mSize = str3;
        this.mDate = str4;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public void setFileName(String str) {
        this.mFileName = str;
    }

    public String getFileSize() {
        NumberFormat numberInstance;
        NumberFormat.getNumberInstance().setMaximumFractionDigits(2);
        long longValue = Long.valueOf(this.mSize).longValue();
        double d = longValue;
        if (d > 1048576.0d) {
            Double.isNaN(d);
            return numberInstance.format(d / 1048576.0d) + "M";
        } else if (longValue > 1024) {
            return numberInstance.format(longValue / 1024) + "K";
        } else {
            return numberInstance.format(longValue) + "B";
        }
    }

    public long getLongFileSize() {
        String str = this.mSize;
        if (str != null) {
            return Long.valueOf(str).longValue();
        }
        return 0L;
    }

    public String getDate() {
        return this.mDate;
    }

    public Type getType() {
        return this.mType;
    }

    public void setType(Type type) {
        this.mType = type;
    }

    public int compareTo(@AbstractC0208af FileItem fileItem) {
        return (int) (Long.valueOf(fileItem.getDate()).longValue() - Long.valueOf(this.mDate).longValue());
    }

    /* renamed from: jc.chatinput.model.FileItem$Type */
    /* loaded from: classes.dex */
    public enum Type {
        Image(0),
        Video(1);
        
        private final int code;

        Type(int i) {
            this.code = i;
        }

        public int getCode() {
            return this.code;
        }
    }

    public String toString() {
        if (this.mType == Type.Image) {
            return "{mediaType: image, mediaPath: " + this.mFilePath + C2794j.f5766d;
        }
        return "{mediaType: video, mediaPath: " + this.mFilePath + C2794j.f5766d;
    }
}
