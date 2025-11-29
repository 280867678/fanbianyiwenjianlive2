package com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.home;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.remote.VParceledListSlice;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.home.Data */
/* loaded from: classes2.dex */
public final class Data {
    @NotNull
    public final String age;
    @NotNull
    public final String area_name;
    @NotNull
    public final String check_date;
    @NotNull
    public final String city_id;
    @NotNull
    public final String city_name;
    @NotNull
    public final String date;
    @NotNull
    public final String grade;
    @NotNull
    public final String hits;
    @NotNull

    /* renamed from: id */
    public final String f29616id;
    @NotNull
    public final String input_date;
    @NotNull
    public final String is_share;
    @NotNull
    public final String isneedpay;
    @NotNull
    public final String item;
    @NotNull
    public final String phone;
    @NotNull
    public final String pic;
    @NotNull
    public final String pic_id;
    @NotNull
    public final String price;
    public final int price1;
    @NotNull
    public final String prov_id;
    @NotNull

    /* renamed from: qq */
    public final String f29617qq;
    @NotNull
    public final String server_num;
    @NotNull
    public final Share share;
    @NotNull
    public final String title;
    @NotNull
    public final String up_date;
    @NotNull
    public final String up_sign;
    @NotNull
    public final String verif_live;
    @NotNull
    public final String verif_mode;
    @NotNull
    public final String view_type;
    @NotNull
    public final String wechat;

    public Data(@NotNull String age, @NotNull String area_name, @NotNull String check_date, @NotNull String city_id, @NotNull String city_name, @NotNull String date, @NotNull String grade, @NotNull String hits, @NotNull String id, @NotNull String input_date, @NotNull String is_share, @NotNull String isneedpay, @NotNull String item, @NotNull String phone, @NotNull String pic, @NotNull String pic_id, @NotNull String price, int i, @NotNull String prov_id, @NotNull String qq, @NotNull String server_num, @NotNull Share share, @NotNull String title, @NotNull String up_date, @NotNull String up_sign, @NotNull String verif_live, @NotNull String verif_mode, @NotNull String view_type, @NotNull String wechat) {
        Intrinsics.m3923c(age, "age");
        Intrinsics.m3923c(area_name, "area_name");
        Intrinsics.m3923c(check_date, "check_date");
        Intrinsics.m3923c(city_id, "city_id");
        Intrinsics.m3923c(city_name, "city_name");
        Intrinsics.m3923c(date, "date");
        Intrinsics.m3923c(grade, "grade");
        Intrinsics.m3923c(hits, "hits");
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(input_date, "input_date");
        Intrinsics.m3923c(is_share, "is_share");
        Intrinsics.m3923c(isneedpay, "isneedpay");
        Intrinsics.m3923c(item, "item");
        Intrinsics.m3923c(phone, "phone");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(pic_id, "pic_id");
        Intrinsics.m3923c(price, "price");
        Intrinsics.m3923c(prov_id, "prov_id");
        Intrinsics.m3923c(qq, "qq");
        Intrinsics.m3923c(server_num, "server_num");
        Intrinsics.m3923c(share, "share");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(up_date, "up_date");
        Intrinsics.m3923c(up_sign, "up_sign");
        Intrinsics.m3923c(verif_live, "verif_live");
        Intrinsics.m3923c(verif_mode, "verif_mode");
        Intrinsics.m3923c(view_type, "view_type");
        Intrinsics.m3923c(wechat, "wechat");
        this.age = age;
        this.area_name = area_name;
        this.check_date = check_date;
        this.city_id = city_id;
        this.city_name = city_name;
        this.date = date;
        this.grade = grade;
        this.hits = hits;
        this.f29616id = id;
        this.input_date = input_date;
        this.is_share = is_share;
        this.isneedpay = isneedpay;
        this.item = item;
        this.phone = phone;
        this.pic = pic;
        this.pic_id = pic_id;
        this.price = price;
        this.price1 = i;
        this.prov_id = prov_id;
        this.f29617qq = qq;
        this.server_num = server_num;
        this.share = share;
        this.title = title;
        this.up_date = up_date;
        this.up_sign = up_sign;
        this.verif_live = verif_live;
        this.verif_mode = verif_mode;
        this.view_type = view_type;
        this.wechat = wechat;
    }

