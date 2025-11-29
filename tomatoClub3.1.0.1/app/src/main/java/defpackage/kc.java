package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.util.o;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: OggPageHeader.java */
/* renamed from: kc  reason: default package */
/* loaded from: classes.dex */
final class kc {
    private static final int i = a0.b("OggS");
    public int a;
    public int b;
    public long c;
    public int d;
    public int e;
    public int f;
    public final int[] g = new int[255];
    private final o h = new o(255);

    public void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0;
        this.e = 0;
        this.f = 0;
    }

    public boolean a(lb lbVar, boolean z) throws IOException, InterruptedException {
        this.h.A();
        a();
        if (!(lbVar.b() == -1 || lbVar.b() - lbVar.a() >= 27) || !lbVar.b(this.h.a, 0, 27, true)) {
            if (z) {
                return false;
            }
            throw new EOFException();
        } else if (this.h.u() == i) {
            this.a = this.h.s();
            if (this.a == 0) {
                this.b = this.h.s();
                this.c = this.h.k();
                this.h.l();
                this.h.l();
                this.h.l();
                this.d = this.h.s();
                this.e = this.d + 27;
                this.h.A();
                lbVar.a(this.h.a, 0, this.d);
                for (int i2 = 0; i2 < this.d; i2++) {
                    this.g[i2] = this.h.s();
                    this.f += this.g[i2];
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
