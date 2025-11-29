package tencent.p467o9;

import java.util.concurrent.Callable;
import tencent.p620t7.AbstractC5403a;
import tencent.p620t7.AbstractC5415h;

/* compiled from: CrashlyticsBackgroundWorker.java */
/* renamed from: tencent.o9.n */
/* loaded from: classes.dex */
public class C4072n implements AbstractC5403a<Void, T> {

    /* renamed from: a */
    public final /* synthetic */ Callable f16299a;

    public C4072n(CrashlyticsBackgroundWorker mVar, Callable callable) {
        this.f16299a = callable;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
    @Override // tencent.p620t7.AbstractC5403a
    /* renamed from: a */
    public T mo3388a(AbstractC5415h<Void> hVar) {
        return this.f16299a.call();
    }
}
