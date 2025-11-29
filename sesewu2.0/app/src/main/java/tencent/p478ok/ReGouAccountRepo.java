package tencent.p478ok;

import android.util.Log;
import tencent.p048as.CompletableFromCallable;
import tencent.p362ks.Schedulers;
import tencent.p478ok.ReGouAccountRepo;
import tencent.p578rr.Completable;
import tencent.p609sr.AndroidSchedulers;
import tencent.p640tr.CompositeDisposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.Action;
import tencent.p703vs.C5964j;
import tencent.p826zr.CallbackCompletableObserver;

/* renamed from: tencent.ok.m */
/* loaded from: classes.dex */
public final class ReGouAccountRepo {

    /* renamed from: a */
    public static final ReGouAccountRepo f16490a = new ReGouAccountRepo();

    /* renamed from: b */
    public static boolean f16491b;

    /* compiled from: ReGouAccountRepo.kt */
    /* renamed from: tencent.ok.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC4178a {
        /* renamed from: a */
        void mo3503a();

        /* renamed from: b */
        void mo3502b();
    }

    /* renamed from: a */
    public final synchronized void m5316a(CompositeDisposable aVar, final AbstractC4178a aVar2) {
        C5964j.m2153e(aVar, "disposable");
        Log.d("ReGouDSPVideoFragment", C5964j.m2149i("reLogin ReGou current Login Status", Boolean.valueOf(f16491b)));
        if (!f16491b) {
            f16491b = true;
            Completable a = new CompletableFromCallable(CallableC4166a.f16477a).m3729d(Schedulers.f12965b).m3732a(AndroidSchedulers.m3436a());
            CallbackCompletableObserver eVar = new CallbackCompletableObserver(new AbstractC5960c() { // from class: tencent.ok.b
                @Override // tencent.p702vr.AbstractC5960c
                public final void accept(Object obj) {
                    ReGouAccountRepo.AbstractC4178a aVar3 = ReGouAccountRepo.AbstractC4178a.this;
                    Throwable th = (Throwable) obj;
                    if (aVar3 != null) {
                        aVar3.mo3503a();
                    }
                    ReGouAccountRepo.f16491b = false;
                }
            }, new Action() { // from class: tencent.ok.c
                @Override // tencent.p702vr.Action
                public final void run() {
                    ReGouAccountRepo.AbstractC4178a aVar3 = ReGouAccountRepo.AbstractC4178a.this;
                    if (aVar3 != null) {
                        aVar3.mo3502b();
                    }
                    ReGouAccountRepo.f16491b = false;
                }
            });
            a.m3731b(eVar);
            aVar.mo1729c(eVar);
        }
    }
}
