package com.google.android.material.p230i;

import com.google.android.material.internal.Experimental;

@Experimental("The shapes API is currently experimental and subject to change")
/* renamed from: com.google.android.material.i.h */
/* loaded from: classes.dex */
public class ShapePathModel {

    /* renamed from: a */
    private static final CornerTreatment f24378a = new CornerTreatment();

    /* renamed from: b */
    private static final EdgeTreatment f24379b = new EdgeTreatment();

    /* renamed from: c */
    private CornerTreatment f24380c;

    /* renamed from: d */
    private CornerTreatment f24381d;

    /* renamed from: e */
    private CornerTreatment f24382e;

    /* renamed from: f */
    private CornerTreatment f24383f;

    /* renamed from: g */
    private EdgeTreatment f24384g;

    /* renamed from: h */
    private EdgeTreatment f24385h;

    /* renamed from: i */
    private EdgeTreatment f24386i;

    /* renamed from: j */
    private EdgeTreatment f24387j;

    public ShapePathModel() {
        CornerTreatment aVar = f24378a;
        this.f24380c = aVar;
        this.f24381d = aVar;
        this.f24382e = aVar;
        this.f24383f = aVar;
        EdgeTreatment cVar = f24379b;
        this.f24384g = cVar;
        this.f24385h = cVar;
        this.f24386i = cVar;
        this.f24387j = cVar;
    }

    /* renamed from: a */
    public void m17377a(CornerTreatment aVar) {
        this.f24380c = aVar;
        this.f24381d = aVar;
        this.f24382e = aVar;
        this.f24383f = aVar;
    }

    /* renamed from: a */
    public void m17375a(EdgeTreatment cVar) {
        this.f24387j = cVar;
        this.f24384g = cVar;
        this.f24385h = cVar;
        this.f24386i = cVar;
    }

    /* renamed from: a */
    public void m17376a(CornerTreatment aVar, CornerTreatment aVar2, CornerTreatment aVar3, CornerTreatment aVar4) {
        this.f24380c = aVar;
        this.f24381d = aVar2;
        this.f24382e = aVar3;
        this.f24383f = aVar4;
    }

    /* renamed from: a */
    public void m17374a(EdgeTreatment cVar, EdgeTreatment cVar2, EdgeTreatment cVar3, EdgeTreatment cVar4) {
        this.f24387j = cVar;
        this.f24384g = cVar2;
        this.f24385h = cVar3;
        this.f24386i = cVar4;
    }

    /* renamed from: a */
    public CornerTreatment m17378a() {
        return this.f24380c;
    }

    /* renamed from: b */
    public void m17372b(CornerTreatment aVar) {
        this.f24380c = aVar;
    }

    /* renamed from: b */
    public CornerTreatment m17373b() {
        return this.f24381d;
    }

    /* renamed from: c */
    public void m17369c(CornerTreatment aVar) {
        this.f24381d = aVar;
    }

    /* renamed from: c */
    public CornerTreatment m17370c() {
        return this.f24382e;
    }

    /* renamed from: d */
    public void m17366d(CornerTreatment aVar) {
        this.f24382e = aVar;
    }

    /* renamed from: d */
    public CornerTreatment m17367d() {
        return this.f24383f;
    }

    /* renamed from: e */
    public void m17363e(CornerTreatment aVar) {
        this.f24383f = aVar;
    }

    /* renamed from: e */
    public EdgeTreatment m17364e() {
        return this.f24384g;
    }

    /* renamed from: b */
    public void m17371b(EdgeTreatment cVar) {
        this.f24384g = cVar;
    }

    /* renamed from: f */
    public EdgeTreatment m17361f() {
        return this.f24385h;
    }

    /* renamed from: c */
    public void m17368c(EdgeTreatment cVar) {
        this.f24385h = cVar;
    }

    /* renamed from: g */
    public EdgeTreatment m17360g() {
        return this.f24386i;
    }

    /* renamed from: d */
    public void m17365d(EdgeTreatment cVar) {
        this.f24386i = cVar;
    }

    /* renamed from: h */
    public EdgeTreatment m17359h() {
        return this.f24387j;
    }

    /* renamed from: e */
    public void m17362e(EdgeTreatment cVar) {
        this.f24387j = cVar;
    }
}
