package com.zackratos.ultimatebarx.ultimatebarx.rom;

import android.content.Context;
import android.provider.Settings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MiuiRom.kt */
/* loaded from: classes2.dex */
public final class MiuiRom extends BaseRom {
    @Override // com.zackratos.ultimatebarx.ultimatebarx.rom.BaseRom
    /* renamed from: b */
    public boolean mo6150b(@NotNull Context context) {
        Intrinsics.m3921d(context, "context");
        return Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", -1) > 0;
    }

    @Override // com.zackratos.ultimatebarx.ultimatebarx.rom.BaseRom
    /* renamed from: c */
    public boolean mo6151c(@NotNull Context context) {
        Intrinsics.m3921d(context, "context");
        int c = com.zackratos.ultimatebarx.ultimatebarx.extension.Context.m6160c(context);
        return c > 0 && com.zackratos.ultimatebarx.ultimatebarx.extension.Context.m6159d(context) / c > 30;
    }
}
