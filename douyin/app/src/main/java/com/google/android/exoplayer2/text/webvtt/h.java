package com.google.android.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.c;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: WebvttSubtitle.java */
/* loaded from: classes.dex */
final class h implements c {
    private final List<d> o0;
    private final int p0;
    private final long[] q0;
    private final long[] r0;

    public h(List<d> list) {
        this.o0 = list;
        this.p0 = list.size();
        this.q0 = new long[this.p0 * 2];
        for (int i = 0; i < this.p0; i++) {
            d dVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.q0;
            jArr[i2] = dVar.M0;
            jArr[i2 + 1] = dVar.N0;
        }
        long[] jArr2 = this.q0;
        this.r0 = Arrays.copyOf(jArr2, jArr2.length);
        Arrays.sort(this.r0);
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a(long j) {
        int a2 = b0.a(this.r0, j, false, false);
        if (a2 < this.r0.length) {
            return a2;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.c
    public List<Cue> b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        d dVar = null;
        ArrayList arrayList = null;
        for (int i = 0; i < this.p0; i++) {
            long[] jArr = this.q0;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                d dVar2 = this.o0.get(i);
                if (!dVar2.a()) {
                    arrayList.add(dVar2);
                } else if (dVar == null) {
                    dVar = dVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(dVar.o0).append((CharSequence) "\n").append(dVar2.o0);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append(dVar2.o0);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new d(spannableStringBuilder));
        } else if (dVar != null) {
            arrayList.add(dVar);
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.c
    public int a() {
        return this.r0.length;
    }

    @Override // com.google.android.exoplayer2.text.c
    public long a(int i) {
        boolean z = true;
        a.a(i >= 0);
        if (i >= this.r0.length) {
            z = false;
        }
        a.a(z);
        return this.r0[i];
    }
}
