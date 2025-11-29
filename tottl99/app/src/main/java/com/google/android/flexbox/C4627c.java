package com.google.android.flexbox;

import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.flexbox.c */
/* loaded from: classes.dex */
public class C4627c {

    /* renamed from: e */
    int f17903e;

    /* renamed from: f */
    int f17904f;

    /* renamed from: g */
    int f17905g;

    /* renamed from: h */
    int f17906h;

    /* renamed from: i */
    int f17907i;

    /* renamed from: j */
    float f17908j;

    /* renamed from: k */
    float f17909k;

    /* renamed from: l */
    int f17910l;

    /* renamed from: m */
    int f17911m;

    /* renamed from: o */
    int f17913o;

    /* renamed from: p */
    int f17914p;

    /* renamed from: q */
    boolean f17915q;

    /* renamed from: r */
    boolean f17916r;

    /* renamed from: a */
    int f17899a = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: b */
    int f17900b = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: c */
    int f17901c = Integer.MIN_VALUE;

    /* renamed from: d */
    int f17902d = Integer.MIN_VALUE;

    /* renamed from: n */
    List<Integer> f17912n = new ArrayList();

    /* renamed from: a */
    public int mo16086a() {
        return this.f17905g;
    }

    /* renamed from: b */
    public int mo16087b() {
        return this.f17906h;
    }

    /* renamed from: c */
    public int mo16088c() {
        return this.f17906h - this.f17907i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo16089d(View view, int i, int i2, int i3, int i4) {
        AbstractC4626b abstractC4626b = (AbstractC4626b) view.getLayoutParams();
        this.f17899a = Math.min(this.f17899a, (view.getLeft() - abstractC4626b.mo16046j()) - i);
        this.f17900b = Math.min(this.f17900b, (view.getTop() - abstractC4626b.mo16047m()) - i2);
        this.f17901c = Math.max(this.f17901c, view.getRight() + abstractC4626b.mo16051u() + i3);
        this.f17902d = Math.max(this.f17902d, view.getBottom() + abstractC4626b.mo16045i() + i4);
    }
}
