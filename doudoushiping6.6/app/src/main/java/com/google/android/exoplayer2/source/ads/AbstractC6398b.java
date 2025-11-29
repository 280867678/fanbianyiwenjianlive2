package com.google.android.exoplayer2.source.ads;

import android.view.ViewGroup;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.C6785j;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.ads.b */
/* loaded from: classes4.dex */
public interface AbstractC6398b {

    /* renamed from: com.google.android.exoplayer2.source.ads.b$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6399a {
        /* renamed from: a */
        void mo49521a();

        /* renamed from: a */
        void mo49520a(AdsMediaSource.AdLoadException adLoadException, C6785j jVar);

        /* renamed from: a */
        void mo49519a(C6395a aVar);

        /* renamed from: b */
        void mo49518b();
    }

    /* renamed from: a */
    void m49526a();

    /* renamed from: a */
    void m49525a(int i, int i2, IOException iOException);

    /* renamed from: a */
    void m49524a(AbstractC6242i iVar, AbstractC6399a aVar, ViewGroup viewGroup);

    /* renamed from: a */
    void m49523a(int... iArr);

    /* renamed from: b */
    void m49522b();
}
