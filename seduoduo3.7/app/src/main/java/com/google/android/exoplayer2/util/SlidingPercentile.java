package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import p013c.p017b.p018a.p019a.p056p.C1007c;
import p013c.p017b.p018a.p019a.p056p.C1008d;

/* loaded from: classes.dex */
public class SlidingPercentile {

    /* renamed from: a */
    public static final Comparator<Sample> f19542a = C1007c.f6938a;

    /* renamed from: b */
    public static final Comparator<Sample> f19543b = C1008d.f6939a;

    /* renamed from: c */
    public final int f19544c;

    /* renamed from: g */
    public int f19548g;

    /* renamed from: h */
    public int f19549h;

    /* renamed from: i */
    public int f19550i;

    /* renamed from: e */
    public final Sample[] f19546e = new Sample[5];

    /* renamed from: d */
    public final ArrayList<Sample> f19545d = new ArrayList<>();

    /* renamed from: f */
    public int f19547f = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Sample {

        /* renamed from: a */
        public int f19551a;

        /* renamed from: b */
        public int f19552b;

        /* renamed from: c */
        public float f19553c;

        public Sample() {
        }
    }

    public SlidingPercentile(int i) {
        this.f19544c = i;
    }

    /* renamed from: a */
    public static /* synthetic */ int m25450a(Sample sample, Sample sample2) {
        return sample.f19551a - sample2.f19551a;
    }

    /* renamed from: c */
    public void m25447c() {
        this.f19545d.clear();
        this.f19547f = -1;
        this.f19548g = 0;
        this.f19549h = 0;
    }

    /* renamed from: a */
    public void m25451a(int i, float f) {
        Sample sample;
        m25453a();
        int i2 = this.f19550i;
        if (i2 > 0) {
            Sample[] sampleArr = this.f19546e;
            int i3 = i2 - 1;
            this.f19550i = i3;
            sample = sampleArr[i3];
        } else {
            sample = new Sample();
        }
        int i4 = this.f19548g;
        this.f19548g = i4 + 1;
        sample.f19551a = i4;
        sample.f19552b = i;
        sample.f19553c = f;
        this.f19545d.add(sample);
        this.f19549h += i;
        while (true) {
            int i5 = this.f19549h;
            int i6 = this.f19544c;
            if (i5 > i6) {
                int i7 = i5 - i6;
                Sample sample2 = this.f19545d.get(0);
                int i8 = sample2.f19552b;
                if (i8 <= i7) {
                    this.f19549h -= i8;
                    this.f19545d.remove(0);
                    int i9 = this.f19550i;
                    if (i9 < 5) {
                        Sample[] sampleArr2 = this.f19546e;
                        this.f19550i = i9 + 1;
                        sampleArr2[i9] = sample2;
                    }
                } else {
                    sample2.f19552b = i8 - i7;
                    this.f19549h -= i7;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m25449b() {
        if (this.f19547f != 0) {
            Collections.sort(this.f19545d, f19543b);
            this.f19547f = 0;
        }
    }

    /* renamed from: a */
    public float m25452a(float f) {
        m25449b();
        float f2 = f * this.f19549h;
        int i = 0;
        for (int i2 = 0; i2 < this.f19545d.size(); i2++) {
            Sample sample = this.f19545d.get(i2);
            i += sample.f19552b;
            if (i >= f2) {
                return sample.f19553c;
            }
        }
        if (this.f19545d.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<Sample> arrayList = this.f19545d;
        return arrayList.get(arrayList.size() - 1).f19553c;
    }

    /* renamed from: a */
    public final void m25453a() {
        if (this.f19547f != 1) {
            Collections.sort(this.f19545d, f19542a);
            this.f19547f = 1;
        }
    }
}
