package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC2841be;
import com.google.android.gms.common.internal.AbstractC2840bd;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.dynamic.BinderC2993f;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.q */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2911q extends AbstractBinderC2841be {

    /* renamed from: a */
    private int f19639a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractBinderC2911q(byte[] bArr) {
        C2793aa.m19042b(bArr.length == 25);
        this.f19639a = Arrays.hashCode(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract byte[] mo18520c();

    public int hashCode() {
        return this.f19639a;
    }

    public boolean equals(Object obj) {
        AbstractC2989d a;
        if (obj == null || !(obj instanceof AbstractC2840bd)) {
            return false;
        }
        try {
            AbstractC2840bd bdVar = (AbstractC2840bd) obj;
            if (bdVar.mo18660b() == hashCode() && (a = bdVar.mo18662a()) != null) {
                return Arrays.equals(mo18520c(), (byte[]) BinderC2993f.m18338a(a));
            }
            return false;
        } catch (RemoteException e) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2840bd
    /* renamed from: a */
    public final AbstractC2989d mo18662a() {
        return BinderC2993f.m18337a(mo18520c());
    }

    @Override // com.google.android.gms.common.internal.AbstractC2840bd
    /* renamed from: b */
    public final int mo18660b() {
        return hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static byte[] m18661a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
