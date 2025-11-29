package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.f1;
import com.google.android.gms.common.internal.g1;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.dynamic.f;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class v extends g1 {

    /* renamed from: d  reason: collision with root package name */
    private int f6120d;

    /* JADX INFO: Access modifiers changed from: protected */
    public v(byte[] bArr) {
        a0.a(bArr.length == 25);
        this.f6120d = Arrays.hashCode(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static byte[] a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.common.internal.f1
    public final int c() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        d zzb;
        if (obj != null && (obj instanceof f1)) {
            try {
                f1 f1Var = (f1) obj;
                if (f1Var.c() == hashCode() && (zzb = f1Var.zzb()) != null) {
                    return Arrays.equals(v(), (byte[]) f.c(zzb));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f6120d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte[] v();

    @Override // com.google.android.gms.common.internal.f1
    public final d zzb() {
        return f.a(v());
    }
}
