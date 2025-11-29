package com.seven.movie.community.mvp.ui.adapter.content;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.util.ProviderDelegate;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\bJ\u0018\u0010 \u001a\u00020\u00172\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\"H\u0016J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0006R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "manager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "imageCanClick", "", "isEdit", "layoutManager", "getManager", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "setManager", "movieAdapterProvider", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider;", "movieCanClick", "videoCallBack", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "getViewType", "", "model", "onAttachedToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "registerItemProvider", "setEdit", "edit", "setImageClick", "setMovieClick", "b", "setNewData", "p0", "", "setVideoCallBack", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityContentAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    private boolean imageCanClick = true;
    private boolean isEdit;
    private LayoutManager layoutManager;
    @NotNull
    private LayoutManager manager;
    private MovieAdapterProvider movieAdapterProvider;
    private boolean movieCanClick = true;
    private MovieAdapterProvider$VideoInitCallBack videoCallBack;

    public CommunityContentAdapter(@NotNull LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, ConstantUtils.BUNDLE_VALUE_MANAGER);
        super(new ArrayList());
        this.manager = layoutManager;
    }

    @NotNull
    public final LayoutManager getManager() {
        return this.manager;
    }

    public final void setManager(@NotNull LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "<set-?>");
        this.manager = layoutManager;
    }

    public void registerItemProvider() {
        for (Number intValue : CollectionsKt.listOf(new Integer[]{Integer.valueOf(0), Integer.valueOf(2), Integer.valueOf(1)})) {
            int intValue2 = intValue.intValue();
            ProviderDelegate providerDelegate = this.mProviderDelegate;
            BaseItemProvider contentAdapterProvider = new ContentAdapterProvider(intValue2, this.manager);
            contentAdapterProvider.setImageClick(this.imageCanClick);
            Unit unit = Unit.INSTANCE;
            providerDelegate.registerProvider(contentAdapterProvider);
        }
        this.movieAdapterProvider = new MovieAdapterProvider(this.videoCallBack);
        MovieAdapterProvider movieAdapterProvider = this.movieAdapterProvider;
        if (movieAdapterProvider != null) {
            movieAdapterProvider.setMovieCanClick(this.movieCanClick);
        }
        movieAdapterProvider = this.movieAdapterProvider;
        if (movieAdapterProvider != null) {
            movieAdapterProvider.setEdit(this.isEdit);
        }
        this.mProviderDelegate.registerProvider(this.movieAdapterProvider);
    }

    public final void setVideoCallBack(@NotNull MovieAdapterProvider$VideoInitCallBack movieAdapterProvider$VideoInitCallBack) {
        Intrinsics.checkNotNullParameter(movieAdapterProvider$VideoInitCallBack, "videoCallBack");
        this.videoCallBack = movieAdapterProvider$VideoInitCallBack;
    }

    protected int getViewType(@NotNull MultiTypeItem multiTypeItem) {
        Intrinsics.checkNotNullParameter(multiTypeItem, "model");
        return multiTypeItem.getItemType();
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.layoutManager = recyclerView.getLayoutManager();
        recyclerView = this.layoutManager;
        if (!(recyclerView instanceof GridLayoutManager)) {
            return;
        }
        if (recyclerView != null) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView;
            if (gridLayoutManager != null) {
                gridLayoutManager.setSpanSizeLookup(new CommunityContentAdapter$onAttachedToRecyclerView$$inlined$let$lambda$1(gridLayoutManager, this));
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
    }

    public void setNewData(@Nullable List<MultiTypeItem> list) {
        super.setNewData(list);
        finishInitialize();
    }

    public final void setMovieClick(boolean z) {
        this.movieCanClick = z;
    }

    public final void setImageClick(boolean z) {
        this.imageCanClick = z;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }
}
