package com.p117c.p118a.p119a;

import com.alipay.sdk.util.C2794j;
import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7468e;
import com.googlecode.mp4parser.p254f.C7477l;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.Date;

/* renamed from: com.c.a.a.ai */
/* loaded from: classes2.dex */
public class C3821ai extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11227a = "mvhd";

    /* renamed from: b */
    private Date f11228b;

    /* renamed from: c */
    private Date f11229c;

    /* renamed from: d */
    private long f11230d;

    /* renamed from: e */
    private long f11231e;

    /* renamed from: f */
    private double f11232f = 1.0d;

    /* renamed from: o */
    private float f11233o = 1.0f;

    /* renamed from: p */
    private C7477l f11234p = C7477l.f24951j;

    /* renamed from: q */
    private long f11235q;

    /* renamed from: r */
    private int f11236r;

    /* renamed from: s */
    private int f11237s;

    /* renamed from: t */
    private int f11238t;

    /* renamed from: u */
    private int f11239u;

    /* renamed from: v */
    private int f11240v;

    /* renamed from: w */
    private int f11241w;

    public C3821ai() {
        super(f11227a);
    }

    /* renamed from: c */
    public Date m57785c() {
        return this.f11228b;
    }

    /* renamed from: i */
    public Date m57777i() {
        return this.f11229c;
    }

    /* renamed from: j */
    public long m57776j() {
        return this.f11230d;
    }

    /* renamed from: k */
    public long m57775k() {
        return this.f11231e;
    }

    /* renamed from: l */
    public double m57774l() {
        return this.f11232f;
    }

    /* renamed from: m */
    public float m57773m() {
        return this.f11233o;
    }

    /* renamed from: n */
    public C7477l m57772n() {
        return this.f11234p;
    }

    /* renamed from: o */
    public long m57771o() {
        return this.f11235q;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (mo45085n_() == 1 ? 32L : 20L) + 80;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if (mo45085n_() == 1) {
            this.f11228b = C7468e.m45134a(C3928g.m57274h(byteBuffer));
            this.f11229c = C7468e.m45134a(C3928g.m57274h(byteBuffer));
            this.f11230d = C3928g.m57280b(byteBuffer);
            this.f11231e = C3928g.m57274h(byteBuffer);
        } else {
            this.f11228b = C7468e.m45134a(C3928g.m57280b(byteBuffer));
            this.f11229c = C7468e.m45134a(C3928g.m57280b(byteBuffer));
            this.f11230d = C3928g.m57280b(byteBuffer);
            this.f11231e = C3928g.m57280b(byteBuffer);
        }
        this.f11232f = C3928g.m57273i(byteBuffer);
        this.f11233o = C3928g.m57271k(byteBuffer);
        C3928g.m57278d(byteBuffer);
        C3928g.m57280b(byteBuffer);
        C3928g.m57280b(byteBuffer);
        this.f11234p = C7477l.m45108a(byteBuffer);
        this.f11236r = byteBuffer.getInt();
        this.f11237s = byteBuffer.getInt();
        this.f11238t = byteBuffer.getInt();
        this.f11239u = byteBuffer.getInt();
        this.f11240v = byteBuffer.getInt();
        this.f11241w = byteBuffer.getInt();
        this.f11235q = C3928g.m57280b(byteBuffer);
    }

    public String toString() {
        return "MovieHeaderBox[creationTime=" + m57785c() + C2794j.f5764b + "modificationTime=" + m57777i() + C2794j.f5764b + "timescale=" + m57776j() + C2794j.f5764b + "duration=" + m57775k() + C2794j.f5764b + "rate=" + m57774l() + C2794j.f5764b + "volume=" + m57773m() + C2794j.f5764b + "matrix=" + this.f11234p + C2794j.f5764b + "nextTrackId=" + m57771o() + "]";
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 1) {
            C3930i.m57264a(byteBuffer, C7468e.m45133a(this.f11228b));
            C3930i.m57264a(byteBuffer, C7468e.m45133a(this.f11229c));
            C3930i.m57260b(byteBuffer, this.f11230d);
            C3930i.m57264a(byteBuffer, this.f11231e);
        } else {
            C3930i.m57260b(byteBuffer, C7468e.m45133a(this.f11228b));
            C3930i.m57260b(byteBuffer, C7468e.m45133a(this.f11229c));
            C3930i.m57260b(byteBuffer, this.f11230d);
            C3930i.m57260b(byteBuffer, this.f11231e);
        }
        C3930i.m57266a(byteBuffer, this.f11232f);
        C3930i.m57258c(byteBuffer, this.f11233o);
        C3930i.m57261b(byteBuffer, 0);
        C3930i.m57260b(byteBuffer, 0L);
        C3930i.m57260b(byteBuffer, 0L);
        this.f11234p.m45107b(byteBuffer);
        byteBuffer.putInt(this.f11236r);
        byteBuffer.putInt(this.f11237s);
        byteBuffer.putInt(this.f11238t);
        byteBuffer.putInt(this.f11239u);
        byteBuffer.putInt(this.f11240v);
        byteBuffer.putInt(this.f11241w);
        C3930i.m57260b(byteBuffer, this.f11235q);
    }

    /* renamed from: a */
    public void m57788a(Date date) {
        this.f11228b = date;
        if (C7468e.m45133a(date) >= 4294967296L) {
            mo45086b_(1);
        }
    }

    /* renamed from: b */
    public void m57786b(Date date) {
        this.f11229c = date;
        if (C7468e.m45133a(date) >= 4294967296L) {
            mo45086b_(1);
        }
    }

    /* renamed from: a */
    public void m57790a(long j) {
        this.f11230d = j;
    }

    /* renamed from: b */
    public void m57787b(long j) {
        this.f11231e = j;
        if (j >= 4294967296L) {
            mo45086b_(1);
        }
    }

    /* renamed from: a */
    public void m57792a(double d) {
        this.f11232f = d;
    }

    /* renamed from: a */
    public void m57791a(float f) {
        this.f11233o = f;
    }

    /* renamed from: a */
    public void m57789a(C7477l lVar) {
        this.f11234p = lVar;
    }

    /* renamed from: c */
    public void m57783c(long j) {
        this.f11235q = j;
    }

    /* renamed from: p */
    public int m57770p() {
        return this.f11236r;
    }

    /* renamed from: c */
    public void m57784c(int i) {
        this.f11236r = i;
    }

    /* renamed from: q */
    public int m57769q() {
        return this.f11237s;
    }

    /* renamed from: d */
    public void m57782d(int i) {
        this.f11237s = i;
    }

    /* renamed from: r */
    public int m57768r() {
        return this.f11238t;
    }

    /* renamed from: e */
    public void m57781e(int i) {
        this.f11238t = i;
    }

    /* renamed from: s */
    public int m57767s() {
        return this.f11239u;
    }

    /* renamed from: f */
    public void m57780f(int i) {
        this.f11239u = i;
    }

    /* renamed from: t */
    public int m57766t() {
        return this.f11240v;
    }

    /* renamed from: g */
    public void m57779g(int i) {
        this.f11240v = i;
    }

    /* renamed from: u */
    public int m57765u() {
        return this.f11241w;
    }

    /* renamed from: h */
    public void m57778h(int i) {
        this.f11241w = i;
    }
}
