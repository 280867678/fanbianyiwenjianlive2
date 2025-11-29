package p477jc.skeleton;

import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0231e;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0250x;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.RecyclerView;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.skeleton.RecyclerViewSkeletonScreen */
/* loaded from: classes.dex */
public class RecyclerViewSkeletonScreen implements SkeletonScreen {
    private final RecyclerView.Adapter mActualAdapter;
    private final RecyclerView mRecyclerView;
    private final boolean mRecyclerViewFrozen;
    private final SkeletonAdapter mSkeletonAdapter;

    private RecyclerViewSkeletonScreen(Builder builder) {
        this.mRecyclerView = builder.mRecyclerView;
        this.mActualAdapter = builder.mActualAdapter;
        this.mSkeletonAdapter = new SkeletonAdapter();
        this.mSkeletonAdapter.setItemCount(builder.mItemCount);
        this.mSkeletonAdapter.setLayoutReference(builder.mItemResID);
        this.mSkeletonAdapter.setArrayOfLayoutReferences(builder.mItemsResIDArray);
        this.mSkeletonAdapter.shimmer(builder.mShimmer);
        this.mSkeletonAdapter.setShimmerColor(builder.mShimmerColor);
        this.mSkeletonAdapter.setShimmerAngle(builder.mShimmerAngle);
        this.mSkeletonAdapter.setShimmerDuration(builder.mShimmerDuration);
        this.mRecyclerViewFrozen = builder.mFrozen;
    }

    @Override // p477jc.skeleton.SkeletonScreen
    public void show() {
        this.mRecyclerView.setAdapter(this.mSkeletonAdapter);
        if (!this.mRecyclerView.isComputingLayout() && this.mRecyclerViewFrozen) {
            this.mRecyclerView.setLayoutFrozen(true);
        }
    }

    @Override // p477jc.skeleton.SkeletonScreen
    public void hide() {
        this.mRecyclerView.setAdapter(this.mActualAdapter);
    }

    /* renamed from: jc.skeleton.RecyclerViewSkeletonScreen$Builder */
    /* loaded from: classes.dex */
    public static class Builder {
        private RecyclerView.Adapter mActualAdapter;
        private int[] mItemsResIDArray;
        private final RecyclerView mRecyclerView;
        private int mShimmerColor;
        private boolean mShimmer = true;
        private int mItemCount = 10;
        private int mItemResID = C1908R.C1912layout.jccore_layout_default_item_skeleton;
        private int mShimmerDuration = 1000;
        private int mShimmerAngle = 20;
        private boolean mFrozen = true;

        public Builder(RecyclerView recyclerView) {
            this.mRecyclerView = recyclerView;
            this.mShimmerColor = ContextCompat.getColor(recyclerView.getContext(), C1908R.color.jccore_shimmer_color);
        }

        public Builder adapter(RecyclerView.Adapter adapter) {
            this.mActualAdapter = adapter;
            return this;
        }

        public Builder count(int i) {
            this.mItemCount = i;
            return this;
        }

        public Builder shimmer(boolean z) {
            this.mShimmer = z;
            return this;
        }

        public Builder duration(int i) {
            this.mShimmerDuration = i;
            return this;
        }

        public Builder color(@AbstractC0239m int i) {
            this.mShimmerColor = ContextCompat.getColor(this.mRecyclerView.getContext(), i);
            return this;
        }

        public Builder angle(@AbstractC0250x(m72204a = 0, m72203b = 30) int i) {
            this.mShimmerAngle = i;
            return this;
        }

        public Builder load(@AbstractC0203aa int i) {
            this.mItemResID = i;
            return this;
        }

        public Builder loadArrayOfLayouts(@AbstractC0231e int[] iArr) {
            this.mItemsResIDArray = iArr;
            return this;
        }

        public Builder frozen(boolean z) {
            this.mFrozen = z;
            return this;
        }

        public RecyclerViewSkeletonScreen show() {
            RecyclerViewSkeletonScreen recyclerViewSkeletonScreen = new RecyclerViewSkeletonScreen(this);
            recyclerViewSkeletonScreen.show();
            return recyclerViewSkeletonScreen;
        }
    }
}
