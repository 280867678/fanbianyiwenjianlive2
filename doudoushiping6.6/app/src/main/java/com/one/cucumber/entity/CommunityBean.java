package com.one.cucumber.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommunityBean<T> implements Parcelable, MultiItemEntity, Serializable {
    public static final int BEG_NUMBER_GIF = 4;
    public static final int BEG_NUMBER_MOV = 5;
    public static final Parcelable.Creator<CommunityBean> CREATOR = new Parcelable.Creator<CommunityBean>() { // from class: com.one.cucumber.entity.CommunityBean.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommunityBean createFromParcel(Parcel parcel) {
            return new CommunityBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommunityBean[] newArray(int i) {
            return new CommunityBean[i];
        }
    };
    public static final int GIF = 2;
    public static final int GRAPHIC = 3;
    public static final int START_GRAPHIC = 6;
    public static final int START_MOV = 7;
    private AddressBean address;
    private String aliasName;
    private int commentCnt;
    private String content;
    private ArrayList<String> cover;
    private T data;
    private int disCnt;
    private int downCnt;
    private int fansNum;
    private int favoCnt;
    private int gender;
    private String gmtCreate;
    private boolean hasAtten;
    private boolean hasFavo;
    private boolean hasFavor;
    private String icon;

    /* renamed from: id */
    private int f29498id;
    private int isHot;
    private int isLimit;
    private int isMcn;
    private int isOfficial;
    private int isOriginal;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private int itemType;
    private ArrayList<String> jCover;
    private String mins;
    private String movDesc;
    private String movName;
    private int movPackageId;
    private MovSizeBean movSize;
    private String movSnOri;
    private String myInviteCode;
    private boolean mySelector;
    private int originalMovid;
    private int orignalPrice;
    private int playCnt;
    private String playCntStr;
    private String publishTime;
    private int resourceType;
    private boolean showGif;
    private int size;
    private String tag;
    private ArrayList<LabelsBean> tagName;
    private String title;
    private int topicId;
    private String topicName;
    private int type;
    private int uploadId;
    private long uploadUserId;
    private int vipFlag;
    private int vipPrice;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected CommunityBean(Parcel parcel) {
        this.f29498id = parcel.readInt();
        this.title = parcel.readString();
        this.type = parcel.readInt();
        this.uploadUserId = parcel.readLong();
        this.aliasName = parcel.readString();
        this.icon = parcel.readString();
        this.gender = parcel.readInt();
        this.isUper = parcel.readInt();
        this.isWanghong = parcel.readInt();
        this.isMcn = parcel.readInt();
        this.isZhenren = parcel.readInt();
        this.originalMovid = parcel.readInt();
        this.cover = parcel.createStringArrayList();
        this.jCover = parcel.createStringArrayList();
        this.publishTime = parcel.readString();
        this.address = (AddressBean) parcel.readParcelable(AddressBean.class.getClassLoader());
        this.mins = parcel.readString();
        this.disCnt = parcel.readInt();
        this.favoCnt = parcel.readInt();
        this.downCnt = parcel.readInt();
        boolean z = true;
        this.hasAtten = parcel.readByte() != 0;
        this.size = parcel.readInt();
        this.fansNum = parcel.readInt();
        this.hasFavo = parcel.readByte() != 0;
        this.playCnt = parcel.readInt();
        this.myInviteCode = parcel.readString();
        this.playCntStr = parcel.readString();
        this.hasFavor = parcel.readByte() != 0;
        this.vipFlag = parcel.readInt();
        this.resourceType = parcel.readInt();
        this.movDesc = parcel.readString();
        this.orignalPrice = parcel.readInt();
        this.vipPrice = parcel.readInt();
        this.movName = parcel.readString();
        this.movPackageId = parcel.readInt();
        this.isHot = parcel.readInt();
        this.isLimit = parcel.readInt();
        this.isOriginal = parcel.readInt();
        this.showGif = parcel.readByte() != 0;
        this.topicName = parcel.readString();
        this.topicId = parcel.readInt();
        this.itemType = parcel.readInt();
        this.mySelector = parcel.readByte() == 0 ? false : z;
        this.movSnOri = parcel.readString();
        this.uploadId = parcel.readInt();
        this.content = parcel.readString();
        this.tagName = parcel.createTypedArrayList(new Parcelable.Creator<LabelsBean>() { // from class: com.one.cucumber.entity.CommunityBean.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LabelsBean createFromParcel(Parcel parcel2) {
                return null;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LabelsBean[] newArray(int i) {
                return new LabelsBean[0];
            }
        });
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f29498id);
        parcel.writeString(this.title);
        parcel.writeInt(this.type);
        parcel.writeLong(this.uploadUserId);
        parcel.writeString(this.aliasName);
        parcel.writeString(this.icon);
        parcel.writeInt(this.gender);
        parcel.writeInt(this.isUper);
        parcel.writeInt(this.isWanghong);
        parcel.writeInt(this.isMcn);
        parcel.writeInt(this.isZhenren);
        parcel.writeInt(this.originalMovid);
        parcel.writeStringList(this.cover);
        parcel.writeStringList(this.jCover);
        parcel.writeString(this.publishTime);
        parcel.writeParcelable(this.address, i);
        parcel.writeString(this.mins);
        parcel.writeInt(this.disCnt);
        parcel.writeInt(this.favoCnt);
        parcel.writeInt(this.downCnt);
        parcel.writeByte(this.hasAtten ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.size);
        parcel.writeInt(this.fansNum);
        parcel.writeByte(this.hasFavo ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.playCnt);
        parcel.writeString(this.myInviteCode);
        parcel.writeString(this.playCntStr);
        parcel.writeByte(this.hasFavor ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.vipFlag);
        parcel.writeInt(this.resourceType);
        parcel.writeString(this.movDesc);
        parcel.writeInt(this.orignalPrice);
        parcel.writeInt(this.vipPrice);
        parcel.writeString(this.movName);
        parcel.writeInt(this.movPackageId);
        parcel.writeInt(this.isHot);
        parcel.writeInt(this.isLimit);
        parcel.writeInt(this.isOriginal);
        parcel.writeByte(this.showGif ? (byte) 1 : (byte) 0);
        parcel.writeString(this.topicName);
        parcel.writeInt(this.topicId);
        parcel.writeInt(this.itemType);
        parcel.writeByte(this.mySelector ? (byte) 1 : (byte) 0);
        parcel.writeString(this.movSnOri);
        parcel.writeInt(this.uploadId);
        parcel.writeString(this.content);
        parcel.writeArray(new ArrayList[]{this.tagName});
    }

    public int getCommentCnt() {
        return this.commentCnt;
    }

    public void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public boolean isShowGif() {
        return this.showGif;
    }

    public void setShowGif(boolean z) {
        this.showGif = z;
    }

    public CommunityBean() {
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    public String getPlayCntStr() {
        return this.playCntStr;
    }

    public void setPlayCntStr(String str) {
        this.playCntStr = str;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public int getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(int i) {
        this.orignalPrice = i;
    }

    public int getVipPrice() {
        return this.vipPrice;
    }

    public void setVipPrice(int i) {
        this.vipPrice = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public MovSizeBean getMovSize() {
        return this.movSize;
    }

    public void setMovSize(MovSizeBean movSizeBean) {
        this.movSize = movSizeBean;
    }

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public void setIsLimit(int i) {
        this.isLimit = i;
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public void setTopicId(int i) {
        this.topicId = i;
    }

    public ArrayList<LabelsBean> getTagName() {
        return this.tagName;
    }

    public void setTagName(ArrayList<LabelsBean> arrayList) {
        this.tagName = arrayList;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public void setIsZhubo(int i) {
        this.isZhubo = i;
    }

    /* loaded from: classes4.dex */
    public static class MovSizeBean implements Serializable {
        @SerializedName("useless1080P")
        private String _$1080P;
        @SerializedName("240P")
        private String _$240P;
        @SerializedName("360P")
        private String _$360P;
        @SerializedName("480P")
        private String _$480P;
        @SerializedName("720P")
        private String _$720P;

        public String get_$240P() {
            return this._$240P;
        }

        public void set_$240P(String str) {
            this._$240P = str;
        }

        public String get_$360P() {
            return this._$360P;
        }

        public void set_$360P(String str) {
            this._$360P = str;
        }

        public String get_$480P() {
            return this._$480P;
        }

        public void set_$480P(String str) {
            this._$480P = str;
        }

        public String get_$720P() {
            return this._$720P;
        }

        public void set_$720P(String str) {
            this._$720P = str;
        }

        public String get_$1080P() {
            return this._$1080P;
        }

        public void set_$1080P(String str) {
            this._$1080P = str;
        }
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public int getUploadId() {
        return this.uploadId;
    }

    public void setUploadId(int i) {
        this.uploadId = i;
    }

    public boolean isMySelector() {
        return this.mySelector;
    }

    public void setMySelector(boolean z) {
        this.mySelector = z;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    public int getId() {
        return this.f29498id;
    }

    public void setId(int i) {
        this.f29498id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public long getUploadUserId() {
        return this.uploadUserId;
    }

    public void setUploadUserId(long j) {
        this.uploadUserId = j;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public void setIsUper(int i) {
        this.isUper = i;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(int i) {
        this.isWanghong = i;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getOriginalMovid() {
        return this.originalMovid;
    }

    public void setOriginalMovid(int i) {
        this.originalMovid = i;
    }

    public ArrayList<String> getCover() {
        return this.cover;
    }

    public void setCover(ArrayList<String> arrayList) {
        this.cover = arrayList;
    }

    public ArrayList<String> getjCover() {
        return this.jCover;
    }

    public void setjCover(ArrayList<String> arrayList) {
        this.jCover = arrayList;
    }

    public String getPublishTime() {
        return this.publishTime;
    }

    public void setPublishTime(String str) {
        this.publishTime = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public int getDisCnt() {
        return this.disCnt;
    }

    public void setDisCnt(int i) {
        this.disCnt = i;
    }

    public int getFavoCnt() {
        return this.favoCnt;
    }

    public void setFavoCnt(int i) {
        this.favoCnt = i;
    }

    public int getDownCnt() {
        return this.downCnt;
    }

    public void setDownCnt(int i) {
        this.downCnt = i;
    }

    public boolean isHasAtten() {
        return this.hasAtten;
    }

    public void setHasAtten(boolean z) {
        this.hasAtten = z;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public int getFansNum() {
        return this.fansNum;
    }

    public void setFansNum(int i) {
        this.fansNum = i;
    }

    public boolean isHasFavo() {
        return this.hasFavo;
    }

    public void setHasFavo(boolean z) {
        this.hasFavo = z;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }
}
