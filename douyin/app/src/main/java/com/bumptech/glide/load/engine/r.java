package com.bumptech.glide.load.engine;

import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Jobs.java */
/* loaded from: classes.dex */
final class r {

    /* renamed from: a  reason: collision with root package name */
    private final Map<c, l<?>> f3854a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<c, l<?>> f3855b = new HashMap();

    @VisibleForTesting
    Map<c, l<?>> a() {
        return Collections.unmodifiableMap(this.f3854a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(c cVar, l<?> lVar) {
        Map<c, l<?>> a2 = a(lVar.g());
        if (lVar.equals(a2.get(cVar))) {
            a2.remove(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l<?> a(c cVar, boolean z) {
        return a(z).get(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c cVar, l<?> lVar) {
        a(lVar.g()).put(cVar, lVar);
    }

    private Map<c, l<?>> a(boolean z) {
        return z ? this.f3855b : this.f3854a;
    }
}
