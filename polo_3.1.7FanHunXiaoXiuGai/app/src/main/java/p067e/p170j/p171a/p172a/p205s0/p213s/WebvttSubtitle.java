package p067e.p170j.p171a.p172a.p205s0.p213s;

import android.text.SpannableStringBuilder;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.s0.s.i */
/* loaded from: classes.dex */
public final class WebvttSubtitle implements Subtitle {

    /* renamed from: b */
    public final List<WebvttCue> f16050b;

    /* renamed from: c */
    public final int f16051c;

    /* renamed from: d */
    public final long[] f16052d;

    /* renamed from: e */
    public final long[] f16053e;

    public WebvttSubtitle(List<WebvttCue> list) {
        this.f16050b = list;
        this.f16051c = list.size();
        this.f16052d = new long[this.f16051c * 2];
        for (int i = 0; i < this.f16051c; i++) {
            WebvttCue eVar = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f16052d;
            jArr[i2] = eVar.f16021p;
            jArr[i2 + 1] = eVar.f16022q;
        }
        long[] jArr2 = this.f16052d;
        this.f16053e = Arrays.copyOf(jArr2, jArr2.length);
        Arrays.sort(this.f16053e);
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6685a(long j) {
        int a = C4643i0.m6248a(this.f16053e, j, false, false);
        if (a < this.f16053e.length) {
            return a;
        }
        return -1;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: b */
    public List<Cue> mo6684b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        WebvttCue eVar = null;
        ArrayList arrayList = null;
        for (int i = 0; i < this.f16051c; i++) {
            long[] jArr = this.f16052d;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                WebvttCue eVar2 = this.f16050b.get(i);
                if (!eVar2.m6727a()) {
                    arrayList.add(eVar2);
                } else if (eVar == null) {
                    eVar = eVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(eVar.f15732b).append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX).append(eVar2.f15732b);
                } else {
                    spannableStringBuilder.append((CharSequence) IOUtils.LINE_SEPARATOR_UNIX).append(eVar2.f15732b);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new WebvttCue(spannableStringBuilder));
        } else if (eVar != null) {
            arrayList.add(eVar);
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public int mo6687a() {
        return this.f16053e.length;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.Subtitle
    /* renamed from: a */
    public long mo6686a(int i) {
        boolean z = true;
        Assertions.m6343a(i >= 0);
        if (i >= this.f16053e.length) {
            z = false;
        }
        Assertions.m6343a(z);
        return this.f16053e[i];
    }
}
