package com.limit.cache.bean;

import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class RechargeDiamondBean {
    private final String addtime;
    private final String ambient;
    private final String coin;
    private final String coin_give;
    private final String date;

    /* renamed from: id */
    private final String f23117id;
    private final String money;
    private final String orderno;
    private final String status;
    private final String touid;
    private final String trade_no;
    private final int type;
    private final String uid;

    public RechargeDiamondBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, String str12) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "uid");
        C7603l.m1980e(str3, "touid");
        C7603l.m1980e(str4, "money");
        C7603l.m1980e(str5, "coin");
        C7603l.m1980e(str6, "coin_give");
        C7603l.m1980e(str7, "orderno");
        C7603l.m1980e(str8, "trade_no");
        C7603l.m1980e(str9, "status");
        C7603l.m1980e(str10, "addtime");
        C7603l.m1980e(str11, "ambient");
        C7603l.m1980e(str12, "date");
        this.f23117id = str;
        this.uid = str2;
        this.touid = str3;
        this.money = str4;
        this.coin = str5;
        this.coin_give = str6;
        this.orderno = str7;
        this.trade_no = str8;
        this.status = str9;
        this.addtime = str10;
        this.type = i;
        this.ambient = str11;
        this.date = str12;
    }

    public final String component1() {
        return this.f23117id;
    }

    public final String component10() {
        return this.addtime;
    }

    public final int component11() {
        return this.type;
    }

    public final String component12() {
        return this.ambient;
    }

    public final String component13() {
        return this.date;
    }

    public final String component2() {
        return this.uid;
    }

    public final String component3() {
        return this.touid;
    }

    public final String component4() {
        return this.money;
    }

    public final String component5() {
        return this.coin;
    }

    public final String component6() {
        return this.coin_give;
    }

    public final String component7() {
        return this.orderno;
    }

    public final String component8() {
        return this.trade_no;
    }

    public final String component9() {
        return this.status;
    }

    public final RechargeDiamondBean copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, String str12) {
        C7603l.m1980e(str, "id");
        C7603l.m1980e(str2, "uid");
        C7603l.m1980e(str3, "touid");
        C7603l.m1980e(str4, "money");
        C7603l.m1980e(str5, "coin");
        C7603l.m1980e(str6, "coin_give");
        C7603l.m1980e(str7, "orderno");
        C7603l.m1980e(str8, "trade_no");
        C7603l.m1980e(str9, "status");
        C7603l.m1980e(str10, "addtime");
        C7603l.m1980e(str11, "ambient");
        C7603l.m1980e(str12, "date");
        return new RechargeDiamondBean(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, i, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeDiamondBean)) {
            return false;
        }
        RechargeDiamondBean rechargeDiamondBean = (RechargeDiamondBean) obj;
        return C7603l.m1984a(this.f23117id, rechargeDiamondBean.f23117id) && C7603l.m1984a(this.uid, rechargeDiamondBean.uid) && C7603l.m1984a(this.touid, rechargeDiamondBean.touid) && C7603l.m1984a(this.money, rechargeDiamondBean.money) && C7603l.m1984a(this.coin, rechargeDiamondBean.coin) && C7603l.m1984a(this.coin_give, rechargeDiamondBean.coin_give) && C7603l.m1984a(this.orderno, rechargeDiamondBean.orderno) && C7603l.m1984a(this.trade_no, rechargeDiamondBean.trade_no) && C7603l.m1984a(this.status, rechargeDiamondBean.status) && C7603l.m1984a(this.addtime, rechargeDiamondBean.addtime) && this.type == rechargeDiamondBean.type && C7603l.m1984a(this.ambient, rechargeDiamondBean.ambient) && C7603l.m1984a(this.date, rechargeDiamondBean.date);
    }

    public final String getAddtime() {
        return this.addtime;
    }

    public final String getAmbient() {
        return this.ambient;
    }

    public final String getCoin() {
        return this.coin;
    }

    public final String getCoin_give() {
        return this.coin_give;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getId() {
        return this.f23117id;
    }

    public final String getMoney() {
        return this.money;
    }

    public final String getOrderno() {
        return this.orderno;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTouid() {
        return this.touid;
    }

    public final String getTrade_no() {
        return this.trade_no;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.f23117id.hashCode() * 31) + this.uid.hashCode()) * 31) + this.touid.hashCode()) * 31) + this.money.hashCode()) * 31) + this.coin.hashCode()) * 31) + this.coin_give.hashCode()) * 31) + this.orderno.hashCode()) * 31) + this.trade_no.hashCode()) * 31) + this.status.hashCode()) * 31) + this.addtime.hashCode()) * 31) + this.type) * 31) + this.ambient.hashCode()) * 31) + this.date.hashCode();
    }

    public String toString() {
        return "RechargeDiamondBean(id=" + this.f23117id + ", uid=" + this.uid + ", touid=" + this.touid + ", money=" + this.money + ", coin=" + this.coin + ", coin_give=" + this.coin_give + ", orderno=" + this.orderno + ", trade_no=" + this.trade_no + ", status=" + this.status + ", addtime=" + this.addtime + ", type=" + this.type + ", ambient=" + this.ambient + ", date=" + this.date + ')';
    }
}
