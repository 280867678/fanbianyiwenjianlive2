package e.j.a.a.s0.s;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import e.j.a.a.s0.c;
import e.j.a.a.s0.s.e;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WebvttDecoder.java */
/* loaded from: classes.dex */
public final class g extends c {
    public final f n = new f();
    public final v o = new v();
    public final e.b p = new e.b();
    public final a q = new a();
    public final List<d> r = new ArrayList();

    public g() {
        super("WebvttDecoder");
    }

    public static void b(v vVar) {
        do {
        } while (!TextUtils.isEmpty(vVar.k()));
    }

    @Override // e.j.a.a.s0.c
    public i a(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        this.o.a(bArr, i2);
        this.p.c();
        this.r.clear();
        try {
            h.c(this.o);
            do {
            } while (!TextUtils.isEmpty(this.o.k()));
            ArrayList arrayList = new ArrayList();
            while (true) {
                int a2 = a(this.o);
                if (a2 == 0) {
                    return new i(arrayList);
                }
                if (a2 == 1) {
                    b(this.o);
                } else if (a2 == 2) {
                    if (arrayList.isEmpty()) {
                        this.o.k();
                        d a3 = this.q.a(this.o);
                        if (a3 != null) {
                            this.r.add(a3);
                        }
                    } else {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                } else if (a2 == 3 && this.n.a(this.o, this.p, this.r)) {
                    arrayList.add(this.p.a());
                    this.p.c();
                }
            }
        } catch (ParserException e2) {
            throw new SubtitleDecoderException(e2);
        }
    }

    public static int a(v vVar) {
        int i2 = -1;
        int i3 = 0;
        while (i2 == -1) {
            i3 = vVar.c();
            String k = vVar.k();
            if (k == null) {
                i2 = 0;
            } else if ("STYLE".equals(k)) {
                i2 = 2;
            } else {
                i2 = k.startsWith("NOTE") ? 1 : 3;
            }
        }
        vVar.e(i3);
        return i2;
    }
}
