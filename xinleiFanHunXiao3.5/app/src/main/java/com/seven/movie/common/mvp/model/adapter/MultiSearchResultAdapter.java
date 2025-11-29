package com.seven.movie.common.mvp.model.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "isShort", "", "playType", "", UriUtil.LOCAL_CONTENT_SCHEME, "", "(ZILjava/lang/String;)V", "isShoreView", "longVideoSearchItemProvider", "Lcom/seven/movie/common/mvp/model/adapter/LongVideoSearchItemProvider;", "getViewType", "item", "onAttachedToRecyclerView", "", "p0", "Landroidx/recyclerview/widget/RecyclerView;", "registerItemProvider", "setPlayType", "setSearchKey", "searchKey", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class MultiSearchResultAdapter extends MultipleItemRvAdapter<MultiSearchItem, HLWBaseViewHolder> {
    private String content;
    private boolean isShoreView;
    private LongVideoSearchItemProvider longVideoSearchItemProvider;
    private int playType;

    public MultiSearchResultAdapter(boolean z, int i, @Nullable String str) {
        super(new ArrayList());
        this.playType = 4;
        this.content = "";
        this.isShoreView = z;
        this.playType = i;
        this.content = str;
        finishInitialize();
    }

    public /* synthetic */ MultiSearchResultAdapter(boolean z, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 4 : i, (i2 & 4) != 0 ? "" : str);
    }

    @Override // com.chad.library.adapter.base.MultipleItemRvAdapter
    public void registerItemProvider() {
        this.longVideoSearchItemProvider = new LongVideoSearchItemProvider(this.playType, this.content);
        this.mProviderDelegate.registerProvider(new EmptySearchItemProvider(this.isShoreView));
        this.mProviderDelegate.registerProvider(this.longVideoSearchItemProvider);
        this.mProviderDelegate.registerProvider(new ShortVideoSearchItemProvider());
        this.mProviderDelegate.registerProvider(new UserInfoSearchItemProvider());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getViewType(@NotNull MultiSearchItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getItemType();
    }

    public final void setPlayType(int i) {
        this.playType = i;
    }

    public final void setSearchKey(@Nullable String str) {
        LongVideoSearchItemProvider longVideoSearchItemProvider = this.longVideoSearchItemProvider;
        if (longVideoSearchItemProvider != null) {
            longVideoSearchItemProvider.setSearchKey(str);
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.recyclerview.widget.GridLayoutManager, T] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        super.onAttachedToRecyclerView(p0);
        RecyclerView recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = (GridLayoutManager) layoutManager;
            ((GridLayoutManager) objectRef.element).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter$onAttachedToRecyclerView$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    int spanCount = ((GridLayoutManager) objectRef.element).getSpanCount();
                    MultiSearchItem item = MultiSearchResultAdapter.this.getItem(i);
                    return (item == null || item.getItemType() != 2) ? spanCount : spanCount / 2;
                }
            });
        }
    }
}
