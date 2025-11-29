package com.seven.movie.home.mvp.p080ui.adapter.content.provider;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.model.entity.rep.PageItem;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated(message = "replace with MultiSizeItemProvider")
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/content/provider/FullSizeItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "p2", "", TtmlNode.TAG_LAYOUT, "viewType", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.content.provider.FullSizeItemProvider */
/* loaded from: classes.dex */
public final class FullSizeItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4541R.C4548layout.item_home_content_full_size;
    }

    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable MultiTypeItem multiTypeItem, int i) {
        PageItem pageItem;
        String imgUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        view.setVisibility((multiTypeItem != null ? multiTypeItem.getData() : null) == null ? 4 : 0);
        if (multiTypeItem != null && (pageItem = (PageItem) multiTypeItem.getData()) != null && (imgUrl = pageItem.getImgUrl()) != null) {
            new HImageConfig(this.mContext).loadAutoImgSize((ImageView) holder.getView(C4541R.C4546id.item_image), imgUrl, holder.getView(C4541R.C4546id.card_view));
        }
    }
}
