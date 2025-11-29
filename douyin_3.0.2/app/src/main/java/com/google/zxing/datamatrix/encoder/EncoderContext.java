package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.nio.charset.StandardCharsets;

/* renamed from: com.google.zxing.datamatrix.encoder.h */
/* loaded from: classes.dex */
final class EncoderContext {

    /* renamed from: a */
    int f24184a;

    /* renamed from: b */
    private final String f24185b;

    /* renamed from: c */
    private SymbolShapeHint f24186c;

    /* renamed from: d */
    private Dimension f24187d;

    /* renamed from: e */
    private Dimension f24188e;

    /* renamed from: f */
    private final StringBuilder f24189f;

    /* renamed from: g */
    private int f24190g;

    /* renamed from: h */
    private SymbolInfo f24191h;

    /* renamed from: i */
    private int f24192i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EncoderContext(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c != '?' || str.charAt(i) == '?') {
                sb.append(c);
            } else {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
        }
        this.f24185b = sb.toString();
        this.f24186c = SymbolShapeHint.FORCE_NONE;
        this.f24189f = new StringBuilder(str.length());
        this.f24190g = -1;
    }

    /* renamed from: a */
    public void m12752a(SymbolShapeHint symbolShapeHint) {
        this.f24186c = symbolShapeHint;
    }

    /* renamed from: a */
    public void m12753a(Dimension cVar, Dimension cVar2) {
        this.f24187d = cVar;
        this.f24188e = cVar2;
    }

    /* renamed from: a */
    public String m12756a() {
        return this.f24185b;
    }

    /* renamed from: a */
    public void m12754a(int i) {
        this.f24192i = i;
    }

    /* renamed from: b */
    public char m12750b() {
        return this.f24185b.charAt(this.f24184a);
    }

    /* renamed from: c */
    public char m12748c() {
        return this.f24185b.charAt(this.f24184a);
    }

    /* renamed from: d */
    public StringBuilder m12746d() {
        return this.f24189f;
    }

    /* renamed from: a */
    public void m12751a(String str) {
        this.f24189f.append(str);
    }

    /* renamed from: a */
    public void m12755a(char c) {
        this.f24189f.append(c);
    }

    /* renamed from: e */
    public int m12745e() {
        return this.f24189f.length();
    }

    /* renamed from: f */
    public int m12744f() {
        return this.f24190g;
    }

    /* renamed from: b */
    public void m12749b(int i) {
        this.f24190g = i;
    }

    /* renamed from: g */
    public void m12743g() {
        this.f24190g = -1;
    }

    /* renamed from: h */
    public boolean m12742h() {
        return this.f24184a < m12737m();
    }

    /* renamed from: m */
    private int m12737m() {
        return this.f24185b.length() - this.f24192i;
    }

    /* renamed from: i */
    public int m12741i() {
        return m12737m() - this.f24184a;
    }

    /* renamed from: j */
    public SymbolInfo m12740j() {
        return this.f24191h;
    }

    /* renamed from: k */
    public void m12739k() {
        m12747c(m12745e());
    }

    /* renamed from: c */
    public void m12747c(int i) {
        SymbolInfo kVar = this.f24191h;
        if (kVar == null || i > kVar.m12703g()) {
            this.f24191h = SymbolInfo.m12714a(i, this.f24186c, this.f24187d, this.f24188e, true);
        }
    }

    /* renamed from: l */
    public void m12738l() {
        this.f24191h = null;
    }
}
