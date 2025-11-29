package com.seven.movie.home.mvp.p080ui.adapter.content;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.mvp.p080ui.adapter.content.provider.MultiSizeItemProvider;
import com.seven.movie.home.mvp.p080ui.adapter.content.provider.VideoItemProvider;
import com.seven.movie.home.mvp.p080ui.adapter.content.provider.VideoTitleItemProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0014J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/ContentMultiTypeAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "getViewType", "", "model", "onAttachedToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "registerItemProvider", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.content.ContentMultiTypeAdapter */
/* loaded from: classes12.dex */
public final class ContentMultiTypeAdapter extends MultipleItemRvAdapter<MultiTypeItem, HLWBaseViewHolder> {
    public ContentMultiTypeAdapter() {
        super(new ArrayList());
        finishInitialize();
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        List<Number> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5});
        for (Number number : listOf) {
            this.mProviderDelegate.registerProvider(new MultiSizeItemProvider(number.intValue()));
        }
        this.mProviderDelegate.registerProvider(new VideoItemProvider());
        this.mProviderDelegate.registerProvider(new VideoTitleItemProvider());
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
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.home.mvp.ui.adapter.content.ContentMultiTypeAdapter$onAttachedToRecyclerView$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    MultiTypeItem item = ContentMultiTypeAdapter.this.getItem(i);
                    Integer valueOf = item != null ? Integer.valueOf(item.getItemType()) : null;
                    return ((valueOf != null && valueOf.intValue() == 1) || (valueOf != null && valueOf.intValue() == 2) || ((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 7))) ? spanCount / 1 : ((valueOf != null && valueOf.intValue() == 4) || (valueOf != null && valueOf.intValue() == 6)) ? spanCount / 2 : (valueOf != null && valueOf.intValue() == 5) ? spanCount / 3 : spanCount;
                }
            });
        }
    }
}
