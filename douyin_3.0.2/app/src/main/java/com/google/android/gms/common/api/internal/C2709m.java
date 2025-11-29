package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.common.internal.C2793aa;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.m */
/* loaded from: classes.dex */
public class C2709m {

    /* renamed from: a */
    private final Set<C2705l<?>> f19229a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public final <L> C2705l<L> m19396a(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        C2705l<L> b = m19394b(l, looper, str);
        this.f19229a.add(b);
        return b;
    }

    /* renamed from: a */
    public final void m19397a() {
        for (C2705l<?> lVar : this.f19229a) {
            lVar.m19402b();
        }
        this.f19229a.clear();
    }

    @KeepForSdk
    /* renamed from: b */
    public static <L> C2705l<L> m19394b(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        C2793aa.m19049a(l, "Listener must not be null");
        C2793aa.m19049a(looper, "Looper must not be null");
        C2793aa.m19049a(str, (Object) "Listener type must not be null");
        return new C2705l<>(looper, l, str);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <L> C2705l.C2706a<L> m19395a(@NonNull L l, @NonNull String str) {
        C2793aa.m19049a(l, "Listener must not be null");
        C2793aa.m19049a(str, (Object) "Listener type must not be null");
        C2793aa.m19047a(str, (Object) "Listener type must not be empty");
        return new C2705l.C2706a<>(l, str);
    }
}
