package me.jessyan.progressmanager.body;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
public class ProgressInfo implements Parcelable {
    public static final Parcelable.Creator<ProgressInfo> CREATOR = new Parcelable.Creator<ProgressInfo>() { // from class: me.jessyan.progressmanager.body.ProgressInfo.1
        @Override // android.os.Parcelable.Creator
        public ProgressInfo createFromParcel(Parcel parcel) {
            return new ProgressInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ProgressInfo[] newArray(int i) {
            return new ProgressInfo[i];
        }
    };
    private long contentLength;
    private long currentBytes;
    private long eachBytes;
    private boolean finish;

    /* renamed from: id */
    private long f4530id;
    private long intervalTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ProgressInfo(long j) {
        this.f4530id = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCurrentbytes(long j) {
        this.currentBytes = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setContentLength(long j) {
        this.contentLength = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIntervalTime(long j) {
        this.intervalTime = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setEachBytes(long j) {
        this.eachBytes = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFinish(boolean z) {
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
        return this.f4530id;
    }

    public boolean isFinish() {
        return this.finish;
    }

    public int getPercent() {
        if (getCurrentbytes() <= 0 || getContentLength() <= 0) {
            return 0;
        }
        return (int) ((getCurrentbytes() * 100) / getContentLength());
    }

    public long getSpeed() {
        if (getEachBytes() <= 0 || getIntervalTime() <= 0) {
            return 0L;
        }
        return (getEachBytes() * 1000) / getIntervalTime();
    }

    public String toString() {
        return "ProgressInfo{id=" + this.f4530id + ", currentBytes=" + this.currentBytes + ", contentLength=" + this.contentLength + ", eachBytes=" + this.eachBytes + ", intervalTime=" + this.intervalTime + ", finish=" + this.finish + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.currentBytes);
        parcel.writeLong(this.contentLength);
        parcel.writeLong(this.intervalTime);
        parcel.writeLong(this.eachBytes);
        parcel.writeLong(this.f4530id);
        parcel.writeByte(this.finish ? (byte) 1 : (byte) 0);
    }

    protected ProgressInfo(Parcel parcel) {
        this.currentBytes = parcel.readLong();
        this.contentLength = parcel.readLong();
        this.intervalTime = parcel.readLong();
        this.eachBytes = parcel.readLong();
        this.f4530id = parcel.readLong();
        this.finish = parcel.readByte() != 0;
    }
}
