package com.google.android.exoplayer2.text;

import android.annotation.TargetApi;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.util.C6812ad;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.text.a */
/* loaded from: classes4.dex */
public final class C6595a {

    /* renamed from: a */
    public static final int f21094a = 0;

    /* renamed from: b */
    public static final int f21095b = 1;

    /* renamed from: c */
    public static final int f21096c = 2;

    /* renamed from: d */
    public static final int f21097d = 3;

    /* renamed from: e */
    public static final int f21098e = 4;

    /* renamed from: f */
    public static final int f21099f = 1;

    /* renamed from: g */
    public static final C6595a f21100g = new C6595a(-1, -16777216, 0, 0, -1, null);

    /* renamed from: h */
    public final int f21101h;

    /* renamed from: i */
    public final int f21102i;

    /* renamed from: j */
    public final int f21103j;

    /* renamed from: k */
    public final int f21104k;

    /* renamed from: l */
    public final int f21105l;

    /* renamed from: m */
    public final Typeface f21106m;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.a$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6596a {
    }

    @TargetApi(19)
    /* renamed from: a */
    public static C6595a m48748a(CaptioningManager.CaptionStyle captionStyle) {
        if (C6812ad.f22479a >= 21) {
            return m48746c(captionStyle);
        }
        return m48747b(captionStyle);
    }

    public C6595a(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.f21101h = i;
        this.f21102i = i2;
        this.f21103j = i3;
        this.f21104k = i4;
        this.f21105l = i5;
        this.f21106m = typeface;
    }

    @TargetApi(19)
    /* renamed from: b */
    private static C6595a m48747b(CaptioningManager.CaptionStyle captionStyle) {
        return new C6595a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    @TargetApi(21)
    /* renamed from: c */
    private static C6595a m48746c(CaptioningManager.CaptionStyle captionStyle) {
        return new C6595a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f21100g.f21101h, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f21100g.f21102i, captionStyle.hasWindowColor() ? captionStyle.windowColor : f21100g.f21103j, captionStyle.hasEdgeType() ? captionStyle.edgeType : f21100g.f21104k, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f21100g.f21105l, captionStyle.getTypeface());
    }
}
