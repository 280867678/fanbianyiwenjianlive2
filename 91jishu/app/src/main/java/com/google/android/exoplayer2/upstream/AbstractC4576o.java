package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.o */
/* loaded from: classes.dex */
public interface AbstractC4576o extends AbstractC4536k {

    /* renamed from: com.google.android.exoplayer2.upstream.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC4577a {
        /* renamed from: createDataSource */
        AbstractC4576o mo26626createDataSource();
    }

    /* renamed from: a */
    long mo7225a(C4580r c4580r);

    void close();

    /* renamed from: d */
    void mo10947d(AbstractC4539l0 abstractC4539l0);

    /* renamed from: j */
    Map<String, List<String>> mo7224j();

    /* renamed from: n */
    Uri mo7223n();
}
