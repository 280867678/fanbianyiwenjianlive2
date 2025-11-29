package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p204a.AbstractC6371l;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.b */
/* loaded from: classes4.dex */
public abstract class AbstractC6678b implements AbstractC6687f {

    /* renamed from: a */
    private final Format[] f21814a;

    /* renamed from: b */
    private final long[] f21815b;

    /* renamed from: c */
    private int f21816c;

    /* renamed from: g */
    protected final TrackGroup f21817g;

    /* renamed from: h */
    protected final int f21818h;

    /* renamed from: i */
    protected final int[] f21819i;

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public void mo48338a(float f) {
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: d */
    public void mo48328d() {
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: e */
    public void mo48327e() {
    }

    public AbstractC6678b(TrackGroup trackGroup, int... iArr) {
        int i = 0;
        C6808a.m47822b(iArr.length > 0);
        this.f21817g = (TrackGroup) C6808a.m47828a(trackGroup);
        this.f21818h = iArr.length;
        this.f21814a = new Format[this.f21818h];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f21814a[i2] = trackGroup.m49639a(iArr[i2]);
        }
        Arrays.sort(this.f21814a, new C6680a());
        this.f21819i = new int[this.f21818h];
        while (true) {
            int i3 = this.f21818h;
            if (i < i3) {
                this.f21819i[i] = trackGroup.m49638a(this.f21814a[i]);
                i++;
            } else {
                this.f21815b = new long[i3];
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: f */
    public final TrackGroup mo48326f() {
        return this.f21817g;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: g */
    public final int mo48325g() {
        return this.f21819i.length;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public final Format mo48337a(int i) {
        return this.f21814a[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: b */
    public final int mo48331b(int i) {
        return this.f21819i[i];
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public final int mo48333a(Format format) {
        for (int i = 0; i < this.f21818h; i++) {
            if (this.f21814a[i] == format) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: c */
    public final int mo48329c(int i) {
        for (int i2 = 0; i2 < this.f21818h; i2++) {
            if (this.f21819i[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: h */
    public final Format mo48324h() {
        return this.f21814a[mo48339a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: i */
    public final int mo48323i() {
        return this.f21819i[mo48339a()];
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public int mo48334a(long j, List<? extends AbstractC6371l> list) {
        return list.size();
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public final boolean mo48336a(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b = m48360b(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f21818h && !b) {
            b = i2 != i && !m48360b(i2, elapsedRealtime);
            i2++;
        }
        if (!b) {
            return false;
        }
        long[] jArr = this.f21815b;
        jArr[i] = Math.max(jArr[i], elapsedRealtime + j);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final boolean m48360b(int i, long j) {
        return this.f21815b[i] > j;
    }

    public int hashCode() {
        if (this.f21816c == 0) {
            this.f21816c = (System.identityHashCode(this.f21817g) * 31) + Arrays.hashCode(this.f21819i);
        }
        return this.f21816c;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC6678b bVar = (AbstractC6678b) obj;
        return this.f21817g == bVar.f21817g && Arrays.equals(this.f21819i, bVar.f21819i);
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.b$a */
    /* loaded from: classes4.dex */
    private static final class C6680a implements Comparator<Format> {
        private C6680a() {
        }

        /* renamed from: a */
        public int compare(Format format, Format format2) {
            return format2.f17195d - format.f17195d;
        }
    }
}
