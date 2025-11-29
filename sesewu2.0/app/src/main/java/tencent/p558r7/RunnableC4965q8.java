package tencent.p558r7;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.q8 */
/* loaded from: classes.dex */
public final class RunnableC4965q8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f19317a;

    /* renamed from: b */
    public final /* synthetic */ String f19318b;

    /* renamed from: c */
    public final /* synthetic */ String f19319c;

    /* renamed from: d */
    public final /* synthetic */ C4991sa f19320d;

    /* renamed from: e */
    public final /* synthetic */ C4773a9 f19321e;

    public RunnableC4965q8(C4773a9 a9Var, AtomicReference atomicReference, String str, String str2, C4991sa saVar) {
        this.f19321e = a9Var;
        this.f19317a = atomicReference;
        this.f19318b = str;
        this.f19319c = str2;
        this.f19320d = saVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        C4773a9 a9Var;
        AbstractC4960q3 q3Var;
        synchronized (this.f19317a) {
            try {
                a9Var = this.f19321e;
                q3Var = a9Var.f18670d;
            } catch (RemoteException e) {
                this.f19321e.f18755a.mo4174d().f19578f.m3906d("(legacy) Failed to get conditional properties; remote exception", null, this.f19318b, e);
                this.f19317a.set(Collections.emptyList());
                atomicReference = this.f19317a;
            }
            if (q3Var == null) {
                a9Var.f18755a.mo4174d().f19578f.m3906d("(legacy) Failed to get conditional properties; not connected to service", null, this.f19318b, this.f19319c);
                this.f19317a.set(Collections.emptyList());
                this.f19317a.notify();
                return;
            }
            if (TextUtils.isEmpty(null)) {
                Objects.requireNonNull(this.f19320d, "null reference");
                this.f19317a.set(q3Var.mo3958v(this.f19318b, this.f19319c, this.f19320d));
            } else {
                this.f19317a.set(q3Var.mo3960t(null, this.f19318b, this.f19319c));
            }
            this.f19321e.m4346s();
            atomicReference = this.f19317a;
            atomicReference.notify();
        }
    }
}
