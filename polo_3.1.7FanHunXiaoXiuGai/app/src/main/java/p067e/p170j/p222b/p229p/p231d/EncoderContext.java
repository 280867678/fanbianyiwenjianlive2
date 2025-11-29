package p067e.p170j.p222b.p229p.p231d;

import com.flurry.android.Constants;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import java.nio.charset.StandardCharsets;
import p067e.p170j.p222b.Dimension;

/* renamed from: e.j.b.p.d.h */
/* loaded from: classes.dex */
public final class EncoderContext {

    /* renamed from: a */
    public final String f16757a;

    /* renamed from: b */
    public SymbolShapeHint f16758b;

    /* renamed from: c */
    public Dimension f16759c;

    /* renamed from: d */
    public Dimension f16760d;

    /* renamed from: e */
    public final StringBuilder f16761e;

    /* renamed from: f */
    public int f16762f;

    /* renamed from: g */
    public int f16763g;

    /* renamed from: h */
    public SymbolInfo f16764h;

    /* renamed from: i */
    public int f16765i;

    public EncoderContext(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & Constants.UNKNOWN);
            if (c != '?' || str.charAt(i) == '?') {
                sb.append(c);
            } else {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
        }
        this.f16757a = sb.toString();
        this.f16758b = SymbolShapeHint.FORCE_NONE;
        this.f16761e = new StringBuilder(str.length());
        this.f16763g = -1;
    }

    /* renamed from: a */
    public void m5680a(SymbolShapeHint symbolShapeHint) {
        this.f16758b = symbolShapeHint;
    }

    /* renamed from: b */
    public StringBuilder m5677b() {
        return this.f16761e;
    }

    /* renamed from: c */
    public char m5675c() {
        return this.f16757a.charAt(this.f16762f);
    }

    /* renamed from: d */
    public String m5673d() {
        return this.f16757a;
    }

    /* renamed from: e */
    public int m5672e() {
        return this.f16763g;
    }

    /* renamed from: f */
    public int m5671f() {
        return m5669h() - this.f16762f;
    }

    /* renamed from: g */
    public SymbolInfo m5670g() {
        return this.f16764h;
    }

    /* renamed from: h */
    public final int m5669h() {
        return this.f16757a.length() - this.f16765i;
    }

    /* renamed from: i */
    public boolean m5668i() {
        return this.f16762f < m5669h();
    }

    /* renamed from: j */
    public void m5667j() {
        this.f16763g = -1;
    }

    /* renamed from: k */
    public void m5666k() {
        this.f16764h = null;
    }

    /* renamed from: l */
    public void m5665l() {
        m5674c(m5683a());
    }

    /* renamed from: a */
    public void m5679a(Dimension cVar, Dimension cVar2) {
        this.f16759c = cVar;
        this.f16760d = cVar2;
    }

    /* renamed from: b */
    public void m5676b(int i) {
        this.f16763g = i;
    }

    /* renamed from: c */
    public void m5674c(int i) {
        SymbolInfo kVar = this.f16764h;
        if (kVar == null || i > kVar.m5646a()) {
            this.f16764h = SymbolInfo.m5644a(i, this.f16758b, this.f16759c, this.f16760d, true);
        }
    }

    /* renamed from: a */
    public void m5681a(int i) {
        this.f16765i = i;
    }

    /* renamed from: a */
    public void m5678a(String str) {
        this.f16761e.append(str);
    }

    /* renamed from: a */
    public void m5682a(char c) {
        this.f16761e.append(c);
    }

    /* renamed from: a */
    public int m5683a() {
        return this.f16761e.length();
    }
}
