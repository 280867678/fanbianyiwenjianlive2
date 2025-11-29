package com.seven.movie.smallweb.mvp.model.entity;

import com.common.use.util.StringUtils;

/* loaded from: classes4.dex */
public class PromotionGamep {
    private int brandId;
    private String description;

    /* renamed from: id */
    private int f2794id;
    private String logoUrl;
    private String name;
    private String promotionUrl;
    private String rate;

    public int getBrandId() {
        return this.brandId;
    }

    public void setBrandId(int i) {
        this.brandId = i;
    }

    public String getDescription() {
        return StringUtils.emptyString(this.description);
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public int getId() {
        return this.f2794id;
    }

    public void setId(int i) {
        this.f2794id = i;
    }

    public String getLogoUrl() {
        return StringUtils.emptyString(this.logoUrl);
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public String getName() {
        return StringUtils.emptyString(this.name);
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPromotionUrl() {
        return this.promotionUrl;
    }

    public void setPromotionUrl(String str) {
        this.promotionUrl = str;
    }

    public String getRate() {
        return StringUtils.emptyString(this.rate);
    }

    public void setRate(String str) {
        this.rate = str;
    }
}
