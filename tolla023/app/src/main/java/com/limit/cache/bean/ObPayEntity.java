package com.limit.cache.bean;

import com.umeng.analytics.pro.C6889d;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ObPayEntity {
    private final List<Banner> events;
    private final List<Banner> games;
    private final String link_type;
    private final String url_pay;
    private final String url_take;

    /* JADX WARN: Multi-variable type inference failed */
    public ObPayEntity(String str, String str2, List<? extends Banner> list, List<? extends Banner> list2, String str3) {
        C7603l.m1980e(str, "url_pay");
        C7603l.m1980e(str2, "url_take");
        C7603l.m1980e(list, C6889d.f27254ar);
        C7603l.m1980e(list2, "games");
        C7603l.m1980e(str3, "link_type");
        this.url_pay = str;
        this.url_take = str2;
        this.events = list;
        this.games = list2;
        this.link_type = str3;
    }

    public static /* synthetic */ ObPayEntity copy$default(ObPayEntity obPayEntity, String str, String str2, List list, List list2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = obPayEntity.url_pay;
        }
        if ((i & 2) != 0) {
            str2 = obPayEntity.url_take;
        }
        String str4 = str2;
        List<Banner> list3 = list;
        if ((i & 4) != 0) {
            list3 = obPayEntity.events;
        }
        List list4 = list3;
        List<Banner> list5 = list2;
        if ((i & 8) != 0) {
            list5 = obPayEntity.games;
        }
        List list6 = list5;
        if ((i & 16) != 0) {
            str3 = obPayEntity.link_type;
        }
        return obPayEntity.copy(str, str4, list4, list6, str3);
    }

    public final String component1() {
        return this.url_pay;
    }

    public final String component2() {
        return this.url_take;
    }

    public final List<Banner> component3() {
        return this.events;
    }

    public final List<Banner> component4() {
        return this.games;
    }

    public final String component5() {
        return this.link_type;
    }

    public final ObPayEntity copy(String str, String str2, List<? extends Banner> list, List<? extends Banner> list2, String str3) {
        C7603l.m1980e(str, "url_pay");
        C7603l.m1980e(str2, "url_take");
        C7603l.m1980e(list, C6889d.f27254ar);
        C7603l.m1980e(list2, "games");
        C7603l.m1980e(str3, "link_type");
        return new ObPayEntity(str, str2, list, list2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObPayEntity)) {
            return false;
        }
        ObPayEntity obPayEntity = (ObPayEntity) obj;
        return C7603l.m1984a(this.url_pay, obPayEntity.url_pay) && C7603l.m1984a(this.url_take, obPayEntity.url_take) && C7603l.m1984a(this.events, obPayEntity.events) && C7603l.m1984a(this.games, obPayEntity.games) && C7603l.m1984a(this.link_type, obPayEntity.link_type);
    }

    public final List<Banner> getEvents() {
        return this.events;
    }

    public final List<Banner> getGames() {
        return this.games;
    }

    public final String getLink_type() {
        return this.link_type;
    }

    public final String getUrl_pay() {
        return this.url_pay;
    }

    public final String getUrl_take() {
        return this.url_take;
    }

    public int hashCode() {
        return (((((((this.url_pay.hashCode() * 31) + this.url_take.hashCode()) * 31) + this.events.hashCode()) * 31) + this.games.hashCode()) * 31) + this.link_type.hashCode();
    }

    public String toString() {
        return "ObPayEntity(url_pay=" + this.url_pay + ", url_take=" + this.url_take + ", events=" + this.events + ", games=" + this.games + ", link_type=" + this.link_type + ')';
    }
}
