package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class UpInfop implements Parcelable {
    public static final Creator<UpInfop> CREATOR = new Creator<UpInfop>() {
        public UpInfop createFromParcel(Parcel parcel) {
            return new UpInfop(parcel);
        }

        public UpInfop[] newArray(int i) {
            return new UpInfop[i];
        }
    };
    private boolean createFlag;
    private int fansCount;
    private int relation;
    private String upAvatar;
    private String upName;
    private int upUid;
    private int vipType;

    public int describeContents() {
        return 0;
    }

    public int getVipType() {
        return this.vipType;
    }

    public void setVipType(int i) {
        this.vipType = i;
    }

    public int getUserType() {
        return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public int getFansCount() {
        return this.fansCount;
    }

    public void setFansCount(int i) {
        this.fansCount = i;
    }

    public int getRelation() {
        return this.relation;
    }

    public void setRelation(int i) {
        this.relation = i;
    }

    public String getUpAvatar() {
        return this.upAvatar;
    }

    public void setUpAvatar(String str) {
        this.upAvatar = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public int getUpUid() {
        return this.upUid;
    }

    public void setUpUid(int i) {
        this.upUid = i;
    }

    public boolean isAttentionUp() {
        int i = this.relation;
        if (i != 1) {
            if (i != 3) {
                return false;
            }
        }
        return true;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.fansCount);
        parcel.writeInt(this.relation);
        parcel.writeString(this.upAvatar);
        parcel.writeString(this.upName);
        parcel.writeInt(this.upUid);
        parcel.writeByte(this.createFlag);
    }

    protected UpInfop(Parcel parcel) {
        this.fansCount = parcel.readInt();
        this.relation = parcel.readInt();
        this.upAvatar = parcel.readString();
        this.upName = parcel.readString();
        this.upUid = parcel.readInt();
        this.createFlag = parcel.readByte() != null ? true : null;
    }
}
