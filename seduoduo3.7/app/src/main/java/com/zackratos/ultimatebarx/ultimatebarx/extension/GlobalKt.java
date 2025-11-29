package com.zackratos.ultimatebarx.ultimatebarx.extension;

import android.text.TextUtils;
import com.lody.virtual.client.core.RomChecker;
import com.zackratos.ultimatebarx.ultimatebarx.rom.EmuiRom;
import com.zackratos.ultimatebarx.ultimatebarx.rom.FuntouchRom;
import com.zackratos.ultimatebarx.ultimatebarx.rom.MiuiRom;
import com.zackratos.ultimatebarx.ultimatebarx.rom.OtherRom;
import com.zackratos.ultimatebarx.ultimatebarx.rom.Rom;
import org.jetbrains.annotations.NotNull;

/* compiled from: Global.kt */
/* loaded from: classes2.dex */
public final class GlobalKt {
    @NotNull
    /* renamed from: a */
    public static final Rom m6157a() {
        if (!TextUtils.isEmpty(m6156a("ro.miui.ui.version.name"))) {
            return new MiuiRom();
        }
        if (!TextUtils.isEmpty(m6156a("ro.build.version.emui"))) {
            return new EmuiRom();
        }
        if (!TextUtils.isEmpty(m6156a(RomChecker.KEY_VERSION_VIVO))) {
            return new FuntouchRom();
        }
        return new OtherRom();
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0054: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:20:0x0054 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m6156a(java.lang.String r4) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.<init>()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r3 = "getprop "
            r2.append(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.append(r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.Process r4 = r1.exec(r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r3 = "p"
            kotlin.jvm.internal.Intrinsics.m3932a(r4, r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r4 = 1024(0x400, float:1.435E-42)
            r1.<init>(r2, r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r4 = r1.readLine()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L53
            r1.close()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L53
            r1.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r0 = move-exception
            r0.printStackTrace()
        L3e:
            return r4
        L3f:
            r4 = move-exception
            goto L45
        L41:
            r4 = move-exception
            goto L55
        L43:
            r4 = move-exception
            r1 = r0
        L45:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L52
            r1.close()     // Catch: java.io.IOException -> L4e
            goto L52
        L4e:
            r4 = move-exception
            r4.printStackTrace()
        L52:
            return r0
        L53:
            r4 = move-exception
            r0 = r1
        L55:
            if (r0 == 0) goto L5f
            r0.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            r0.printStackTrace()
        L5f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zackratos.ultimatebarx.ultimatebarx.extension.GlobalKt.m6156a(java.lang.String):java.lang.String");
    }
}
