package com.google.android.exoplayer2.p338ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.ui.CaptionStyleCompat */
/* loaded from: classes.dex */
public final class CaptionStyleCompat {

    /* renamed from: a */
    public static final CaptionStyleCompat f18687a = new CaptionStyleCompat(-1, WebView.NIGHT_MODE_COLOR, 0, 0, -1, null);

    /* renamed from: b */
    public final int f18688b;

    /* renamed from: c */
    public final int f18689c;

    /* renamed from: d */
    public final int f18690d;

    /* renamed from: e */
    public final int f18691e;

    /* renamed from: f */
    public final int f18692f;
    @Nullable

    /* renamed from: g */
    public final Typeface f18693g;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.CaptionStyleCompat$EdgeType */
    /* loaded from: classes.dex */
    public @interface EdgeType {
    }

    public CaptionStyleCompat(int i, int i2, int i3, int i4, int i5, @Nullable Typeface typeface) {
        this.f18688b = i;
        this.f18689c = i2;
        this.f18690d = i3;
        this.f18691e = i4;
        this.f18692f = i5;
        this.f18693g = typeface;
    }

    /* renamed from: a */
    public static CaptionStyleCompat m26420a(CaptioningManager.CaptionStyle captionStyle) {
        if (Util.f19577a >= 21) {
            return m26418c(captionStyle);
        }
        return m26419b(captionStyle);
    }

    /* renamed from: b */
    public static CaptionStyleCompat m26419b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* renamed from: c */
    public static CaptionStyleCompat m26418c(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f18687a.f18688b, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f18687a.f18689c, captionStyle.hasWindowColor() ? captionStyle.windowColor : f18687a.f18690d, captionStyle.hasEdgeType() ? captionStyle.edgeType : f18687a.f18691e, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f18687a.f18692f, captionStyle.getTypeface());
    }
}
