package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import android.util.Log;
import com.hex.wanshiwu.util.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo */
/* loaded from: classes2.dex */
public final class XiongMaoVideo {
    @NotNull
    public final String content;

    /* renamed from: id */
    public final int f31889id;
    @NotNull
    public final String img;
    @Nullable
    public final String tag;
    @NotNull
    public final String title;
    @NotNull
    public final String url;
    @NotNull
    public final XiongMaoUser user_detail;
    @Nullable
    public final String user_id;
    public int videoPage;

    public XiongMaoVideo(int i, @NotNull String title, @NotNull String content, @NotNull String img, @NotNull String url, @Nullable String str, @Nullable String str2, int i2, @NotNull XiongMaoUser user_detail) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(content, "content");
        Intrinsics.m3923c(img, "img");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(user_detail, "user_detail");
        this.f31889id = i;
        this.title = title;
        this.content = content;
        this.img = img;
        this.url = url;
        this.user_id = str;
        this.tag = str2;
        this.videoPage = i2;
        this.user_detail = user_detail;
    }

    public final int component1() {
        return this.f31889id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.content;
    }

    @NotNull
    public final String component4() {
        return this.img;
    }

    @NotNull
    public final String component5() {
        return this.url;
    }

    @Nullable
    public final String component6() {
        return this.user_id;
    }

    @Nullable
    public final String component7() {
        return this.tag;
    }

    public final int component8() {
        return this.videoPage;
    }

    @NotNull
    public final XiongMaoUser component9() {
        return this.user_detail;
    }

    @NotNull
    public final XiongMaoVideo copy(int i, @NotNull String title, @NotNull String content, @NotNull String img, @NotNull String url, @Nullable String str, @Nullable String str2, int i2, @NotNull XiongMaoUser user_detail) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(content, "content");
        Intrinsics.m3923c(img, "img");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(user_detail, "user_detail");
        return new XiongMaoVideo(i, title, content, img, url, str, str2, i2, user_detail);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoVideo)) {
            return false;
        }
        XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) obj;
        return this.f31889id == xiongMaoVideo.f31889id && Intrinsics.m3933a((Object) this.title, (Object) xiongMaoVideo.title) && Intrinsics.m3933a((Object) this.content, (Object) xiongMaoVideo.content) && Intrinsics.m3933a((Object) this.img, (Object) xiongMaoVideo.img) && Intrinsics.m3933a((Object) this.url, (Object) xiongMaoVideo.url) && Intrinsics.m3933a((Object) this.user_id, (Object) xiongMaoVideo.user_id) && Intrinsics.m3933a((Object) this.tag, (Object) xiongMaoVideo.tag) && this.videoPage == xiongMaoVideo.videoPage && Intrinsics.m3933a(this.user_detail, xiongMaoVideo.user_detail);
    }

    public final boolean getCanPlay() {
        return this.url.length() > 0;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getId() {
        return this.f31889id;
    }

    @NotNull
    public final String getImg() {
        return this.img;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final List<XiongMaoTag> getTags() {
        ArrayList arrayList = new ArrayList();
        try {
            Object a = GsonUtil.m14694a(this.tag, new XiongMaoTagsType().getType());
            Intrinsics.m3926b(a, "fromJson(tag, XiongMaoTagsType().type)");
            arrayList.addAll((Collection) a);
        } catch (Exception e) {
            Log.e(XiongMaoVideoKt.TAG, "xiong mao tag exception ", e);
        }
        return arrayList;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final XiongMaoUser getUser_detail() {
        return this.user_detail;
    }

    @Nullable
    public final String getUser_id() {
        return this.user_id;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31889id).hashCode();
        int hashCode3 = ((((((((hashCode * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + this.img.hashCode()) * 31) + this.url.hashCode()) * 31;
        String str = this.user_id;
        int i = 0;
        int hashCode4 = (hashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        if (str2 != null) {
            i = str2.hashCode();
        }
        hashCode2 = Integer.valueOf(this.videoPage).hashCode();
        return ((((hashCode4 + i) * 31) + hashCode2) * 31) + this.user_detail.hashCode();
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    @NotNull
    public String toString() {
        return "XiongMaoVideo(id=" + this.f31889id + ", title=" + this.title + ", content=" + this.content + ", img=" + this.img + ", url=" + this.url + ", user_id=" + ((Object) this.user_id) + ", tag=" + ((Object) this.tag) + ", videoPage=" + this.videoPage + ", user_detail=" + this.user_detail + ')';
    }

    public /* synthetic */ XiongMaoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, XiongMaoUser xiongMaoUser, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, str4, str5, str6, (i3 & 128) != 0 ? -1 : i2, xiongMaoUser);
    }
}
