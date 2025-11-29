package com.google.android.flexbox;

import android.view.View;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.flexbox.c */
/* loaded from: classes.dex */
public class C4649c {

    /* renamed from: e */
    int f17916e;

    /* renamed from: f */
    int f17917f;

    /* renamed from: g */
    int f17918g;

    /* renamed from: h */
    int f17919h;

    /* renamed from: i */
    int f17920i;

    /* renamed from: j */
    float f17921j;

    /* renamed from: k */
    float f17922k;

    /* renamed from: l */
    int f17923l;

    /* renamed from: m */
    int f17924m;

    /* renamed from: o */
    int f17926o;

    /* renamed from: p */
    int f17927p;

    /* renamed from: q */
    boolean f17928q;

    /* renamed from: r */
    boolean f17929r;

    /* renamed from: a */
    int f17912a = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: b */
    int f17913b = SubsamplingScaleImageView.TILE_SIZE_AUTO;

    /* renamed from: c */
    int f17914c = Integer.MIN_VALUE;

    /* renamed from: d */
    int f17915d = Integer.MIN_VALUE;

    /* renamed from: n */
    List<Integer> f17925n = new ArrayList();

    /* renamed from: a */
    public int m10586a() {
        return this.f17918g;
    }

    /* renamed from: b */
    public int m10585b() {
        return this.f17919h;
    }

    /* renamed from: c */
    public int m10584c() {
        return this.f17919h - this.f17920i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m10583d(View view, int i, int i2, int i3, int i4) {
        AbstractC4648b abstractC4648b = (AbstractC4648b) view.getLayoutParams();
        this.f17912a = Math.min(this.f17912a, (view.getLeft() - abstractC4648b.mo10595j()) - i);
        this.f17913b = Math.min(this.f17913b, (view.getTop() - abstractC4648b.mo10594m()) - i2);
        this.f17914c = Math.max(this.f17914c, view.getRight() + abstractC4648b.mo10590u() + i3);
        this.f17915d = Math.max(this.f17915d, view.getBottom() + abstractC4648b.mo10596i() + i4);
    }
}
