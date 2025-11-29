package com.google.android.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.webvtt.h */
/* loaded from: classes.dex */
final class WebvttSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<WebvttCue> f19612a;

    /* renamed from: b */
    private final int f19613b;

    /* renamed from: c */
    private final long[] f19614c;

    /* renamed from: d */
    private final long[] f19615d;

    public WebvttSubtitle(List<WebvttCue> list) {
        this.f19612a = list;
        this.f19613b = list.size();
        this.f19614c = new long[this.f19613b * 2];
        for (int i = 0; i < this.f19613b; i++) {
            WebvttCue dVar = list.get(i);
            int i2 = i * 2;
            this.f19614c[i2] = dVar.f19555y;
            this.f19614c[i2 + 1] = dVar.f19556z;
        }
        long[] jArr = this.f19614c;
        this.f19615d = Arrays.copyOf(jArr, jArr.length);
        Arrays.sort(this.f19615d);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        int b = C2855ab.m22923b(this.f19615d, j, false, false);
        if (b < this.f19615d.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return this.f19615d.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        boolean z = true;
        Assertions.m22987a(i >= 0);
        if (i >= this.f19615d.length) {
            z = false;
        }
        Assertions.m22987a(z);
        return this.f19615d[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        WebvttCue dVar = null;
        ArrayList arrayList = null;
        for (int i = 0; i < this.f19613b; i++) {
            long[] jArr = this.f19614c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                WebvttCue dVar2 = this.f19612a.get(i);
                if (!dVar2.m23646a()) {
                    arrayList.add(dVar2);
                } else if (dVar == null) {
                    dVar = dVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(dVar.f19000k).append((CharSequence) "\n").append(dVar2.f19000k);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append(dVar2.f19000k);
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new WebvttCue(spannableStringBuilder));
        } else if (dVar != null) {
            arrayList.add(dVar);
        }
        return arrayList != null ? arrayList : Collections.emptyList();
    }
}
