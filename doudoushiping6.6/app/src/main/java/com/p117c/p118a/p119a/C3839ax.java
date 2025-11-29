package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.ax */
/* loaded from: classes2.dex */
public class C3839ax extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11284a = "schm";

    /* renamed from: e */
    static final /* synthetic */ boolean f11285e = !C3839ax.class.desiredAssertionStatus();

    /* renamed from: c */
    long f11287c;

    /* renamed from: b */
    String f11286b = "    ";

    /* renamed from: d */
    String f11288d = null;

    public C3839ax() {
        super(f11284a);
    }

    /* renamed from: c */
    public String m57699c() {
        return this.f11286b;
    }

    /* renamed from: i */
    public long m57697i() {
        return this.f11287c;
    }

    /* renamed from: j */
    public String m57696j() {
        return this.f11288d;
    }

    /* renamed from: a */
    public void m57701a(String str) {
        if (f11285e || (str != null && str.length() == 4)) {
            this.f11286b = str;
            return;
        }
        throw new AssertionError("SchemeType may not be null or not 4 bytes long");
    }

    /* renamed from: c */
    public void m57698c(int i) {
        this.f11287c = i;
    }

    /* renamed from: b */
    public void m57700b(String str) {
        this.f11288d = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return ((mo45084o_() & 1) == 1 ? C3933l.m57246b(this.f11288d) + 1 : 0) + 12;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11286b = C3928g.m57269m(byteBuffer);
        this.f11287c = C3928g.m57280b(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            this.f11288d = C3928g.m57275g(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3927f.m57287a(this.f11286b));
        C3930i.m57260b(byteBuffer, this.f11287c);
        if ((mo45084o_() & 1) == 1) {
            byteBuffer.put(C3933l.m57248a(this.f11288d));
        }
    }

    public String toString() {
        return "Schema Type Box[schemeUri=" + this.f11288d + "; schemeType=" + this.f11286b + "; schemeVersion=" + this.f11287c + "; ]";
    }
}
