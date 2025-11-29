package com.google.android.flexbox;

import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.flexbox.c */
/* loaded from: classes.dex */
public class C4722c {

    /* renamed from: e */
    int f18089e;

    /* renamed from: f */
    int f18090f;

    /* renamed from: g */
    int f18091g;

    /* renamed from: h */
    int f18092h;

    /* renamed from: i */
    int f18093i;

    /* renamed from: j */
    float f18094j;

    /* renamed from: k */
    float f18095k;

    /* renamed from: l */
    int f18096l;

    /* renamed from: m */
    int f18097m;

    /* renamed from: o */
    int f18099o;

    /* renamed from: p */
    int f18100p;

    /* renamed from: q */
    boolean f18101q;

    /* renamed from: r */
    boolean f18102r;

    /* renamed from: a */
    int f18085a = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: b */
    int f18086b = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: c */
    int f18087c = Integer.MIN_VALUE;

    /* renamed from: d */
    int f18088d = Integer.MIN_VALUE;

    /* renamed from: n */
    List<Integer> f18098n = new ArrayList();

    /* renamed from: a */
    public int m11496a() {
        return this.f18091g;
    }

    /* renamed from: b */
    public int m11495b() {
        return this.f18092h;
    }

    /* renamed from: c */
    public int m11494c() {
        return this.f18092h - this.f18093i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m11493d(View view, int i, int i2, int i3, int i4) {
        AbstractC4721b abstractC4721b = (AbstractC4721b) view.getLayoutParams();
        this.f18085a = Math.min(this.f18085a, (view.getLeft() - abstractC4721b.mo11505j()) - i);
        this.f18086b = Math.min(this.f18086b, (view.getTop() - abstractC4721b.mo11504l()) - i2);
        this.f18087c = Math.max(this.f18087c, view.getRight() + abstractC4721b.mo11500u() + i3);
        this.f18088d = Math.max(this.f18088d, view.getBottom() + abstractC4721b.mo11506i() + i4);
    }
}
