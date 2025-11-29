package com.p051ms.banner.holder;

/* renamed from: com.ms.banner.holder.BannerData */
/* loaded from: classes8.dex */
public class BannerData<T> {
    private String bannerUrl;
    private T data;
    private int placeholderResId;
    private String title;

    public int getPlaceholderResId() {
        return this.placeholderResId;
    }

    public void setPlaceholderResId(int i) {
        this.placeholderResId = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }
}
