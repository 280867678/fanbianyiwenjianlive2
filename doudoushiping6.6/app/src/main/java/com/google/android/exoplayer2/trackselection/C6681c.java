package com.google.android.exoplayer2.trackselection;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.trackselection.c */
/* loaded from: classes4.dex */
public final class C6681c extends AbstractC6678b {

    /* renamed from: a */
    private final int f21820a;
    @AbstractC0209ag

    /* renamed from: b */
    private final Object f21821b;

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public int mo48339a() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: a */
    public void mo48335a(long j, long j2, long j3) {
    }

    /* renamed from: com.google.android.exoplayer2.trackselection.c$a */
    /* loaded from: classes4.dex */
    public static final class C6682a implements AbstractC6687f.AbstractC6688a {

        /* renamed from: a */
        private final int f21822a;
        @AbstractC0209ag

        /* renamed from: b */
        private final Object f21823b;

        public C6682a() {
            this.f21822a = 0;
            this.f21823b = null;
        }

        public C6682a(int i, @AbstractC0209ag Object obj) {
            this.f21822a = i;
            this.f21823b = obj;
        }

        /* renamed from: a */
        public C6681c mo48322b(TrackGroup trackGroup, int... iArr) {
            boolean z = true;
            if (iArr.length != 1) {
                z = false;
            }
            C6808a.m47824a(z);
            return new C6681c(trackGroup, iArr[0], this.f21822a, this.f21823b);
        }
    }

    public C6681c(TrackGroup trackGroup, int i) {
        this(trackGroup, i, 0, null);
    }

    public C6681c(TrackGroup trackGroup, int i, int i2, @AbstractC0209ag Object obj) {
        super(trackGroup, i);
        this.f21820a = i2;
        this.f21821b = obj;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    /* renamed from: b */
    public int mo48332b() {
        return this.f21820a;
    }

    @Override // com.google.android.exoplayer2.trackselection.AbstractC6687f
    @AbstractC0209ag
    /* renamed from: c */
    public Object mo48330c() {
        return this.f21821b;
    }
}
