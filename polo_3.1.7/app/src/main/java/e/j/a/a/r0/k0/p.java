package e.j.a.a.r0.k0;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.q;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttExtractor.java */
/* loaded from: classes.dex */
public final class p implements g {

    /* renamed from: g  reason: collision with root package name */
    public static final Pattern f10184g = Pattern.compile("LOCAL:([^,]+)");

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f10185h = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: a  reason: collision with root package name */
    public final String f10186a;

    /* renamed from: b  reason: collision with root package name */
    public final f0 f10187b;

    /* renamed from: d  reason: collision with root package name */
    public i f10189d;

    /* renamed from: f  reason: collision with root package name */
    public int f10191f;

    /* renamed from: c  reason: collision with root package name */
    public final v f10188c = new v();

    /* renamed from: e  reason: collision with root package name */
    public byte[] f10190e = new byte[1024];

    public p(String str, f0 f0Var) {
        this.f10186a = str;
        this.f10187b = f0Var;
    }

    @Override // e.j.a.a.m0.g
    public boolean a(h hVar) throws IOException, InterruptedException {
        hVar.b(this.f10190e, 0, 6, false);
        this.f10188c.a(this.f10190e, 6);
        if (e.j.a.a.s0.s.h.b(this.f10188c)) {
            return true;
        }
        hVar.b(this.f10190e, 6, 3, false);
        this.f10188c.a(this.f10190e, 9);
        return e.j.a.a.s0.s.h.b(this.f10188c);
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f10189d = iVar;
        iVar.a(new o.b(-9223372036854775807L));
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        int a2 = (int) hVar.a();
        int i2 = this.f10191f;
        byte[] bArr = this.f10190e;
        if (i2 == bArr.length) {
            this.f10190e = Arrays.copyOf(bArr, ((a2 != -1 ? a2 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.f10190e;
        int i3 = this.f10191f;
        int read = hVar.read(bArr2, i3, bArr2.length - i3);
        if (read != -1) {
            this.f10191f += read;
            if (a2 == -1 || this.f10191f != a2) {
                return 0;
            }
        }
        a();
        return -1;
    }

    public final void a() throws ParserException {
        v vVar = new v(this.f10190e);
        e.j.a.a.s0.s.h.c(vVar);
        long j = 0;
        long j2 = 0;
        while (true) {
            String k = vVar.k();
            if (TextUtils.isEmpty(k)) {
                Matcher a2 = e.j.a.a.s0.s.h.a(vVar);
                if (a2 == null) {
                    a(0L);
                    return;
                }
                long b2 = e.j.a.a.s0.s.h.b(a2.group(1));
                long b3 = this.f10187b.b(f0.e((j + b2) - j2));
                q a3 = a(b3 - b2);
                this.f10188c.a(this.f10190e, this.f10191f);
                a3.a(this.f10188c, this.f10191f);
                a3.a(b3, 1, this.f10191f, 0, null);
                return;
            } else if (k.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = f10184g.matcher(k);
                if (matcher.find()) {
                    Matcher matcher2 = f10185h.matcher(k);
                    if (matcher2.find()) {
                        j2 = e.j.a.a.s0.s.h.b(matcher.group(1));
                        j = f0.d(Long.parseLong(matcher2.group(1)));
                    } else {
                        throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + k);
                    }
                } else {
                    throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + k);
                }
            }
        }
    }

    public final q a(long j) {
        q a2 = this.f10189d.a(0, 3);
        a2.a(Format.a((String) null, "text/vtt", (String) null, -1, 0, this.f10186a, (DrmInitData) null, j));
        this.f10189d.a();
        return a2;
    }
}
