package com.google.android.exoplayer2.source;

/* loaded from: classes.dex */
public interface SequenceableLoader {

    /* loaded from: classes.dex */
    public interface Callback<T extends SequenceableLoader> {
        /* renamed from: a */
        void mo27029a(T t);
    }

    /* renamed from: b */
    boolean mo27023b(long j);

    /* renamed from: c */
    long mo27022c();

    /* renamed from: c */
    void mo27021c(long j);

    /* renamed from: g */
    long mo27017g();

    boolean isLoading();
}
