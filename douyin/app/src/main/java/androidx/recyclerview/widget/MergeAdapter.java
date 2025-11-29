package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class MergeAdapter extends RecyclerView.Adapter<RecyclerView.a0> {

    /* renamed from: b  reason: collision with root package name */
    static final String f1534b = "MergeAdapter";

    /* renamed from: a  reason: collision with root package name */
    private final u f1535a;

    /* loaded from: classes.dex */
    public static class Config {
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        public static final Config f1536c = new Config(true, StableIdMode.NO_STABLE_IDS);

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1537a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final StableIdMode f1538b;

        /* loaded from: classes.dex */
        public enum StableIdMode {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private boolean f1539a;

            /* renamed from: b  reason: collision with root package name */
            private StableIdMode f1540b = StableIdMode.NO_STABLE_IDS;

            @NonNull
            public a a(boolean z) {
                this.f1539a = z;
                return this;
            }

            @NonNull
            public a a(@NonNull StableIdMode stableIdMode) {
                this.f1540b = stableIdMode;
                return this;
            }

            @NonNull
            public Config a() {
                return new Config(this.f1539a, this.f1540b);
            }
        }

        Config(boolean z, @NonNull StableIdMode stableIdMode) {
            this.f1537a = z;
            this.f1538b = stableIdMode;
        }
    }

    @SafeVarargs
    public MergeAdapter(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0>... adapterArr) {
        this(Config.f1536c, adapterArr);
    }

    public boolean a(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter) {
        return this.f1535a.a((RecyclerView.Adapter<RecyclerView.a0>) adapter);
    }

    public boolean b(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter) {
        return this.f1535a.b((RecyclerView.Adapter<RecyclerView.a0>) adapter);
    }

    @NonNull
    public List<RecyclerView.Adapter<? extends RecyclerView.a0>> d() {
        return Collections.unmodifiableList(this.f1535a.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int findRelativeAdapterPositionIn(@NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter, @NonNull RecyclerView.a0 a0Var, int i) {
        return this.f1535a.a(adapter, a0Var, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f1535a.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.f1535a.a(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.f1535a.b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f1535a.a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.a0 a0Var, int i) {
        this.f1535a.a(a0Var, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return this.f1535a.a(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f1535a.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.a0 a0Var) {
        return this.f1535a.b(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.a0 a0Var) {
        this.f1535a.c(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.a0 a0Var) {
        this.f1535a.d(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.a0 a0Var) {
        this.f1535a.e(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the MergeAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setStateRestorationPolicy(@NonNull RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the MergeAdapter. This value is inferred from added adapters");
    }

    @SafeVarargs
    public MergeAdapter(@NonNull Config config, @NonNull RecyclerView.Adapter<? extends RecyclerView.a0>... adapterArr) {
        this(config, Arrays.asList(adapterArr));
    }

    public boolean a(int i, @NonNull RecyclerView.Adapter<? extends RecyclerView.a0> adapter) {
        return this.f1535a.a(i, (RecyclerView.Adapter<RecyclerView.a0>) adapter);
    }

    public MergeAdapter(@NonNull List<RecyclerView.Adapter<? extends RecyclerView.a0>> list) {
        this(Config.f1536c, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@NonNull RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        super.setStateRestorationPolicy(stateRestorationPolicy);
    }

    public MergeAdapter(@NonNull Config config, @NonNull List<RecyclerView.Adapter<? extends RecyclerView.a0>> list) {
        this.f1535a = new u(this, config);
        for (RecyclerView.Adapter<? extends RecyclerView.a0> adapter : list) {
            a(adapter);
        }
        super.setHasStableIds(this.f1535a.d());
    }
}
