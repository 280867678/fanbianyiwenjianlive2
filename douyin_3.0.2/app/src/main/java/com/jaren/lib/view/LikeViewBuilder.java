package com.jaren.lib.view;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: com.jaren.lib.view.c */
/* loaded from: classes.dex */
public class LikeViewBuilder {

    /* renamed from: a */
    public final Context f24600a;

    /* renamed from: j */
    private Drawable f24609j;

    /* renamed from: k */
    private Drawable f24610k;

    /* renamed from: b */
    private int f24601b = LikeView.f24533b;

    /* renamed from: c */
    private int f24602c = LikeView.f24532a;

    /* renamed from: d */
    private float f24603d = 0.92f;

    /* renamed from: e */
    private float f24604e = 1.0f;

    /* renamed from: f */
    private float f24605f = 0.7f;

    /* renamed from: g */
    private float f24606g = 0.5f;

    /* renamed from: n */
    private float f24613n = 30.0f;

    /* renamed from: o */
    private int f24614o = 2000;

    /* renamed from: p */
    private int f24615p = 200;

    /* renamed from: l */
    private int[] f24611l = LikeView.f24537f;

    /* renamed from: m */
    private int f24612m = LikeView.f24534c;

    /* renamed from: h */
    private int f24607h = 6;

    /* renamed from: i */
    private int f24608i = 7;

    /* renamed from: q */
    private boolean f24616q = true;

    public LikeViewBuilder(Context context) {
        this.f24600a = context;
    }

    /* renamed from: a */
    public LikeViewBuilder m12205a(int i) {
        this.f24601b = i;
        return this;
    }

    /* renamed from: b */
    public LikeViewBuilder m12200b(int i) {
        this.f24602c = i;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m12206a(float f) {
        this.f24603d = f;
        return this;
    }

    /* renamed from: b */
    public LikeViewBuilder m12201b(float f) {
        this.f24604e = f;
        return this;
    }

    /* renamed from: c */
    public LikeViewBuilder m12198c(float f) {
        this.f24605f = f;
        return this;
    }

    /* renamed from: d */
    public LikeViewBuilder m12196d(float f) {
        this.f24606g = f;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m12204a(Drawable drawable) {
        this.f24609j = drawable;
        return this;
    }

    /* renamed from: b */
    public LikeViewBuilder m12199b(Drawable drawable) {
        this.f24610k = drawable;
        return this;
    }

    /* renamed from: e */
    public LikeViewBuilder m12194e(float f) {
        this.f24613n = f;
        return this;
    }

    /* renamed from: c */
    public LikeViewBuilder m12197c(int i) {
        this.f24614o = i;
        return this;
    }

    /* renamed from: d */
    public LikeViewBuilder m12195d(int i) {
        this.f24615p = i;
        return this;
    }

    /* renamed from: e */
    public LikeViewBuilder m12193e(int i) {
        this.f24607h = i;
        return this;
    }

    /* renamed from: f */
    public LikeViewBuilder m12192f(int i) {
        this.f24608i = i;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m12202a(int[] iArr) {
        this.f24611l = iArr;
        return this;
    }

    /* renamed from: g */
    public LikeViewBuilder m12191g(int i) {
        this.f24612m = i;
        return this;
    }

    /* renamed from: a */
    public LikeViewBuilder m12203a(boolean z) {
        this.f24616q = z;
        return this;
    }

    /* renamed from: a */
    public LikeView m12207a() {
        LikeView likeView = new LikeView(this.f24600a);
        likeView.setDefaultColor(this.f24601b);
        likeView.setCheckedColor(this.f24602c);
        likeView.setLrGroupCRatio(this.f24603d);
        likeView.setLrGroupBRatio(this.f24604e);
        likeView.setBGroupACRatio(this.f24605f);
        likeView.setTGroupBRatio(this.f24606g);
        likeView.setDefaultIcon(this.f24609j);
        likeView.setCheckedIcon(this.f24610k);
        likeView.setRadius(this.f24613n);
        likeView.setCycleTime(this.f24614o);
        likeView.setUnSelectCycleTime(this.f24615p);
        likeView.setDotColors(this.f24611l);
        likeView.setRingColor(this.f24612m);
        likeView.setInnerShapeScale(this.f24607h);
        likeView.setDotSizeScale(this.f24608i);
        likeView.setAllowRandomDotColor(this.f24616q);
        return likeView;
    }
}
