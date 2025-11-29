package com.seven.movie.community.mvp.p073ui.adapter.content;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.chad.library.adapter.base.util.ProviderDelegate;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.community.mvp.p073ui.adapter.content.MovieAdapterProvider;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0016J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\bJ\u0018\u0010 \u001a\u00020\u00172\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\"H\u0016J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0006R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", ConstantUtils.BUNDLE_VALUE_MANAGER, "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "imageCanClick", "", "isEdit", "layoutManager", "getManager", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "setManager", "movieAdapterProvider", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider;", "movieCanClick", "videoCallBack", "Lcom/seven/movie/community/mvp/ui/adapter/content/MovieAdapterProvider$VideoInitCallBack;", "getViewType", "", "model", "onAttachedToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "registerItemProvider", "setEdit", "edit", "setImageClick", "setMovieClick", "b", "setNewData", "p0", "", "setVideoCallBack", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.content.CommunityContentAdapter */
/* loaded from: classes11.dex */
public final class CommunityContentAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    private boolean isEdit;
    private RecyclerView.LayoutManager layoutManager;
    @NotNull
    private RecyclerView.LayoutManager manager;
    private MovieAdapterProvider movieAdapterProvider;
    private MovieAdapterProvider.VideoInitCallBack videoCallBack;
    private boolean movieCanClick = true;
    private boolean imageCanClick = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityContentAdapter(@NotNull RecyclerView.LayoutManager manager) {
        super(new ArrayList());
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
    }

    @NotNull
    public final RecyclerView.LayoutManager getManager() {
        return this.manager;
    }

    public final void setManager(@NotNull RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "<set-?>");
        this.manager = layoutManager;
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        List<Number> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 2, 1});
        for (Number number : listOf) {
            int intValue = number.intValue();
            ProviderDelegate providerDelegate = this.mProviderDelegate;
            ContentAdapterProvider contentAdapterProvider = new ContentAdapterProvider(intValue, this.manager);
            contentAdapterProvider.setImageClick(this.imageCanClick);
            Unit unit = Unit.INSTANCE;
            providerDelegate.registerProvider(contentAdapterProvider);
        }
        this.movieAdapterProvider = new MovieAdapterProvider(this.videoCallBack);
        MovieAdapterProvider movieAdapterProvider = this.movieAdapterProvider;
        if (movieAdapterProvider != null) {
            movieAdapterProvider.setMovieCanClick(this.movieCanClick);
        }
        MovieAdapterProvider movieAdapterProvider2 = this.movieAdapterProvider;
        if (movieAdapterProvider2 != null) {
            movieAdapterProvider2.setEdit(this.isEdit);
        }
        this.mProviderDelegate.registerProvider(this.movieAdapterProvider);
    }

    public final void setVideoCallBack(@NotNull MovieAdapterProvider.VideoInitCallBack videoCallBack) {
        Intrinsics.checkNotNullParameter(videoCallBack, "videoCallBack");
        this.videoCallBack = videoCallBack;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(@NotNull MultiTypeItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model.getItemType();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.layoutManager = recyclerView.getLayoutManager();
        RecyclerView.LayoutManager layoutManager = this.layoutManager;
        if (!(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        if (layoutManager != null) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (gridLayoutManager != null) {
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.community.mvp.ui.adapter.content.CommunityContentAdapter$onAttachedToRecyclerView$$inlined$let$lambda$1
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public int getSpanSize(int i) {
                        int spanCount = GridLayoutManager.this.getSpanCount();
                        MultiTypeItem item = this.getItem(i);
                        Integer valueOf = item != null ? Integer.valueOf(item.getItemType()) : null;
                        return (valueOf != null && valueOf.intValue() == 0) ? spanCount : (valueOf != null && valueOf.intValue() == 2) ? spanCount / 2 : ((valueOf != null && valueOf.intValue() == 3) || valueOf == null || valueOf.intValue() != 1) ? spanCount : spanCount / 3;
                    }
                });
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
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
