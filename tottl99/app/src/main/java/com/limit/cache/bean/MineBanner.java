package com.limit.cache.bean;

import com.stx.xhb.xbanner.p367h.AbstractC6299a;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MineBanner extends AbstractC6299a {
    private final String android_url;
    private final String ios_url;
    private final String pic;
    private final String title;

    public MineBanner(String str, String str2, String str3, String str4) {
        C7234l.m30617e(str, "title");
        C7234l.m30617e(str2, "pic");
        C7234l.m30617e(str3, "ios_url");
        C7234l.m30617e(str4, "android_url");
        this.title = str;
        this.pic = str2;
        this.ios_url = str3;
        this.android_url = str4;
    }

    public static /* synthetic */ MineBanner copy$default(MineBanner mineBanner, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mineBanner.title;
        }
        if ((i & 2) != 0) {
            str2 = mineBanner.pic;
        }
        if ((i & 4) != 0) {
            str3 = mineBanner.ios_url;
        }
        if ((i & 8) != 0) {
            str4 = mineBanner.android_url;
        }
        return mineBanner.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.pic;
    }

    public final String component3() {
        return this.ios_url;
    }

    public final String component4() {
        return this.android_url;
    }

    public final MineBanner copy(String str, String str2, String str3, String str4) {
        C7234l.m30617e(str, "title");
        C7234l.m30617e(str2, "pic");
        C7234l.m30617e(str3, "ios_url");
        C7234l.m30617e(str4, "android_url");
        return new MineBanner(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MineBanner)) {
            return false;
        }
        MineBanner mineBanner = (MineBanner) obj;
        return C7234l.m30613a(this.title, mineBanner.title) && C7234l.m30613a(this.pic, mineBanner.pic) && C7234l.m30613a(this.ios_url, mineBanner.ios_url) && C7234l.m30613a(this.android_url, mineBanner.android_url);
    }

    public final String getAndroid_url() {
        return this.android_url;
    }

    public final String getIos_url() {
        return this.ios_url;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getTitle() {
        return this.title;
    }

    public Object getXBannerUrl() {
        return this.android_url;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.pic.hashCode()) * 31) + this.ios_url.hashCode()) * 31) + this.android_url.hashCode();
    }

    public String toString() {
        return "MineBanner(title=" + this.title + ", pic=" + this.pic + ", ios_url=" + this.ios_url + ", android_url=" + this.android_url + ')';
    }
}
