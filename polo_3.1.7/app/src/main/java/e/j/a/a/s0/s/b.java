package e.j.a.a.s0.s;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.s0.c;
import e.j.a.a.s0.s.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: Mp4WebvttDecoder.java */
/* loaded from: classes.dex */
public final class b extends c {
    public static final int p = i0.b("payl");
    public static final int q = i0.b("sttg");
    public static final int r = i0.b("vttc");
    public final v n = new v();
    public final e.b o = new e.b();

    public b() {
        super("Mp4WebvttDecoder");
    }

    @Override // e.j.a.a.s0.c
    public c a(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        this.n.a(bArr, i2);
        ArrayList arrayList = new ArrayList();
        while (this.n.a() > 0) {
            if (this.n.a() >= 8) {
                int i3 = this.n.i();
                if (this.n.i() == r) {
                    arrayList.add(a(this.n, this.o, i3 - 8));
                } else {
                    this.n.f(i3 - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new c(arrayList);
    }

    public static e.j.a.a.s0.b a(v vVar, e.b bVar, int i2) throws SubtitleDecoderException {
        bVar.c();
        while (i2 > 0) {
            if (i2 >= 8) {
                int i3 = vVar.i();
                int i4 = vVar.i();
                int i5 = i3 - 8;
                String a2 = i0.a(vVar.f10906a, vVar.c(), i5);
                vVar.f(i5);
                i2 = (i2 - 8) - i5;
                if (i4 == q) {
                    f.a(a2, bVar);
                } else if (i4 == p) {
                    f.a((String) null, a2.trim(), bVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return bVar.a();
    }
}
