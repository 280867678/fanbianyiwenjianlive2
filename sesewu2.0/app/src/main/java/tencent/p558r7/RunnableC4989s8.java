package tencent.p558r7;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.s8 */
/* loaded from: classes.dex */
public final class RunnableC4989s8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f19396a;

    /* renamed from: b */
    public final /* synthetic */ String f19397b;

    /* renamed from: c */
    public final /* synthetic */ String f19398c;

    /* renamed from: d */
    public final /* synthetic */ C4991sa f19399d;

    /* renamed from: e */
    public final /* synthetic */ boolean f19400e;

    /* renamed from: f */
    public final /* synthetic */ C4773a9 f19401f;

    public RunnableC4989s8(C4773a9 a9Var, AtomicReference atomicReference, String str, String str2, C4991sa saVar, boolean z) {
        this.f19401f = a9Var;
        this.f19396a = atomicReference;
        this.f19397b = str;
        this.f19398c = str2;
        this.f19399d = saVar;
        this.f19400e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C4773a9 a9Var;
        AbstractC4960q3 q3Var;
        synchronized (this.f19396a) {
            try {
                a9Var = this.f19401f;
                q3Var = a9Var.f18670d;
            } catch (RemoteException e) {
                this.f19401f.f18755a.mo4174d().f19578f.m3906d("(legacy) Failed to get user properties; remote exception", null, this.f19397b, e);
                this.f19396a.set(Collections.emptyList());
                atomicReference = this.f19396a;
            }
            if (q3Var == null) {
                a9Var.f18755a.mo4174d().f19578f.m3906d("(legacy) Failed to get user properties; not connected to service", null, this.f19397b, this.f19398c);
                this.f19396a.set(Collections.emptyList());
                this.f19396a.notify();
                return;
            }
            if (TextUtils.isEmpty(null)) {
                Objects.requireNonNull(this.f19399d, "null reference");
                this.f19396a.set(q3Var.mo3966k(this.f19397b, this.f19398c, this.f19400e, this.f19399d));
            } else {
                this.f19396a.set(q3Var.mo3964m(null, this.f19397b, this.f19398c, this.f19400e));
            }
            this.f19401f.m4346s();
            atomicReference = this.f19396a;
            atomicReference.notify();
        }
    }
}
