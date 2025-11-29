package com.google.zxing.datamatrix.encoder;

import com.google.zxing.C7020c;
import java.nio.charset.StandardCharsets;

/* renamed from: com.google.zxing.datamatrix.encoder.h */
/* loaded from: classes4.dex */
final class C7094h {

    /* renamed from: a */
    int f23324a;

    /* renamed from: b */
    private final String f23325b;

    /* renamed from: c */
    private SymbolShapeHint f23326c;

    /* renamed from: d */
    private C7020c f23327d;

    /* renamed from: e */
    private C7020c f23328e;

    /* renamed from: f */
    private final StringBuilder f23329f;

    /* renamed from: g */
    private int f23330g;

    /* renamed from: h */
    private C7097k f23331h;

    /* renamed from: i */
    private int f23332i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7094h(String str) {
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
        this.f23325b = sb.toString();
        this.f23326c = SymbolShapeHint.FORCE_NONE;
        this.f23329f = new StringBuilder(str.length());
        this.f23330g = -1;
    }

    /* renamed from: a */
    public void m46626a(SymbolShapeHint symbolShapeHint) {
        this.f23326c = symbolShapeHint;
    }

    /* renamed from: a */
    public void m46627a(C7020c cVar, C7020c cVar2) {
        this.f23327d = cVar;
        this.f23328e = cVar2;
    }

    /* renamed from: a */
    public String m46630a() {
        return this.f23325b;
    }

    /* renamed from: a */
    public void m46628a(int i) {
        this.f23332i = i;
    }

    /* renamed from: b */
    public char m46624b() {
        return this.f23325b.charAt(this.f23324a);
    }

    /* renamed from: c */
    public char m46622c() {
        return this.f23325b.charAt(this.f23324a);
    }

    /* renamed from: d */
    public StringBuilder m46620d() {
        return this.f23329f;
    }

    /* renamed from: a */
    public void m46625a(String str) {
        this.f23329f.append(str);
    }

    /* renamed from: a */
    public void m46629a(char c) {
        this.f23329f.append(c);
    }

    /* renamed from: e */
    public int m46619e() {
        return this.f23329f.length();
    }

    /* renamed from: f */
    public int m46618f() {
        return this.f23330g;
    }

    /* renamed from: b */
    public void m46623b(int i) {
        this.f23330g = i;
    }

    /* renamed from: g */
    public void m46617g() {
        this.f23330g = -1;
    }

    /* renamed from: h */
    public boolean m46616h() {
        return this.f23324a < m46611m();
    }

    /* renamed from: m */
    private int m46611m() {
        return this.f23325b.length() - this.f23332i;
    }

    /* renamed from: i */
    public int m46615i() {
        return m46611m() - this.f23324a;
    }

    /* renamed from: j */
    public C7097k m46614j() {
        return this.f23331h;
    }

    /* renamed from: k */
    public void m46613k() {
        m46621c(m46619e());
    }

    /* renamed from: c */
    public void m46621c(int i) {
        C7097k kVar = this.f23331h;
        if (kVar == null || i > kVar.m46577g()) {
            this.f23331h = C7097k.m46588a(i, this.f23326c, this.f23327d, this.f23328e, true);
        }
    }

    /* renamed from: l */
    public void m46612l() {
        this.f23331h = null;
    }
}
