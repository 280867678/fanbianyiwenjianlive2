package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.impl.n.r;
import androidx.work.s;
import java.util.ArrayList;
import java.util.List;

/* compiled from: OneTimeWorkRequest.java */
/* loaded from: classes.dex */
public final class k extends s {

    /* compiled from: OneTimeWorkRequest.java */
    /* loaded from: classes.dex */
    public static final class a extends s.a<a, k> {
        public a(@NonNull Class<? extends ListenableWorker> cls) {
            super(cls);
            this.f2421c.f2311d = OverwritingInputMerger.class.getName();
        }

        @NonNull
        public a a(@NonNull Class<? extends h> cls) {
            this.f2421c.f2311d = cls.getName();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.work.s.a
        @NonNull
        public a c() {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.work.s.a
        @NonNull
        public k b() {
            if (!this.f2419a || Build.VERSION.SDK_INT < 23 || !this.f2421c.j.h()) {
                r rVar = this.f2421c;
                if (!rVar.q || Build.VERSION.SDK_INT < 23 || !rVar.j.h()) {
                    return new k(this);
                }
                throw new IllegalArgumentException("Cannot run in foreground with an idle mode constraint");
            }
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
        }
    }

    k(a aVar) {
        super(aVar.f2420b, aVar.f2421c, aVar.f2422d);
    }

    @NonNull
    public static k a(@NonNull Class<? extends ListenableWorker> cls) {
        return new a(cls).a();
    }

    @NonNull
    public static List<k> a(@NonNull List<Class<? extends ListenableWorker>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Class<? extends ListenableWorker> cls : list) {
            arrayList.add(new a(cls).a());
        }
        return arrayList;
    }
}
