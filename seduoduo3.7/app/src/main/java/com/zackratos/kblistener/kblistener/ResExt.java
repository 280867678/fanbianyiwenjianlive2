package com.zackratos.kblistener.kblistener;

import android.content.res.Resources;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.zackratos.kblistener.kblistener.ResExtKt */
/* loaded from: classes2.dex */
public final class ResExt {
    /* renamed from: a */
    public static final int m6306a(int i) {
        Resources system = Resources.getSystem();
        Intrinsics.m3926b(system, "Resources.getSystem()");
        return (int) TypedValue.applyDimension(1, i, system.getDisplayMetrics());
    }
}
