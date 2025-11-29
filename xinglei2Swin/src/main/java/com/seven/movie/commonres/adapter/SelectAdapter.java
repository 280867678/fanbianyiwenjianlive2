package com.seven.movie.commonres.adapter;

import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.entity.SelectData;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b¨\u0006\r"}, d2 = {"Lcom/seven/movie/commonres/adapter/SelectAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonres/entity/SelectData;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "normalSelectStyle", "tvText", "Lcom/flyco/roundview/RoundTextView;", "selectStyle", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SelectAdapter extends HLWBaseAdapter<SelectData, HLWBaseViewHolder> {
    public SelectAdapter() {
        super(R$layout.item_select_view1);
    }

    protected void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @Nullable SelectData selectData) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        RoundTextView roundTextView = (RoundTextView) hLWBaseViewHolder.getView(R$id.rtv_btn1);
        String str = "textview";
        if (selectData == null || !selectData.getSelect()) {
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            normalSelectStyle(roundTextView);
        } else {
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            selectStyle(roundTextView);
        }
        roundTextView.setText(selectData != null ? selectData.getContent() : null);
    }

    public final void selectStyle(@NotNull RoundTextView roundTextView) {
        Intrinsics.checkNotNullParameter(roundTextView, "tvText");
        roundTextView.changeStyle(R$style.button_commu_req_filter_sel);
    }

    public final void normalSelectStyle(@NotNull RoundTextView roundTextView) {
        Intrinsics.checkNotNullParameter(roundTextView, "tvText");
        roundTextView.changeStyle(R$style.button_commu_req_filter_nor);
    }
}
