package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.p004a.p005a.p008c.Function;
import androidx.work.impl.utils.p069b.AbstractC1391a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.d */
/* loaded from: classes.dex */
public class LiveDataUtils {
    /* renamed from: a */
    public static <In, Out> LiveData<Out> m34472a(@NonNull LiveData<In> liveData, @NonNull Function<In, Out> aVar, @NonNull AbstractC1391a aVar2) {
        Object obj = new Object();
        MediatorLiveData mVar = new MediatorLiveData();
        mVar.m37129a(liveData, new C13941(aVar2, obj, aVar, mVar));
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDataUtils.java */
    /* renamed from: androidx.work.impl.utils.d$1 */
    /* loaded from: classes.dex */
    public class C13941 implements Observer<In> {

        /* renamed from: a */
        Out f9968a = null;

        /* renamed from: b */
        final /* synthetic */ AbstractC1391a f9969b;

        /* renamed from: c */
        final /* synthetic */ Object f9970c;

        /* renamed from: d */
        final /* synthetic */ Function f9971d;

        /* renamed from: e */
        final /* synthetic */ MediatorLiveData f9972e;

        C13941(AbstractC1391a aVar, Object obj, Function aVar2, MediatorLiveData mVar) {
            this.f9969b = aVar;
            this.f9970c = obj;
            this.f9971d = aVar2;
            this.f9972e = mVar;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a */
        public void mo8377a(@Nullable final In in) {
            this.f9969b.mo34478b(new Runnable() { // from class: androidx.work.impl.utils.d.1.1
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
                        androidx.work.impl.utils.d$1 r0 = androidx.work.impl.utils.LiveDataUtils.C13941.this
                        java.lang.Object r0 = r0.f9970c
                        monitor-enter(r0)
                        androidx.work.impl.utils.d$1 r1 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        androidx.a.a.c.a r1 = r1.f9971d     // Catch: all -> 0x0040
                        java.lang.Object r2 = r2     // Catch: all -> 0x0040
                        java.lang.Object r1 = r1.mo34461a(r2)     // Catch: all -> 0x0040
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        Out r2 = r2.f9968a     // Catch: all -> 0x0040
                        if (r2 != 0) goto L_0x0023
                        if (r1 == 0) goto L_0x0023
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        r2.f9968a = r1     // Catch: all -> 0x0040
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        androidx.lifecycle.m r2 = r2.f9972e     // Catch: all -> 0x0040
                        r2.mo37125a(r1)     // Catch: all -> 0x0040
                        goto L_0x003e
                    L_0x0023:
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        Out r2 = r2.f9968a     // Catch: all -> 0x0040
                        if (r2 == 0) goto L_0x003e
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        Out r2 = r2.f9968a     // Catch: all -> 0x0040
                        boolean r2 = r2.equals(r1)     // Catch: all -> 0x0040
                        if (r2 != 0) goto L_0x003e
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        r2.f9968a = r1     // Catch: all -> 0x0040
                        androidx.work.impl.utils.d$1 r2 = androidx.work.impl.utils.LiveDataUtils.C13941.this     // Catch: all -> 0x0040
                        androidx.lifecycle.m r2 = r2.f9972e     // Catch: all -> 0x0040
                        r2.mo37125a(r1)     // Catch: all -> 0x0040
                    L_0x003e:
                        monitor-exit(r0)     // Catch: all -> 0x0040
                        return
                    L_0x0040:
                        r1 = move-exception
                        monitor-exit(r0)     // Catch: all -> 0x0040
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.LiveDataUtils.C13941.RunnableC13951.run():void");
                }
            });
        }
    }

    private LiveDataUtils() {
    }
}
