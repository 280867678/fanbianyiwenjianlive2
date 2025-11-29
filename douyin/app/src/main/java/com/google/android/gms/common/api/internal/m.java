package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.l;
import com.google.android.gms.common.internal.a0;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@KeepForSdk
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final Set<l<?>> f5849a = Collections.newSetFromMap(new WeakHashMap());

    @KeepForSdk
    public static <L> l<L> b(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        a0.a(l, "Listener must not be null");
        a0.a(looper, "Looper must not be null");
        a0.a(str, (Object) "Listener type must not be null");
        return new l<>(looper, l, str);
    }

    public final <L> l<L> a(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        l<L> b2 = b(l, looper, str);
        this.f5849a.add(b2);
        return b2;
    }

    public final void a() {
        for (l<?> lVar : this.f5849a) {
            lVar.a();
        }
        this.f5849a.clear();
    }

    @KeepForSdk
    public static <L> l.a<L> a(@NonNull L l, @NonNull String str) {
        a0.a(l, "Listener must not be null");
        a0.a(str, (Object) "Listener type must not be null");
        a0.a(str, (Object) "Listener type must not be empty");
        return new l.a<>(l, str);
    }
}
