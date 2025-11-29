package com.google.android.exoplayer2.text.p216h;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.h.i */
/* loaded from: classes4.dex */
final class C6665i implements AbstractC6632e {

    /* renamed from: a */
    private final List<C6657e> f21710a;

    /* renamed from: b */
    private final int f21711b;

    /* renamed from: c */
    private final long[] f21712c;

    /* renamed from: d */
    private final long[] f21713d;

    public C6665i(List<C6657e> list) {
        this.f21710a = list;
        this.f21711b = list.size();
        this.f21712c = new long[this.f21711b * 2];
        for (int i = 0; i < this.f21711b; i++) {
            C6657e eVar = list.get(i);
            int i2 = i * 2;
            this.f21712c[i2] = eVar.f21653y;
            this.f21712c[i2 + 1] = eVar.f21654z;
        }
        long[] jArr = this.f21712c;
        this.f21713d = Arrays.copyOf(jArr, jArr.length);
        Arrays.sort(this.f21713d);
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public int mo48454a(long j) {
        int b = C6812ad.m47746b(this.f21713d, j, false, false);
        if (b < this.f21713d.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public int mo48452b() {
        return this.f21713d.length;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public long mo48455a(int i) {
        boolean z = true;
        C6808a.m47824a(i >= 0);
        if (i >= this.f21713d.length) {
            z = false;
        }
        C6808a.m47824a(z);
        return this.f21713d[i];
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public List<C6610b> mo48451b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        C6657e eVar = null;
        ArrayList arrayList = null;
        for (int i = 0; i < this.f21711b; i++) {
            long[] jArr = this.f21712c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C6657e eVar2 = this.f21710a.get(i);
                if (!eVar2.m48496a()) {
                    arrayList.add(eVar2);
                } else if (eVar == null) {
                    eVar = eVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(eVar.f21342k).append((CharSequence) "\n").append(eVar2.f21342k);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append(eVar2.f21342k);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new C6657e(spannableStringBuilder));
        } else if (eVar != null) {
            arrayList.add(eVar);
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }
}
