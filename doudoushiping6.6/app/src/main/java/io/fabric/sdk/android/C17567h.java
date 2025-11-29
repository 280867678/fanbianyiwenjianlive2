package io.fabric.sdk.android;

import io.fabric.sdk.android.services.common.C17642u;
import io.fabric.sdk.android.services.concurrency.AbstractC17655d;
import io.fabric.sdk.android.services.concurrency.Priority;
import io.fabric.sdk.android.services.concurrency.UnmetDependencyException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.h */
/* loaded from: classes.dex */
public class C17567h<Result> extends AbstractC17655d<Void, Void, Result> {

    /* renamed from: d */
    private static final String f55772d = "KitInitialization";

    /* renamed from: a */
    final AbstractC17568i<Result> f55773a;

    public C17567h(AbstractC17568i<Result> iVar) {
        this.f55773a = iVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.fabric.sdk.android.services.concurrency.AsyncTask
    /* renamed from: a */
    public void mo17748a() {
        super.mo17748a();
        C17642u a = m18037a("onPreExecute");
        try {
            try {
                boolean p_ = this.f55773a.mo18007p_();
                a.m17754b();
                if (p_) {
                    return;
                }
            } catch (UnmetDependencyException e) {
                throw e;
            } catch (Exception e2) {
                C17558d.m18063i().mo17992e(C17558d.f55732a, "Failure onPreExecute()", e2);
                a.m17754b();
            }
            m17740a(true);
        } catch (Throwable th) {
            a.m17754b();
            m17740a(true);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Result mo17739a(Void... voidArr) {
        C17642u a = m18037a("doInBackground");
        Result i = !m17730f() ? this.f55773a.mo18008i() : null;
        a.m17754b();
        return i;
    }

    @Override // io.fabric.sdk.android.services.concurrency.AsyncTask
    /* renamed from: a */
    protected void mo17744a(Result result) {
        this.f55773a.m18033a((AbstractC17568i<Result>) result);
        this.f55773a.f55777l.mo18038a((AbstractC17564g<Result>) result);
    }

    @Override // io.fabric.sdk.android.services.concurrency.AsyncTask
    /* renamed from: b */
    protected void mo17737b(Result result) {
        this.f55773a.m18031b((AbstractC17568i<Result>) result);
        this.f55773a.f55777l.mo18039a(new InitializationException(this.f55773a.mo18014b() + " Initialization was cancelled"));
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17655d, io.fabric.sdk.android.services.concurrency.AbstractC17660g
    /* renamed from: b */
    public Priority mo17717b() {
        return Priority.HIGH;
    }

    /* renamed from: a */
    private C17642u m18037a(String str) {
        C17642u uVar = new C17642u(this.f55773a.mo18014b() + "." + str, f55772d);
        uVar.m17755a();
        return uVar;
    }
}
