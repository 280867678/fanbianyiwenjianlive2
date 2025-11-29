package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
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

    /* renamed from: a  reason: collision with root package name */
    private UUID f2157a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private d f2158b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private Set<String> f2159c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private a f2160d;
    private int e;
    @NonNull
    private Executor f;
    @NonNull
    private androidx.work.impl.utils.t.a g;
    @NonNull
    private t h;
    @NonNull
    private n i;
    @NonNull
    private g j;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public List<String> f2161a = Collections.emptyList();
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public List<Uri> f2162b = Collections.emptyList();
        @RequiresApi(28)

        /* renamed from: c  reason: collision with root package name */
        public Network f2163c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkerParameters(@NonNull UUID uuid, @NonNull d dVar, @NonNull Collection<String> collection, @NonNull a aVar, @IntRange(from = 0) int i, @NonNull Executor executor, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull t tVar, @NonNull n nVar, @NonNull g gVar) {
        this.f2157a = uuid;
        this.f2158b = dVar;
        this.f2159c = new HashSet(collection);
        this.f2160d = aVar;
        this.e = i;
        this.f = executor;
        this.g = aVar2;
        this.h = tVar;
        this.i = nVar;
        this.j = gVar;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Executor a() {
        return this.f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public g b() {
        return this.j;
    }

    @NonNull
    public UUID c() {
        return this.f2157a;
    }

    @NonNull
    public d d() {
        return this.f2158b;
    }

    @Nullable
    @RequiresApi(28)
    public Network e() {
        return this.f2160d.f2163c;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public n f() {
        return this.i;
    }

    @IntRange(from = 0)
    public int g() {
        return this.e;
    }

    @NonNull
    public Set<String> h() {
        return this.f2159c;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public androidx.work.impl.utils.t.a i() {
        return this.g;
    }

    @NonNull
    @RequiresApi(24)
    public List<String> j() {
        return this.f2160d.f2161a;
    }

    @NonNull
    @RequiresApi(24)
    public List<Uri> k() {
        return this.f2160d.f2162b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public t l() {
        return this.h;
    }
}
