package com.googlecode.mp4parser.authoring.p229a;

import com.googlecode.mp4parser.authoring.AbstractC7259h;
import com.googlecode.mp4parser.authoring.C7255d;
import java.util.Arrays;

/* renamed from: com.googlecode.mp4parser.authoring.a.h */
/* loaded from: classes4.dex */
public class C7246h implements AbstractC7239c {

    /* renamed from: a */
    private int f23901a;

    /* renamed from: b */
    private C7255d f23902b;

    public C7246h(C7255d dVar, int i) {
        this.f23901a = 2;
        this.f23902b = dVar;
        this.f23901a = i;
    }

    @Override // com.googlecode.mp4parser.authoring.p229a.AbstractC7239c
    /* renamed from: a */
    public long[] mo45900a(AbstractC7259h hVar) {
        long[] m;
        double d = 0.0d;
        for (AbstractC7259h hVar2 : this.f23902b.m45882a()) {
            double e = hVar2.mo45741e() / hVar2.mo45729o().m45863b();
            if (d < e) {
                d = e;
            }
        }
        double d2 = this.f23901a;
        Double.isNaN(d2);
        int min = Math.min(((int) Math.ceil(d / d2)) - 1, hVar.mo45732l().size());
        if (min < 1) {
            min = 1;
        }
        long[] jArr = new long[min];
        Arrays.fill(jArr, -1L);
        jArr[0] = 1;
        long j = 0;
        int i = 0;
        for (long j2 : hVar.mo45731m()) {
            int b = ((int) ((j / hVar.mo45729o().m45863b()) / this.f23901a)) + 1;
            if (b >= jArr.length) {
                break;
            }
            i++;
            jArr[b] = i;
            j += j2;
        }
        long j3 = i + 1;
        for (int length = jArr.length - 1; length >= 0; length--) {
            if (jArr[length] == -1) {
                jArr[length] = j3;
            }
            j3 = jArr[length];
        }
        long[] jArr2 = new long[0];
        for (long j4 : jArr) {
            if (jArr2.length == 0 || jArr2[jArr2.length - 1] != j4) {
                jArr2 = Arrays.copyOf(jArr2, jArr2.length + 1);
                jArr2[jArr2.length - 1] = j4;
            }
        }
        return jArr2;
    }
}
