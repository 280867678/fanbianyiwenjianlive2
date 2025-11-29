package com.p232b;

import java.util.Map;

/* renamed from: com.b.cg */
/* loaded from: classes.dex */
public final class HttpRequest extends AbstractC2547as {

    /* renamed from: a */
    Map<String, String> f12820a = null;

    /* renamed from: b */
    Map<String, String> f12821b = null;

    /* renamed from: f */
    String f12822f = "";

    /* renamed from: g */
    byte[] f12823g = null;

    @Override // com.p232b.AbstractC2547as
    /* renamed from: a */
    public final Map<String, String> mo11581a() {
        return this.f12820a;
    }

    /* renamed from: a */
    public final void m12180a(String str) {
        this.f12822f = str;
    }

    /* renamed from: a */
    public final void m12179a(Map<String, String> map) {
        this.f12820a = map;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: b */
    public final Map<String, String> mo11580b() {
        return this.f12821b;
    }

    /* renamed from: b */
    public final void m12178b(Map<String, String> map) {
        this.f12821b = map;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: c */
    public final String mo11579c() {
        return this.f12822f;
    }

    @Override // com.p232b.AbstractC2547as
    /* renamed from: d */
    public final byte[] mo11683d() {
        return this.f12823g;
    }
}
