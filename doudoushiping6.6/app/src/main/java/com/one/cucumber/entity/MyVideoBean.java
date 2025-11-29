package com.one.cucumber.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class MyVideoBean implements Parcelable, MultiItemEntity, Serializable {
    public static final Parcelable.Creator<MyVideoBean> CREATOR = new Parcelable.Creator<MyVideoBean>() { // from class: com.one.cucumber.entity.MyVideoBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyVideoBean createFromParcel(Parcel parcel) {
            return new MyVideoBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyVideoBean[] newArray(int i) {
            return new MyVideoBean[i];
        }
    };
    private AddressBean address;
    private AllCoversBean allCovers;
    private AllJCoversBean allJCovers;
    private int attentionStatus;
    private boolean check;
    private int commentCnt;
    public String content;
    private String cover;
    private int downCnt;
    private int favorCnt;
    private int findMovSucess;
    private String gmtCreate;
    private boolean hasFavo;
    private boolean hasFavor;

    /* renamed from: id */
    private int f29531id;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private String jCover;
    private String jThumbnail;
    private String mins;
    private String movDesc;
    private int movId;
    private String movName;
    private int movPackageId;
    private String movScore;
    private MovSizeBean movSize;
    private String movSnOri;
    private int originalMovid;
    private int playCnt;
    private String playCntStr;
    private int resourceType;
    private boolean showCheck;
    private int state;
    private String tag;
    private ArrayList<LabelsBean> tagName;
    private String thumbnail;
    private int topicId;
    private String topicName;
    private int upState;
    private String uploadIcon;
    private String uploadInviteCode;
    private String uploadName;
    private int vipFlag;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 0;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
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

    public int getFindMovSucess() {
        return this.findMovSucess;
    }

    public void setFindMovSucess(int i) {
        this.findMovSucess = i;
    }

    public int getDownCnt() {
        return this.downCnt;
    }

    public void setDownCnt(int i) {
        this.downCnt = i;
    }

    public boolean isHasFavo() {
        return this.hasFavo;
    }

    public void setHasFavo(boolean z) {
        this.hasFavo = z;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getOriginalMovid() {
        return this.originalMovid;
    }

    public void setOriginalMovid(int i) {
        this.originalMovid = i;
    }

    public MyVideoBean() {
    }

    protected MyVideoBean(Parcel parcel) {
        this.cover = parcel.readString();
        this.jCover = parcel.readString();
        this.jThumbnail = parcel.readString();
        this.mins = parcel.readString();
        this.movId = parcel.readInt();
        this.movName = parcel.readString();
        this.movScore = parcel.readString();
        this.movSnOri = parcel.readString();
        this.playCnt = parcel.readInt();
        this.playCntStr = parcel.readString();
        this.state = parcel.readInt();
        this.thumbnail = parcel.readString();
        this.vipFlag = parcel.readInt();
        this.f29531id = parcel.readInt();
        boolean z = true;
        this.check = parcel.readByte() != 0;
        this.showCheck = parcel.readByte() != 0;
        this.resourceType = parcel.readInt();
        this.upState = parcel.readInt();
        this.address = (AddressBean) parcel.readParcelable(AddressBean.class.getClassLoader());
        this.commentCnt = parcel.readInt();
        this.favorCnt = parcel.readInt();
        this.uploadName = parcel.readString();
        this.uploadIcon = parcel.readString();
        this.movDesc = parcel.readString();
        this.uploadInviteCode = parcel.readString();
        this.hasFavor = parcel.readByte() == 0 ? false : z;
        this.attentionStatus = parcel.readInt();
        this.gmtCreate = parcel.readString();
        this.isHot = parcel.readInt();
        this.isLimit = parcel.readInt();
        this.topicId = parcel.readInt();
        this.tag = parcel.readString();
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public int getUpState() {
        return this.upState;
    }

    public void setUpState(int i) {
        this.upState = i;
    }

    public int getId() {
        return this.f29531id;
    }

    public void setId(int i) {
        this.f29531id = i;
    }

    public boolean isShowCheck() {
        return this.showCheck;
    }

    public void setShowCheck(boolean z) {
        this.showCheck = z;
    }

    public String getjCover() {
        return this.jCover;
    }

    public ArrayList<String> getJCoverItem() {
        ArrayList<String> arrayList = new ArrayList<>();
        String str = this.jCover;
        if (str == null) {
            return arrayList;
        }
        if (!str.contains(C16737c.f52602r)) {
            arrayList.add(this.jCover);
            return arrayList;
        }
        for (String str2 : this.jCover.split(C16737c.f52602r)) {
            arrayList.add(str2);
        }
        return arrayList;
    }

    public void setjCover(String str) {
        this.jCover = str;
    }

    public String getjThumbnail() {
        return this.jThumbnail;
    }

    public void setjThumbnail(String str) {
        this.jThumbnail = str;
    }

    public boolean isCheck() {
        return this.check;
    }

    public void setCheck(boolean z) {
        this.check = z;
    }

    public AllCoversBean getAllCovers() {
        if (this.allCovers == null) {
            this.allCovers = new AllCoversBean();
        }
        return this.allCovers;
    }

    public void setAllCovers(AllCoversBean allCoversBean) {
        this.allCovers = allCoversBean;
    }

    public AllJCoversBean getAllJCovers() {
        if (this.allJCovers == null) {
            this.allJCovers = new AllJCoversBean();
        }
        return this.allJCovers;
    }

    public void setAllJCovers(AllJCoversBean allJCoversBean) {
        this.allJCovers = allJCoversBean;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public String getJCover() {
        return this.jCover;
    }

    public void setJCover(String str) {
        this.jCover = str;
    }

    public String getJThumbnail() {
        return this.jThumbnail;
    }

    public void setJThumbnail(String str) {
        this.jThumbnail = str;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public MovSizeBean getMovSize() {
        if (this.movSize == null) {
            this.movSize = new MovSizeBean();
        }
        return this.movSize;
    }

    public void setMovSize(MovSizeBean movSizeBean) {
        this.movSize = movSizeBean;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public String getPlayCntStr() {
        return this.playCntStr;
    }

    public void setPlayCntStr(String str) {
        this.playCntStr = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public int getCommentCnt() {
        return this.commentCnt;
    }

    public void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public int getFavorCnt() {
        return this.favorCnt;
    }

    public void setFavorCnt(int i) {
        this.favorCnt = i;
    }

    public String getUploadName() {
        return this.uploadName;
    }

    public void setUploadName(String str) {
        this.uploadName = str;
    }

    public String getUploadIcon() {
        return this.uploadIcon;
    }

    public void setUploadIcon(String str) {
        this.uploadIcon = str;
    }

    public int getAttentionStatus() {
        return this.attentionStatus;
    }

    public void setAttentionStatus(int i) {
        this.attentionStatus = i;
    }

    public String getUploadInviteCode() {
        return this.uploadInviteCode;
    }

    public void setUploadInviteCode(String str) {
        this.uploadInviteCode = str;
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

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cover);
        parcel.writeString(this.jCover);
        parcel.writeString(this.jThumbnail);
        parcel.writeString(this.mins);
        parcel.writeInt(this.movId);
        parcel.writeString(this.movName);
        parcel.writeString(this.movScore);
        parcel.writeString(this.movSnOri);
        parcel.writeInt(this.playCnt);
        parcel.writeString(this.playCntStr);
        parcel.writeInt(this.state);
        parcel.writeString(this.thumbnail);
        parcel.writeInt(this.vipFlag);
        parcel.writeInt(this.f29531id);
        parcel.writeByte(this.check ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showCheck ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.resourceType);
        parcel.writeInt(this.upState);
        parcel.writeParcelable(this.address, i);
        parcel.writeInt(this.commentCnt);
        parcel.writeInt(this.favorCnt);
        parcel.writeString(this.uploadName);
        parcel.writeString(this.uploadIcon);
        parcel.writeString(this.movDesc);
        parcel.writeString(this.uploadInviteCode);
        parcel.writeByte(this.hasFavor ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.attentionStatus);
        parcel.writeString(this.gmtCreate);
        parcel.writeInt(this.isHot);
        parcel.writeInt(this.isLimit);
        parcel.writeInt(this.topicId);
        parcel.writeString(this.tag);
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    /* loaded from: classes4.dex */
    public static class AllCoversBean implements Serializable {
        private String horizontal_large;
        private String vertical_large;

        public String getHorizontal_large() {
            return this.horizontal_large;
        }

        public void setHorizontal_large(String str) {
            this.horizontal_large = str;
        }

        public String getVertical_large() {
            return this.vertical_large;
        }

        public void setVertical_large(String str) {
            this.vertical_large = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class AllJCoversBean implements Serializable {
        private String horizontal_large;
        private String vertical_large;

        public String getHorizontal_large() {
            return this.horizontal_large;
        }

        public void setHorizontal_large(String str) {
            this.horizontal_large = str;
        }

        public String getVertical_large() {
            return this.vertical_large;
        }

        public void setVertical_large(String str) {
            this.vertical_large = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class MovSizeBean implements Serializable {
        @SerializedName("360P")
        private String _$360P;

        public String get_$360P() {
            return this._$360P;
        }

        public void set_$360P(String str) {
            this._$360P = str;
        }
    }

    public List<TagBean> getTags() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(this.tag)) {
            return arrayList;
        }
        try {
            return (List) new Gson().fromJson(this.tag, new TypeToken<List<TagBean>>() { // from class: com.one.cucumber.entity.MyVideoBean.2
            }.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}
