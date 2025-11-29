package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.f */
/* loaded from: classes.dex */
public final class OggPageHeader {

    /* renamed from: i */
    public static final int f14413i = C4643i0.m6238b("OggS");

    /* renamed from: a */
    public int f14414a;

    /* renamed from: b */
    public int f14415b;

    /* renamed from: c */
    public long f14416c;

    /* renamed from: d */
    public int f14417d;

    /* renamed from: e */
    public int f14418e;

    /* renamed from: f */
    public int f14419f;

    /* renamed from: g */
    public final int[] f14420g = new int[255];

    /* renamed from: h */
    public final ParsableByteArray f14421h = new ParsableByteArray(255);

    /* renamed from: a */
    public void m8019a() {
        this.f14414a = 0;
        this.f14415b = 0;
        this.f14416c = 0L;
        this.f14417d = 0;
        this.f14418e = 0;
        this.f14419f = 0;
    }

    /* renamed from: a */
    public boolean m8018a(ExtractorInput hVar, boolean z) throws IOException, InterruptedException {
        this.f14421h.m6130C();
        m8019a();
        if (!(hVar.mo8298a() == -1 || hVar.mo8298a() - hVar.mo8293b() >= 27) || !hVar.mo8291b(this.f14421h.f16474a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.f14421h.m6096w() == f14413i) {
            this.f14414a = this.f14421h.m6098u();
            if (this.f14414a == 0) {
                this.f14415b = this.f14421h.m6098u();
                this.f14416c = this.f14421h.m6106m();
                this.f14421h.m6105n();
                this.f14421h.m6105n();
                this.f14421h.m6105n();
                this.f14417d = this.f14421h.m6098u();
                this.f14418e = this.f14417d + 27;
                this.f14421h.m6130C();
                hVar.mo8295a(this.f14421h.f16474a, 0, this.f14417d);
                for (int i = 0; i < this.f14417d; i++) {
                    this.f14420g[i] = this.f14421h.m6098u();
                    this.f14419f += this.f14420g[i];
                }
                return true;
            } else if (z) {
                return false;
            } else {
                throw new ParserException("unsupported bit stream revision");
            }
        } else if (z) {
            return false;
        } else {
            throw new ParserException("expected OggS capture pattern at begin of page");
        }
    }
}
