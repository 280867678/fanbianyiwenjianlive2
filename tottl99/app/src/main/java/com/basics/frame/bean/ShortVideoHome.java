package com.basics.frame.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p187c.p189x.AbstractC2794c;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ShortVideoHome implements Parcelable {
    public static final Parcelable.Creator<ShortVideoHome> CREATOR = new Creator();
    private final String avatar;
    private final String cover_picture;
    @AbstractC2794c(C6448am.f24021ax)
    private final int fans;
    @AbstractC2794c(C6448am.f23978aG)
    private final int followers;
    private final int isAttention;
    private final int likes;
    @AbstractC2794c("member")
    private final String nickName;
    @AbstractC2794c("totcount")
    private final int totalCount;
    @AbstractC2794c("video")
    private final List<VideoHomeBean> videoList;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<ShortVideoHome> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final ShortVideoHome mo33081createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            C7234l.m30617e(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            int readInt5 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt6 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt6);
                for (int i = 0; i != readInt6; i++) {
                    arrayList2.add(VideoHomeBean.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ShortVideoHome(readString, readInt, readInt2, readInt3, readInt4, readString2, readString3, readInt5, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final ShortVideoHome[] mo33082newArray(int i) {
            return new ShortVideoHome[i];
        }
    }

    public ShortVideoHome(String str, int i, int i2, int i3, int i4, String str2, String str3, int i5, List<VideoHomeBean> list) {
        C7234l.m30617e(str, "nickName");
        this.nickName = str;
        this.isAttention = i;
        this.fans = i2;
        this.followers = i3;
        this.likes = i4;
        this.cover_picture = str2;
        this.avatar = str3;
        this.totalCount = i5;
        this.videoList = list;
    }

    public final String component1() {
        return this.nickName;
    }

    public final int component2() {
        return this.isAttention;
    }

    public final int component3() {
        return this.fans;
    }

    public final int component4() {
        return this.followers;
    }

    public final int component5() {
        return this.likes;
    }

    public final String component6() {
        return this.cover_picture;
    }

    public final String component7() {
        return this.avatar;
    }

    public final int component8() {
        return this.totalCount;
    }

    public final List<VideoHomeBean> component9() {
        return this.videoList;
    }

    public final ShortVideoHome copy(String str, int i, int i2, int i3, int i4, String str2, String str3, int i5, List<VideoHomeBean> list) {
        C7234l.m30617e(str, "nickName");
        return new ShortVideoHome(str, i, i2, i3, i4, str2, str3, i5, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoHome)) {
            return false;
        }
        ShortVideoHome shortVideoHome = (ShortVideoHome) obj;
        return C7234l.m30613a(this.nickName, shortVideoHome.nickName) && this.isAttention == shortVideoHome.isAttention && this.fans == shortVideoHome.fans && this.followers == shortVideoHome.followers && this.likes == shortVideoHome.likes && C7234l.m30613a(this.cover_picture, shortVideoHome.cover_picture) && C7234l.m30613a(this.avatar, shortVideoHome.avatar) && this.totalCount == shortVideoHome.totalCount && C7234l.m30613a(this.videoList, shortVideoHome.videoList);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCover_picture() {
        return this.cover_picture;
    }

    public final int getFans() {
        return this.fans;
    }

    public final int getFollowers() {
        return this.followers;
    }

    public final int getLikes() {
        return this.likes;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final List<VideoHomeBean> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int hashCode = ((((((((this.nickName.hashCode() * 31) + this.isAttention) * 31) + this.fans) * 31) + this.followers) * 31) + this.likes) * 31;
        String str = this.cover_picture;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatar;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.totalCount) * 31;
        List<VideoHomeBean> list = this.videoList;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode3 + i;
    }

    public final int isAttention() {
        return this.isAttention;
    }

    public String toString() {
        return "ShortVideoHome(nickName=" + this.nickName + ", isAttention=" + this.isAttention + ", fans=" + this.fans + ", followers=" + this.followers + ", likes=" + this.likes + ", cover_picture=" + ((Object) this.cover_picture) + ", avatar=" + ((Object) this.avatar) + ", totalCount=" + this.totalCount + ", videoList=" + this.videoList + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7234l.m30617e(parcel, "out");
        parcel.writeString(this.nickName);
        parcel.writeInt(this.isAttention);
        parcel.writeInt(this.fans);
        parcel.writeInt(this.followers);
        parcel.writeInt(this.likes);
        parcel.writeString(this.cover_picture);
        parcel.writeString(this.avatar);
        parcel.writeInt(this.totalCount);
        List<VideoHomeBean> list = this.videoList;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (VideoHomeBean videoHomeBean : list) {
            videoHomeBean.writeToParcel(parcel, i);
        }
    }
}
