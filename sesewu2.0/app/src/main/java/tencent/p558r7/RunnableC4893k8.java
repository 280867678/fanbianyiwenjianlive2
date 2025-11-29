package tencent.p558r7;

import android.os.RemoteException;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.k8 */
/* loaded from: classes.dex */
public final class RunnableC4893k8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C5016v f19034a;

    /* renamed from: b */
    public final /* synthetic */ String f19035b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC3698c1 f19036c;

    /* renamed from: d */
    public final /* synthetic */ C4773a9 f19037d;

    public RunnableC4893k8(C4773a9 a9Var, C5016v vVar, String str, AbstractC3698c1 c1Var) {
        this.f19037d = a9Var;
        this.f19034a = vVar;
        this.f19035b = str;
        this.f19036c = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4866i5 i5Var;
        byte[] bArr = null;
        try {
            try {
                C4773a9 a9Var = this.f19037d;
                AbstractC4960q3 q3Var = a9Var.f18670d;
                if (q3Var == null) {
                    a9Var.f18755a.mo4174d().f19578f.m3909a("Discarding data. Failed to send event to service to bundle");
                    i5Var = this.f19037d.f18755a;
                } else {
                    bArr = q3Var.mo3970b(this.f19034a, this.f19035b);
                    this.f19037d.m4346s();
                    i5Var = this.f19037d.f18755a;
                }
            } catch (RemoteException e) {
                this.f19037d.f18755a.mo4174d().f19578f.m3908b("Failed to send event to the service to bundle", e);
                i5Var = this.f19037d.f18755a;
            }
            i5Var.m4178A().m4033F(this.f19036c, bArr);
        } catch (Throwable th) {
            this.f19037d.f18755a.m4178A().m4033F(this.f19036c, bArr);
            throw th;
        }
    }
}
