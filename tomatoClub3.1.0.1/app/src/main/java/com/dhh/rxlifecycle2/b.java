package com.dhh.rxlifecycle2;

import io.reactivex.h;
import io.reactivex.l;
import io.reactivex.n;
import io.reactivex.s;
import io.reactivex.t;
import io.reactivex.z;

/* compiled from: LifecycleTransformer.java */
/* loaded from: classes.dex */
public class b<T> implements t<T, T>, h<T, T>, z<T, T>, l<T, T>, io.reactivex.d {
    private static final ns<ActivityEvent, ActivityEvent> b = new d();
    private n<?> a;

    /* compiled from: LifecycleTransformer.java */
    /* loaded from: classes.dex */
    class a implements ps<Boolean> {
        a(b bVar) {
        }

        /* renamed from: a */
        public boolean test(Boolean bool) throws Exception {
            return bool.booleanValue();
        }
    }

    /* compiled from: LifecycleTransformer.java */
    /* renamed from: com.dhh.rxlifecycle2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0010b implements bs<ActivityEvent, ActivityEvent, Boolean> {
        C0010b(b bVar) {
        }

        /* renamed from: a */
        public Boolean apply(ActivityEvent activityEvent, ActivityEvent activityEvent2) throws Exception {
            return Boolean.valueOf(activityEvent.equals(activityEvent2));
        }
    }

    /* compiled from: LifecycleTransformer.java */
    /* loaded from: classes.dex */
    class c implements ps<ActivityEvent> {
        final /* synthetic */ ActivityEvent a;

        c(b bVar, ActivityEvent activityEvent) {
            this.a = activityEvent;
        }

        /* renamed from: a */
        public boolean test(ActivityEvent activityEvent) throws Exception {
            return activityEvent.equals(this.a);
        }
    }

    /* compiled from: LifecycleTransformer.java */
    /* loaded from: classes.dex */
    static class d implements ns<ActivityEvent, ActivityEvent> {
        d() {
        }

        /* renamed from: a */
        public ActivityEvent apply(ActivityEvent activityEvent) throws Exception {
            switch (e.a[activityEvent.ordinal()]) {
                case 1:
                    return ActivityEvent.onDestory;
                case 2:
                    return ActivityEvent.onStop;
                case 3:
                    return ActivityEvent.onPause;
                case 4:
                    return ActivityEvent.onStop;
                case 5:
                    return ActivityEvent.onDestory;
                case 6:
                    throw new IllegalStateException("Cannot injectRxLifecycle to Activity lifecycle when outside of it.");
                default:
                    throw new UnsupportedOperationException("Binding to " + activityEvent + " not yet implemented");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifecycleTransformer.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class e {
        static final /* synthetic */ int[] a = new int[ActivityEvent.values().length];

        static {
            try {
                a[ActivityEvent.onCreate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ActivityEvent.onStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ActivityEvent.onResume.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ActivityEvent.onPause.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ActivityEvent.onStop.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ActivityEvent.onDestory.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(n<ActivityEvent> nVar) {
        n<ActivityEvent> share = nVar.share();
        this.a = n.combineLatest(share.take(1L).map(b), share.skip(1L), new C0010b(this)).filter(new a(this));
    }

    @Override // io.reactivex.t
    public s<T> apply(n<T> nVar) {
        return nVar.takeUntil(this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((b) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.a + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(n<ActivityEvent> nVar, ActivityEvent activityEvent) {
        this.a = nVar.filter(new c(this, activityEvent)).take(1L);
    }
}
