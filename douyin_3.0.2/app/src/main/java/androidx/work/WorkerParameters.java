package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.p067b.AbstractC1201a;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class WorkerParameters {
    @NonNull

    /* renamed from: a */
    private UUID f8041a;
    @NonNull

    /* renamed from: b */
    private Data f8042b;
    @NonNull

    /* renamed from: c */
    private Set<String> f8043c;
    @NonNull

    /* renamed from: d */
    private C1112a f8044d;

    /* renamed from: e */
    private int f8045e;
    @NonNull

    /* renamed from: f */
    private Executor f8046f;
    @NonNull

    /* renamed from: g */
    private AbstractC1201a f8047g;
    @NonNull

    /* renamed from: h */
    private WorkerFactory f8048h;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.work.WorkerParameters$a */
    /* loaded from: classes.dex */
    public static class C1112a {
        @NonNull

        /* renamed from: a */
        public List<String> f8049a = Collections.emptyList();
        @NonNull

        /* renamed from: b */
        public List<Uri> f8050b = Collections.emptyList();
        @RequiresApi(28)

        /* renamed from: c */
        public Network f8051c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkerParameters(@NonNull UUID uuid, @NonNull Data dVar, @NonNull Collection<String> collection, @NonNull C1112a aVar, int i, @NonNull Executor executor, @NonNull AbstractC1201a aVar2, @NonNull WorkerFactory mVar) {
        this.f8041a = uuid;
        this.f8042b = dVar;
        this.f8043c = new HashSet(collection);
        this.f8044d = aVar;
        this.f8045e = i;
        this.f8046f = executor;
        this.f8047g = aVar2;
        this.f8048h = mVar;
    }

    @NonNull
    /* renamed from: a */
    public UUID m30995a() {
        return this.f8041a;
    }

    @NonNull
    /* renamed from: b */
    public Data m30994b() {
        return this.f8042b;
    }

    @NonNull
    /* renamed from: c */
    public Set<String> m30993c() {
        return this.f8043c;
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: d */
    public List<Uri> m30992d() {
        return this.f8044d.f8050b;
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: e */
    public List<String> m30991e() {
        return this.f8044d.f8049a;
    }

    @Nullable
    @RequiresApi(28)
    /* renamed from: f */
    public Network m30990f() {
        return this.f8044d.f8051c;
    }

    /* renamed from: g */
    public int m30989g() {
        return this.f8045e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public Executor m30988h() {
        return this.f8046f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public AbstractC1201a m30987i() {
        return this.f8047g;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: j */
    public WorkerFactory m30986j() {
        return this.f8048h;
    }
}
