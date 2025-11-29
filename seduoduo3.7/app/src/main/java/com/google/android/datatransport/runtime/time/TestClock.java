package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class TestClock implements Clock {

    /* renamed from: a */
    public final AtomicLong f13690a;

    @Override // com.google.android.datatransport.runtime.time.Clock
    /* renamed from: a */
    public long mo30823a() {
        return this.f13690a.get();
    }
}
