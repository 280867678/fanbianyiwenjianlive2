package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.r  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class WorkQuery {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f2409a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f2410b;

    /* renamed from: c  reason: collision with root package name */
    private final List<WorkInfo.State> f2411c;

    /* compiled from: WorkQuery.java */
    /* renamed from: androidx.work.r$a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        List<String> f2412a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        List<String> f2413b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        List<WorkInfo.State> f2414c = new ArrayList();

        private a() {
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static a d(@NonNull List<WorkInfo.State> list) {
            a aVar = new a();
            aVar.a(list);
            return aVar;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static a e(@NonNull List<String> list) {
            a aVar = new a();
            aVar.b(list);
            return aVar;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        public static a f(@NonNull List<String> list) {
            a aVar = new a();
            aVar.c(list);
            return aVar;
        }

        @NonNull
        public a a(@NonNull List<WorkInfo.State> list) {
            this.f2414c.addAll(list);
            return this;
        }

        @NonNull
        public a b(@NonNull List<String> list) {
            this.f2413b.addAll(list);
            return this;
        }

        @NonNull
        public a c(@NonNull List<String> list) {
            this.f2412a.addAll(list);
            return this;
        }

        @NonNull
        public WorkQuery a() {
            if (!this.f2412a.isEmpty() || !this.f2413b.isEmpty() || !this.f2414c.isEmpty()) {
                return new WorkQuery(this);
            }
            throw new IllegalArgumentException("Must specify uniqueNames, tags or states when building a WorkQuery");
        }
    }

    WorkQuery(@NonNull a aVar) {
        this.f2409a = aVar.f2412a;
        this.f2410b = aVar.f2413b;
        this.f2411c = aVar.f2414c;
    }

    @NonNull
    public List<WorkInfo.State> a() {
        return this.f2411c;
    }

    @NonNull
    public List<String> b() {
        return this.f2410b;
    }

    @NonNull
    public List<String> c() {
        return this.f2409a;
    }
}
