package com.seven.movie.common.mvp.model.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/common/mvp/model/adapter/EmptySearchItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "isShort", "", "(Z)V", "isShortView", "convert", "", "holder", "p1", "p2", "", TtmlNode.TAG_LAYOUT, "viewType", "Common_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class EmptySearchItemProvider extends BaseItemProvider<MultiSearchItem, HLWBaseViewHolder> {
    private boolean isShortView;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 0;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C3954R.C3961layout.view_search_result_not_exist;
    }

    public /* synthetic */ EmptySearchItemProvider(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public EmptySearchItemProvider(boolean z) {
        this.isShortView = z;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable MultiSearchItem multiSearchItem, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.isShortView) {
            TextView tvSearchMore = (TextView) holder.getView(C3954R.C3959id.tv_search_more);
            Intrinsics.checkNotNullExpressionValue(tvSearchMore, "tvSearchMore");
            tvSearchMore.setGravity(19);
            tvSearchMore.setPadding((int) DeviceUtils.dpToPixel(tvSearchMore.getContext(), 12.0f), 0, 0, 0);
        }
    }
}
