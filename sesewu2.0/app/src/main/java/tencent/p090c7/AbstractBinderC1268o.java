package tencent.p090c7;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import tencent.p186f7.AbstractC1886j0;
import tencent.p341k7.AbstractC2846a;
import tencent.p341k7.BinderC2848b;
import tencent.p434n7.BinderC3412b;
import tencent.p434n7.C3413c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.o */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1268o extends BinderC3412b implements AbstractC1886j0 {

    /* renamed from: b */
    public static final /* synthetic */ int f6613b = 0;

    /* renamed from: a */
    public final int f6614a;

    public AbstractBinderC1268o(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        C5817h0.m2454h(bArr.length == 25);
        this.f6614a = Arrays.hashCode(bArr);
    }

    /* renamed from: B */
    public static byte[] m9493B(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    @Override // tencent.p434n7.BinderC3412b
    /* renamed from: A */
    public final boolean mo6824A(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            AbstractC2846a f = mo8666f();
            parcel2.writeNoException();
            C3413c.m6822b(parcel2, f);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            int i3 = this.f6614a;
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
    }

    /* renamed from: C */
    public abstract byte[] mo9492C();

    @Override // tencent.p186f7.AbstractC1886j0
    /* renamed from: e */
    public final int mo8667e() {
        return this.f6614a;
    }

    public final boolean equals(Object obj) {
        AbstractC2846a f;
        if (obj != null && (obj instanceof AbstractC1886j0)) {
            try {
                AbstractC1886j0 j0Var = (AbstractC1886j0) obj;
                if (j0Var.mo8667e() == this.f6614a && (f = j0Var.mo8666f()) != null) {
                    return Arrays.equals(mo9492C(), (byte[]) BinderC2848b.m7446C(f));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    @Override // tencent.p186f7.AbstractC1886j0
    /* renamed from: f */
    public final AbstractC2846a mo8666f() {
        return new BinderC2848b(mo9492C());
    }

    public final int hashCode() {
        return this.f6614a;
    }
}
