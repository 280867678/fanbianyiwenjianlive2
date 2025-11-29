package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.concurrent.GuardedBy;

@ShowFirstParty
/* loaded from: classes.dex */
public abstract class w {
    @GuardedBy("sLock")

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Object, w> f5925a = new WeakHashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f5926b = new Object();

    public abstract void a(int i);
}
