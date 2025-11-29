package tencent.p558r7;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import java.util.Objects;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.b8 */
/* loaded from: classes.dex */
public final class RunnableC4785b8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f18725a;

    /* renamed from: b */
    public final /* synthetic */ String f18726b;

    /* renamed from: c */
    public final /* synthetic */ C4991sa f18727c;

    /* renamed from: d */
    public final /* synthetic */ boolean f18728d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC3698c1 f18729e;

    /* renamed from: f */
    public final /* synthetic */ C4773a9 f18730f;

    public RunnableC4785b8(C4773a9 a9Var, String str, String str2, C4991sa saVar, boolean z, AbstractC3698c1 c1Var) {
        this.f18730f = a9Var;
        this.f18725a = str;
        this.f18726b = str2;
        this.f18727c = saVar;
        this.f18728d = z;
        this.f18729e = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        Bundle bundle;
        RemoteException e;
        Bundle bundle2 = new Bundle();
        try {
            C4773a9 a9Var = this.f18730f;
            AbstractC4960q3 q3Var = a9Var.f18670d;
            if (q3Var == null) {
                a9Var.f18755a.mo4174d().f19578f.m3907c("Failed to get user properties; not connected to service", this.f18725a, this.f18726b);
                this.f18730f.f18755a.m4178A().m4034E(this.f18729e, bundle2);
                return;
            }
            Objects.requireNonNull(this.f18727c, "null reference");
            List<C4895ka> k = q3Var.mo3966k(this.f18725a, this.f18726b, this.f18728d, this.f18727c);
            bundle = new Bundle();
            if (k != null) {
                for (C4895ka kaVar : k) {
                    String str = kaVar.f19043e;
                    if (str != null) {
                        bundle.putString(kaVar.f19040b, str);
                    } else {
                        Long l = kaVar.f19042d;
                        if (l != null) {
                            bundle.putLong(kaVar.f19040b, l.longValue());
                        } else {
                            Double d = kaVar.f19045g;
                            if (d != null) {
                                bundle.putDouble(kaVar.f19040b, d.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    this.f18730f.m4346s();
                    this.f18730f.f18755a.m4178A().m4034E(this.f18729e, bundle);
                } catch (RemoteException e2) {
                    e = e2;
                    this.f18730f.f18755a.mo4174d().f19578f.m3907c("Failed to get user properties; remote exception", this.f18725a, e);
                    this.f18730f.f18755a.m4178A().m4034E(this.f18729e, bundle);
                }
            } catch (Throwable th2) {
                th = th2;
                bundle2 = bundle;
                this.f18730f.f18755a.m4178A().m4034E(this.f18729e, bundle2);
                throw th;
            }
        } catch (RemoteException e3) {
            e = e3;
            bundle = bundle2;
        } catch (Throwable th3) {
            th = th3;
            this.f18730f.f18755a.m4178A().m4034E(this.f18729e, bundle2);
            throw th;
        }
    }
}
