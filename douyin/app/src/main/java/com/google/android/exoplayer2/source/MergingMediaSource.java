package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.upstream.b;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class MergingMediaSource extends e<Integer> {
    private static final int D0 = -1;
    private Object A0;
    private int B0;
    private IllegalMergeException C0;
    private final s[] w0;
    private final ArrayList<s> x0;
    private final g y0;
    private a0 z0;

    /* loaded from: classes.dex */
    public static final class IllegalMergeException extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Reason {
        }

        public IllegalMergeException(int i) {
            this.reason = i;
        }
    }

    public MergingMediaSource(s... sVarArr) {
        this(new i(), sVarArr);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void c() {
        super.c();
        this.z0 = null;
        this.A0 = null;
        this.B0 = -1;
        this.C0 = null;
        this.x0.clear();
        Collections.addAll(this.x0, this.w0);
    }

    public MergingMediaSource(g gVar, s... sVarArr) {
        this.w0 = sVarArr;
        this.y0 = gVar;
        this.x0 = new ArrayList<>(Arrays.asList(sVarArr));
        this.B0 = -1;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void a(g gVar, boolean z) {
        super.a(gVar, z);
        for (int i = 0; i < this.w0.length; i++) {
            a((MergingMediaSource) Integer.valueOf(i), this.w0[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.s
    public void a() throws IOException {
        IllegalMergeException illegalMergeException = this.C0;
        if (illegalMergeException == null) {
            super.a();
            return;
        }
        throw illegalMergeException;
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, b bVar) {
        r[] rVarArr = new r[this.w0.length];
        for (int i = 0; i < rVarArr.length; i++) {
            rVarArr[i] = this.w0[i].a(aVar, bVar);
        }
        return new u(this.y0, rVarArr);
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        u uVar = (u) rVar;
        int i = 0;
        while (true) {
            s[] sVarArr = this.w0;
            if (i < sVarArr.length) {
                sVarArr[i].a(uVar.o0[i]);
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Integer num, s sVar, a0 a0Var, @Nullable Object obj) {
        if (this.C0 == null) {
            this.C0 = a(a0Var);
        }
        if (this.C0 == null) {
            this.x0.remove(sVar);
            if (sVar == this.w0[0]) {
                this.z0 = a0Var;
                this.A0 = obj;
            }
            if (this.x0.isEmpty()) {
                a(this.z0, this.A0);
            }
        }
    }

    private IllegalMergeException a(a0 a0Var) {
        if (this.B0 == -1) {
            this.B0 = a0Var.a();
            return null;
        } else if (a0Var.a() != this.B0) {
            return new IllegalMergeException(0);
        } else {
            return null;
        }
    }
}
