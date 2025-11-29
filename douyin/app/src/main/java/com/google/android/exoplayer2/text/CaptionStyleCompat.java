package com.google.android.exoplayer2.text;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.b0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class CaptionStyleCompat {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 1;
    public static final CaptionStyleCompat m = new CaptionStyleCompat(-1, ViewCompat.t, 0, 0, -1, null);

    /* renamed from: a  reason: collision with root package name */
    public final int f5333a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5334b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5335c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5336d;
    public final int e;
    public final Typeface f;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EdgeType {
    }

    public CaptionStyleCompat(int i2, int i3, int i4, int i5, int i6, Typeface typeface) {
        this.f5333a = i2;
        this.f5334b = i3;
        this.f5335c = i4;
        this.f5336d = i5;
        this.e = i6;
        this.f = typeface;
    }

    @TargetApi(19)
    public static CaptionStyleCompat a(CaptioningManager.CaptionStyle captionStyle) {
        if (b0.f5637a >= 21) {
            return c(captionStyle);
        }
        return b(captionStyle);
    }

    @TargetApi(19)
    private static CaptionStyleCompat b(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @TargetApi(21)
    private static CaptionStyleCompat c(CaptioningManager.CaptionStyle captionStyle) {
        return new CaptionStyleCompat(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : m.f5333a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : m.f5334b, captionStyle.hasWindowColor() ? captionStyle.windowColor : m.f5335c, captionStyle.hasEdgeType() ? captionStyle.edgeType : m.f5336d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : m.e, captionStyle.getTypeface());
    }
}
