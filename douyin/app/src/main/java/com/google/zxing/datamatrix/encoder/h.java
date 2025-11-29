package com.google.zxing.datamatrix.encoder;

import com.google.zxing.c;
import java.nio.charset.StandardCharsets;

/* compiled from: EncoderContext.java */
/* loaded from: classes2.dex */
final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f7391a;

    /* renamed from: b  reason: collision with root package name */
    private SymbolShapeHint f7392b;

    /* renamed from: c  reason: collision with root package name */
    private c f7393c;

    /* renamed from: d  reason: collision with root package name */
    private c f7394d;
    private final StringBuilder e;
    int f;
    private int g;
    private k h;
    private int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c2 = (char) (bytes[i] & 255);
            if (c2 != '?' || str.charAt(i) == '?') {
                sb.append(c2);
            } else {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
        }
        this.f7391a = sb.toString();
        this.f7392b = SymbolShapeHint.FORCE_NONE;
        this.e = new StringBuilder(str.length());
        this.g = -1;
    }

    private int m() {
        return this.f7391a.length() - this.i;
    }

    public void a(SymbolShapeHint symbolShapeHint) {
        this.f7392b = symbolShapeHint;
    }

    public StringBuilder b() {
        return this.e;
    }

    public char c() {
        return this.f7391a.charAt(this.f);
    }

    public char d() {
        return this.f7391a.charAt(this.f);
    }

    public String e() {
        return this.f7391a;
    }

    public int f() {
        return this.g;
    }

    public int g() {
        return m() - this.f;
    }

    public k h() {
        return this.h;
    }

    public boolean i() {
        return this.f < m();
    }

    public void j() {
        this.g = -1;
    }

    public void k() {
        this.h = null;
    }

    public void l() {
        c(a());
    }

    public void a(c cVar, c cVar2) {
        this.f7393c = cVar;
        this.f7394d = cVar2;
    }

    public void b(int i) {
        this.g = i;
    }

    public void c(int i) {
        k kVar = this.h;
        if (kVar == null || i > kVar.b()) {
            this.h = k.a(i, this.f7392b, this.f7393c, this.f7394d, true);
        }
    }

    public void a(int i) {
        this.i = i;
    }

    public void a(String str) {
        this.e.append(str);
    }

    public void a(char c2) {
        this.e.append(c2);
    }

    public int a() {
        return this.e.length();
    }
}
