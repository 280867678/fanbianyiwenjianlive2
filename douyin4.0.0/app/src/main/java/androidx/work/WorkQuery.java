package androidx.work;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.s */
/* loaded from: classes.dex */
public final class WorkQuery {

    /* renamed from: a */
    private final List<String> f10056a;

    /* renamed from: b */
    private final List<String> f10057b;

    /* renamed from: c */
    private final List<WorkInfo.State> f10058c;

    WorkQuery(@NonNull C1419a aVar) {
        this.f10056a = aVar.f10059a;
        this.f10057b = aVar.f10060b;
        this.f10058c = aVar.f10061c;
    }

    @NonNull
    /* renamed from: a */
    public List<String> m34363a() {
        return this.f10056a;
    }

    @NonNull
    /* renamed from: b */
    public List<String> m34362b() {
        return this.f10057b;
    }

    @NonNull
    /* renamed from: c */
    public List<WorkInfo.State> m34361c() {
        return this.f10058c;
    }

    /* compiled from: WorkQuery.java */
    /* renamed from: androidx.work.s$a */
    /* loaded from: classes.dex */
    public static final class C1419a {

        /* renamed from: a */
        List<String> f10059a = new ArrayList();

        /* renamed from: b */
        List<String> f10060b = new ArrayList();

        /* renamed from: c */
        List<WorkInfo.State> f10061c = new ArrayList();

        private C1419a() {
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        /* renamed from: a */
        public static C1419a m34359a(@NonNull List<String> list) {
            C1419a aVar = new C1419a();
            aVar.m34356d(list);
            return aVar;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        /* renamed from: b */
        public static C1419a m34358b(@NonNull List<String> list) {
            C1419a aVar = new C1419a();
            aVar.m34355e(list);
            return aVar;
        }

        @NonNull
        @SuppressLint({"BuilderSetStyle"})
        /* renamed from: c */
        public static C1419a m34357c(@NonNull List<WorkInfo.State> list) {
            C1419a aVar = new C1419a();
            aVar.m34354f(list);
            return aVar;
        }

        @NonNull
        /* renamed from: d */
        public C1419a m34356d(@NonNull List<String> list) {
            this.f10059a.addAll(list);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C1419a m34355e(@NonNull List<String> list) {
            this.f10060b.addAll(list);
            return this;
        }

        @NonNull
        /* renamed from: f */
        public C1419a m34354f(@NonNull List<WorkInfo.State> list) {
            this.f10061c.addAll(list);
            return this;
        }

        @NonNull
        /* renamed from: a */
        public WorkQuery m34360a() {
            if (!this.f10059a.isEmpty() || !this.f10060b.isEmpty() || !this.f10061c.isEmpty()) {
                return new WorkQuery(this);
            }
            throw new IllegalArgumentException("Must specify uniqueNames, tags or states when building a WorkQuery");
        }
    }
}
