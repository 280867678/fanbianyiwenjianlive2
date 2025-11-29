package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.p004a.p005a.p008c.Function;
import androidx.work.impl.utils.p067b.AbstractC1201a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.d */
/* loaded from: classes.dex */
public class LiveDataUtils {
    /* renamed from: a */
    public static <In, Out> LiveData<Out> m30560a(@NonNull LiveData<In> liveData, @NonNull Function<In, Out> aVar, @NonNull AbstractC1201a aVar2) {
        Object obj = new Object();
        MediatorLiveData oVar = new MediatorLiveData();
        oVar.m33448a(liveData, new C12051(aVar2, obj, aVar, oVar));
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDataUtils.java */
    /* renamed from: androidx.work.impl.utils.d$1 */
    /* loaded from: classes.dex */
    public static class C12051 implements Observer<In> {

        /* renamed from: a */
        Out f8495a = null;

        /* renamed from: b */
        final /* synthetic */ AbstractC1201a f8496b;

        /* renamed from: c */
        final /* synthetic */ Object f8497c;

        /* renamed from: d */
        final /* synthetic */ Function f8498d;

        /* renamed from: e */
        final /* synthetic */ MediatorLiveData f8499e;

        C12051(AbstractC1201a aVar, Object obj, Function aVar2, MediatorLiveData oVar) {
            this.f8496b = aVar;
            this.f8497c = obj;
            this.f8498d = aVar2;
            this.f8499e = oVar;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo30559a(@Nullable final In in) {
            this.f8496b.mo30567b(new Runnable() { // from class: androidx.work.impl.utils.d.1.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, Out] */
                /* JADX WARN: Unknown variable types count: 1 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r3 = this;
                        androidx.work.impl.utils.d$1 r0 = androidx.work.impl.utils.LiveDataUtils.C12051.this
                        java.lang.Object r0 = r0.f8497c
                        monitor-enter(r0)
                        androidx.work.impl.utils.d$1 r1 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        androidx.a.a.c.a r1 = r1.f8498d     // Catch: all -> 0x0040
                        java.lang.Object r2 = r2     // Catch: all -> 0x0040
                        java.lang.Object r1 = r1.mo30645a(r2)     // Catch: all -> 0x0040
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        Out r2 = r2.f8495a     // Catch: all -> 0x0040
                        if (r2 != 0) goto L_0x0023
                        if (r1 == 0) goto L_0x0023
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        r2.f8495a = r1     // Catch: all -> 0x0040
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        androidx.lifecycle.o r2 = r2.f8499e     // Catch: all -> 0x0040
                        r2.mo33444a(r1)     // Catch: all -> 0x0040
                        goto L_0x003e
                    L_0x0023:
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        Out r2 = r2.f8495a     // Catch: all -> 0x0040
                        if (r2 == 0) goto L_0x003e
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        Out r2 = r2.f8495a     // Catch: all -> 0x0040
                        boolean r2 = r2.equals(r1)     // Catch: all -> 0x0040
                        if (r2 != 0) goto L_0x003e
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        r2.f8495a = r1     // Catch: all -> 0x0040
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C12051.this     // Catch: all -> 0x0040
                        androidx.lifecycle.o r2 = r2.f8499e     // Catch: all -> 0x0040
                        r2.mo33444a(r1)     // Catch: all -> 0x0040
                    L_0x003e:
                        monitor-exit(r0)     // Catch: all -> 0x0040
                        return
                    L_0x0040:
                        r1 = move-exception
                        monitor-exit(r0)     // Catch: all -> 0x0040
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.LiveDataUtils.C12051.RunnableC12061.run():void");
                }
            });
        }
    }

    private LiveDataUtils() {
    }
}
