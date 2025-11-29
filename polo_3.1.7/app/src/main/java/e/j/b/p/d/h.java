package e.j.b.p.d;

import com.flurry.android.Constants;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import e.j.b.c;
import java.nio.charset.StandardCharsets;

/* compiled from: EncoderContext.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final String f11129a;

    /* renamed from: b  reason: collision with root package name */
    public SymbolShapeHint f11130b;

    /* renamed from: c  reason: collision with root package name */
    public c f11131c;

    /* renamed from: d  reason: collision with root package name */
    public c f11132d;

    /* renamed from: e  reason: collision with root package name */
    public final StringBuilder f11133e;

    /* renamed from: f  reason: collision with root package name */
    public int f11134f;

    /* renamed from: g  reason: collision with root package name */
    public int f11135g;

    /* renamed from: h  reason: collision with root package name */
    public k f11136h;

    /* renamed from: i  reason: collision with root package name */
    public int f11137i;

    public h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i2 = 0; i2 < length; i2++) {
            char c2 = (char) (bytes[i2] & Constants.UNKNOWN);
            if (c2 != '?' || str.charAt(i2) == '?') {
                sb.append(c2);
            } else {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
        }
        this.f11129a = sb.toString();
        this.f11130b = SymbolShapeHint.FORCE_NONE;
        this.f11133e = new StringBuilder(str.length());
        this.f11135g = -1;
    }

    public void a(SymbolShapeHint symbolShapeHint) {
        this.f11130b = symbolShapeHint;
    }

    public StringBuilder b() {
        return this.f11133e;
    }

    public char c() {
        return this.f11129a.charAt(this.f11134f);
    }

    public String d() {
        return this.f11129a;
    }

    public int e() {
        return this.f11135g;
    }

    public int f() {
        return h() - this.f11134f;
    }

    public k g() {
        return this.f11136h;
    }

    public final int h() {
        return this.f11129a.length() - this.f11137i;
    }

    public boolean i() {
        return this.f11134f < h();
    }

    public void j() {
        this.f11135g = -1;
    }

    public void k() {
        this.f11136h = null;
    }

    public void l() {
        c(a());
    }

    public void a(c cVar, c cVar2) {
        this.f11131c = cVar;
        this.f11132d = cVar2;
    }

    public void b(int i2) {
        this.f11135g = i2;
    }

    public void c(int i2) {
        k kVar = this.f11136h;
        if (kVar == null || i2 > kVar.a()) {
            this.f11136h = k.a(i2, this.f11130b, this.f11131c, this.f11132d, true);
        }
    }

    public void a(int i2) {
        this.f11137i = i2;
    }

    public void a(String str) {
        this.f11133e.append(str);
    }

    public void a(char c2) {
        this.f11133e.append(c2);
    }

    public int a() {
        return this.f11133e.length();
    }
}
