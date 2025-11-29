package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzi;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class zze extends zzj {

    /* renamed from: a */
    public int f20124a;

    public zze(byte[] bArr) {
        Preconditions.m24854a(bArr.length == 25);
        this.f20124a = Arrays.hashCode(bArr);
    }

    /* renamed from: a */
    public static byte[] m24708a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public boolean equals(Object obj) {
        IObjectWrapper l;
        if (obj != null && (obj instanceof zzi)) {
            try {
                zzi zziVar = (zzi) obj;
                if (zziVar.mo24706m() == hashCode() && (l = zziVar.mo24707l()) != null) {
                    return Arrays.equals(mo24705t(), (byte[]) ObjectWrapper.m24692c(l));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20124a;
    }

    @Override // com.google.android.gms.common.internal.zzi
    /* renamed from: l */
    public final IObjectWrapper mo24707l() {
        return ObjectWrapper.m24693a(mo24705t());
    }

    @Override // com.google.android.gms.common.internal.zzi
    /* renamed from: m */
    public final int mo24706m() {
        return hashCode();
    }

    /* renamed from: t */
    public abstract byte[] mo24705t();
}
