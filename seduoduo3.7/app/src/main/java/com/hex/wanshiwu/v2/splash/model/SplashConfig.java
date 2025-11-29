package com.hex.wanshiwu.v2.splash.model;

import com.google.gson.annotations.SerializedName;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* renamed from: com.hex.wanshiwu.v2.splash.model.SplashConfig */
/* loaded from: classes2.dex */
public class SplashConfig {
    @SerializedName("attach")

    /* renamed from: a */
    public String f32288a;
    @SerializedName("during")

    /* renamed from: b */
    public Integer f32289b;
    @SerializedName("href")

    /* renamed from: c */
    public String f32290c;
    @SerializedName(VUserManagerService.ATTR_ID)

    /* renamed from: d */
    public Long f32291d;
    @SerializedName("isimg")

    /* renamed from: e */
    public Boolean f32292e;
    @SerializedName("isvideo")

    /* renamed from: f */
    public Boolean f32293f;
    @SerializedName("status")

    /* renamed from: g */
    public int f32294g;
    @SerializedName(NiDongDeListActivity.TITLE)

    /* renamed from: h */
    public String f32295h;
    @SerializedName("videocover")

    /* renamed from: i */
    public Long f32296i;

    /* renamed from: a */
    public String m8933a() {
        return this.f32288a;
    }

    /* renamed from: b */
    public Integer m8932b() {
        return this.f32289b;
    }

    /* renamed from: c */
    public String m8931c() {
        return this.f32290c;
    }

    /* renamed from: d */
    public int m8930d() {
        return this.f32294g;
    }

    public String toString() {
        return "SplashConfig{mAttach='" + this.f32288a + "', mDuring=" + this.f32289b + ", mHref='" + this.f32290c + "', mId=" + this.f32291d + ", mIsimg=" + this.f32292e + ", mIsvideo=" + this.f32293f + ", mStatus=" + this.f32294g + ", mTitle='" + this.f32295h + "', mVideocover=" + this.f32296i + '}';
    }
}
