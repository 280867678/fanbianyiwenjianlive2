package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.text.Layout;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class Cue {

    /* renamed from: a */
    public static final float f16964a = Float.MIN_VALUE;

    /* renamed from: b */
    public static final int f16965b = Integer.MIN_VALUE;

    /* renamed from: c */
    public static final int f16966c = 0;

    /* renamed from: d */
    public static final int f16967d = 1;

    /* renamed from: e */
    public static final int f16968e = 2;

    /* renamed from: f */
    public static final int f16969f = 0;

    /* renamed from: g */
    public static final int f16970g = 1;

    /* renamed from: h */
    public static final int f16971h = 0;

    /* renamed from: i */
    public static final int f16972i = 1;

    /* renamed from: j */
    public static final int f16973j = 2;

    /* renamed from: k */
    public final CharSequence f16974k;

    /* renamed from: l */
    public final Layout.Alignment f16975l;

    /* renamed from: m */
    public final Bitmap f16976m;

    /* renamed from: n */
    public final float f16977n;

    /* renamed from: o */
    public final int f16978o;

    /* renamed from: p */
    public final int f16979p;

    /* renamed from: q */
    public final float f16980q;

    /* renamed from: r */
    public final int f16981r;

    /* renamed from: s */
    public final float f16982s;

    /* renamed from: t */
    public final float f16983t;

    /* renamed from: u */
    public final boolean f16984u;

    /* renamed from: v */
    public final int f16985v;

    /* renamed from: w */
    public final int f16986w;

    /* renamed from: x */
    public final float f16987x;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface AnchorType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LineType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TextSizeType {
    }

    public Cue(Bitmap bitmap, float f, int i, float f2, int i2, float f3, float f4) {
        this(null, null, bitmap, f2, 0, i2, f, i, Integer.MIN_VALUE, Float.MIN_VALUE, f3, f4, false, ViewCompat.f3799s);
    }

    public Cue(CharSequence charSequence) {
        this(charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        this(charSequence, alignment, f, i, i2, f2, i3, f3, false, (int) ViewCompat.f3799s);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, int i4, float f4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, i4, f4, f3, Float.MIN_VALUE, false, ViewCompat.f3799s);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, Integer.MIN_VALUE, Float.MIN_VALUE, f3, Float.MIN_VALUE, z, i4);
    }

    private Cue(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5) {
        this.f16974k = charSequence;
        this.f16975l = alignment;
        this.f16976m = bitmap;
        this.f16977n = f;
        this.f16978o = i;
        this.f16979p = i2;
        this.f16980q = f2;
        this.f16981r = i3;
        this.f16982s = f4;
        this.f16983t = f5;
        this.f16984u = z;
        this.f16985v = i5;
        this.f16986w = i4;
        this.f16987x = f3;
    }
}
