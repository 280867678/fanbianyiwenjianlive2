package com.seven.movie.commondata.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class VipChatBean implements Parcelable {
    public static final Parcelable.Creator<VipChatBean> CREATOR = new Parcelable.Creator<VipChatBean>() { // from class: com.seven.movie.commondata.entity.VipChatBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VipChatBean createFromParcel(Parcel parcel) {
            return new VipChatBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VipChatBean[] newArray(int i) {
            return new VipChatBean[i];
        }
    };
    private String chatUrl;
    private String comment;
    private int evaluationState;
    private String money;
    private String orderId;
    private int type;
    private String uploadApi;
    private String uploadUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VipChatBean(String str, String str2, String str3, String str4, int i, String str5, String str6, int i2) {
        this.chatUrl = str;
        this.money = str2;
        this.orderId = str3;
        this.comment = str4;
        this.evaluationState = i;
        this.uploadApi = str5;
        this.uploadUrl = str6;
        this.type = i2;
    }

    protected VipChatBean(Parcel parcel) {
        this.chatUrl = parcel.readString();
        this.money = parcel.readString();
        this.orderId = parcel.readString();
        this.comment = parcel.readString();
        this.evaluationState = parcel.readInt();
        this.uploadApi = parcel.readString();
        this.uploadUrl = parcel.readString();
        this.type = parcel.readInt();
    }

    public String getChatUrl() {
        return this.chatUrl;
    }

    public void setChatUrl(String str) {
        this.chatUrl = str;
    }

    public String getMoney() {
        return this.money;
    }

    public void setMoney(String str) {
        this.money = str;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getComment() {
        return this.comment;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public int getEvaluationState() {
        return this.evaluationState;
    }

    public void setEvaluationState(int i) {
        this.evaluationState = i;
    }

    public String getUploadApi() {
        return this.uploadApi;
    }

    public void setUploadApi(String str) {
        this.uploadApi = str;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public void setUploadUrl(String str) {
        this.uploadUrl = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.chatUrl);
        parcel.writeString(this.money);
        parcel.writeString(this.orderId);
        parcel.writeString(this.comment);
        parcel.writeInt(this.evaluationState);
        parcel.writeString(this.uploadApi);
        parcel.writeString(this.uploadUrl);
        parcel.writeInt(this.type);
    }
}
