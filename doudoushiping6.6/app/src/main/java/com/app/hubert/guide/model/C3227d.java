package com.app.hubert.guide.model;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.app.hubert.guide.model.HighLight;
import com.app.hubert.guide.p094b.C3206a;
import com.app.hubert.guide.p094b.C3208c;

/* renamed from: com.app.hubert.guide.model.d */
/* loaded from: classes2.dex */
public class C3227d implements HighLight {

    /* renamed from: a */
    private View f9667a;

    /* renamed from: b */
    private HighLight.Shape f9668b;

    /* renamed from: c */
    private int f9669c;

    /* renamed from: d */
    private int f9670d;

    /* renamed from: e */
    private C3224b f9671e;

    /* renamed from: f */
    private RectF f9672f;

    public C3227d(View view, HighLight.Shape shape, int i, int i2) {
        this.f9667a = view;
        this.f9668b = shape;
        this.f9669c = i;
        this.f9670d = i2;
    }

    /* renamed from: a */
    public void m61304a(C3224b bVar) {
        this.f9671e = bVar;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: a */
    public HighLight.Shape mo61306a() {
        return this.f9668b;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: c */
    public int mo61301c() {
        return this.f9669c;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: d */
    public C3224b mo61300d() {
        return this.f9671e;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: b */
    public float mo61303b() {
        View view = this.f9667a;
        if (view != null) {
            return Math.max(view.getWidth() / 2, this.f9667a.getHeight() / 2) + this.f9670d;
        }
        throw new IllegalArgumentException("the highlight view is null!");
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: a */
    public RectF mo61305a(View view) {
        if (this.f9667a != null) {
            if (this.f9672f == null) {
                this.f9672f = m61302b(view);
            } else {
                C3224b bVar = this.f9671e;
                if (bVar != null && bVar.f9661d) {
                    this.f9672f = m61302b(view);
                }
            }
            C3206a.m61407c(this.f9667a.getClass().getSimpleName() + "'s location:" + this.f9672f);
            return this.f9672f;
        }
        throw new IllegalArgumentException("the highlight view is null!");
    }

    /* renamed from: b */
    private RectF m61302b(View view) {
        RectF rectF = new RectF();
        Rect a = C3208c.m61395a(view, this.f9667a);
        rectF.left = a.left - this.f9670d;
        rectF.top = a.top - this.f9670d;
        rectF.right = a.right + this.f9670d;
        rectF.bottom = a.bottom + this.f9670d;
        return rectF;
    }
}
