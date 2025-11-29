package com.googlecode.mp4parser.p249d.p252c;

import com.googlecode.mp4parser.p249d.C7458c;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.googlecode.mp4parser.d.c.b */
/* loaded from: classes4.dex */
public class C7460b extends C7459a {
    public C7460b(OutputStream outputStream) {
        super(outputStream);
    }

    /* renamed from: a */
    public void m45148a(int i, int i2, String str) throws IOException {
        C7458c.m45162a(str + "\t");
        m45153a((long) i, i2);
        C7458c.m45157b("\t" + i);
    }

    /* renamed from: c */
    public void m45142c(int i) throws IOException {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= 15) {
                break;
            }
            int i5 = (1 << i3) + i4;
            if (i < i5) {
                i2 = i3;
                break;
            } else {
                i3++;
                i4 = i5;
            }
        }
        m45153a(0L, i2);
        m45154a(1);
        m45153a(i - i4, i2);
    }

    /* renamed from: a */
    public void m45147a(int i, String str) throws IOException {
        C7458c.m45162a(str + "\t");
        m45142c(i);
        C7458c.m45157b("\t" + i);
    }

    /* renamed from: b */
    public void m45144b(int i, String str) throws IOException {
        C7458c.m45162a(str + "\t");
        int i2 = 1;
        int i3 = (i << 1) * (i < 0 ? -1 : 1);
        if (i <= 0) {
            i2 = 0;
        }
        m45142c(i3 + i2);
        C7458c.m45157b("\t" + i);
    }

    /* renamed from: a */
    public void m45145a(boolean z, String str) throws IOException {
        C7458c.m45162a(str + "\t");
        m45154a(z ? 1 : 0);
        C7458c.m45157b("\t" + z);
    }

    /* renamed from: a */
    public void m45149a(int i, int i2) throws IOException {
        m45153a(i, i2);
    }

    /* renamed from: a */
    public void m45146a(long j, int i, String str) throws IOException {
        C7458c.m45162a(str + "\t");
        for (int i2 = 0; i2 < i; i2++) {
            m45154a(((int) (j >> ((i - i2) - 1))) & 1);
        }
        C7458c.m45157b("\t" + j);
    }

    /* renamed from: c */
    public void m45143c() throws IOException {
        m45154a(1);
        m45152b();
        m45155a();
    }

    /* renamed from: d */
    public void m45141d() {
        throw new IllegalStateException("todo");
    }
}
