package me.jessyan.progressmanager.body;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class ProgressInfo implements Parcelable {
    public static final Creator<ProgressInfo> CREATOR = new Creator<ProgressInfo>() {
        public ProgressInfo createFromParcel(Parcel parcel) {
            return new ProgressInfo(parcel);
        }

        public ProgressInfo[] newArray(int i) {
            return new ProgressInfo[i];
        }
    };
    private long contentLength;
    private long currentBytes;
    private long eachBytes;
    private boolean finish;
    private long id;
    private long intervalTime;

    public int describeContents() {
        return 0;
    }

    public ProgressInfo(long j) {
        this.id = j;
    }

    void setCurrentbytes(long j) {
        this.currentBytes = j;
    }

    void setContentLength(long j) {
        this.contentLength = j;
    }

    void setIntervalTime(long j) {
        this.intervalTime = j;
    }

    void setEachBytes(long j) {
        this.eachBytes = j;
    }

    void setFinish(boolean z) {
        this.finish = z;
    }

    public long getCurrentbytes() {
        return this.currentBytes;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public long getIntervalTime() {
        return this.intervalTime;
    }

    public long getEachBytes() {
        return this.eachBytes;
    }

    public long getId() {
        return this.id;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public int getPercent() {
        if (getCurrentbytes() > 0) {
            if (getContentLength() > 0) {
                return (int) ((getCurrentbytes() * 100) / getContentLength());
            }
        }
        return 0;
    }

    public long getSpeed() {
        if (getEachBytes() > 0) {
            if (getIntervalTime() > 0) {
                return (getEachBytes() * 1000) / getIntervalTime();
            }
        }
        return 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProgressInfo{id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", currentBytes=");
        stringBuilder.append(this.currentBytes);
        stringBuilder.append(", contentLength=");
        stringBuilder.append(this.contentLength);
        stringBuilder.append(", eachBytes=");
        stringBuilder.append(this.eachBytes);
        stringBuilder.append(", intervalTime=");
        stringBuilder.append(this.intervalTime);
        stringBuilder.append(", finish=");
        stringBuilder.append(this.finish);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.currentBytes);
        parcel.writeLong(this.contentLength);
        parcel.writeLong(this.intervalTime);
        parcel.writeLong(this.eachBytes);
        parcel.writeLong(this.id);
        parcel.writeByte(this.finish);
    }

    protected ProgressInfo(Parcel parcel) {
        this.currentBytes = parcel.readLong();
        this.contentLength = parcel.readLong();
        this.intervalTime = parcel.readLong();
        this.eachBytes = parcel.readLong();
        this.id = parcel.readLong();
        this.finish = parcel.readByte() != null ? true : null;
    }
}
