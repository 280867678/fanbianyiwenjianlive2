package com.fasterxml.jackson.core.p168io;

import com.fasterxml.jackson.core.JsonEncoding;
import com.fasterxml.jackson.core.util.C4830a;
import com.fasterxml.jackson.core.util.C4837h;

/* renamed from: com.fasterxml.jackson.core.io.c */
/* loaded from: classes3.dex */
public class C4816c {

    /* renamed from: a */
    protected final Object f14370a;

    /* renamed from: b */
    protected JsonEncoding f14371b;

    /* renamed from: c */
    protected final boolean f14372c;

    /* renamed from: d */
    protected final C4830a f14373d;

    /* renamed from: e */
    protected byte[] f14374e;

    /* renamed from: f */
    protected byte[] f14375f;

    /* renamed from: g */
    protected byte[] f14376g;

    /* renamed from: h */
    protected char[] f14377h;

    /* renamed from: i */
    protected char[] f14378i;

    /* renamed from: j */
    protected char[] f14379j;

    public C4816c(C4830a aVar, Object obj, boolean z) {
        this.f14373d = aVar;
        this.f14370a = obj;
        this.f14372c = z;
    }

    /* renamed from: a */
    public void m54117a(JsonEncoding jsonEncoding) {
        this.f14371b = jsonEncoding;
    }

    /* renamed from: b */
    public C4816c m54109b(JsonEncoding jsonEncoding) {
        this.f14371b = jsonEncoding;
        return this;
    }

    /* renamed from: a */
    public Object m54119a() {
        return this.f14370a;
    }

    /* renamed from: b */
    public JsonEncoding m54111b() {
        return this.f14371b;
    }

    /* renamed from: c */
    public boolean m54106c() {
        return this.f14372c;
    }

    /* renamed from: d */
    public C4837h m54102d() {
        return new C4837h(this.f14373d);
    }

    /* renamed from: e */
    public byte[] m54100e() {
        m54116a((Object) this.f14374e);
        byte[] a = this.f14373d.m54034a(0);
        this.f14374e = a;
        return a;
    }

    /* renamed from: a */
    public byte[] m54118a(int i) {
        m54116a((Object) this.f14374e);
        byte[] a = this.f14373d.m54033a(0, i);
        this.f14374e = a;
        return a;
    }

    /* renamed from: f */
    public byte[] m54098f() {
        m54116a((Object) this.f14375f);
        byte[] a = this.f14373d.m54034a(1);
        this.f14375f = a;
        return a;
    }

    /* renamed from: b */
    public byte[] m54110b(int i) {
        m54116a((Object) this.f14375f);
        byte[] a = this.f14373d.m54033a(1, i);
        this.f14375f = a;
        return a;
    }

    /* renamed from: g */
    public byte[] m54097g() {
        m54116a((Object) this.f14376g);
        byte[] a = this.f14373d.m54034a(3);
        this.f14376g = a;
        return a;
    }

    /* renamed from: c */
    public byte[] m54105c(int i) {
        m54116a((Object) this.f14376g);
        byte[] a = this.f14373d.m54033a(3, i);
        this.f14376g = a;
        return a;
    }

    /* renamed from: h */
    public char[] m54096h() {
        m54116a((Object) this.f14377h);
        char[] b = this.f14373d.m54030b(0);
        this.f14377h = b;
        return b;
    }

    /* renamed from: d */
    public char[] m54101d(int i) {
        m54116a((Object) this.f14377h);
        char[] b = this.f14373d.m54029b(0, i);
        this.f14377h = b;
        return b;
    }

    /* renamed from: i */
    public char[] m54095i() {
        m54116a((Object) this.f14378i);
        char[] b = this.f14373d.m54030b(1);
        this.f14378i = b;
        return b;
    }

    /* renamed from: e */
    public char[] m54099e(int i) {
        m54116a((Object) this.f14379j);
        char[] b = this.f14373d.m54029b(3, i);
        this.f14379j = b;
        return b;
    }

    /* renamed from: a */
    public void m54115a(byte[] bArr) {
        if (bArr != null) {
            m54114a(bArr, this.f14374e);
            this.f14374e = null;
            this.f14373d.m54032a(0, bArr);
        }
    }

    /* renamed from: b */
    public void m54108b(byte[] bArr) {
        if (bArr != null) {
            m54114a(bArr, this.f14375f);
            this.f14375f = null;
            this.f14373d.m54032a(1, bArr);
        }
    }

    /* renamed from: c */
    public void m54104c(byte[] bArr) {
        if (bArr != null) {
            m54114a(bArr, this.f14376g);
            this.f14376g = null;
            this.f14373d.m54032a(3, bArr);
        }
    }

    /* renamed from: a */
    public void m54113a(char[] cArr) {
        if (cArr != null) {
            m54112a(cArr, this.f14377h);
            this.f14377h = null;
            this.f14373d.m54031a(0, cArr);
        }
    }

    /* renamed from: b */
    public void m54107b(char[] cArr) {
        if (cArr != null) {
            m54112a(cArr, this.f14378i);
            this.f14378i = null;
            this.f14373d.m54031a(1, cArr);
        }
    }

    /* renamed from: c */
    public void m54103c(char[] cArr) {
        if (cArr != null) {
            m54112a(cArr, this.f14379j);
            this.f14379j = null;
            this.f14373d.m54031a(3, cArr);
        }
    }

    /* renamed from: a */
    protected final void m54116a(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    /* renamed from: a */
    protected final void m54114a(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw m54094j();
        }
    }

    /* renamed from: a */
    protected final void m54112a(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw m54094j();
        }
    }

    /* renamed from: j */
    private IllegalArgumentException m54094j() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }
}
