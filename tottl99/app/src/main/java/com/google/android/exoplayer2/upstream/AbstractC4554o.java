package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.o */
/* loaded from: classes.dex */
public interface AbstractC4554o extends AbstractC4514k {

    /* renamed from: com.google.android.exoplayer2.upstream.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC4555a {
        /* renamed from: createDataSource */
        AbstractC4554o mo33091createDataSource();
    }

    /* renamed from: a */
    long mo7588a(C4558r c4558r);

    void close();

    /* renamed from: d */
    void mo8484d(AbstractC4517l0 abstractC4517l0);

    /* renamed from: j */
    Map<String, List<String>> mo8485j();

    /* renamed from: n */
    Uri mo7590n();
}
