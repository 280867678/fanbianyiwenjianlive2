package com.seven.movie.common.mvp.model.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.MultipleItemRvAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B'\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\tR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", "Lcom/chad/library/adapter/base/MultipleItemRvAdapter;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "isShort", "", "playType", "", "content", "", "(ZILjava/lang/String;)V", "isShoreView", "longVideoSearchItemProvider", "Lcom/seven/movie/common/mvp/model/adapter/LongVideoSearchItemProvider;", "getViewType", "item", "onAttachedToRecyclerView", "", "p0", "Landroidx/recyclerview/widget/RecyclerView;", "registerItemProvider", "setPlayType", "setSearchKey", "searchKey", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        if ((i2 & 1) != null) {
            z = false;
        }
        if ((i2 & 2) != null) {
            i = 4;
        }
        if ((i2 & 4) != 0) {
            str = "";
        }
        this(z, i, str);
    }

    public void registerItemProvider() {
        this.longVideoSearchItemProvider = new LongVideoSearchItemProvider(this.playType, this.content);
        this.mProviderDelegate.registerProvider(new EmptySearchItemProvider(this.isShoreView));
        this.mProviderDelegate.registerProvider(this.longVideoSearchItemProvider);
        this.mProviderDelegate.registerProvider(new ShortVideoSearchItemProvider());
        this.mProviderDelegate.registerProvider(new UserInfoSearchItemProvider());
    }

    protected int getViewType(@NotNull MultiSearchItem multiSearchItem) {
        Intrinsics.checkNotNullParameter(multiSearchItem, "item");
        return multiSearchItem.getItemType();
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

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "p0");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView instanceof GridLayoutManager) {
            ObjectRef objectRef = new ObjectRef();
            objectRef.element = (GridLayoutManager) recyclerView;
            ((GridLayoutManager) objectRef.element).setSpanSizeLookup(new MultiSearchResultAdapter$onAttachedToRecyclerView$1(this, objectRef));
        }
    }
}
