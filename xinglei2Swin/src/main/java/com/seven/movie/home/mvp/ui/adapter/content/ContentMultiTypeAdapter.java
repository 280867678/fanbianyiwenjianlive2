package com.seven.movie.home.mvp.ui.adapter.content;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.mvp.ui.adapter.content.provider.MultiSizeItemProvider;
import com.seven.movie.home.mvp.ui.adapter.content.provider.VideoItemProvider;
import com.seven.movie.home.mvp.ui.adapter.content.provider.VideoTitleItemProvider;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0014J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/ContentMultiTypeAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "getViewType", "", "model", "onAttachedToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "registerItemProvider", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ContentMultiTypeAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    public ContentMultiTypeAdapter() {
        super(new ArrayList());
        finishInitialize();
    }

    public void registerItemProvider() {
        for (Number intValue : CollectionsKt.listOf(new Integer[]{Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4), Integer.valueOf(5)})) {
            this.mProviderDelegate.registerProvider(new MultiSizeItemProvider(intValue.intValue()));
        }
        this.mProviderDelegate.registerProvider(new VideoItemProvider());
        this.mProviderDelegate.registerProvider(new VideoTitleItemProvider());
    }

    protected int getViewType(@NotNull MultiTypeItem multiTypeItem) {
        Intrinsics.checkNotNullParameter(multiTypeItem, "model");
        return multiTypeItem.getItemType();
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView instanceof GridLayoutManager) {
            ((GridLayoutManager) recyclerView).setSpanSizeLookup(new ContentMultiTypeAdapter$onAttachedToRecyclerView$1(this, recyclerView));
        }
    }
}
