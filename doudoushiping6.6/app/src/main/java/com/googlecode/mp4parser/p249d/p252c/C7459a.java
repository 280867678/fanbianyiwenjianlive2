package com.googlecode.mp4parser.p249d.p252c;

import com.googlecode.mp4parser.p249d.C7458c;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.googlecode.mp4parser.d.c.a */
/* loaded from: classes4.dex */
public class C7459a {

    /* renamed from: a */
    private final OutputStream f24925a;

    /* renamed from: b */
    private int[] f24926b = new int[8];

    /* renamed from: c */
    private int f24927c;

    public C7459a(OutputStream outputStream) {
        this.f24925a = outputStream;
    }

    /* renamed from: a */
    public void m45155a() throws IOException {
        for (int i = this.f24927c; i < 8; i++) {
            this.f24926b[i] = 0;
        }
        this.f24927c = 0;
        m45150c();
    }

    /* renamed from: c */
    private void m45150c() throws IOException {
        int[] iArr = this.f24926b;
        this.f24925a.write(iArr[7] | (iArr[0] << 7) | (iArr[1] << 6) | (iArr[2] << 5) | (iArr[3] << 4) | (iArr[4] << 3) | (iArr[5] << 2) | (iArr[6] << 1));
    }

    /* renamed from: a */
    public void m45154a(int i) throws IOException {
        C7458c.m45163a(i);
        if (this.f24927c == 8) {
            this.f24927c = 0;
            m45150c();
        }
        int[] iArr = this.f24926b;
        int i2 = this.f24927c;
        this.f24927c = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: a */
    public void m45153a(long j, int i) throws IOException {
        for (int i2 = 0; i2 < i; i2++) {
            m45154a(((int) (j >> ((i - i2) - 1))) & 1);
        }
    }

    /* renamed from: b */
    public void m45152b() throws IOException {
        m45153a(0L, 8 - this.f24927c);
    }

    /* renamed from: b */
    public void m45151b(int i) throws IOException {
        this.f24925a.write(i);
    }
}
