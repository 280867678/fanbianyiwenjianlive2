package com;

import android.util.Log;
import arm.ed;
import arm.o7;
import java.io.File;
import java.io.IOException;

/* compiled from: ۢۢۖۢۖۢۢۖۖۢۖۢۖۢۖۖۖۖۢۢۢۖۢۖۖۖۢۢۢۢ */
/* renamed from: com.et */
/* loaded from: classes6.dex */
public class C4602et implements o7<ed> {
    /* renamed from: a */
    public EnumC4561eO m55345a(C7637iC iCVar) {
        return EnumC4561eO.SOURCE;
    }

    /* renamed from: a */
    public boolean m55344a(Object obj, File file, C7637iC iCVar) {
        try {
            C8511my.m42207a(((C4366dF) ((AbstractC2394aN) obj).mo67801d()).f12802a.f12801a.f15385a.mo57238e().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }
}
