package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class IndexSeeker implements Seeker {

    /* renamed from: a */
    public final long f15351a;

    /* renamed from: b */
    public final LongArray f15352b = new LongArray();

    /* renamed from: c */
    public final LongArray f15353c = new LongArray();

    /* renamed from: d */
    public long f15354d;

    public IndexSeeker(long j, long j2, long j3) {
        this.f15354d = j;
        this.f15351a = j3;
        this.f15352b.m25589a(0L);
        this.f15353c.m25589a(j2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29132a(long j) {
        return this.f15352b.m25590a(Util.m25340a(this.f15353c, j, true, true));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        int a = Util.m25340a(this.f15352b, j, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f15352b.m25590a(a), this.f15353c.m25590a(a));
        if (seekPoint.f15094b == j || a == this.f15352b.m25591a() - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i = a + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f15352b.m25590a(i), this.f15353c.m25590a(i)));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15354d;
    }

    /* renamed from: d */
    public void m29154d(long j) {
        this.f15354d = j;
    }

    /* renamed from: c */
    public boolean m29155c(long j) {
        LongArray longArray = this.f15352b;
        return j - longArray.m25590a(longArray.m25591a() - 1) < 100000;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* renamed from: a */
    public long mo29134a() {
        return this.f15351a;
    }

    /* renamed from: a */
    public void m29156a(long j, long j2) {
        if (!m29155c(j)) {
            this.f15352b.m25589a(j);
            this.f15353c.m25589a(j2);
        }
    }
}
