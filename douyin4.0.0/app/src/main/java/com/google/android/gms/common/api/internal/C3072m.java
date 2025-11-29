package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.common.internal.C3156aa;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.m */
/* loaded from: classes.dex */
public class C3072m {

    /* renamed from: a */
    private final Set<C3068l<?>> f21255a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public final <L> C3068l<L> m21981a(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        C3068l<L> b = m21979b(l, looper, str);
        this.f21255a.add(b);
        return b;
    }

    /* renamed from: a */
    public final void m21982a() {
        for (C3068l<?> lVar : this.f21255a) {
            lVar.m21987b();
        }
        this.f21255a.clear();
    }

    @KeepForSdk
    /* renamed from: b */
    public static <L> C3068l<L> m21979b(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        C3156aa.m21634a(l, "Listener must not be null");
        C3156aa.m21634a(looper, "Looper must not be null");
        C3156aa.m21634a(str, (Object) "Listener type must not be null");
        return new C3068l<>(looper, l, str);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <L> C3068l.C3069a<L> m21980a(@NonNull L l, @NonNull String str) {
        C3156aa.m21634a(l, "Listener must not be null");
        C3156aa.m21634a(str, (Object) "Listener type must not be null");
        C3156aa.m21632a(str, (Object) "Listener type must not be empty");
        return new C3068l.C3069a<>(l, str);
    }
}
