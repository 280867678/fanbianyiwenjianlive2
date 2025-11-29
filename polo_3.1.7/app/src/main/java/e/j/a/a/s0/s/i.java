package e.j.a.a.s0.s;

import android.text.SpannableStringBuilder;
import com.tencent.qcloud.core.util.IOUtils;
import e.j.a.a.s0.b;
import e.j.a.a.s0.e;
import e.j.a.a.w0.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: WebvttSubtitle.java */
/* loaded from: classes.dex */
public final class i implements e {

    /* renamed from: b  reason: collision with root package name */
    public final List<e> f10572b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10573c;

    /* renamed from: d  reason: collision with root package name */
    public final long[] f10574d;

    /* renamed from: e  reason: collision with root package name */
    public final long[] f10575e;

    public i(List<e> list) {
        this.f10572b = list;
        this.f10573c = list.size();
        this.f10574d = new long[this.f10573c * 2];
        for (int i2 = 0; i2 < this.f10573c; i2++) {
            e eVar = list.get(i2);
            int i3 = i2 * 2;
            long[] jArr = this.f10574d;
            jArr[i3] = eVar.p;
            jArr[i3 + 1] = eVar.q;
        }
        long[] jArr2 = this.f10574d;
        this.f10575e = Arrays.copyOf(jArr2, jArr2.length);
        Arrays.sort(this.f10575e);
    }

    @Override // e.j.a.a.s0.e
    public int a(long j) {
        int a2 = i0.a(this.f10575e, j, false, false);
        if (a2 < this.f10575e.length) {
            return a2;
        }
        return -1;
    }

    @Override // e.j.a.a.s0.e
    public List<b> b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        e eVar = null;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < this.f10573c; i2++) {
            long[] jArr = this.f10574d;
            int i3 = i2 * 2;
            if (jArr[i3] <= j && j < jArr[i3 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                e eVar2 = this.f10572b.get(i2);
                if (!eVar2.a()) {
                    arrayList.add(eVar2);
                } else if (eVar == null) {
                    eVar = eVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(eVar.f10383b).append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX).append(eVar2.f10383b);
                } else {
                    spannableStringBuilder.append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX).append(eVar2.f10383b);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new e(spannableStringBuilder));
        } else if (eVar != null) {
            arrayList.add(eVar);
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }

    @Override // e.j.a.a.s0.e
    public int a() {
        return this.f10575e.length;
    }

    @Override // e.j.a.a.s0.e
    public long a(int i2) {
        boolean z = true;
        e.j.a.a.w0.e.a(i2 >= 0);
        if (i2 >= this.f10575e.length) {
            z = false;
        }
        e.j.a.a.w0.e.a(z);
        return this.f10575e[i2];
    }
}