    public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i, String str18, String str19, String str20, Share share, String str21, String str22, String str23, String str24, String str25, String str26, String str27, int i2, Object obj) {
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        int i3;
        int i4;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        Share share2;
        Share share3;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50 = (i2 & 1) != 0 ? data.age : str;
        String str51 = (i2 & 2) != 0 ? data.area_name : str2;
        String str52 = (i2 & 4) != 0 ? data.check_date : str3;
        String str53 = (i2 & 8) != 0 ? data.city_id : str4;
        String str54 = (i2 & 16) != 0 ? data.city_name : str5;
        String str55 = (i2 & 32) != 0 ? data.date : str6;
        String str56 = (i2 & 64) != 0 ? data.grade : str7;
        String str57 = (i2 & 128) != 0 ? data.hits : str8;
        String str58 = (i2 & 256) != 0 ? data.f29616id : str9;
        String str59 = (i2 & 512) != 0 ? data.input_date : str10;
        String str60 = (i2 & 1024) != 0 ? data.is_share : str11;
        String str61 = (i2 & 2048) != 0 ? data.isneedpay : str12;
        String str62 = (i2 & 4096) != 0 ? data.item : str13;
        String str63 = (i2 & 8192) != 0 ? data.phone : str14;
        String str64 = (i2 & SKWinNTUtils.MEM_DECOMMIT) != 0 ? data.pic : str15;
        if ((i2 & SKWinNTUtils.MEM_RELEASE) != 0) {
            str28 = str64;
            str29 = data.pic_id;
        } else {
            str28 = str64;
            str29 = str16;
        }
        if ((i2 & 65536) != 0) {
            str30 = str29;
            str31 = data.price;
        } else {
            str30 = str29;
            str31 = str17;
        }
        if ((i2 & VParceledListSlice.MAX_FIRST_IPC_SIZE) != 0) {
            str32 = str31;
            i3 = data.price1;
        } else {
            str32 = str31;
            i3 = i;
        }
        if ((i2 & 262144) != 0) {
            i4 = i3;
            str33 = data.prov_id;
        } else {
            i4 = i3;
            str33 = str18;
        }
        if ((i2 & SKWinNTUtils.MEM_RESET) != 0) {
            str34 = str33;
            str35 = data.f29617qq;
        } else {
            str34 = str33;
            str35 = str19;
        }
        if ((i2 & SKWinNTUtils.MEM_TOP_DOWN) != 0) {
            str36 = str35;
            str37 = data.server_num;
        } else {
            str36 = str35;
            str37 = str20;
        }
        if ((i2 & 2097152) != 0) {
            str38 = str37;
            share2 = data.share;
        } else {
            str38 = str37;
            share2 = share;
        }
        if ((i2 & SKWinNTUtils.MEM_PHYSICAL) != 0) {
            share3 = share2;
            str39 = data.title;
        } else {
            share3 = share2;
            str39 = str21;
        }
        if ((i2 & 8388608) != 0) {
            str40 = str39;
            str41 = data.up_date;
        } else {
            str40 = str39;
            str41 = str22;
        }
        if ((i2 & SKWinNTUtils.MEM_RESET_UNDO) != 0) {
            str42 = str41;
            str43 = data.up_sign;
        } else {
            str42 = str41;
            str43 = str23;
        }
        if ((i2 & 33554432) != 0) {
            str44 = str43;
            str45 = data.verif_live;
        } else {
            str44 = str43;
            str45 = str24;
        }
        if ((i2 & 67108864) != 0) {
            str46 = str45;
            str47 = data.verif_mode;
        } else {
            str46 = str45;
            str47 = str25;
        }
        if ((i2 & 134217728) != 0) {
            str48 = str47;
            str49 = data.view_type;
        } else {
            str48 = str47;
            str49 = str26;
        }
        return data.copy(str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str60, str61, str62, str63, str28, str30, str32, i4, str34, str36, str38, share3, str40, str42, str44, str46, str48, str49, (i2 & InstalledAppInfo.FLAG_XPOSED_MODULE) != 0 ? data.wechat : str27);
    }

    @NotNull
    public final String component1() {
        return this.age;
    }

    @NotNull
    public final String component10() {
        return this.input_date;
    }

    @NotNull
    public final String component11() {
        return this.is_share;
    }

    @NotNull
    public final String component12() {
        return this.isneedpay;
    }

    @NotNull
    public final String component13() {
        return this.item;
    }

    @NotNull
    public final String component14() {
        return this.phone;
    }

    @NotNull
    public final String component15() {
        return this.pic;
    }

    @NotNull
    public final String component16() {
        return this.pic_id;
    }

    @NotNull
    public final String component17() {
        return this.price;
    }

    public final int component18() {
        return this.price1;
    }

    @NotNull
    public final String component19() {
        return this.prov_id;
    }

    @NotNull
    public final String component2() {
        return this.area_name;
    }

    @NotNull
    public final String component20() {
        return this.f29617qq;
    }

    @NotNull
    public final String component21() {
        return this.server_num;
    }

    @NotNull
    public final Share component22() {
        return this.share;
    }

    @NotNull
    public final String component23() {
        return this.title;
    }

    @NotNull
    public final String component24() {
        return this.up_date;
    }

    @NotNull
    public final String component25() {
        return this.up_sign;
    }

    @NotNull
    public final String component26() {
        return this.verif_live;
    }

    @NotNull
    public final String component27() {
        return this.verif_mode;
    }

    @NotNull
    public final String component28() {
        return this.view_type;
    }

    @NotNull
    public final String component29() {
        return this.wechat;
    }

    @NotNull
    public final String component3() {
        return this.check_date;
    }

    @NotNull
    public final String component4() {
        return this.city_id;
    }

    @NotNull
    public final String component5() {
        return this.city_name;
    }

    @NotNull
    public final String component6() {
        return this.date;
    }

    @NotNull
    public final String component7() {
        return this.grade;
    }

    @NotNull
    public final String component8() {
        return this.hits;
    }

    @NotNull
    public final String component9() {
        return this.f29616id;
    }

    @NotNull
    public final Data copy(@NotNull String age, @NotNull String area_name, @NotNull String check_date, @NotNull String city_id, @NotNull String city_name, @NotNull String date, @NotNull String grade, @NotNull String hits, @NotNull String id, @NotNull String input_date, @NotNull String is_share, @NotNull String isneedpay, @NotNull String item, @NotNull String phone, @NotNull String pic, @NotNull String pic_id, @NotNull String price, int i, @NotNull String prov_id, @NotNull String qq, @NotNull String server_num, @NotNull Share share, @NotNull String title, @NotNull String up_date, @NotNull String up_sign, @NotNull String verif_live, @NotNull String verif_mode, @NotNull String view_type, @NotNull String wechat) {
        Intrinsics.m3923c(age, "age");
        Intrinsics.m3923c(area_name, "area_name");
        Intrinsics.m3923c(check_date, "check_date");
        Intrinsics.m3923c(city_id, "city_id");
        Intrinsics.m3923c(city_name, "city_name");
        Intrinsics.m3923c(date, "date");
        Intrinsics.m3923c(grade, "grade");
        Intrinsics.m3923c(hits, "hits");
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(input_date, "input_date");
        Intrinsics.m3923c(is_share, "is_share");
        Intrinsics.m3923c(isneedpay, "isneedpay");
        Intrinsics.m3923c(item, "item");
        Intrinsics.m3923c(phone, "phone");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(pic_id, "pic_id");
        Intrinsics.m3923c(price, "price");
        Intrinsics.m3923c(prov_id, "prov_id");
        Intrinsics.m3923c(qq, "qq");
        Intrinsics.m3923c(server_num, "server_num");
        Intrinsics.m3923c(share, "share");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(up_date, "up_date");
        Intrinsics.m3923c(up_sign, "up_sign");
        Intrinsics.m3923c(verif_live, "verif_live");
        Intrinsics.m3923c(verif_mode, "verif_mode");
        Intrinsics.m3923c(view_type, "view_type");
        Intrinsics.m3923c(wechat, "wechat");
        return new Data(age, area_name, check_date, city_id, city_name, date, grade, hits, id, input_date, is_share, isneedpay, item, phone, pic, pic_id, price, i, prov_id, qq, server_num, share, title, up_date, up_sign, verif_live, verif_mode, view_type, wechat);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return Intrinsics.m3933a((Object) this.age, (Object) data.age) && Intrinsics.m3933a((Object) this.area_name, (Object) data.area_name) && Intrinsics.m3933a((Object) this.check_date, (Object) data.check_date) && Intrinsics.m3933a((Object) this.city_id, (Object) data.city_id) && Intrinsics.m3933a((Object) this.city_name, (Object) data.city_name) && Intrinsics.m3933a((Object) this.date, (Object) data.date) && Intrinsics.m3933a((Object) this.grade, (Object) data.grade) && Intrinsics.m3933a((Object) this.hits, (Object) data.hits) && Intrinsics.m3933a((Object) this.f29616id, (Object) data.f29616id) && Intrinsics.m3933a((Object) this.input_date, (Object) data.input_date) && Intrinsics.m3933a((Object) this.is_share, (Object) data.is_share) && Intrinsics.m3933a((Object) this.isneedpay, (Object) data.isneedpay) && Intrinsics.m3933a((Object) this.item, (Object) data.item) && Intrinsics.m3933a((Object) this.phone, (Object) data.phone) && Intrinsics.m3933a((Object) this.pic, (Object) data.pic) && Intrinsics.m3933a((Object) this.pic_id, (Object) data.pic_id) && Intrinsics.m3933a((Object) this.price, (Object) data.price) && this.price1 == data.price1 && Intrinsics.m3933a((Object) this.prov_id, (Object) data.prov_id) && Intrinsics.m3933a((Object) this.f29617qq, (Object) data.f29617qq) && Intrinsics.m3933a((Object) this.server_num, (Object) data.server_num) && Intrinsics.m3933a(this.share, data.share) && Intrinsics.m3933a((Object) this.title, (Object) data.title) && Intrinsics.m3933a((Object) this.up_date, (Object) data.up_date) && Intrinsics.m3933a((Object) this.up_sign, (Object) data.up_sign) && Intrinsics.m3933a((Object) this.verif_live, (Object) data.verif_live) && Intrinsics.m3933a((Object) this.verif_mode, (Object) data.verif_mode) && Intrinsics.m3933a((Object) this.view_type, (Object) data.view_type) && Intrinsics.m3933a((Object) this.wechat, (Object) data.wechat);
    }

    @NotNull
    public final String getAge() {
        return this.age;
    }

    @NotNull
    public final String getArea_name() {
        return this.area_name;
    }

    @NotNull
    public final String getCheck_date() {
        return this.check_date;
    }

    @NotNull
    public final String getCity_id() {
        return this.city_id;
    }

    @NotNull
    public final String getCity_name() {
        return this.city_name;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getGrade() {
        return this.grade;
    }

    @NotNull
    public final String getHits() {
        return this.hits;
    }

    @NotNull
    public final String getId() {
        return this.f29616id;
    }

    @NotNull
    public final String getInput_date() {
        return this.input_date;
    }

    @NotNull
    public final String getIsneedpay() {
        return this.isneedpay;
    }

    @NotNull
    public final String getItem() {
        return this.item;
    }

    @NotNull
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getPic_id() {
        return this.pic_id;
    }

    @NotNull
    public final String getPrice() {
        return this.price;
    }

    public final int getPrice1() {
        return this.price1;
    }

    @NotNull
    public final String getProv_id() {
        return this.prov_id;
    }

    @NotNull
    public final String getQq() {
        return this.f29617qq;
    }

    @NotNull
    public final String getServer_num() {
        return this.server_num;
    }

    @NotNull
    public final Share getShare() {
        return this.share;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUp_date() {
        return this.up_date;
    }

    @NotNull
    public final String getUp_sign() {
        return this.up_sign;
    }

    @NotNull
    public final String getVerif_live() {
        return this.verif_live;
    }

    @NotNull
    public final String getVerif_mode() {
        return this.verif_mode;
    }

    @NotNull
    public final String getView_type() {
        return this.view_type;
    }

    @NotNull
    public final String getWechat() {
        return this.wechat;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.price1).hashCode();
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((this.age.hashCode() * 31) + this.area_name.hashCode()) * 31) + this.check_date.hashCode()) * 31) + this.city_id.hashCode()) * 31) + this.city_name.hashCode()) * 31) + this.date.hashCode()) * 31) + this.grade.hashCode()) * 31) + this.hits.hashCode()) * 31) + this.f29616id.hashCode()) * 31) + this.input_date.hashCode()) * 31) + this.is_share.hashCode()) * 31) + this.isneedpay.hashCode()) * 31) + this.item.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.pic.hashCode()) * 31) + this.pic_id.hashCode()) * 31) + this.price.hashCode()) * 31) + hashCode) * 31) + this.prov_id.hashCode()) * 31) + this.f29617qq.hashCode()) * 31) + this.server_num.hashCode()) * 31) + this.share.hashCode()) * 31) + this.title.hashCode()) * 31) + this.up_date.hashCode()) * 31) + this.up_sign.hashCode()) * 31) + this.verif_live.hashCode()) * 31) + this.verif_mode.hashCode()) * 31) + this.view_type.hashCode()) * 31) + this.wechat.hashCode();
    }

    @NotNull
    public final String is_share() {
        return this.is_share;
    }

    @NotNull
    public String toString() {
        return "Data(age=" + this.age + ", area_name=" + this.area_name + ", check_date=" + this.check_date + ", city_id=" + this.city_id + ", city_name=" + this.city_name + ", date=" + this.date + ", grade=" + this.grade + ", hits=" + this.hits + ", id=" + this.f29616id + ", input_date=" + this.input_date + ", is_share=" + this.is_share + ", isneedpay=" + this.isneedpay + ", item=" + this.item + ", phone=" + this.phone + ", pic=" + this.pic + ", pic_id=" + this.pic_id + ", price=" + this.price + ", price1=" + this.price1 + ", prov_id=" + this.prov_id + ", qq=" + this.f29617qq + ", server_num=" + this.server_num + ", share=" + this.share + ", title=" + this.title + ", up_date=" + this.up_date + ", up_sign=" + this.up_sign + ", verif_live=" + this.verif_live + ", verif_mode=" + this.verif_mode + ", view_type=" + this.view_type + ", wechat=" + this.wechat + ')';
    }
}
