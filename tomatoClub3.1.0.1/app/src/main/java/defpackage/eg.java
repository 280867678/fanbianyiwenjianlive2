package defpackage;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: WebvttSubtitle.java */
/* renamed from: eg  reason: default package */
/* loaded from: classes.dex */
final class eg implements e {
    private final List<ag> a;
    private final int b;
    private final long[] c;
    private final long[] d;

    public eg(List<ag> list) {
        this.a = list;
        this.b = list.size();
        this.c = new long[this.b * 2];
        for (int i = 0; i < this.b; i++) {
            ag agVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.c;
            jArr[i2] = agVar.o;
            jArr[i2 + 1] = agVar.p;
        }
        long[] jArr2 = this.c;
        this.d = Arrays.copyOf(jArr2, jArr2.length);
        Arrays.sort(this.d);
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a(long j) {
        int a = a0.a(this.d, j, false, false);
        if (a < this.d.length) {
            return a;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List<b> b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        ag agVar = null;
        ArrayList arrayList = null;
        for (int i = 0; i < this.b; i++) {
            long[] jArr = this.c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                ag agVar2 = this.a.get(i);
                if (!agVar2.a()) {
                    arrayList.add(agVar2);
                } else if (agVar == null) {
                    agVar = agVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(agVar.a).append((CharSequence) "\n").append(agVar2.a);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append(agVar2.a);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new ag(spannableStringBuilder));
        } else if (agVar != null) {
            arrayList.add(agVar);
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a() {
        return this.d.length;
    }

    @Override // com.google.android.exoplayer2.text.e
    public long a(int i) {
        boolean z = true;
        a.a(i >= 0);
        if (i >= this.d.length) {
            z = false;
        }
        a.a(z);
        return this.d[i];
    }
}
