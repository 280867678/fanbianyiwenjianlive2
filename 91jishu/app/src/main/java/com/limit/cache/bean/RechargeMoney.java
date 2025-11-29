package com.limit.cache.bean;

import java.io.Serializable;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class RechargeMoney implements Serializable {

    /* renamed from: id */
    private final String f22854id;
    private boolean isChecked;
    private final String nick_name;
    private String price;
    private final int price_give;
    private final String price_per;

    /* renamed from: qq */
    private final String f22855qq;
    private final String qq_qrcode;
    private final String weixin;
    private final String weixin_qrcode;

    public RechargeMoney(String str, String str2, int i, String str3, String str4, boolean z, String str5, String str6, String str7, String str8) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "price");
        C7261l.m1863e(str3, "price_per");
        C7261l.m1863e(str4, "nick_name");
        C7261l.m1863e(str5, "weixin");
        C7261l.m1863e(str6, "weixin_qrcode");
        C7261l.m1863e(str7, "qq");
        C7261l.m1863e(str8, "qq_qrcode");
        this.f22854id = str;
        this.price = str2;
        this.price_give = i;
        this.price_per = str3;
        this.nick_name = str4;
        this.isChecked = z;
        this.weixin = str5;
        this.weixin_qrcode = str6;
        this.f22855qq = str7;
        this.qq_qrcode = str8;
    }

    public final String component1() {
        return this.f22854id;
    }

    public final String component10() {
        return this.qq_qrcode;
    }

    public final String component2() {
        return this.price;
    }

    public final int component3() {
        return this.price_give;
    }

    public final String component4() {
        return this.price_per;
    }

    public final String component5() {
        return this.nick_name;
    }

    public final boolean component6() {
        return this.isChecked;
    }

    public final String component7() {
        return this.weixin;
    }

    public final String component8() {
        return this.weixin_qrcode;
    }

    public final String component9() {
        return this.f22855qq;
    }

    public final RechargeMoney copy(String str, String str2, int i, String str3, String str4, boolean z, String str5, String str6, String str7, String str8) {
        C7261l.m1863e(str, "id");
        C7261l.m1863e(str2, "price");
        C7261l.m1863e(str3, "price_per");
        C7261l.m1863e(str4, "nick_name");
        C7261l.m1863e(str5, "weixin");
        C7261l.m1863e(str6, "weixin_qrcode");
        C7261l.m1863e(str7, "qq");
        C7261l.m1863e(str8, "qq_qrcode");
        return new RechargeMoney(str, str2, i, str3, str4, z, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeMoney)) {
            return false;
        }
        RechargeMoney rechargeMoney = (RechargeMoney) obj;
        return C7261l.m1867a(this.f22854id, rechargeMoney.f22854id) && C7261l.m1867a(this.price, rechargeMoney.price) && this.price_give == rechargeMoney.price_give && C7261l.m1867a(this.price_per, rechargeMoney.price_per) && C7261l.m1867a(this.nick_name, rechargeMoney.nick_name) && this.isChecked == rechargeMoney.isChecked && C7261l.m1867a(this.weixin, rechargeMoney.weixin) && C7261l.m1867a(this.weixin_qrcode, rechargeMoney.weixin_qrcode) && C7261l.m1867a(this.f22855qq, rechargeMoney.f22855qq) && C7261l.m1867a(this.qq_qrcode, rechargeMoney.qq_qrcode);
    }

    public final String getId() {
        return this.f22854id;
    }

    public final String getNick_name() {
        return this.nick_name;
    }

    public final String getPrice() {
        return this.price;
    }

    public final int getPrice_give() {
        return this.price_give;
    }

    public final String getPrice_per() {
        return this.price_per;
    }

    public final String getQq() {
        return this.f22855qq;
    }

    public final String getQq_qrcode() {
        return this.qq_qrcode;
    }

    public final String getWeixin() {
        return this.weixin;
    }

    public final String getWeixin_qrcode() {
        return this.weixin_qrcode;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f22854id.hashCode() * 31) + this.price.hashCode()) * 31) + this.price_give) * 31) + this.price_per.hashCode()) * 31) + this.nick_name.hashCode()) * 31;
        boolean z = this.isChecked;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((((((((hashCode + i) * 31) + this.weixin.hashCode()) * 31) + this.weixin_qrcode.hashCode()) * 31) + this.f22855qq.hashCode()) * 31) + this.qq_qrcode.hashCode();
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setPrice(String str) {
        C7261l.m1863e(str, "<set-?>");
        this.price = str;
    }

    public String toString() {
        return "RechargeMoney(id=" + this.f22854id + ", price=" + this.price + ", price_give=" + this.price_give + ", price_per=" + this.price_per + ", nick_name=" + this.nick_name + ", isChecked=" + this.isChecked + ", weixin=" + this.weixin + ", weixin_qrcode=" + this.weixin_qrcode + ", qq=" + this.f22855qq + ", qq_qrcode=" + this.qq_qrcode + ')';
    }
}
