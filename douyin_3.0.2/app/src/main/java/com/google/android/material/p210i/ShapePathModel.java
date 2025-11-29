package com.google.android.material.p210i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.h */
/* loaded from: classes.dex */
public class ShapePathModel {

    /* renamed from: a */
    private static final CornerTreatment f22352a = new CornerTreatment();

    /* renamed from: b */
    private static final EdgeTreatment f22353b = new EdgeTreatment();

    /* renamed from: c */
    private CornerTreatment f22354c;

    /* renamed from: d */
    private CornerTreatment f22355d;

    /* renamed from: e */
    private CornerTreatment f22356e;

    /* renamed from: f */
    private CornerTreatment f22357f;

    /* renamed from: g */
    private EdgeTreatment f22358g;

    /* renamed from: h */
    private EdgeTreatment f22359h;

    /* renamed from: i */
    private EdgeTreatment f22360i;

    /* renamed from: j */
    private EdgeTreatment f22361j;

    public ShapePathModel() {
        CornerTreatment aVar = f22352a;
        this.f22354c = aVar;
        this.f22355d = aVar;
        this.f22356e = aVar;
        this.f22357f = aVar;
        EdgeTreatment cVar = f22353b;
        this.f22358g = cVar;
        this.f22359h = cVar;
        this.f22360i = cVar;
        this.f22361j = cVar;
    }

    /* renamed from: a */
    public void m14792a(CornerTreatment aVar) {
        this.f22354c = aVar;
        this.f22355d = aVar;
        this.f22356e = aVar;
        this.f22357f = aVar;
    }

    /* renamed from: a */
    public void m14790a(EdgeTreatment cVar) {
        this.f22361j = cVar;
        this.f22358g = cVar;
        this.f22359h = cVar;
        this.f22360i = cVar;
    }

    /* renamed from: a */
    public void m14791a(CornerTreatment aVar, CornerTreatment aVar2, CornerTreatment aVar3, CornerTreatment aVar4) {
        this.f22354c = aVar;
        this.f22355d = aVar2;
        this.f22356e = aVar3;
        this.f22357f = aVar4;
    }

    /* renamed from: a */
    public void m14789a(EdgeTreatment cVar, EdgeTreatment cVar2, EdgeTreatment cVar3, EdgeTreatment cVar4) {
        this.f22361j = cVar;
        this.f22358g = cVar2;
        this.f22359h = cVar3;
        this.f22360i = cVar4;
    }

    /* renamed from: a */
    public CornerTreatment m14793a() {
        return this.f22354c;
    }

    /* renamed from: b */
    public void m14787b(CornerTreatment aVar) {
        this.f22354c = aVar;
    }

    /* renamed from: b */
    public CornerTreatment m14788b() {
        return this.f22355d;
    }

    /* renamed from: c */
    public void m14784c(CornerTreatment aVar) {
        this.f22355d = aVar;
    }

    /* renamed from: c */
    public CornerTreatment m14785c() {
        return this.f22356e;
    }

    /* renamed from: d */
    public void m14781d(CornerTreatment aVar) {
        this.f22356e = aVar;
    }

    /* renamed from: d */
    public CornerTreatment m14782d() {
        return this.f22357f;
    }

    /* renamed from: e */
    public void m14778e(CornerTreatment aVar) {
        this.f22357f = aVar;
    }

    /* renamed from: e */
    public EdgeTreatment m14779e() {
        return this.f22358g;
    }

    /* renamed from: b */
    public void m14786b(EdgeTreatment cVar) {
        this.f22358g = cVar;
    }

    /* renamed from: f */
    public EdgeTreatment m14776f() {
        return this.f22359h;
    }

    /* renamed from: c */
    public void m14783c(EdgeTreatment cVar) {
        this.f22359h = cVar;
    }

    /* renamed from: g */
    public EdgeTreatment m14775g() {
        return this.f22360i;
    }

    /* renamed from: d */
    public void m14780d(EdgeTreatment cVar) {
        this.f22360i = cVar;
    }

    /* renamed from: h */
    public EdgeTreatment m14774h() {
        return this.f22361j;
    }

    /* renamed from: e */
    public void m14777e(EdgeTreatment cVar) {
        this.f22361j = cVar;
    }
}
