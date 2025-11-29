package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.a;
import com.google.android.exoplayer2.text.webvtt.d;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WebvttDecoder.java */
/* loaded from: classes.dex */
public final class f extends a {
    private static final int t = -1;
    private static final int u = 0;
    private static final int v = 1;
    private static final int w = 2;
    private static final int x = 3;
    private static final String y = "NOTE";
    private static final String z = "STYLE";
    private final e o = new e();
    private final q p = new q();
    private final d.b q = new d.b();
    private final a r = new a();
    private final List<WebvttCssStyle> s = new ArrayList();

    public f() {
        super("WebvttDecoder");
    }

    private static void b(q qVar) {
        do {
        } while (!TextUtils.isEmpty(qVar.k()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.text.a
    public h a(byte[] bArr, int i, boolean z2) throws SubtitleDecoderException {
        this.p.a(bArr, i);
        this.q.b();
        this.s.clear();
        g.b(this.p);
        do {
        } while (!TextUtils.isEmpty(this.p.k()));
        ArrayList arrayList = new ArrayList();
        while (true) {
            int a2 = a(this.p);
            if (a2 == 0) {
                return new h(arrayList);
            }
            if (a2 == 1) {
                b(this.p);
            } else if (a2 == 2) {
                if (arrayList.isEmpty()) {
                    this.p.k();
                    WebvttCssStyle a3 = this.r.a(this.p);
                    if (a3 != null) {
                        this.s.add(a3);
                    }
                } else {
                    throw new SubtitleDecoderException("A style block was found after the first cue.");
                }
            } else if (a2 == 3 && this.o.a(this.p, this.q, this.s)) {
                arrayList.add(this.q.a());
                this.q.b();
            }
        }
    }

    private static int a(q qVar) {
        int i = -1;
        int i2 = 0;
        while (i == -1) {
            i2 = qVar.c();
            String k = qVar.k();
            if (k == null) {
                i = 0;
            } else if (z.equals(k)) {
                i = 2;
            } else {
                i = y.startsWith(k) ? 1 : 3;
            }
        }
        qVar.e(i2);
        return i;
    }
}
