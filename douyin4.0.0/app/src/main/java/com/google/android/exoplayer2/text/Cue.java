package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.text.Layout;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class Cue {

    /* renamed from: a */
    public static final float f18990a = Float.MIN_VALUE;

    /* renamed from: b */
    public static final int f18991b = Integer.MIN_VALUE;

    /* renamed from: c */
    public static final int f18992c = 0;

    /* renamed from: d */
    public static final int f18993d = 1;

    /* renamed from: e */
    public static final int f18994e = 2;

    /* renamed from: f */
    public static final int f18995f = 0;

    /* renamed from: g */
    public static final int f18996g = 1;

    /* renamed from: h */
    public static final int f18997h = 0;

    /* renamed from: i */
    public static final int f18998i = 1;

    /* renamed from: j */
    public static final int f18999j = 2;

    /* renamed from: k */
    public final CharSequence f19000k;

    /* renamed from: l */
    public final Layout.Alignment f19001l;

    /* renamed from: m */
    public final Bitmap f19002m;

    /* renamed from: n */
    public final float f19003n;

    /* renamed from: o */
    public final int f19004o;

    /* renamed from: p */
    public final int f19005p;

    /* renamed from: q */
    public final float f19006q;

    /* renamed from: r */
    public final int f19007r;

    /* renamed from: s */
    public final float f19008s;

    /* renamed from: t */
    public final float f19009t;

    /* renamed from: u */
    public final boolean f19010u;

    /* renamed from: v */
    public final int f19011v;

    /* renamed from: w */
    public final int f19012w;

    /* renamed from: x */
    public final float f19013x;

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
        this(null, null, bitmap, f2, 0, i2, f, i, Integer.MIN_VALUE, Float.MIN_VALUE, f3, f4, false, ViewCompat.f5179s);
    }

    public Cue(CharSequence charSequence) {
        this(charSequence, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3) {
        this(charSequence, alignment, f, i, i2, f2, i3, f3, false, (int) ViewCompat.f5179s);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, int i4, float f4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, i4, f4, f3, Float.MIN_VALUE, false, ViewCompat.f5179s);
    }

    public Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4) {
        this(charSequence, alignment, null, f, i, i2, f2, i3, Integer.MIN_VALUE, Float.MIN_VALUE, f3, Float.MIN_VALUE, z, i4);
    }

    private Cue(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5) {
        this.f19000k = charSequence;
        this.f19001l = alignment;
        this.f19002m = bitmap;
        this.f19003n = f;
        this.f19004o = i;
        this.f19005p = i2;
        this.f19006q = f2;
        this.f19007r = i3;
        this.f19008s = f4;
        this.f19009t = f5;
        this.f19010u = z;
        this.f19011v = i5;
        this.f19012w = i4;
        this.f19013x = f3;
    }
}
