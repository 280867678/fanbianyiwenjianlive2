package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC3204be;
import com.google.android.gms.common.internal.AbstractC3203bd;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.dynamic.BinderC3356f;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.q */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3274q extends AbstractBinderC3204be {

    /* renamed from: a */
    private int f21665a;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractBinderC3274q(byte[] bArr) {
        C3156aa.m21627b(bArr.length == 25);
        this.f21665a = Arrays.hashCode(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract byte[] mo21105c();

    public int hashCode() {
        return this.f21665a;
    }

    public boolean equals(Object obj) {
        AbstractC3352d a;
        if (obj == null || !(obj instanceof AbstractC3203bd)) {
            return false;
        }
        try {
            AbstractC3203bd bdVar = (AbstractC3203bd) obj;
            if (bdVar.mo21245b() == hashCode() && (a = bdVar.mo21247a()) != null) {
                return Arrays.equals(mo21105c(), (byte[]) BinderC3356f.m20923a(a));
            }
            return false;
        } catch (RemoteException e) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC3203bd
    /* renamed from: a */
    public final AbstractC3352d mo21247a() {
        return BinderC3356f.m20922a(mo21105c());
    }

    @Override // com.google.android.gms.common.internal.AbstractC3203bd
    /* renamed from: b */
    public final int mo21245b() {
        return hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static byte[] m21246a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
