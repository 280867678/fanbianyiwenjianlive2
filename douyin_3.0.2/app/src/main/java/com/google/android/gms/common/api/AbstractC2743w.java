package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.concurrent.GuardedBy;

@ShowFirstParty
/* renamed from: com.google.android.gms.common.api.w */
/* loaded from: classes.dex */
public abstract class AbstractC2743w {
    @GuardedBy("sLock")

    /* renamed from: a */
    private static final Map<Object, AbstractC2743w> f19262a = new WeakHashMap();

    /* renamed from: b */
    private static final Object f19263b = new Object();

    /* renamed from: a */
    public abstract void m19314a(int i);
}
