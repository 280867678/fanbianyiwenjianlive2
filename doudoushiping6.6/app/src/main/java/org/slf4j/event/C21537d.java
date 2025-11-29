package org.slf4j.event;

import org.slf4j.Marker;
import org.slf4j.helpers.C21546g;

/* renamed from: org.slf4j.event.d */
/* loaded from: classes.dex */
public class C21537d implements AbstractC21536c {

    /* renamed from: a */
    Level f66712a;

    /* renamed from: b */
    Marker f66713b;

    /* renamed from: c */
    String f66714c;

    /* renamed from: d */
    C21546g f66715d;

    /* renamed from: e */
    String f66716e;

    /* renamed from: f */
    String f66717f;

    /* renamed from: g */
    Object[] f66718g;

    /* renamed from: h */
    long f66719h;

    /* renamed from: i */
    Throwable f66720i;

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: a */
    public Level mo1092a() {
        return this.f66712a;
    }

    /* renamed from: a */
    public void m1087a(Level level) {
        this.f66712a = level;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: b */
    public Marker mo1084b() {
        return this.f66713b;
    }

    /* renamed from: a */
    public void m1088a(Marker marker) {
        this.f66713b = marker;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: c */
    public String mo1082c() {
        return this.f66714c;
    }

    /* renamed from: a */
    public void m1090a(String str) {
        this.f66714c = str;
    }

    /* renamed from: i */
    public C21546g m1075i() {
        return this.f66715d;
    }

    /* renamed from: a */
    public void m1086a(C21546g gVar) {
        this.f66715d = gVar;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: d */
    public String mo1080d() {
        return this.f66717f;
    }

    /* renamed from: b */
    public void m1083b(String str) {
        this.f66717f = str;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: f */
    public Object[] mo1078f() {
        return this.f66718g;
    }

    /* renamed from: a */
    public void m1085a(Object[] objArr) {
        this.f66718g = objArr;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: g */
    public long mo1077g() {
        return this.f66719h;
    }

    /* renamed from: a */
    public void m1091a(long j) {
        this.f66719h = j;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: e */
    public String mo1079e() {
        return this.f66716e;
    }

    /* renamed from: c */
    public void m1081c(String str) {
        this.f66716e = str;
    }

    @Override // org.slf4j.event.AbstractC21536c
    /* renamed from: h */
    public Throwable mo1076h() {
        return this.f66720i;
    }

    /* renamed from: a */
    public void m1089a(Throwable th) {
        this.f66720i = th;
    }
}
