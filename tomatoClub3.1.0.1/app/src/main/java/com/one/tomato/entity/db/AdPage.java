package com.one.tomato.entity.db;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class AdPage extends LitePalSupport implements Parcelable, Comparable<AdPage> {
    public static final Parcelable.Creator<AdPage> CREATOR = new Parcelable.Creator<AdPage>() { // from class: com.one.tomato.entity.db.AdPage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdPage createFromParcel(Parcel parcel) {
            return new AdPage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdPage[] newArray(int i) {
            return new AdPage[i];
        }
    };
    private String adArticleAvatarSec;
    private String adArticleContent;
    private String adArticleName;
    @SerializedName("id")
    private int adId;
    private String adJumpDetail;
    private String adJumpModule;
    private String adLink;
    private String adLinkType;
    private String adName;
    private int adTime;
    private int adType;
    private String andImageUrl10801920Sec;
    private String andImageUrl10802280Sec;
    private String andImageUrl7201280Sec;
    private String categoryType;
    private String channelNo;
    private String directApp;
    private String imageUrlSec;
    private int loopStatus;
    private String materialType;
    private int openType;
    private String random;
    private String size;
    private String sortNum;
    private String videoCoverUrlSec;
    private String videoTime;
    private String videoUrlSec;
    private String viewsNum;
    private int weight;

    public AdPage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdArticleAvatarSec() {
        return this.adArticleAvatarSec;
    }

    public String getAdArticleContent() {
        return this.adArticleContent;
    }

    public String getAdArticleName() {
        return this.adArticleName;
    }

    public int getAdId() {
        return this.adId;
    }

    public String getAdJumpDetail() {
        return this.adJumpDetail;
    }

    public String getAdJumpModule() {
        return this.adJumpModule;
    }

    public String getAdLink() {
        return this.adLink;
    }

    public String getAdLinkType() {
        return this.adLinkType;
    }

    public String getAdName() {
        return this.adName;
    }

    public int getAdTime() {
        return this.adTime;
    }

    public int getAdType() {
        return this.adType;
    }

    public String getAndImageUrl10801920Sec() {
        return this.andImageUrl10801920Sec;
    }

    public String getAndImageUrl10802280Sec() {
        return this.andImageUrl10802280Sec;
    }

    public String getAndImageUrl7201280Sec() {
        return this.andImageUrl7201280Sec;
    }

    public String getCategoryType() {
        return this.categoryType;
    }

    public String getChannelNo() {
        return this.channelNo;
    }

    public String getDirectApp() {
        return this.directApp;
    }

    public String getImageUrlSec() {
        return this.imageUrlSec;
    }

    public int getLoopStatus() {
        return this.loopStatus;
    }

    public String getMaterialType() {
        return this.materialType;
    }

    public int getOpenType() {
        return this.openType;
    }

    public String getRandom() {
        return this.random;
    }

    public String getSize() {
        return this.size;
    }

    public String getSortNum() {
        return this.sortNum;
    }

    public String getVideoCoverUrlSec() {
        return this.videoCoverUrlSec;
    }

    public String getVideoTime() {
        return this.videoTime;
    }

    public String getVideoUrlSec() {
        return this.videoUrlSec;
    }

    public String getViewsNum() {
        return this.viewsNum;
    }

    public int getWeight() {
        return this.weight;
    }

    public void setAdArticleAvatarSec(String str) {
        this.adArticleAvatarSec = str;
    }

    public void setAdArticleContent(String str) {
        this.adArticleContent = str;
    }

    public void setAdArticleName(String str) {
        this.adArticleName = str;
    }

    public void setAdId(int i) {
        this.adId = i;
    }

    public void setAdJumpDetail(String str) {
        this.adJumpDetail = str;
    }

    public void setAdJumpModule(String str) {
        this.adJumpModule = str;
    }

    public void setAdLink(String str) {
        this.adLink = str;
    }

    public void setAdLinkType(String str) {
        this.adLinkType = str;
    }

    public void setAdName(String str) {
        this.adName = str;
    }

    public void setAdTime(int i) {
        this.adTime = i;
    }

    public void setAdType(int i) {
        this.adType = i;
    }

    public void setAndImageUrl10801920Sec(String str) {
        this.andImageUrl10801920Sec = str;
    }

    public void setAndImageUrl10802280Sec(String str) {
        this.andImageUrl10802280Sec = str;
    }

    public void setAndImageUrl7201280Sec(String str) {
        this.andImageUrl7201280Sec = str;
    }

    public void setCategoryType(String str) {
        this.categoryType = str;
    }

    public void setChannelNo(String str) {
        this.channelNo = str;
    }

    public void setDirectApp(String str) {
        this.directApp = str;
    }

    public void setImageUrlSec(String str) {
        this.imageUrlSec = str;
    }

    public void setLoopStatus(int i) {
        this.loopStatus = i;
    }

    public void setMaterialType(String str) {
        this.materialType = str;
    }

    public void setOpenType(int i) {
        this.openType = i;
    }

    public void setRandom(String str) {
        this.random = str;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setSortNum(String str) {
        this.sortNum = str;
    }

    public void setVideoCoverUrlSec(String str) {
        this.videoCoverUrlSec = str;
    }

    public void setVideoTime(String str) {
        this.videoTime = str;
    }

    public void setVideoUrlSec(String str) {
        this.videoUrlSec = str;
    }

    public void setViewsNum(String str) {
        this.viewsNum = str;
    }

    public void setWeight(int i) {
        this.weight = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.categoryType);
        parcel.writeInt(this.adId);
        parcel.writeString(this.adName);
        parcel.writeString(this.channelNo);
        parcel.writeString(this.sortNum);
        parcel.writeInt(this.weight);
        parcel.writeInt(this.adTime);
        parcel.writeInt(this.adType);
        parcel.writeString(this.adLink);
        parcel.writeString(this.adLinkType);
        parcel.writeString(this.adJumpModule);
        parcel.writeString(this.adJumpDetail);
        parcel.writeString(this.directApp);
        parcel.writeString(this.materialType);
        parcel.writeString(this.andImageUrl10802280Sec);
        parcel.writeString(this.andImageUrl10801920Sec);
        parcel.writeString(this.andImageUrl7201280Sec);
        parcel.writeString(this.imageUrlSec);
        parcel.writeString(this.videoUrlSec);
        parcel.writeString(this.videoTime);
        parcel.writeString(this.random);
        parcel.writeString(this.videoCoverUrlSec);
        parcel.writeString(this.size);
        parcel.writeInt(this.loopStatus);
        parcel.writeString(this.adArticleName);
        parcel.writeString(this.adArticleAvatarSec);
        parcel.writeString(this.adArticleContent);
        parcel.writeString(this.viewsNum);
        parcel.writeInt(this.openType);
    }

    protected AdPage(Parcel parcel) {
        this.categoryType = parcel.readString();
        this.adId = parcel.readInt();
        this.adName = parcel.readString();
        this.channelNo = parcel.readString();
        this.sortNum = parcel.readString();
        this.weight = parcel.readInt();
        this.adTime = parcel.readInt();
        this.adType = parcel.readInt();
        this.adLink = parcel.readString();
        this.adLinkType = parcel.readString();
        this.adJumpModule = parcel.readString();
        this.adJumpDetail = parcel.readString();
        this.directApp = parcel.readString();
        this.materialType = parcel.readString();
        this.andImageUrl10802280Sec = parcel.readString();
        this.andImageUrl10801920Sec = parcel.readString();
        this.andImageUrl7201280Sec = parcel.readString();
        this.imageUrlSec = parcel.readString();
        this.videoUrlSec = parcel.readString();
        this.videoTime = parcel.readString();
        this.random = parcel.readString();
        this.videoCoverUrlSec = parcel.readString();
        this.size = parcel.readString();
        this.loopStatus = parcel.readInt();
        this.adArticleName = parcel.readString();
        this.adArticleAvatarSec = parcel.readString();
        this.adArticleContent = parcel.readString();
        this.viewsNum = parcel.readString();
        this.openType = parcel.readInt();
    }

    public int compareTo(@NonNull AdPage adPage) {
        if (adPage == null || TextUtils.isEmpty(this.sortNum)) {
            return 0;
        }
        return this.sortNum.compareTo(adPage.getSortNum());
    }
}
