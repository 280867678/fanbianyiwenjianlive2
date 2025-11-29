package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.Iterator;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes.dex */
public final class HomeItemDataEntity implements Parcelable {
    public static final Parcelable.Creator<HomeItemDataEntity> CREATOR = new Creator();
    private final String avatar;
    private final String code;
    private final int comment_num;
    private final String cover;
    private final String cover_vertical;
    private final String duration;
    private final String gif;

    /* renamed from: id */
    private String f23089id;
    private final String img_index;
    private final String img_logo;
    private final String img_logo_pick;
    private int img_res;
    private int img_res_pick;
    private final int is_buy;
    private final int is_cache;
    private final int is_folder;
    private final boolean is_gif;
    private final int is_like;
    private final String msg;
    private final String name;
    private final String percent;
    private final String pic;
    private final String price;
    private final float score;
    private final ArrayList<ObSubGame> sub;
    private final String title;
    private final int type;
    private final String uname;
    private final int up_num;
    private final String url;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<HomeItemDataEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final HomeItemDataEntity mo27683createFromParcel(Parcel parcel) {
            C7603l.m1980e(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            int readInt3 = parcel.readInt();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            int readInt4 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt4);
            for (int i = 0; i != readInt4; i++) {
                arrayList.add(ObSubGame.CREATOR.createFromParcel(parcel));
            }
            return new HomeItemDataEntity(readString, readString2, readInt, readInt2, readString3, readString4, readInt3, readString5, readString6, arrayList, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final HomeItemDataEntity[] mo27684newArray(int i) {
            return new HomeItemDataEntity[i];
        }
    }

    public HomeItemDataEntity(String str, String str2, int i, int i2, String str3, String str4, int i3, String str5, String str6, ArrayList<ObSubGame> arrayList, String str7, String str8, String str9, float f, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, String str17, String str18) {
        C7603l.m1980e(str, "name");
        C7603l.m1980e(str2, "img_index");
        C7603l.m1980e(str3, "img_logo");
        C7603l.m1980e(str4, "img_logo_pick");
        C7603l.m1980e(str5, "code");
        C7603l.m1980e(str6, "msg");
        C7603l.m1980e(arrayList, "sub");
        C7603l.m1980e(str7, "id");
        C7603l.m1980e(str8, "title");
        C7603l.m1980e(str9, "pic");
        C7603l.m1980e(str10, "cover");
        C7603l.m1980e(str11, "duration");
        C7603l.m1980e(str12, "cover_vertical");
        C7603l.m1980e(str13, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str14, "percent");
        C7603l.m1980e(str15, "gif");
        C7603l.m1980e(str16, "price");
        C7603l.m1980e(str17, "uname");
        C7603l.m1980e(str18, "avatar");
        this.name = str;
        this.img_index = str2;
        this.img_res = i;
        this.img_res_pick = i2;
        this.img_logo = str3;
        this.img_logo_pick = str4;
        this.type = i3;
        this.code = str5;
        this.msg = str6;
        this.sub = arrayList;
        this.f23089id = str7;
        this.title = str8;
        this.pic = str9;
        this.score = f;
        this.cover = str10;
        this.duration = str11;
        this.cover_vertical = str12;
        this.url = str13;
        this.percent = str14;
        this.gif = str15;
        this.price = str16;
        this.is_buy = i4;
        this.up_num = i5;
        this.is_like = i6;
        this.is_folder = i7;
        this.is_cache = i8;
        this.comment_num = i9;
        this.is_gif = z;
        this.uname = str17;
        this.avatar = str18;
    }

    public /* synthetic */ HomeItemDataEntity(String str, String str2, int i, int i2, String str3, String str4, int i3, String str5, String str6, ArrayList arrayList, String str7, String str8, String str9, float f, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, String str17, String str18, int i10, C7598g c7598g) {
        this(str, str2, (i10 & 4) != 0 ? R.drawable.icon_sport : i, (i10 & 8) != 0 ? R.drawable.icon_sport_select : i2, str3, str4, i3, str5, str6, arrayList, str7, str8, str9, (i10 & 8192) != 0 ? 0.0f : f, str10, str11, str12, str13, str14, str15, str16, (2097152 & i10) != 0 ? 0 : i4, (4194304 & i10) != 0 ? 0 : i5, (8388608 & i10) != 0 ? 0 : i6, (16777216 & i10) != 0 ? 0 : i7, (33554432 & i10) != 0 ? 0 : i8, (i10 & 67108864) != 0 ? 0 : i9, z, str17, str18);
    }

    public final String component1() {
        return this.name;
    }

    public final ArrayList<ObSubGame> component10() {
        return this.sub;
    }

    public final String component11() {
        return this.f23089id;
    }

    public final String component12() {
        return this.title;
    }

    public final String component13() {
        return this.pic;
    }

    public final float component14() {
        return this.score;
    }

    public final String component15() {
        return this.cover;
    }

    public final String component16() {
        return this.duration;
    }

    public final String component17() {
        return this.cover_vertical;
    }

    public final String component18() {
        return this.url;
    }

    public final String component19() {
        return this.percent;
    }

    public final String component2() {
        return this.img_index;
    }

    public final String component20() {
        return this.gif;
    }

    public final String component21() {
        return this.price;
    }

    public final int component22() {
        return this.is_buy;
    }

    public final int component23() {
        return this.up_num;
    }

    public final int component24() {
        return this.is_like;
    }

    public final int component25() {
        return this.is_folder;
    }

    public final int component26() {
        return this.is_cache;
    }

    public final int component27() {
        return this.comment_num;
    }

    public final boolean component28() {
        return this.is_gif;
    }

    public final String component29() {
        return this.uname;
    }

    public final int component3() {
        return this.img_res;
    }

    public final String component30() {
        return this.avatar;
    }

    public final int component4() {
        return this.img_res_pick;
    }

    public final String component5() {
        return this.img_logo;
    }

    public final String component6() {
        return this.img_logo_pick;
    }

    public final int component7() {
        return this.type;
    }

    public final String component8() {
        return this.code;
    }

    public final String component9() {
        return this.msg;
    }

    public final HomeItemDataEntity copy(String str, String str2, int i, int i2, String str3, String str4, int i3, String str5, String str6, ArrayList<ObSubGame> arrayList, String str7, String str8, String str9, float f, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, String str17, String str18) {
        C7603l.m1980e(str, "name");
        C7603l.m1980e(str2, "img_index");
        C7603l.m1980e(str3, "img_logo");
        C7603l.m1980e(str4, "img_logo_pick");
        C7603l.m1980e(str5, "code");
        C7603l.m1980e(str6, "msg");
        C7603l.m1980e(arrayList, "sub");
        C7603l.m1980e(str7, "id");
        C7603l.m1980e(str8, "title");
        C7603l.m1980e(str9, "pic");
        C7603l.m1980e(str10, "cover");
        C7603l.m1980e(str11, "duration");
        C7603l.m1980e(str12, "cover_vertical");
        C7603l.m1980e(str13, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(str14, "percent");
        C7603l.m1980e(str15, "gif");
        C7603l.m1980e(str16, "price");
        C7603l.m1980e(str17, "uname");
        C7603l.m1980e(str18, "avatar");
        return new HomeItemDataEntity(str, str2, i, i2, str3, str4, i3, str5, str6, arrayList, str7, str8, str9, f, str10, str11, str12, str13, str14, str15, str16, i4, i5, i6, i7, i8, i9, z, str17, str18);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeItemDataEntity)) {
            return false;
        }
        HomeItemDataEntity homeItemDataEntity = (HomeItemDataEntity) obj;
        return C7603l.m1984a(this.name, homeItemDataEntity.name) && C7603l.m1984a(this.img_index, homeItemDataEntity.img_index) && this.img_res == homeItemDataEntity.img_res && this.img_res_pick == homeItemDataEntity.img_res_pick && C7603l.m1984a(this.img_logo, homeItemDataEntity.img_logo) && C7603l.m1984a(this.img_logo_pick, homeItemDataEntity.img_logo_pick) && this.type == homeItemDataEntity.type && C7603l.m1984a(this.code, homeItemDataEntity.code) && C7603l.m1984a(this.msg, homeItemDataEntity.msg) && C7603l.m1984a(this.sub, homeItemDataEntity.sub) && C7603l.m1984a(this.f23089id, homeItemDataEntity.f23089id) && C7603l.m1984a(this.title, homeItemDataEntity.title) && C7603l.m1984a(this.pic, homeItemDataEntity.pic) && C7603l.m1984a(Float.valueOf(this.score), Float.valueOf(homeItemDataEntity.score)) && C7603l.m1984a(this.cover, homeItemDataEntity.cover) && C7603l.m1984a(this.duration, homeItemDataEntity.duration) && C7603l.m1984a(this.cover_vertical, homeItemDataEntity.cover_vertical) && C7603l.m1984a(this.url, homeItemDataEntity.url) && C7603l.m1984a(this.percent, homeItemDataEntity.percent) && C7603l.m1984a(this.gif, homeItemDataEntity.gif) && C7603l.m1984a(this.price, homeItemDataEntity.price) && this.is_buy == homeItemDataEntity.is_buy && this.up_num == homeItemDataEntity.up_num && this.is_like == homeItemDataEntity.is_like && this.is_folder == homeItemDataEntity.is_folder && this.is_cache == homeItemDataEntity.is_cache && this.comment_num == homeItemDataEntity.comment_num && this.is_gif == homeItemDataEntity.is_gif && C7603l.m1984a(this.uname, homeItemDataEntity.uname) && C7603l.m1984a(this.avatar, homeItemDataEntity.avatar);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getComment_num() {
        return this.comment_num;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCover_vertical() {
        return this.cover_vertical;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getGif() {
        return this.gif;
    }

    public final String getId() {
        return this.f23089id;
    }

    public final String getImg_index() {
        return this.img_index;
    }

    public final String getImg_logo() {
        return this.img_logo;
    }

    public final String getImg_logo_pick() {
        return this.img_logo_pick;
    }

    public final int getImg_res() {
        return this.img_res;
    }

    public final int getImg_res_pick() {
        return this.img_res_pick;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPercent() {
        return this.percent;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getPrice() {
        return this.price;
    }

    public final float getScore() {
        return this.score;
    }

    public final ArrayList<ObSubGame> getSub() {
        return this.sub;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUname() {
        return this.uname;
    }

    public final int getUp_num() {
        return this.up_num;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((((((((((((((((((((((((((this.name.hashCode() * 31) + this.img_index.hashCode()) * 31) + this.img_res) * 31) + this.img_res_pick) * 31) + this.img_logo.hashCode()) * 31) + this.img_logo_pick.hashCode()) * 31) + this.type) * 31) + this.code.hashCode()) * 31) + this.msg.hashCode()) * 31) + this.sub.hashCode()) * 31) + this.f23089id.hashCode()) * 31) + this.title.hashCode()) * 31) + this.pic.hashCode()) * 31) + Float.floatToIntBits(this.score)) * 31) + this.cover.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.cover_vertical.hashCode()) * 31) + this.url.hashCode()) * 31) + this.percent.hashCode()) * 31) + this.gif.hashCode()) * 31) + this.price.hashCode()) * 31) + this.is_buy) * 31) + this.up_num) * 31) + this.is_like) * 31) + this.is_folder) * 31) + this.is_cache) * 31) + this.comment_num) * 31;
        boolean z = this.is_gif;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((((hashCode + i) * 31) + this.uname.hashCode()) * 31) + this.avatar.hashCode();
    }

    public final int is_buy() {
        return this.is_buy;
    }

    public final int is_cache() {
        return this.is_cache;
    }

    public final int is_folder() {
        return this.is_folder;
    }

    public final boolean is_gif() {
        return this.is_gif;
    }

    public final int is_like() {
        return this.is_like;
    }

    public final void setId(String str) {
        C7603l.m1980e(str, "<set-?>");
        this.f23089id = str;
    }

    public final void setImg_res(int i) {
        this.img_res = i;
    }

    public final void setImg_res_pick(int i) {
        this.img_res_pick = i;
    }

    public String toString() {
        return "HomeItemDataEntity(name=" + this.name + ", img_index=" + this.img_index + ", img_res=" + this.img_res + ", img_res_pick=" + this.img_res_pick + ", img_logo=" + this.img_logo + ", img_logo_pick=" + this.img_logo_pick + ", type=" + this.type + ", code=" + this.code + ", msg=" + this.msg + ", sub=" + this.sub + ", id=" + this.f23089id + ", title=" + this.title + ", pic=" + this.pic + ", score=" + this.score + ", cover=" + this.cover + ", duration=" + this.duration + ", cover_vertical=" + this.cover_vertical + ", url=" + this.url + ", percent=" + this.percent + ", gif=" + this.gif + ", price=" + this.price + ", is_buy=" + this.is_buy + ", up_num=" + this.up_num + ", is_like=" + this.is_like + ", is_folder=" + this.is_folder + ", is_cache=" + this.is_cache + ", comment_num=" + this.comment_num + ", is_gif=" + this.is_gif + ", uname=" + this.uname + ", avatar=" + this.avatar + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7603l.m1980e(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.img_index);
        parcel.writeInt(this.img_res);
        parcel.writeInt(this.img_res_pick);
        parcel.writeString(this.img_logo);
        parcel.writeString(this.img_logo_pick);
        parcel.writeInt(this.type);
        parcel.writeString(this.code);
        parcel.writeString(this.msg);
        ArrayList<ObSubGame> arrayList = this.sub;
        parcel.writeInt(arrayList.size());
        Iterator<ObSubGame> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i);
        }
        parcel.writeString(this.f23089id);
        parcel.writeString(this.title);
        parcel.writeString(this.pic);
        parcel.writeFloat(this.score);
        parcel.writeString(this.cover);
        parcel.writeString(this.duration);
        parcel.writeString(this.cover_vertical);
        parcel.writeString(this.url);
        parcel.writeString(this.percent);
        parcel.writeString(this.gif);
        parcel.writeString(this.price);
        parcel.writeInt(this.is_buy);
        parcel.writeInt(this.up_num);
        parcel.writeInt(this.is_like);
        parcel.writeInt(this.is_folder);
        parcel.writeInt(this.is_cache);
        parcel.writeInt(this.comment_num);
        parcel.writeInt(this.is_gif ? 1 : 0);
        parcel.writeString(this.uname);
        parcel.writeString(this.avatar);
    }
}
