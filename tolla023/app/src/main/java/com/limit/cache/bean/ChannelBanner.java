package com.limit.cache.bean;

import com.stx.xhb.xbanner.p371h.AbstractC6668a;

/* loaded from: classes.dex */
public class ChannelBanner extends AbstractC6668a {
    private String belong_area;

    /* renamed from: id */
    private int f23081id;
    private String pic;
    private String title;
    private String url;

    public String getBelong_area() {
        return this.belong_area;
    }

    public int getId() {
        return this.f23081id;
    }

    public String getPic() {
        return this.pic;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getXBannerUrl() {
        return getPic();
    }

    public void setBelong_area(String str) {
        this.belong_area = str;
    }

    public void setId(int i) {
        this.f23081id = i;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
