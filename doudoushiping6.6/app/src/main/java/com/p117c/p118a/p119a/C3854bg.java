package com.p117c.p118a.p119a;

import com.alipay.sdk.util.C2794j;
import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7468e;
import com.googlecode.mp4parser.p254f.C7477l;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.Date;

/* renamed from: com.c.a.a.bg */
/* loaded from: classes2.dex */
public class C3854bg extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11322a = "tkhd";

    /* renamed from: b */
    private Date f11323b;

    /* renamed from: c */
    private Date f11324c;

    /* renamed from: d */
    private long f11325d;

    /* renamed from: e */
    private long f11326e;

    /* renamed from: f */
    private int f11327f;

    /* renamed from: o */
    private int f11328o;

    /* renamed from: p */
    private float f11329p;

    /* renamed from: q */
    private C7477l f11330q = C7477l.f24951j;

    /* renamed from: r */
    private double f11331r;

    /* renamed from: s */
    private double f11332s;

    public C3854bg() {
        super(f11322a);
    }

    /* renamed from: c */
    public Date m57641c() {
        return this.f11323b;
    }

    /* renamed from: i */
    public Date m57636i() {
        return this.f11324c;
    }

    /* renamed from: j */
    public long m57635j() {
        return this.f11325d;
    }

    /* renamed from: k */
    public long m57634k() {
        return this.f11326e;
    }

    /* renamed from: l */
    public int m57633l() {
        return this.f11327f;
    }

    /* renamed from: m */
    public int m57632m() {
        return this.f11328o;
    }

    /* renamed from: n */
    public float m57631n() {
        return this.f11329p;
    }

    /* renamed from: o */
    public C7477l m57630o() {
        return this.f11330q;
    }

    /* renamed from: p */
    public double m57629p() {
        return this.f11331r;
    }

    /* renamed from: q */
    public double m57628q() {
        return this.f11332s;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (mo45085n_() == 1 ? 36L : 24L) + 60;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if (mo45085n_() == 1) {
            this.f11323b = C7468e.m45134a(C3928g.m57274h(byteBuffer));
            this.f11324c = C7468e.m45134a(C3928g.m57274h(byteBuffer));
            this.f11325d = C3928g.m57280b(byteBuffer);
            C3928g.m57280b(byteBuffer);
            this.f11326e = byteBuffer.getLong();
            if (this.f11326e < -1) {
                throw new RuntimeException("The tracks duration is bigger than Long.MAX_VALUE");
            }
        } else {
            this.f11323b = C7468e.m45134a(C3928g.m57280b(byteBuffer));
            this.f11324c = C7468e.m45134a(C3928g.m57280b(byteBuffer));
            this.f11325d = C3928g.m57280b(byteBuffer);
            C3928g.m57280b(byteBuffer);
            this.f11326e = C3928g.m57280b(byteBuffer);
        }
        C3928g.m57280b(byteBuffer);
        C3928g.m57280b(byteBuffer);
        this.f11327f = C3928g.m57278d(byteBuffer);
        this.f11328o = C3928g.m57278d(byteBuffer);
        this.f11329p = C3928g.m57271k(byteBuffer);
        C3928g.m57278d(byteBuffer);
        this.f11330q = C7477l.m45108a(byteBuffer);
        this.f11331r = C3928g.m57273i(byteBuffer);
        this.f11332s = C3928g.m57273i(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    public void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 1) {
            C3930i.m57264a(byteBuffer, C7468e.m45133a(this.f11323b));
            C3930i.m57264a(byteBuffer, C7468e.m45133a(this.f11324c));
            C3930i.m57260b(byteBuffer, this.f11325d);
            C3930i.m57260b(byteBuffer, 0L);
            C3930i.m57264a(byteBuffer, this.f11326e);
        } else {
            C3930i.m57260b(byteBuffer, C7468e.m45133a(this.f11323b));
            C3930i.m57260b(byteBuffer, C7468e.m45133a(this.f11324c));
            C3930i.m57260b(byteBuffer, this.f11325d);
            C3930i.m57260b(byteBuffer, 0L);
            C3930i.m57260b(byteBuffer, this.f11326e);
        }
        C3930i.m57260b(byteBuffer, 0L);
        C3930i.m57260b(byteBuffer, 0L);
        C3930i.m57261b(byteBuffer, this.f11327f);
        C3930i.m57261b(byteBuffer, this.f11328o);
        C3930i.m57258c(byteBuffer, this.f11329p);
        C3930i.m57261b(byteBuffer, 0);
        this.f11330q.m45107b(byteBuffer);
        C3930i.m57266a(byteBuffer, this.f11331r);
        C3930i.m57266a(byteBuffer, this.f11332s);
    }

    public String toString() {
        return "TrackHeaderBox[creationTime=" + m57641c() + C2794j.f5764b + "modificationTime=" + m57636i() + C2794j.f5764b + "trackId=" + m57635j() + C2794j.f5764b + "duration=" + m57634k() + C2794j.f5764b + "layer=" + m57633l() + C2794j.f5764b + "alternateGroup=" + m57632m() + C2794j.f5764b + "volume=" + m57631n() + C2794j.f5764b + "matrix=" + this.f11330q + C2794j.f5764b + "width=" + m57629p() + C2794j.f5764b + "height=" + m57628q() + "]";
    }

    /* renamed from: a */
    public void m57647a(Date date) {
        this.f11323b = date;
        if (C7468e.m45133a(date) >= 4294967296L) {
            mo45086b_(1);
        }
    }

    /* renamed from: b */
    public void m57643b(Date date) {
        this.f11324c = date;
        if (C7468e.m45133a(date) >= 4294967296L) {
            mo45086b_(1);
        }
    }

    /* renamed from: a */
    public void m57649a(long j) {
        this.f11325d = j;
    }

    /* renamed from: b */
    public void m57644b(long j) {
        this.f11326e = j;
        if (j >= 4294967296L) {
            mo45088b(1);
        }
    }

    /* renamed from: c */
    public void m57640c(int i) {
        this.f11327f = i;
    }

    /* renamed from: d */
    public void m57638d(int i) {
        this.f11328o = i;
    }

    /* renamed from: a */
    public void m57650a(float f) {
        this.f11329p = f;
    }

    /* renamed from: a */
    public void m57648a(C7477l lVar) {
        this.f11330q = lVar;
    }

    /* renamed from: a */
    public void m57651a(double d) {
        this.f11331r = d;
    }

    /* renamed from: b */
    public void m57645b(double d) {
        this.f11332s = d;
    }

    /* renamed from: r */
    public boolean m57627r() {
        return (mo45084o_() & 1) > 0;
    }

    /* renamed from: s */
    public boolean m57626s() {
        return (mo45084o_() & 2) > 0;
    }

    /* renamed from: t */
    public boolean m57625t() {
        return (mo45084o_() & 4) > 0;
    }

    /* renamed from: u */
    public boolean m57624u() {
        return (mo45084o_() & 8) > 0;
    }

    /* renamed from: a */
    public void m57646a(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 1);
        } else {
            mo45088b(mo45084o_() & (-2));
        }
    }

    /* renamed from: b */
    public void m57642b(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 2);
        } else {
            mo45088b(mo45084o_() & (-3));
        }
    }

    /* renamed from: c */
    public void m57639c(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 4);
        } else {
            mo45088b(mo45084o_() & (-5));
        }
    }

    /* renamed from: d */
    public void m57637d(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 8);
        } else {
            mo45088b(mo45084o_() & (-9));
        }
    }
}
