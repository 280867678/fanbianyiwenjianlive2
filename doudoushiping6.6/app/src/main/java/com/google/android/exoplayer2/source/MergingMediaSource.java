package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class MergingMediaSource extends AbstractC6461e<Integer> {

    /* renamed from: a */
    private static final int f19892a = -1;

    /* renamed from: b */
    private final AbstractC6541s[] f19893b;

    /* renamed from: c */
    private final ArrayList<AbstractC6541s> f19894c;

    /* renamed from: d */
    private final AbstractC6466g f19895d;

    /* renamed from: e */
    private AbstractC5959af f19896e;

    /* renamed from: f */
    private Object f19897f;

    /* renamed from: g */
    private int f19898g;

    /* renamed from: h */
    private IllegalMergeException f19899h;

    /* loaded from: classes4.dex */
    public static final class IllegalMergeException extends IOException {
        public static final int REASON_PERIOD_COUNT_MISMATCH = 0;
        public final int reason;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.google.android.exoplayer2.source.MergingMediaSource$IllegalMergeException$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC6352a {
        }

        public IllegalMergeException(int i) {
            this.reason = i;
        }
    }

    public MergingMediaSource(AbstractC6541s... sVarArr) {
        this(new C6517i(), sVarArr);
    }

    public MergingMediaSource(AbstractC6466g gVar, AbstractC6541s... sVarArr) {
        this.f19893b = sVarArr;
        this.f19895d = gVar;
        this.f19894c = new ArrayList<>(Arrays.asList(sVarArr));
        this.f19898g = -1;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        super.mo48930a(iVar, z);
        for (int i = 0; i < this.f19893b.length; i++) {
            m49273a((MergingMediaSource) Integer.valueOf(i), this.f19893b[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
        IllegalMergeException illegalMergeException = this.f19899h;
        if (illegalMergeException == null) {
            super.mo48923b();
            return;
        }
        throw illegalMergeException;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        AbstractC6539r[] rVarArr = new AbstractC6539r[this.f19893b.length];
        for (int i = 0; i < rVarArr.length; i++) {
            rVarArr[i] = this.f19893b[i].mo48928a(aVar, bVar);
        }
        return new C6582u(this.f19895d, rVarArr);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        C6582u uVar = (C6582u) rVar;
        int i = 0;
        while (true) {
            AbstractC6541s[] sVarArr = this.f19893b;
            if (i < sVarArr.length) {
                sVarArr[i].mo48929a(uVar.f21033a[i]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        super.mo48931a();
        this.f19896e = null;
        this.f19897f = null;
        this.f19898g = -1;
        this.f19899h = null;
        this.f19894c.clear();
        Collections.addAll(this.f19894c, this.f19893b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48989a(Integer num, AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        if (this.f19899h == null) {
            this.f19899h = m49641a(afVar);
        }
        if (this.f19899h == null) {
            this.f19894c.remove(sVar);
            if (sVar == this.f19893b[0]) {
                this.f19896e = afVar;
                this.f19897f = obj;
            }
            if (this.f19894c.isEmpty()) {
                m49516a(this.f19896e, this.f19897f);
            }
        }
    }

    /* renamed from: a */
    private IllegalMergeException m49641a(AbstractC5959af afVar) {
        if (this.f19898g == -1) {
            this.f19898g = afVar.mo48981c();
            return null;
        } else if (afVar.mo48981c() != this.f19898g) {
            return new IllegalMergeException(0);
        } else {
            return null;
        }
    }
}
