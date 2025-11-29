package com.jaren.lib.view;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: com.jaren.lib.view.c */
/* loaded from: classes2.dex */
public class LikeViewBuilder {

    /* renamed from: a */
    public final Context f26784a;

    /* renamed from: j */
    private Drawable f26793j;

    /* renamed from: k */
    private Drawable f26794k;

    /* renamed from: b */
    private int f26785b = LikeView.f26717b;

    /* renamed from: c */
    private int f26786c = LikeView.f26716a;

    /* renamed from: d */
    private float f26787d = 0.92f;

    /* renamed from: e */
    private float f26788e = 1.0f;

    /* renamed from: f */
    private float f26789f = 0.7f;

    /* renamed from: g */
    private float f26790g = 0.5f;

    /* renamed from: n */
    private float f26797n = 30.0f;

    /* renamed from: o */
    private int f26798o = 2000;

    /* renamed from: p */
    private int f26799p = 200;

    /* renamed from: l */
    private int[] f26795l = LikeView.f26721f;

    /* renamed from: m */
    private int f26796m = LikeView.f26718c;

    /* renamed from: h */
    private int f26791h = 6;

    /* renamed from: i */
    private int f26792i = 7;

    /* renamed from: q */
    private boolean f26800q = true;

    public LikeViewBuilder(Context context) {
        this.f26784a = context;
    }

    /* renamed from: a */
    public LikeViewBuilder m14581a(int i) {
        this.f26785b = i;
        return this;
    }

    /* renamed from: b */
    public LikeViewBuilder m14576b(int i) {
        this.f26786c = i;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m14582a(float f) {
        this.f26787d = f;
        return this;
    }

    /* renamed from: b */
    public LikeViewBuilder m14577b(float f) {
        this.f26788e = f;
        return this;
    }

    /* renamed from: c */
    public LikeViewBuilder m14574c(float f) {
        this.f26789f = f;
        return this;
    }

    /* renamed from: d */
    public LikeViewBuilder m14572d(float f) {
        this.f26790g = f;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m14580a(Drawable drawable) {
        this.f26793j = drawable;
        return this;
    }

    /* renamed from: b */
    public LikeViewBuilder m14575b(Drawable drawable) {
        this.f26794k = drawable;
        return this;
    }

    /* renamed from: e */
    public LikeViewBuilder m14570e(float f) {
        this.f26797n = f;
        return this;
    }

    /* renamed from: c */
    public LikeViewBuilder m14573c(int i) {
        this.f26798o = i;
        return this;
    }

    /* renamed from: d */
    public LikeViewBuilder m14571d(int i) {
        this.f26799p = i;
        return this;
    }

    /* renamed from: e */
    public LikeViewBuilder m14569e(int i) {
        this.f26791h = i;
        return this;
    }

    /* renamed from: f */
    public LikeViewBuilder m14568f(int i) {
        this.f26792i = i;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m14578a(int[] iArr) {
        this.f26795l = iArr;
        return this;
    }

    /* renamed from: g */
    public LikeViewBuilder m14567g(int i) {
        this.f26796m = i;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m14579a(boolean z) {
        this.f26800q = z;
        return this;
    }

    /* renamed from: a */
    public LikeView m14583a() {
        LikeView likeView = new LikeView(this.f26784a);
        likeView.setDefaultColor(this.f26785b);
        likeView.setCheckedColor(this.f26786c);
        likeView.setLrGroupCRatio(this.f26787d);
        likeView.setLrGroupBRatio(this.f26788e);
        likeView.setBGroupACRatio(this.f26789f);
        likeView.setTGroupBRatio(this.f26790g);
        likeView.setDefaultIcon(this.f26793j);
        likeView.setCheckedIcon(this.f26794k);
        likeView.setRadius(this.f26797n);
        likeView.setCycleTime(this.f26798o);
        likeView.setUnSelectCycleTime(this.f26799p);
        likeView.setDotColors(this.f26795l);
        likeView.setRingColor(this.f26796m);
        likeView.setInnerShapeScale(this.f26791h);
        likeView.setDotSizeScale(this.f26792i);
        likeView.setAllowRandomDotColor(this.f26800q);
        return likeView;
    }
}
