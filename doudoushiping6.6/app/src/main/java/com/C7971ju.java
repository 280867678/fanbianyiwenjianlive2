package com;

import android.util.Log;
import arm.h7;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ۖۢۖۢۖۢۢۢۖۢۢۖۖۖۖۖۖۢۢۢۢۖۢۢۖۢۢۢۖۢ */
/* renamed from: com.ju */
/* loaded from: classes6.dex */
public class C7971ju implements h7<ByteBuffer> {
    /* renamed from: a */
    public boolean m43676a(Object obj, File file, C7637iC iCVar) {
        try {
            C8511my.m42207a((ByteBuffer) obj, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
