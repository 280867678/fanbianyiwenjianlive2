package tencent.p558r7;

import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Objects;
import tencent.p465o7.AbstractC3698c1;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.r8 */
/* loaded from: classes.dex */
public final class RunnableC4977r8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f19367a;

    /* renamed from: b */
    public final /* synthetic */ String f19368b;

    /* renamed from: c */
    public final /* synthetic */ C4991sa f19369c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC3698c1 f19370d;

    /* renamed from: e */
    public final /* synthetic */ C4773a9 f19371e;

    public RunnableC4977r8(C4773a9 a9Var, String str, String str2, C4991sa saVar, AbstractC3698c1 c1Var) {
        this.f19371e = a9Var;
        this.f19367a = str;
        this.f19368b = str2;
        this.f19369c = saVar;
        this.f19370d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4866i5 i5Var;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                C4773a9 a9Var = this.f19371e;
                AbstractC4960q3 q3Var = a9Var.f18670d;
                if (q3Var == null) {
                    a9Var.f18755a.mo4174d().f19578f.m3907c("Failed to get conditional properties; not connected to service", this.f19367a, this.f19368b);
                    i5Var = this.f19371e.f18755a;
                } else {
                    Objects.requireNonNull(this.f19369c, "null reference");
                    arrayList = C4943oa.m3985u(q3Var.mo3958v(this.f19367a, this.f19368b, this.f19369c));
                    this.f19371e.m4346s();
                    i5Var = this.f19371e.f18755a;
                }
            } catch (RemoteException e) {
                this.f19371e.f18755a.mo4174d().f19578f.m3906d("Failed to get conditional properties; remote exception", this.f19367a, this.f19368b, e);
                i5Var = this.f19371e.f18755a;
            }
            i5Var.m4178A().m4035D(this.f19370d, arrayList);
        } catch (Throwable th) {
            this.f19371e.f18755a.m4178A().m4035D(this.f19370d, arrayList);
            throw th;
        }
    }
}
