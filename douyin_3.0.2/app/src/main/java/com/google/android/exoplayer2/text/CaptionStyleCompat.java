package com.google.android.exoplayer2.text;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.C2493ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class CaptionStyleCompat {

    /* renamed from: a */
    public static final int f16951a = 0;

    /* renamed from: b */
    public static final int f16952b = 1;

    /* renamed from: c */
    public static final int f16953c = 2;

    /* renamed from: d */
    public static final int f16954d = 3;

    /* renamed from: e */
    public static final int f16955e = 4;

    /* renamed from: f */
    public static final int f16956f = 1;

    /* renamed from: g */
    public static final CaptionStyleCompat f16957g = new CaptionStyleCompat(-1, ViewCompat.f3799s, 0, 0, -1, null);

    /* renamed from: h */
    public final int f16958h;

    /* renamed from: i */
    public final int f16959i;

    /* renamed from: j */
    public final int f16960j;

    /* renamed from: k */
    public final int f16961k;

    /* renamed from: l */
    public final int f16962l;

    /* renamed from: m */
    public final Typeface f16963m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EdgeType {
    }

    @TargetApi(19)
    /* renamed from: a */
    public static CaptionStyleCompat m21325a(CaptioningManager.CaptionStyle captionStyle) {
        if (C2493ab.f18334a >= 21) {
            return m21323c(captionStyle);
        }
        return m21324b(captionStyle);
    }

    public CaptionStyleCompat(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f16958h = i;
        this.f16959i = i2;
        this.f16960j = i3;
        this.f16961k = i4;
        this.f16962l = i5;
        this.f16963m = typeface;
    }

    @TargetApi(19)
    /* renamed from: b */
    private static CaptionStyleCompat m21324b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @TargetApi(21)
    /* renamed from: c */
    private static CaptionStyleCompat m21323c(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f16957g.f16958h, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f16957g.f16959i, captionStyle.hasWindowColor() ? captionStyle.windowColor : f16957g.f16960j, captionStyle.hasEdgeType() ? captionStyle.edgeType : f16957g.f16961k, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f16957g.f16962l, captionStyle.getTypeface());
    }
}
