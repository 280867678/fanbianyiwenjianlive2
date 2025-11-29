package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.l;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttExtractor.java */
/* loaded from: classes.dex */
final class p implements e {
    private static final Pattern j = Pattern.compile("LOCAL:([^,]+)");
    private static final Pattern k = Pattern.compile("MPEGTS:(\\d+)");

    /* renamed from: d  reason: collision with root package name */
    private final String f5249d;
    private final y e;
    private g g;
    private int i;
    private final q f = new q();
    private byte[] h = new byte[1024];

    public p(String str, y yVar) {
        this.f5249d = str;
        this.e = yVar;
    }

    @Override // com.google.android.exoplayer2.e0.e
    public boolean a(f fVar) throws IOException, InterruptedException {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void release() {
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(g gVar) {
        this.g = gVar;
        gVar.a(new m.b(C.f4435b));
    }

    @Override // com.google.android.exoplayer2.e0.e
    public void a(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.e0.e
    public int a(f fVar, l lVar) throws IOException, InterruptedException {
        int a2 = (int) fVar.a();
        int i = this.i;
        byte[] bArr = this.h;
        if (i == bArr.length) {
            this.h = Arrays.copyOf(bArr, ((a2 != -1 ? a2 : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.h;
        int i2 = this.i;
        int read = fVar.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            this.i += read;
            if (a2 == -1 || this.i != a2) {
                return 0;
            }
        }
        a();
        return -1;
    }

    private void a() throws ParserException {
        q qVar = new q(this.h);
        try {
            com.google.android.exoplayer2.text.webvtt.g.b(qVar);
            long j2 = 0;
            long j3 = 0;
            while (true) {
                String k2 = qVar.k();
                if (TextUtils.isEmpty(k2)) {
                    Matcher a2 = com.google.android.exoplayer2.text.webvtt.g.a(qVar);
                    if (a2 == null) {
                        a(0L);
                        return;
                    }
                    long b2 = com.google.android.exoplayer2.text.webvtt.g.b(a2.group(1));
                    long b3 = this.e.b(y.e((j2 + b2) - j3));
                    o a3 = a(b3 - b2);
                    this.f.a(this.h, this.i);
                    a3.a(this.f, this.i);
                    a3.a(b3, 1, this.i, 0, null);
                    return;
                } else if (k2.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher = j.matcher(k2);
                    if (matcher.find()) {
                        Matcher matcher2 = k.matcher(k2);
                        if (matcher2.find()) {
                            j3 = com.google.android.exoplayer2.text.webvtt.g.b(matcher.group(1));
                            j2 = y.d(Long.parseLong(matcher2.group(1)));
                        } else {
                            throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + k2);
                        }
                    } else {
                        throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + k2);
                    }
                }
            }
        } catch (SubtitleDecoderException e) {
            throw new ParserException(e);
        }
    }

    private o a(long j2) {
        o a2 = this.g.a(0, 3);
        a2.a(Format.a((String) null, n.O, (String) null, -1, 0, this.f5249d, (DrmInitData) null, j2));
        this.g.a();
        return a2;
    }
}
