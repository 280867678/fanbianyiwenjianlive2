package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.p069b.AbstractC1391a;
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
    private UUID f9430a;
    @NonNull

    /* renamed from: b */
    private Data f9431b;
    @NonNull

    /* renamed from: c */
    private Set<String> f9432c;
    @NonNull

    /* renamed from: d */
    private C1295a f9433d;

    /* renamed from: e */
    private int f9434e;
    @NonNull

    /* renamed from: f */
    private Executor f9435f;
    @NonNull

    /* renamed from: g */
    private AbstractC1391a f9436g;
    @NonNull

    /* renamed from: h */
    private WorkerFactory f9437h;
    @NonNull

    /* renamed from: i */
    private ProgressUpdater f9438i;
    @NonNull

    /* renamed from: j */
    private ForegroundUpdater f9439j;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.work.WorkerParameters$a */
    /* loaded from: classes.dex */
    public static class C1295a {
        @NonNull

        /* renamed from: a */
        public List<String> f9440a = Collections.emptyList();
        @NonNull

        /* renamed from: b */
        public List<Uri> f9441b = Collections.emptyList();
        @RequiresApi(28)

        /* renamed from: c */
        public Network f9442c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkerParameters(@NonNull UUID uuid, @NonNull Data dVar, @NonNull Collection<String> collection, @NonNull C1295a aVar, @IntRange(from = 0) int i, @NonNull Executor executor, @NonNull AbstractC1391a aVar2, @NonNull WorkerFactory uVar, @NonNull ProgressUpdater nVar, @NonNull ForegroundUpdater gVar) {
        this.f9430a = uuid;
        this.f9431b = dVar;
        this.f9432c = new HashSet(collection);
        this.f9433d = aVar;
        this.f9434e = i;
        this.f9435f = executor;
        this.f9436g = aVar2;
        this.f9437h = uVar;
        this.f9438i = nVar;
        this.f9439j = gVar;
    }

    @NonNull
    /* renamed from: a */
    public UUID m34977a() {
        return this.f9430a;
    }

    @NonNull
    /* renamed from: b */
    public Data m34976b() {
        return this.f9431b;
    }

    @NonNull
    /* renamed from: c */
    public Set<String> m34975c() {
        return this.f9432c;
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: d */
    public List<Uri> m34974d() {
        return this.f9433d.f9441b;
    }

    @NonNull
    @RequiresApi(24)
    /* renamed from: e */
    public List<String> m34973e() {
        return this.f9433d.f9440a;
    }

    @Nullable
    @RequiresApi(28)
    /* renamed from: f */
    public Network m34972f() {
        return this.f9433d.f9442c;
    }

    @IntRange(from = 0)
    /* renamed from: g */
    public int m34971g() {
        return this.f9434e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public Executor m34970h() {
        return this.f9435f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public AbstractC1391a m34969i() {
        return this.f9436g;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: j */
    public WorkerFactory m34968j() {
        return this.f9437h;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: k */
    public ProgressUpdater m34967k() {
        return this.f9438i;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public ForegroundUpdater m34966l() {
        return this.f9439j;
    }
}
