package com.cxw.hv_mmsh.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class Video implements Parcelable {
    public static final Parcelable.Creator<Video> CREATOR = new Creator();
    public final List<String> coverImg;
    public final String createdAt;
    public final int height;

    /* renamed from: id */
    public final String f792id;
    public final boolean isAd;
    public final String nickName;
    public final int playTime;
    public final List<String> tagTitles;
    public final List<Integer> tags;
    public final String title;
    public final String updatedAt;
    public final int userId;
    public final int videoId;
    public final int videoType;
    public final String videoUrl;
    public final int width;

    /* loaded from: classes5.dex */
    public static class Creator implements Parcelable.Creator<Video> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Video createFromParcel(Parcel parcel) {
            C1907tw.OooO0o0(parcel, "in");
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            String readString2 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            String readString3 = parcel.readString();
            int readInt2 = parcel.readInt();
            ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
            int readInt3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt3);
            while (readInt3 != 0) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
                readInt3--;
            }
            return new Video(createStringArrayList, readString, readInt, readString2, z, readString3, readInt2, createStringArrayList2, arrayList, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Video[] newArray(int i) {
            return new Video[i];
        }
    }

    public Video(List<String> list, String str, int i, String str2, boolean z, String str3, int i2, List<String> list2, List<Integer> list3, String str4, String str5, int i3, int i4, int i5, String str6, int i6) {
        C1907tw.OooO0o0(list, "coverImg");
        C1907tw.OooO0o0(str, "createdAt");
        C1907tw.OooO0o0(str2, "id");
        C1907tw.OooO0o0(str3, "nickName");
        C1907tw.OooO0o0(list2, "tagTitles");
        C1907tw.OooO0o0(list3, "tags");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "updatedAt");
        C1907tw.OooO0o0(str6, "videoUrl");
        this.coverImg = list;
        this.createdAt = str;
        this.height = i;
        this.f792id = str2;
        this.isAd = z;
        this.nickName = str3;
        this.playTime = i2;
        this.tagTitles = list2;
        this.tags = list3;
        this.title = str4;
        this.updatedAt = str5;
        this.userId = i3;
        this.videoId = i4;
        this.videoType = i5;
        this.videoUrl = str6;
        this.width = i6;
    }

    public final List<String> component1() {
        return this.coverImg;
    }

    public final String component10() {
        return this.title;
    }

    public final String component11() {
        return this.updatedAt;
    }

    public final int component12() {
        return this.userId;
    }

    public final int component13() {
        return this.videoId;
    }

    public final int component14() {
        return this.videoType;
    }

    public final String component15() {
        return this.videoUrl;
    }

    public final int component16() {
        return this.width;
    }

    public final String component2() {
        return this.createdAt;
    }

    public final int component3() {
        return this.height;
    }

    public final String component4() {
        return this.f792id;
    }

    public final boolean component5() {
        return this.isAd;
    }

    public final String component6() {
        return this.nickName;
    }

    public final int component7() {
        return this.playTime;
    }

    public final List<String> component8() {
        return this.tagTitles;
    }

    public final List<Integer> component9() {
        return this.tags;
    }

    public final Video copy(List<String> list, String str, int i, String str2, boolean z, String str3, int i2, List<String> list2, List<Integer> list3, String str4, String str5, int i3, int i4, int i5, String str6, int i6) {
        C1907tw.OooO0o0(list, "coverImg");
        C1907tw.OooO0o0(str, "createdAt");
        C1907tw.OooO0o0(str2, "id");
        C1907tw.OooO0o0(str3, "nickName");
        C1907tw.OooO0o0(list2, "tagTitles");
        C1907tw.OooO0o0(list3, "tags");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "updatedAt");
        C1907tw.OooO0o0(str6, "videoUrl");
        return new Video(list, str, i, str2, z, str3, i2, list2, list3, str4, str5, i3, i4, i5, str6, i6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return C1907tw.OooO00o(this.coverImg, video.coverImg) && C1907tw.OooO00o(this.createdAt, video.createdAt) && this.height == video.height && C1907tw.OooO00o(this.f792id, video.f792id) && this.isAd == video.isAd && C1907tw.OooO00o(this.nickName, video.nickName) && this.playTime == video.playTime && C1907tw.OooO00o(this.tagTitles, video.tagTitles) && C1907tw.OooO00o(this.tags, video.tags) && C1907tw.OooO00o(this.title, video.title) && C1907tw.OooO00o(this.updatedAt, video.updatedAt) && this.userId == video.userId && this.videoId == video.videoId && this.videoType == video.videoType && C1907tw.OooO00o(this.videoUrl, video.videoUrl) && this.width == video.width;
    }

    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getId() {
        return this.f792id;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final int getPlayTime() {
        return this.playTime;
    }

    public final List<String> getTagTitles() {
        return this.tagTitles;
    }

    public final List<Integer> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        List<String> list = this.coverImg;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.createdAt;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.height) * 31;
        String str2 = this.f792id;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.isAd;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = (hashCode3 + i2) * 31;
        String str3 = this.nickName;
        int hashCode4 = (((i4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.playTime) * 31;
        List<String> list2 = this.tagTitles;
        int hashCode5 = (hashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Integer> list3 = this.tags;
        int hashCode6 = (hashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int hashCode7 = (hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.updatedAt;
        int hashCode8 = (((((((hashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.userId) * 31) + this.videoId) * 31) + this.videoType) * 31;
        String str6 = this.videoUrl;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return ((hashCode8 + i) * 31) + this.width;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public String toString() {
        return "Video(coverImg=" + this.coverImg + ", createdAt=" + this.createdAt + ", height=" + this.height + ", id=" + this.f792id + ", isAd=" + this.isAd + ", nickName=" + this.nickName + ", playTime=" + this.playTime + ", tagTitles=" + this.tagTitles + ", tags=" + this.tags + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ", userId=" + this.userId + ", videoId=" + this.videoId + ", videoType=" + this.videoType + ", videoUrl=" + this.videoUrl + ", width=" + this.width + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C1907tw.OooO0o0(parcel, "parcel");
        parcel.writeStringList(this.coverImg);
        parcel.writeString(this.createdAt);
        parcel.writeInt(this.height);
        parcel.writeString(this.f792id);
        parcel.writeInt(this.isAd ? 1 : 0);
        parcel.writeString(this.nickName);
        parcel.writeInt(this.playTime);
        parcel.writeStringList(this.tagTitles);
        List<Integer> list = this.tags;
        parcel.writeInt(list.size());
        for (Integer num : list) {
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.updatedAt);
        parcel.writeInt(this.userId);
        parcel.writeInt(this.videoId);
        parcel.writeInt(this.videoType);
        parcel.writeString(this.videoUrl);
        parcel.writeInt(this.width);
    }
}
