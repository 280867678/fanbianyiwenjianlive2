package com.p117c.p118a.p119a;

import com.alipay.sdk.util.C2794j;
import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7468e;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.Date;

/* renamed from: com.c.a.a.ae */
/* loaded from: classes2.dex */
public class C3817ae extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11216a = "mdhd";

    /* renamed from: d */
    private long f11219d;

    /* renamed from: e */
    private long f11220e;

    /* renamed from: b */
    private Date f11217b = new Date();

    /* renamed from: c */
    private Date f11218c = new Date();

    /* renamed from: f */
    private String f11221f = "eng";

    public C3817ae() {
        super(f11216a);
    }

    /* renamed from: c */
    public Date m57808c() {
        return this.f11217b;
    }

    /* renamed from: i */
    public Date m57807i() {
        return this.f11218c;
    }

    /* renamed from: j */
    public long m57806j() {
        return this.f11219d;
    }

    /* renamed from: k */
    public long m57805k() {
        return this.f11220e;
    }

    /* renamed from: l */
    public String m57804l() {
        return this.f11221f;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (mo45085n_() == 1 ? 32L : 20L) + 2 + 2;
    }

    /* renamed from: a */
    public void m57811a(Date date) {
        this.f11217b = date;
    }

    /* renamed from: b */
    public void m57809b(Date date) {
        this.f11218c = date;
    }

    /* renamed from: a */
    public void m57813a(long j) {
        this.f11219d = j;
    }

    /* renamed from: b */
    public void m57810b(long j) {
        this.f11220e = j;
    }

    /* renamed from: a */
    public void m57812a(String str) {
        this.f11221f = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if (mo45085n_() == 1) {
            this.f11217b = C7468e.m45134a(C3928g.m57274h(byteBuffer));
            this.f11218c = C7468e.m45134a(C3928g.m57274h(byteBuffer));
            this.f11219d = C3928g.m57280b(byteBuffer);
            this.f11220e = C3928g.m57274h(byteBuffer);
        } else {
            this.f11217b = C7468e.m45134a(C3928g.m57280b(byteBuffer));
            this.f11218c = C7468e.m45134a(C3928g.m57280b(byteBuffer));
            this.f11219d = C3928g.m57280b(byteBuffer);
            this.f11220e = C3928g.m57280b(byteBuffer);
        }
        this.f11221f = C3928g.m57270l(byteBuffer);
        C3928g.m57278d(byteBuffer);
    }

    public String toString() {
        return "MediaHeaderBox[creationTime=" + m57808c() + C2794j.f5764b + "modificationTime=" + m57807i() + C2794j.f5764b + "timescale=" + m57806j() + C2794j.f5764b + "duration=" + m57805k() + C2794j.f5764b + "language=" + m57804l() + "]";
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 1) {
            C3930i.m57264a(byteBuffer, C7468e.m45133a(this.f11217b));
            C3930i.m57264a(byteBuffer, C7468e.m45133a(this.f11218c));
            C3930i.m57260b(byteBuffer, this.f11219d);
            C3930i.m57264a(byteBuffer, this.f11220e);
        } else {
            C3930i.m57260b(byteBuffer, C7468e.m45133a(this.f11217b));
            C3930i.m57260b(byteBuffer, C7468e.m45133a(this.f11218c));
            C3930i.m57260b(byteBuffer, this.f11219d);
            C3930i.m57260b(byteBuffer, this.f11220e);
        }
        C3930i.m57263a(byteBuffer, this.f11221f);
        C3930i.m57261b(byteBuffer, 0);
    }
}
