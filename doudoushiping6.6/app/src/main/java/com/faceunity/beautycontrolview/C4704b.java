package com.faceunity.beautycontrolview;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.faceunity.beautycontrolview.b */
/* loaded from: classes4.dex */
public class C4704b {

    /* renamed from: a */
    private static final String f13719a = "b";

    /* renamed from: b */
    private static final String f13720b = "FaceBeautyFilterLevel_";

    /* renamed from: v */
    private static C4704b f13721v;

    /* renamed from: c */
    private float f13722c = 1.0f;

    /* renamed from: d */
    private float f13723d = 0.0f;

    /* renamed from: e */
    private float f13724e = 0.7f;

    /* renamed from: f */
    private float f13725f = 0.5f;

    /* renamed from: g */
    private float f13726g = 0.5f;

    /* renamed from: h */
    private float f13727h = 1000.7f;

    /* renamed from: i */
    private float f13728i = 1000.7f;

    /* renamed from: j */
    private float f13729j = 1.0f;

    /* renamed from: k */
    private float f13730k = 3.0f;

    /* renamed from: l */
    private float f13731l = 1.0f;

    /* renamed from: m */
    private float f13732m = 0.4f;

    /* renamed from: n */
    private float f13733n = 0.4f;

    /* renamed from: o */
    private float f13734o = 0.4f;

    /* renamed from: p */
    private float f13735p = 0.4f;

    /* renamed from: q */
    private float f13736q = 0.3f;

    /* renamed from: r */
    private float f13737r = 0.3f;

    /* renamed from: s */
    private float f13738s = 0.5f;

    /* renamed from: t */
    private float f13739t = 0.4f;

    /* renamed from: u */
    private Map<String, Float> f13740u = new HashMap();

    /* renamed from: a */
    public static C4704b m55080a() {
        if (f13721v == null) {
            f13721v = new C4704b();
        }
        return f13721v;
    }

    private C4704b() {
    }

    /* renamed from: a */
    public float m55078a(String str) {
        Map<String, Float> map = this.f13740u;
        Float f = map.get(f13720b + str);
        if (f == null) {
            return 1.0f;
        }
        return f.floatValue();
    }

    /* renamed from: a */
    public void m55077a(String str, float f) {
        Map<String, Float> map = this.f13740u;
        map.put(f13720b + str, Float.valueOf(f));
    }

    /* renamed from: b */
    public float m55076b() {
        return this.f13722c;
    }

    /* renamed from: a */
    public void m55079a(float f) {
        this.f13722c = f;
    }

    /* renamed from: c */
    public float m55074c() {
        return this.f13724e;
    }

    /* renamed from: b */
    public void m55075b(float f) {
        this.f13724e = f;
    }

    /* renamed from: d */
    public float m55072d() {
        return this.f13723d;
    }

    /* renamed from: c */
    public void m55073c(float f) {
        this.f13723d = f;
    }

    /* renamed from: e */
    public float m55070e() {
        return this.f13725f;
    }

    /* renamed from: d */
    public void m55071d(float f) {
        this.f13725f = f;
    }

    /* renamed from: f */
    public float m55068f() {
        return this.f13726g;
    }

    /* renamed from: e */
    public void m55069e(float f) {
        this.f13726g = f;
    }

    /* renamed from: g */
    public float m55066g() {
        return this.f13727h;
    }

    /* renamed from: f */
    public void m55067f(float f) {
        this.f13727h = f;
    }

    /* renamed from: h */
    public float m55064h() {
        return this.f13728i;
    }

    /* renamed from: g */
    public void m55065g(float f) {
        this.f13728i = f;
    }

    /* renamed from: i */
    public float m55062i() {
        return this.f13729j;
    }

    /* renamed from: h */
    public void m55063h(float f) {
        this.f13729j = f;
    }

    /* renamed from: j */
    public float m55060j() {
        return this.f13730k;
    }

    /* renamed from: i */
    public void m55061i(float f) {
        this.f13730k = f;
    }

    /* renamed from: k */
    public float m55058k() {
        return this.f13731l;
    }

    /* renamed from: j */
    public void m55059j(float f) {
        this.f13731l = f;
    }

    /* renamed from: l */
    public float m55056l() {
        return this.f13732m;
    }

    /* renamed from: k */
    public void m55057k(float f) {
        this.f13732m = f;
    }

    /* renamed from: m */
    public float m55054m() {
        return this.f13733n;
    }

    /* renamed from: l */
    public void m55055l(float f) {
        this.f13733n = f;
    }

    /* renamed from: n */
    public float m55052n() {
        return this.f13734o;
    }

    /* renamed from: m */
    public void m55053m(float f) {
        this.f13734o = f;
    }

    /* renamed from: o */
    public float m55050o() {
        return this.f13735p;
    }

    /* renamed from: n */
    public void m55051n(float f) {
        this.f13735p = f;
    }

    /* renamed from: p */
    public float m55048p() {
        return this.f13736q;
    }

    /* renamed from: o */
    public void m55049o(float f) {
        this.f13736q = f;
    }

    /* renamed from: q */
    public float m55046q() {
        return this.f13737r;
    }

    /* renamed from: p */
    public void m55047p(float f) {
        this.f13737r = f;
    }

    /* renamed from: r */
    public float m55044r() {
        return this.f13738s;
    }

    /* renamed from: q */
    public void m55045q(float f) {
        this.f13738s = f;
    }

    /* renamed from: s */
    public float m55042s() {
        return this.f13739t;
    }

    /* renamed from: r */
    public void m55043r(float f) {
        this.f13739t = f;
    }
}
