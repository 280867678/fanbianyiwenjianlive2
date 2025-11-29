package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Predicate;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.upstream.-$$Lambda$HttpDataSource$o2aZq1U3VuZMiJMBGf5bdq5nNDk  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$HttpDataSource$o2aZq1U3VuZMiJMBGf5bdq5nNDk implements Predicate {
    public static final /* synthetic */ $$Lambda$HttpDataSource$o2aZq1U3VuZMiJMBGf5bdq5nNDk INSTANCE = new $$Lambda$HttpDataSource$o2aZq1U3VuZMiJMBGf5bdq5nNDk();

    private /* synthetic */ $$Lambda$HttpDataSource$o2aZq1U3VuZMiJMBGf5bdq5nNDk() {
    }

    @Override // com.google.common.base.Predicate
    public final boolean apply(Object obj) {
        return Util.toLowerInvariant((String) obj);
    }
}
