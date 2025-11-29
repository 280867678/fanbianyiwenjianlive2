package com.zackratos.ultimatebarx.ultimatebarx.rom;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseRom.kt */
/* loaded from: classes2.dex */
public abstract class BaseRom implements Rom {
    @Override // com.zackratos.ultimatebarx.ultimatebarx.rom.Rom
    /* renamed from: a */
    public boolean mo6149a(@NotNull Context context) {
        Intrinsics.m3921d(context, "context");
        if (mo6150b(context)) {
            return mo6151c(context);
        }
        return com.zackratos.ultimatebarx.ultimatebarx.extension.Context.m6164a(context);
    }

    /* renamed from: b */
    public abstract boolean mo6150b(@NotNull Context context);

    /* renamed from: c */
    public boolean mo6151c(@NotNull Context context) {
        Intrinsics.m3921d(context, "context");
        return false;
    }
}
