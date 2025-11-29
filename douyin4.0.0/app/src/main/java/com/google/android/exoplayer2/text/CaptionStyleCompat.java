package com.google.android.exoplayer2.text;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.C2855ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class CaptionStyleCompat {

    /* renamed from: a */
    public static final int f18977a = 0;

    /* renamed from: b */
    public static final int f18978b = 1;

    /* renamed from: c */
    public static final int f18979c = 2;

    /* renamed from: d */
    public static final int f18980d = 3;

    /* renamed from: e */
    public static final int f18981e = 4;

    /* renamed from: f */
    public static final int f18982f = 1;

    /* renamed from: g */
    public static final CaptionStyleCompat f18983g = new CaptionStyleCompat(-1, ViewCompat.f5179s, 0, 0, -1, null);

    /* renamed from: h */
    public final int f18984h;

    /* renamed from: i */
    public final int f18985i;

    /* renamed from: j */
    public final int f18986j;

    /* renamed from: k */
    public final int f18987k;

    /* renamed from: l */
    public final int f18988l;

    /* renamed from: m */
    public final Typeface f18989m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EdgeType {
    }

    @TargetApi(19)
    /* renamed from: a */
    public static CaptionStyleCompat m23910a(CaptioningManager.CaptionStyle captionStyle) {
        if (C2855ab.f20360a >= 21) {
            return m23908c(captionStyle);
        }
        return m23909b(captionStyle);
    }

    public CaptionStyleCompat(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f18984h = i;
        this.f18985i = i2;
        this.f18986j = i3;
        this.f18987k = i4;
        this.f18988l = i5;
        this.f18989m = typeface;
    }

    @TargetApi(19)
    /* renamed from: b */
    private static CaptionStyleCompat m23909b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @TargetApi(21)
    /* renamed from: c */
    private static CaptionStyleCompat m23908c(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f18983g.f18984h, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f18983g.f18985i, captionStyle.hasWindowColor() ? captionStyle.windowColor : f18983g.f18986j, captionStyle.hasEdgeType() ? captionStyle.edgeType : f18983g.f18987k, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f18983g.f18988l, captionStyle.getTypeface());
    }
}
