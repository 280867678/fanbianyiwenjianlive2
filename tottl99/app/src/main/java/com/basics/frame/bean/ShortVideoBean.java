package com.basics.frame.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p063c.p118i.p187c.p189x.AbstractC2794c;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ShortVideoBean implements Parcelable {
    public static final Parcelable.Creator<ShortVideoBean> CREATOR = new Creator();
    private final String address;
    private final String avatar;
    @AbstractC2794c("get_user_video_heat_data")
    private final ClickNum clickNum;
    private boolean isHideAvatar;
    private boolean isHideComment;
    private boolean isHidePraise;
    private boolean isNotAddPlay;
    private int is_attention;
    private int is_like;
    private final String nick_name;
    private final int page;
    private final int size;
    private final String tag_ids;
    private final int totcount;
    @AbstractC2794c("get_user_avatar")
    private final UserAvatar userAvatar;
    private final String user_id;
    private final String video_id;
    private final String video_img;
    private final String video_name;
    private final String video_path;
    private final String video_time;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<ShortVideoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final ShortVideoBean mo33079createFromParcel(Parcel parcel) {
            C7234l.m30617e(parcel, "parcel");
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            int readInt4 = parcel.readInt();
            int readInt5 = parcel.readInt();
            UserAvatar userAvatar = null;
            ClickNum createFromParcel = parcel.readInt() == 0 ? null : ClickNum.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                userAvatar = UserAvatar.CREATOR.createFromParcel(parcel);
            }
            return new ShortVideoBean(readInt, readInt2, readInt3, readString, readString2, readString3, readString4, readString5, readString6, readString7, readString8, readString9, readInt4, readInt5, createFromParcel, userAvatar, parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final ShortVideoBean[] mo33080newArray(int i) {
            return new ShortVideoBean[i];
        }
    }

    public ShortVideoBean(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, int i5, ClickNum clickNum, UserAvatar userAvatar, String str10, boolean z, boolean z2, boolean z3, boolean z4) {
        C7234l.m30617e(str, "video_id");
        C7234l.m30617e(str2, "user_id");
        C7234l.m30617e(str3, "nick_name");
        C7234l.m30617e(str5, "tag_ids");
        C7234l.m30617e(str6, "video_name");
        C7234l.m30617e(str7, "video_time");
        C7234l.m30617e(str9, "video_path");
        this.page = i;
        this.size = i2;
        this.totcount = i3;
        this.video_id = str;
        this.user_id = str2;
        this.nick_name = str3;
        this.address = str4;
        this.tag_ids = str5;
        this.video_name = str6;
        this.video_time = str7;
        this.video_img = str8;
        this.video_path = str9;
        this.is_like = i4;
        this.is_attention = i5;
        this.clickNum = clickNum;
        this.userAvatar = userAvatar;
        this.avatar = str10;
        this.isHideAvatar = z;
        this.isHidePraise = z2;
        this.isHideComment = z3;
        this.isNotAddPlay = z4;
    }

    public /* synthetic */ ShortVideoBean(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, int i5, ClickNum clickNum, UserAvatar userAvatar, String str10, boolean z, boolean z2, boolean z3, boolean z4, int i6, C7229g c7229g) {
        this((i6 & 1) != 0 ? 1 : i, (i6 & 2) != 0 ? 20 : i2, (i6 & 4) != 0 ? 100 : i3, str, str2, str3, str4, str5, str6, str7, str8, str9, i4, i5, clickNum, userAvatar, str10, z, z2, z3, z4);
    }

    public final int component1() {
        return this.page;
    }

    public final String component10() {
        return this.video_time;
    }

    public final String component11() {
        return this.video_img;
    }

    public final String component12() {
        return this.video_path;
    }

    public final int component13() {
        return this.is_like;
    }

    public final int component14() {
        return this.is_attention;
    }

    public final ClickNum component15() {
        return this.clickNum;
    }

    public final UserAvatar component16() {
        return this.userAvatar;
    }

    public final String component17() {
        return this.avatar;
    }

    public final boolean component18() {
        return this.isHideAvatar;
    }

    public final boolean component19() {
        return this.isHidePraise;
    }

    public final int component2() {
        return this.size;
    }

    public final boolean component20() {
        return this.isHideComment;
    }

    public final boolean component21() {
        return this.isNotAddPlay;
    }

    public final int component3() {
        return this.totcount;
    }

    public final String component4() {
        return this.video_id;
    }

    public final String component5() {
        return this.user_id;
    }

    public final String component6() {
        return this.nick_name;
    }

    public final String component7() {
        return this.address;
    }

    public final String component8() {
        return this.tag_ids;
    }

    public final String component9() {
        return this.video_name;
    }

    public final ShortVideoBean copy(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i4, int i5, ClickNum clickNum, UserAvatar userAvatar, String str10, boolean z, boolean z2, boolean z3, boolean z4) {
        C7234l.m30617e(str, "video_id");
        C7234l.m30617e(str2, "user_id");
        C7234l.m30617e(str3, "nick_name");
        C7234l.m30617e(str5, "tag_ids");
        C7234l.m30617e(str6, "video_name");
        C7234l.m30617e(str7, "video_time");
        C7234l.m30617e(str9, "video_path");
        return new ShortVideoBean(i, i2, i3, str, str2, str3, str4, str5, str6, str7, str8, str9, i4, i5, clickNum, userAvatar, str10, z, z2, z3, z4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortVideoBean)) {
            return false;
        }
        ShortVideoBean shortVideoBean = (ShortVideoBean) obj;
        return this.page == shortVideoBean.page && this.size == shortVideoBean.size && this.totcount == shortVideoBean.totcount && C7234l.m30613a(this.video_id, shortVideoBean.video_id) && C7234l.m30613a(this.user_id, shortVideoBean.user_id) && C7234l.m30613a(this.nick_name, shortVideoBean.nick_name) && C7234l.m30613a(this.address, shortVideoBean.address) && C7234l.m30613a(this.tag_ids, shortVideoBean.tag_ids) && C7234l.m30613a(this.video_name, shortVideoBean.video_name) && C7234l.m30613a(this.video_time, shortVideoBean.video_time) && C7234l.m30613a(this.video_img, shortVideoBean.video_img) && C7234l.m30613a(this.video_path, shortVideoBean.video_path) && this.is_like == shortVideoBean.is_like && this.is_attention == shortVideoBean.is_attention && C7234l.m30613a(this.clickNum, shortVideoBean.clickNum) && C7234l.m30613a(this.userAvatar, shortVideoBean.userAvatar) && C7234l.m30613a(this.avatar, shortVideoBean.avatar) && this.isHideAvatar == shortVideoBean.isHideAvatar && this.isHidePraise == shortVideoBean.isHidePraise && this.isHideComment == shortVideoBean.isHideComment && this.isNotAddPlay == shortVideoBean.isNotAddPlay;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final ClickNum getClickNum() {
        return this.clickNum;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getSize() {
        return this.size;
    }

    public final String getTag_ids() {
        return this.tag_ids;
    }

    public final int getTotcount() {
        return this.totcount;
    }

    public final UserAvatar getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final String getVideo_img() {
        return this.video_img;
    }

    public final String getVideo_name() {
        return this.video_name;
    }

    public final String getVideo_path() {
        return this.video_path;
    }

    public final String getVideo_time() {
        return this.video_time;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.page * 31) + this.size) * 31) + this.totcount) * 31) + this.video_id.hashCode()) * 31) + this.user_id.hashCode()) * 31) + this.nick_name.hashCode()) * 31;
        String str = this.address;
        int i = 0;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.tag_ids.hashCode()) * 31) + this.video_name.hashCode()) * 31) + this.video_time.hashCode()) * 31;
        String str2 = this.video_img;
        int hashCode3 = (((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.video_path.hashCode()) * 31) + this.is_like) * 31) + this.is_attention) * 31;
        ClickNum clickNum = this.clickNum;
        int hashCode4 = (hashCode3 + (clickNum == null ? 0 : clickNum.hashCode())) * 31;
        UserAvatar userAvatar = this.userAvatar;
        int hashCode5 = (hashCode4 + (userAvatar == null ? 0 : userAvatar.hashCode())) * 31;
        String str3 = this.avatar;
        if (str3 != null) {
            i = str3.hashCode();
        }
        int i2 = (hashCode5 + i) * 31;
        boolean z = this.isHideAvatar;
        int i3 = 1;
        if (z) {
            z = true;
        }
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = (i2 + i4) * 31;
        boolean z2 = this.isHidePraise;
        if (z2) {
            z2 = true;
        }
        int i7 = z2 ? 1 : 0;
        int i8 = z2 ? 1 : 0;
        int i9 = (i6 + i7) * 31;
        boolean z3 = this.isHideComment;
        if (z3) {
            z3 = true;
        }
        int i10 = z3 ? 1 : 0;
        int i11 = z3 ? 1 : 0;
        int i12 = (i9 + i10) * 31;
        boolean z4 = this.isNotAddPlay;
        if (!z4) {
            i3 = z4 ? 1 : 0;
        }
        return i12 + i3;
    }

    public final boolean isHideAvatar() {
        return this.isHideAvatar;
    }

    public final boolean isHideComment() {
        return this.isHideComment;
    }

    public final boolean isHidePraise() {
        return this.isHidePraise;
    }

    public final boolean isNotAddPlay() {
        return this.isNotAddPlay;
    }

    public final int is_attention() {
        return this.is_attention;
    }

    public final int is_like() {
        return this.is_like;
    }

    public final void setHideAvatar(boolean z) {
        this.isHideAvatar = z;
    }

    public final void setHideComment(boolean z) {
        this.isHideComment = z;
    }

    public final void setHidePraise(boolean z) {
        this.isHidePraise = z;
    }

    public final void setNotAddPlay(boolean z) {
        this.isNotAddPlay = z;
    }

    public final void set_attention(int i) {
        this.is_attention = i;
    }

    public final void set_like(int i) {
        this.is_like = i;
    }

    public String toString() {
        return "ShortVideoBean(page=" + this.page + ", size=" + this.size + ", totcount=" + this.totcount + ", video_id=" + this.video_id + ", user_id=" + this.user_id + ", nick_name=" + this.nick_name + ", address=" + ((Object) this.address) + ", tag_ids=" + this.tag_ids + ", video_name=" + this.video_name + ", video_time=" + this.video_time + ", video_img=" + ((Object) this.video_img) + ", video_path=" + this.video_path + ", is_like=" + this.is_like + ", is_attention=" + this.is_attention + ", clickNum=" + this.clickNum + ", userAvatar=" + this.userAvatar + ", avatar=" + ((Object) this.avatar) + ", isHideAvatar=" + this.isHideAvatar + ", isHidePraise=" + this.isHidePraise + ", isHideComment=" + this.isHideComment + ", isNotAddPlay=" + this.isNotAddPlay + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7234l.m30617e(parcel, "out");
        parcel.writeInt(this.page);
        parcel.writeInt(this.size);
        parcel.writeInt(this.totcount);
        parcel.writeString(this.video_id);
        parcel.writeString(this.user_id);
        parcel.writeString(this.nick_name);
        parcel.writeString(this.address);
        parcel.writeString(this.tag_ids);
        parcel.writeString(this.video_name);
        parcel.writeString(this.video_time);
        parcel.writeString(this.video_img);
        parcel.writeString(this.video_path);
        parcel.writeInt(this.is_like);
        parcel.writeInt(this.is_attention);
        ClickNum clickNum = this.clickNum;
        if (clickNum == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            clickNum.writeToParcel(parcel, i);
        }
        UserAvatar userAvatar = this.userAvatar;
        if (userAvatar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            userAvatar.writeToParcel(parcel, i);
        }
        parcel.writeString(this.avatar);
        parcel.writeInt(this.isHideAvatar ? 1 : 0);
        parcel.writeInt(this.isHidePraise ? 1 : 0);
        parcel.writeInt(this.isHideComment ? 1 : 0);
        parcel.writeInt(this.isNotAddPlay ? 1 : 0);
    }
}
