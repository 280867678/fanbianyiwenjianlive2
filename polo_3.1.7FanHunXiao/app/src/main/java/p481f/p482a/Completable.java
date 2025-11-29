package p481f.p482a;

import p481f.p482a.p484b0.p486b.ObjectHelper;
import p481f.p482a.p484b0.p489e.p490a.CompletableAmb;
import p481f.p482a.p484b0.p489e.p490a.CompletableEmpty;
import p481f.p482a.p484b0.p489e.p490a.CompletableError;
import p481f.p482a.p484b0.p489e.p490a.CompletableFromUnsafeSource;
import p481f.p482a.p500e0.RxJavaPlugins;

/* renamed from: f.a.a */
/* loaded from: classes2.dex */
public abstract class Completable implements CompletableSource {
    /* renamed from: a */
    public static Completable m717a(CompletableSource... cVarArr) {
        ObjectHelper.m694a(cVarArr, "sources is null");
        if (cVarArr.length == 0) {
            return m720a();
        }
        if (cVarArr.length == 1) {
            return m719a(cVarArr[0]);
        }
        return RxJavaPlugins.m600a(new CompletableAmb(cVarArr, null));
    }

    /* renamed from: a */
    public static Completable m720a() {
        return RxJavaPlugins.m600a(CompletableEmpty.f20547a);
    }

    /* renamed from: a */
    public static Completable m718a(Throwable th) {
        ObjectHelper.m694a(th, "error is null");
        return RxJavaPlugins.m600a(new CompletableError(th));
    }

    /* renamed from: a */
    public static Completable m719a(CompletableSource cVar) {
        ObjectHelper.m694a(cVar, "source is null");
        if (cVar instanceof Completable) {
            return RxJavaPlugins.m600a((Completable) cVar);
        }
        return RxJavaPlugins.m600a(new CompletableFromUnsafeSource(cVar));
    }
}
