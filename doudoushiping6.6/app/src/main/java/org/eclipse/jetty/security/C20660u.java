package org.eclipse.jetty.security;

import java.security.Principal;
import org.eclipse.jetty.util.security.C20968a;

/* renamed from: org.eclipse.jetty.security.u */
/* loaded from: classes.dex */
public class C20660u implements Principal {

    /* renamed from: a */
    private final String f64161a;

    /* renamed from: b */
    private byte[] f64162b;

    /* renamed from: c */
    private String f64163c;

    public C20660u(String str, String str2) {
        this.f64161a = str;
        this.f64163c = str2;
    }

    public C20660u(String str, byte[] bArr) {
        this.f64161a = str;
        this.f64162b = bArr;
    }

    @Override // java.security.Principal
    public String getName() {
        return this.f64161a;
    }

    /* renamed from: a */
    public byte[] m5167a() {
        if (this.f64162b == null) {
            this.f64162b = C20968a.m3366b(this.f64163c);
        }
        return this.f64162b;
    }

    /* renamed from: b */
    public String m5166b() {
        if (this.f64163c == null) {
            this.f64163c = new String(C20968a.m3368a(this.f64162b, true));
        }
        return this.f64163c;
    }
}
