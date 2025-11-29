package com;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import arm.u7;
import java.io.IOException;

/* compiled from: ۢۖۢۢۖۢۖۖۢۢۢۢۢۢۖۖۢۖۢۖۢۢۖۖۢۖۖۖۢۖ */
/* renamed from: com.bx */
/* loaded from: classes6.dex */
public final class C3797bx implements u7<ParcelFileDescriptor> {

    /* renamed from: a */
    public final C3796bw f11163a;

    public C3797bx(ParcelFileDescriptor parcelFileDescriptor) {
        this.f11163a = new C3796bw(parcelFileDescriptor);
    }

    /* renamed from: c */
    public static boolean m57870c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    /* renamed from: a */
    public ParcelFileDescriptor m57872a() {
        C3796bw bwVar = this.f11163a;
        if (bwVar != null) {
            try {
                Os.lseek(bwVar.f11162a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return bwVar.f11162a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        } else {
            throw null;
        }
    }

    /* renamed from: b */
    public void m57871b() {
    }
}
