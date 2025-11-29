package com.zackratos.ultimatebarx.ultimatebarx;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UltimateBarXInitializer.kt */
/* loaded from: classes2.dex */
public final class UltimateBarXInitializer implements Initializer<Unit> {
    @Override // androidx.startup.Initializer
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo6271a(@NotNull Context context) {
        Intrinsics.m3921d(context, "context");
        UltimateBarXManager.f35041a.m6226a().m6251a(context);
    }

    @Override // androidx.startup.Initializer
    @NotNull
    /* renamed from: a */
    public List<Class<? extends Initializer<?>>> mo6272a() {
        return new ArrayList();
    }
}
