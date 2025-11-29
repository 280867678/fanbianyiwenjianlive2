package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.nio.charset.StandardCharsets;

/* renamed from: com.google.zxing.datamatrix.encoder.h */
/* loaded from: classes2.dex */
final class EncoderContext {

    /* renamed from: a */
    int f26210a;

    /* renamed from: b */
    private final String f26211b;

    /* renamed from: c */
    private SymbolShapeHint f26212c;

    /* renamed from: d */
    private Dimension f26213d;

    /* renamed from: e */
    private Dimension f26214e;

    /* renamed from: f */
    private final StringBuilder f26215f;

    /* renamed from: g */
    private int f26216g;

    /* renamed from: h */
    private SymbolInfo f26217h;

    /* renamed from: i */
    private int f26218i;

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
        this.f26211b = sb.toString();
        this.f26212c = SymbolShapeHint.FORCE_NONE;
        this.f26215f = new StringBuilder(str.length());
        this.f26216g = -1;
    }

    /* renamed from: a */
    public void m15337a(SymbolShapeHint symbolShapeHint) {
        this.f26212c = symbolShapeHint;
    }

    /* renamed from: a */
    public void m15338a(Dimension cVar, Dimension cVar2) {
        this.f26213d = cVar;
        this.f26214e = cVar2;
    }

    /* renamed from: a */
    public String m15341a() {
        return this.f26211b;
    }

    /* renamed from: a */
    public void m15339a(int i) {
        this.f26218i = i;
    }

    /* renamed from: b */
    public char m15335b() {
        return this.f26211b.charAt(this.f26210a);
    }

    /* renamed from: c */
    public char m15333c() {
        return this.f26211b.charAt(this.f26210a);
    }

    /* renamed from: d */
    public StringBuilder m15331d() {
        return this.f26215f;
    }

    /* renamed from: a */
    public void m15336a(String str) {
        this.f26215f.append(str);
    }

    /* renamed from: a */
    public void m15340a(char c) {
        this.f26215f.append(c);
    }

    /* renamed from: e */
    public int m15330e() {
        return this.f26215f.length();
    }

    /* renamed from: f */
    public int m15329f() {
        return this.f26216g;
    }

    /* renamed from: b */
    public void m15334b(int i) {
        this.f26216g = i;
    }

    /* renamed from: g */
    public void m15328g() {
        this.f26216g = -1;
    }

    /* renamed from: h */
    public boolean m15327h() {
        return this.f26210a < m15322m();
    }

    /* renamed from: m */
    private int m15322m() {
        return this.f26211b.length() - this.f26218i;
    }

    /* renamed from: i */
    public int m15326i() {
        return m15322m() - this.f26210a;
    }

    /* renamed from: j */
    public SymbolInfo m15325j() {
        return this.f26217h;
    }

    /* renamed from: k */
    public void m15324k() {
        m15332c(m15330e());
    }

    /* renamed from: c */
    public void m15332c(int i) {
        SymbolInfo kVar = this.f26217h;
        if (kVar == null || i > kVar.m15288g()) {
            this.f26217h = SymbolInfo.m15299a(i, this.f26212c, this.f26213d, this.f26214e, true);
        }
    }

    /* renamed from: l */
    public void m15323l() {
        this.f26217h = null;
    }
}
