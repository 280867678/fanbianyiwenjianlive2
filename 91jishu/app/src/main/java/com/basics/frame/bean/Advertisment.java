package com.basics.frame.bean;

import com.stx.xhb.xbanner.p366h.AbstractC6326a;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Advertisment extends AbstractC6326a implements Serializable {

    /* renamed from: id */
    private String f13560id;
    private String pic;
    private String restriction;
    private String title;
    private String url;

    public String getId() {
        return this.f13560id;
    }

    public String getPic() {
        return this.pic;
    }

    public String getRestriction() {
        return this.restriction;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public Object getXBannerUrl() {
        return this.url;
    }

    public void setId(String str) {
        this.f13560id = str;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public void setRestriction(String str) {
        this.restriction = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "Advertisment{id='" + this.f13560id + "', pic='" + this.pic + "', title='" + this.title + "', url='" + this.url + "'}";
    }
}
