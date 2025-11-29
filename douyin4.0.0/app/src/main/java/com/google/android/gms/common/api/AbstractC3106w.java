package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.ShowFirstParty;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.concurrent.GuardedBy;

@ShowFirstParty
/* renamed from: com.google.android.gms.common.api.w */
/* loaded from: classes.dex */
public abstract class AbstractC3106w {
    @GuardedBy("sLock")

    /* renamed from: a */
    private static final Map<Object, AbstractC3106w> f21288a = new WeakHashMap();

    /* renamed from: b */
    private static final Object f21289b = new Object();

    /* renamed from: a */
    public abstract void m21899a(int i);
}
