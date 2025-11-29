package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.o */
/* loaded from: classes.dex */
public interface AbstractC4649o extends AbstractC4609k {

    /* renamed from: com.google.android.exoplayer2.upstream.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC4650a {
        /* renamed from: createDataSource */
        AbstractC4649o mo27661createDataSource();
    }

    /* renamed from: a */
    long mo7986a(C4653r c4653r);

    void close();

    /* renamed from: d */
    void mo11857d(AbstractC4612l0 abstractC4612l0);

    /* renamed from: j */
    Map<String, List<String>> mo7985j();

    /* renamed from: n */
    Uri mo7984n();
}
