package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.l;
import androidx.lifecycle.o;

/* compiled from: LiveDataUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDataUtils.java */
    /* loaded from: classes.dex */
    public class a implements o<In> {

        /* renamed from: a  reason: collision with root package name */
        Out f2360a = null;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.t.a f2361b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Object f2362c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b.a.a.d.a f2363d;
        final /* synthetic */ l e;

        /* compiled from: LiveDataUtils.java */
        /* renamed from: androidx.work.impl.utils.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0072a implements Runnable {
            final /* synthetic */ Object o0;

            RunnableC0072a(Object obj) {
                this.o0 = obj;
            }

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
                    androidx.work.impl.utils.d$a r0 = androidx.work.impl.utils.d.a.this
                    java.lang.Object r0 = r0.f2362c
                    monitor-enter(r0)
                    androidx.work.impl.utils.d$a r1 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    b.a.a.d.a r1 = r1.f2363d     // Catch: all -> 0x0040
                    java.lang.Object r2 = r3.o0     // Catch: all -> 0x0040
                    java.lang.Object r1 = r1.a(r2)     // Catch: all -> 0x0040
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    Out r2 = r2.f2360a     // Catch: all -> 0x0040
                    if (r2 != 0) goto L_0x0023
                    if (r1 == 0) goto L_0x0023
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    r2.f2360a = r1     // Catch: all -> 0x0040
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    androidx.lifecycle.l r2 = r2.e     // Catch: all -> 0x0040
                    r2.a(r1)     // Catch: all -> 0x0040
                    goto L_0x003e
                L_0x0023:
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    Out r2 = r2.f2360a     // Catch: all -> 0x0040
                    if (r2 == 0) goto L_0x003e
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    Out r2 = r2.f2360a     // Catch: all -> 0x0040
                    boolean r2 = r2.equals(r1)     // Catch: all -> 0x0040
                    if (r2 != 0) goto L_0x003e
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    r2.f2360a = r1     // Catch: all -> 0x0040
                    androidx.work.impl.utils.d$a r2 = androidx.work.impl.utils.d.a.this     // Catch: all -> 0x0040
                    androidx.lifecycle.l r2 = r2.e     // Catch: all -> 0x0040
                    r2.a(r1)     // Catch: all -> 0x0040
                L_0x003e:
                    monitor-exit(r0)     // Catch: all -> 0x0040
                    return
                L_0x0040:
                    r1 = move-exception
                    monitor-exit(r0)     // Catch: all -> 0x0040
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.d.a.RunnableC0072a.run():void");
            }
        }

        a(androidx.work.impl.utils.t.a aVar, Object obj, b.a.a.d.a aVar2, l lVar) {
            this.f2361b = aVar;
            this.f2362c = obj;
            this.f2363d = aVar2;
            this.e = lVar;
        }

        @Override // androidx.lifecycle.o
        public void a(@Nullable In in) {
            this.f2361b.b(new RunnableC0072a(in));
        }
    }

    private d() {
    }

    public static <In, Out> LiveData<Out> a(@NonNull LiveData<In> liveData, @NonNull b.a.a.d.a<In, Out> aVar, @NonNull androidx.work.impl.utils.t.a aVar2) {
        Object obj = new Object();
        l lVar = new l();
        lVar.a(liveData, new a(aVar2, obj, aVar, lVar));
        return lVar;
    }
}
