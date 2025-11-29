package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaylistTimeline extends AbstractConcatenatedTimeline {

    /* renamed from: f */
    public final int f14221f;

    /* renamed from: g */
    public final int f14222g;

    /* renamed from: h */
    public final int[] f14223h;

    /* renamed from: i */
    public final int[] f14224i;

    /* renamed from: j */
    public final Timeline[] f14225j;

    /* renamed from: k */
    public final Object[] f14226k;

    /* renamed from: l */
    public final HashMap<Object, Integer> f14227l = new HashMap<>();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistTimeline(Collection<? extends MediaSourceInfoHolder> collection, ShuffleOrder shuffleOrder) {
        super(false, shuffleOrder);
        int i = 0;
        int size = collection.size();
        this.f14223h = new int[size];
        this.f14224i = new int[size];
        this.f14225j = new Timeline[size];
        this.f14226k = new Object[size];
        int i2 = 0;
        int i3 = 0;
        for (MediaSourceInfoHolder mediaSourceInfoHolder : collection) {
            this.f14225j[i3] = mediaSourceInfoHolder.mo30313b();
            this.f14224i[i3] = i;
            this.f14223h[i3] = i2;
            i += this.f14225j[i3].mo27793b();
            i2 += this.f14225j[i3].mo27798a();
            this.f14226k[i3] = mediaSourceInfoHolder.mo30315a();
            HashMap<Object, Integer> hashMap = this.f14227l;
            Object obj = this.f14226k[i3];
            i3++;
            hashMap.put(obj, Integer.valueOf(i3));
        }
        this.f14221f = i;
        this.f14222g = i2;
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: a */
    public int mo27798a() {
        return this.f14222g;
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: b */
    public int mo28203b(int i) {
        return Util.m25316a(this.f14223h, i + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: c */
    public int mo28201c(int i) {
        return Util.m25316a(this.f14224i, i + 1, false, false);
    }

    /* renamed from: d */
    public List<Timeline> m30254d() {
        return Arrays.asList(this.f14225j);
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: e */
    public int mo28199e(int i) {
        return this.f14223h[i];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: f */
    public int mo28198f(int i) {
        return this.f14224i[i];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: g */
    public Timeline mo28197g(int i) {
        return this.f14225j[i];
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: b */
    public int mo28202b(Object obj) {
        Integer num = this.f14227l.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
    /* renamed from: d */
    public Object mo28200d(int i) {
        return this.f14226k[i];
    }

    @Override // com.google.android.exoplayer2.Timeline
    /* renamed from: b */
    public int mo27793b() {
        return this.f14221f;
    }
}
