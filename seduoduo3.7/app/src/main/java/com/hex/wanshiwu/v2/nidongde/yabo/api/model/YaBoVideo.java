package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideo */
/* loaded from: classes2.dex */
public final class YaBoVideo {
    @NotNull
    public final String apiDomainName;

    /* renamed from: id */
    public final int f32001id;
    @NotNull
    public final String image;
    @NotNull
    public final String image_IV;
    @NotNull
    public final String image_key;
    @NotNull
    public final String tag;
    @NotNull
    public final String title;
    @NotNull
    public final String url;

    public YaBoVideo(int i, @NotNull String title, @NotNull String url, @NotNull String image, @NotNull String apiDomainName, @NotNull String image_key, @NotNull String image_IV, @NotNull String tag) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(apiDomainName, "apiDomainName");
        Intrinsics.m3923c(image_key, "image_key");
        Intrinsics.m3923c(image_IV, "image_IV");
        Intrinsics.m3923c(tag, "tag");
        this.f32001id = i;
        this.title = title;
        this.url = url;
        this.image = image;
        this.apiDomainName = apiDomainName;
        this.image_key = image_key;
        this.image_IV = image_IV;
        this.tag = tag;
    }

    public final int component1() {
        return this.f32001id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.url;
    }

    @NotNull
    public final String component4() {
        return this.image;
    }

    @NotNull
    public final String component5() {
        return this.apiDomainName;
    }

    @NotNull
    public final String component6() {
        return this.image_key;
    }

    @NotNull
    public final String component7() {
        return this.image_IV;
    }

    @NotNull
    public final String component8() {
        return this.tag;
    }

    @NotNull
    public final YaBoVideo copy(int i, @NotNull String title, @NotNull String url, @NotNull String image, @NotNull String apiDomainName, @NotNull String image_key, @NotNull String image_IV, @NotNull String tag) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(apiDomainName, "apiDomainName");
        Intrinsics.m3923c(image_key, "image_key");
        Intrinsics.m3923c(image_IV, "image_IV");
        Intrinsics.m3923c(tag, "tag");
        return new YaBoVideo(i, title, url, image, apiDomainName, image_key, image_IV, tag);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoVideo)) {
            return false;
        }
        YaBoVideo yaBoVideo = (YaBoVideo) obj;
        return this.f32001id == yaBoVideo.f32001id && Intrinsics.m3933a((Object) this.title, (Object) yaBoVideo.title) && Intrinsics.m3933a((Object) this.url, (Object) yaBoVideo.url) && Intrinsics.m3933a((Object) this.image, (Object) yaBoVideo.image) && Intrinsics.m3933a((Object) this.apiDomainName, (Object) yaBoVideo.apiDomainName) && Intrinsics.m3933a((Object) this.image_key, (Object) yaBoVideo.image_key) && Intrinsics.m3933a((Object) this.image_IV, (Object) yaBoVideo.image_IV) && Intrinsics.m3933a((Object) this.tag, (Object) yaBoVideo.tag);
    }

    @NotNull
    public final String fetchYaBoImg() {
        return "YABOYULE:" + this.image + '@' + this.image_key + '@' + this.image_IV;
    }

    @NotNull
    public final String getApiDomainName() {
        return this.apiDomainName;
    }

    public final int getId() {
        return this.f32001id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getImage_IV() {
        return this.image_IV;
    }

    @NotNull
    public final String getImage_key() {
        return this.image_key;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32001id).hashCode();
        return (((((((((((((hashCode * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.image.hashCode()) * 31) + this.apiDomainName.hashCode()) * 31) + this.image_key.hashCode()) * 31) + this.image_IV.hashCode()) * 31) + this.tag.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoVideo(id=" + this.f32001id + ", title=" + this.title + ", url=" + this.url + ", image=" + this.image + ", apiDomainName=" + this.apiDomainName + ", image_key=" + this.image_key + ", image_IV=" + this.image_IV + ", tag=" + this.tag + ')';
    }
}
