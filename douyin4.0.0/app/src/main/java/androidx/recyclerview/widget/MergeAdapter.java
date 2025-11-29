package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class MergeAdapter extends RecyclerView.Adapter<RecyclerView.AbstractC0959t> {

    /* renamed from: a */
    static final String f7420a = "MergeAdapter";

    /* renamed from: b */
    private final MergeAdapterController f7421b;

    @SafeVarargs
    public MergeAdapter(@NonNull RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t>... adapterArr) {
        this(Config.f7422c, adapterArr);
    }

    @SafeVarargs
    public MergeAdapter(@NonNull Config config, @NonNull RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t>... adapterArr) {
        this(config, Arrays.asList(adapterArr));
    }

    public MergeAdapter(@NonNull List<RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t>> list) {
        this(Config.f7422c, list);
    }

    public MergeAdapter(@NonNull Config config, @NonNull List<RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t>> list) {
        this.f7421b = new MergeAdapterController(this, config);
        for (RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> adapter : list) {
            m36761a(adapter);
        }
        super.setHasStableIds(this.f7421b.m36069d());
    }

    /* renamed from: a */
    public boolean m36761a(@NonNull RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> adapter) {
        return this.f7421b.m36086a((RecyclerView.Adapter<RecyclerView.AbstractC0959t>) adapter);
    }

    /* renamed from: a */
    public boolean m36763a(int i, @NonNull RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> adapter) {
        return this.f7421b.m36088a(i, (RecyclerView.Adapter<RecyclerView.AbstractC0959t>) adapter);
    }

    /* renamed from: b */
    public boolean m36760b(@NonNull RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> adapter) {
        return this.f7421b.m36078b((RecyclerView.Adapter<RecyclerView.AbstractC0959t>) adapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.f7421b.m36079b(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.AbstractC0959t onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return this.f7421b.m36087a(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.AbstractC0959t tVar, int i) {
        this.f7421b.m36083a(tVar, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the MergeAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setStateRestorationPolicy(@NonNull RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the MergeAdapter. This value is inferred from added adapters");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.f7421b.m36089a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36762a(@NonNull RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy) {
        super.setStateRestorationPolicy(stateRestorationPolicy);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f7421b.m36090a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.AbstractC0959t tVar) {
        return this.f7421b.m36067d(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.AbstractC0959t tVar) {
        this.f7421b.m36084a(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.AbstractC0959t tVar) {
        this.f7421b.m36077b(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.AbstractC0959t tVar) {
        this.f7421b.m36072c(tVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f7421b.m36082a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f7421b.m36076b(recyclerView);
    }

    @NonNull
    /* renamed from: a */
    public List<RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t>> m36764a() {
        return Collections.unmodifiableList(this.f7421b.m36075c());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int findRelativeAdapterPositionIn(@NonNull RecyclerView.Adapter<? extends RecyclerView.AbstractC0959t> adapter, @NonNull RecyclerView.AbstractC0959t tVar, int i) {
        return this.f7421b.m36085a(adapter, tVar, i);
    }

    /* loaded from: classes.dex */
    public static class Config {
        @NonNull

        /* renamed from: c */
        public static final Config f7422c = new Config(true, StableIdMode.NO_STABLE_IDS);

        /* renamed from: a */
        public final boolean f7423a;
        @NonNull

        /* renamed from: b */
        public final StableIdMode f7424b;

        /* loaded from: classes.dex */
        public enum StableIdMode {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        Config(boolean z, @NonNull StableIdMode stableIdMode) {
            this.f7423a = z;
            this.f7424b = stableIdMode;
        }

        /* renamed from: androidx.recyclerview.widget.MergeAdapter$Config$a */
        /* loaded from: classes.dex */
        public static class C0921a {

            /* renamed from: a */
            private boolean f7426a;

            /* renamed from: b */
            private StableIdMode f7427b = StableIdMode.NO_STABLE_IDS;

            @NonNull
            /* renamed from: a */
            public C0921a m36757a(boolean z) {
                this.f7426a = z;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public C0921a m36758a(@NonNull StableIdMode stableIdMode) {
                this.f7427b = stableIdMode;
                return this;
            }

            @NonNull
            /* renamed from: a */
            public Config m36759a() {
                return new Config(this.f7426a, this.f7427b);
            }
        }
    }
}
