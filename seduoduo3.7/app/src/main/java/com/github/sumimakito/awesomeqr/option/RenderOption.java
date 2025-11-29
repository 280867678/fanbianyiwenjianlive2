package com.github.sumimakito.awesomeqr.option;

import com.github.sumimakito.awesomeqr.option.background.Background;
import com.github.sumimakito.awesomeqr.option.color.Color;
import com.github.sumimakito.awesomeqr.option.logo.Logo;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: RenderOption.kt */
/* loaded from: classes.dex */
public final class RenderOption {

    /* renamed from: f */
    public boolean f13206f;
    @Nullable

    /* renamed from: i */
    public Background f13209i;
    @Nullable

    /* renamed from: j */
    public Logo f13210j;
    @NotNull

    /* renamed from: a */
    public String f13201a = "Makes QR Codes Great Again.";

    /* renamed from: b */
    public int f13202b = IjkMediaCodecInfo.RANK_LAST_CHANCE;

    /* renamed from: c */
    public int f13203c = 30;

    /* renamed from: d */
    public boolean f13204d = true;

    /* renamed from: e */
    public float f13205e = 0.4f;
    @NotNull

    /* renamed from: g */
    public Color f13207g = new Color(false, 0, 0, 0, 15, null);
    @NotNull

    /* renamed from: h */
    public ErrorCorrectionLevel f13208h = ErrorCorrectionLevel.M;

    /* renamed from: a */
    public final void m31317a(@NotNull String str) {
        Intrinsics.m3921d(str, "<set-?>");
        this.f13201a = str;
    }

    /* renamed from: b */
    public final void m31315b(int i) {
        this.f13202b = i;
    }

    /* renamed from: c */
    public final boolean m31314c() {
        return this.f13204d;
    }

    @NotNull
    /* renamed from: d */
    public final Color m31313d() {
        return this.f13207g;
    }

    @NotNull
    /* renamed from: e */
    public final String m31312e() {
        return this.f13201a;
    }

    @NotNull
    /* renamed from: f */
    public final ErrorCorrectionLevel m31311f() {
        return this.f13208h;
    }

    @Nullable
    /* renamed from: g */
    public final Logo m31310g() {
        return this.f13210j;
    }

    /* renamed from: h */
    public final float m31309h() {
        return this.f13205e;
    }

    /* renamed from: i */
    public final boolean m31308i() {
        return this.f13206f;
    }

    /* renamed from: j */
    public final int m31307j() {
        return this.f13202b;
    }

    /* renamed from: a */
    public final void m31320a(int i) {
        this.f13203c = i;
    }

    /* renamed from: b */
    public final int m31316b() {
        return this.f13203c;
    }

    /* renamed from: a */
    public final void m31319a(@NotNull Color color) {
        Intrinsics.m3921d(color, "<set-?>");
        this.f13207g = color;
    }

    @Nullable
    /* renamed from: a */
    public final Background m31321a() {
        return this.f13209i;
    }

    /* renamed from: a */
    public final void m31318a(@Nullable Logo logo) {
        Logo logo2 = this.f13210j;
        if (logo2 != null) {
            if (logo2 != null) {
                logo2.m31286e();
            } else {
                Intrinsics.m3927b();
                throw null;
            }
        }
        this.f13210j = logo;
    }
}
