package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p013c.p017b.p018a.p019a.p048k.p050b.C0960b;

/* loaded from: classes.dex */
public final class WebvttSubtitle implements Subtitle {

    /* renamed from: a */
    public final List<WebvttCueInfo> f18415a;

    /* renamed from: b */
    public final long[] f18416b;

    /* renamed from: c */
    public final long[] f18417c;

    public WebvttSubtitle(List<WebvttCueInfo> list) {
        this.f18415a = Collections.unmodifiableList(new ArrayList(list));
        this.f18416b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            WebvttCueInfo webvttCueInfo = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f18416b;
            jArr[i2] = webvttCueInfo.f18386b;
            jArr[i2 + 1] = webvttCueInfo.f18387c;
        }
        long[] jArr2 = this.f18416b;
        this.f18417c = Arrays.copyOf(jArr2, jArr2.length);
        Arrays.sort(this.f18417c);
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26614a(long j) {
        int a = Util.m25314a(this.f18417c, j, false, false);
        if (a < this.f18417c.length) {
            return a;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo26612b(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f18415a.size(); i++) {
            long[] jArr = this.f18416b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                WebvttCueInfo webvttCueInfo = this.f18415a.get(i);
                Cue cue = webvttCueInfo.f18385a;
                if (cue.f18015f == -3.4028235E38f) {
                    arrayList2.add(webvttCueInfo);
                } else {
                    arrayList.add(cue);
                }
            }
        }
        Collections.sort(arrayList2, C0960b.f6882a);
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((WebvttCueInfo) arrayList2.get(i3)).f18385a.m26977a().m26974a((-1) - i3, 1).m26976a());
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo26616a() {
        return this.f18417c.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo26615a(int i) {
        boolean z = true;
        Assertions.m25714a(i >= 0);
        if (i >= this.f18417c.length) {
            z = false;
        }
        Assertions.m25714a(z);
        return this.f18417c[i];
    }
}
