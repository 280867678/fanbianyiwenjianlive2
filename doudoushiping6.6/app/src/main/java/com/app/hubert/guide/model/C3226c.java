package com.app.hubert.guide.model;

import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import android.view.View;
import com.app.hubert.guide.model.HighLight;

/* renamed from: com.app.hubert.guide.model.c */
/* loaded from: classes2.dex */
public class C3226c implements HighLight {

    /* renamed from: a */
    private RectF f9663a;

    /* renamed from: b */
    private HighLight.Shape f9664b;

    /* renamed from: c */
    private int f9665c;

    /* renamed from: d */
    private C3224b f9666d;

    public C3226c(@AbstractC0208af RectF rectF, @AbstractC0208af HighLight.Shape shape, int i) {
        this.f9663a = rectF;
        this.f9664b = shape;
        this.f9665c = i;
    }

    /* renamed from: a */
    public void m61307a(C3224b bVar) {
        this.f9666d = bVar;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: a */
    public HighLight.Shape mo61306a() {
        return this.f9664b;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: a */
    public RectF mo61305a(View view) {
        return this.f9663a;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: b */
    public float mo61303b() {
        return Math.min(this.f9663a.width() / 2.0f, this.f9663a.height() / 2.0f);
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: c */
    public int mo61301c() {
        return this.f9665c;
    }

    @Override // com.app.hubert.guide.model.HighLight
    /* renamed from: d */
    public C3224b mo61300d() {
        return this.f9666d;
    }
}
