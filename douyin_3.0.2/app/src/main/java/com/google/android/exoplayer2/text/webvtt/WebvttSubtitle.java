package com.google.android.exoplayer2.text.webvtt;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.webvtt.h */
/* loaded from: classes.dex */
final class WebvttSubtitle implements Subtitle {

    /* renamed from: a */
    private final List<WebvttCue> f17586a;

    /* renamed from: b */
    private final int f17587b;

    /* renamed from: c */
    private final long[] f17588c;

    /* renamed from: d */
    private final long[] f17589d;

    public WebvttSubtitle(List<WebvttCue> list) {
        this.f17586a = list;
        this.f17587b = list.size();
        this.f17588c = new long[this.f17587b * 2];
        for (int i = 0; i < this.f17587b; i++) {
            WebvttCue dVar = list.get(i);
            int i2 = i * 2;
            this.f17588c[i2] = dVar.f17529y;
            this.f17588c[i2 + 1] = dVar.f17530z;
        }
        long[] jArr = this.f17588c;
        this.f17589d = Arrays.copyOf(jArr, jArr.length);
        Arrays.sort(this.f17589d);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo21020a(long j) {
        int b = C2493ab.m20338b(this.f17589d, j, false, false);
        if (b < this.f17589d.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo21019b() {
        return this.f17589d.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo21021a(int i) {
        boolean z = true;
        Assertions.m20402a(i >= 0);
        if (i >= this.f17589d.length) {
            z = false;
        }
        Assertions.m20402a(z);
        return this.f17589d[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo21018b(long j) {
        SpannableStringBuilder spannableStringBuilder = null;
        WebvttCue dVar = null;
        ArrayList arrayList = null;
        for (int i = 0; i < this.f17587b; i++) {
            long[] jArr = this.f17588c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                WebvttCue dVar2 = this.f17586a.get(i);
                if (!dVar2.m21061a()) {
                    arrayList.add(dVar2);
                } else if (dVar == null) {
                    dVar = dVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(dVar.f16974k).append((CharSequence) "\n").append(dVar2.f16974k);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append(dVar2.f16974k);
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
