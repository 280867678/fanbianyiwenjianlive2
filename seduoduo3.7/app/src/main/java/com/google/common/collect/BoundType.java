package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes2.dex */
public enum BoundType {
    OPEN(false),
    CLOSED(true);
    

    /* renamed from: d */
    public final boolean f24831d;

    BoundType(boolean z) {
        this.f24831d = z;
    }

    /* renamed from: a */
    public static BoundType m18688a(boolean z) {
        return z ? CLOSED : OPEN;
    }
}
