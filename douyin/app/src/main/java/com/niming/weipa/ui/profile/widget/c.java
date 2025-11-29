package com.niming.weipa.ui.profile.widget;

import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EmptyBindView.kt */
/* loaded from: classes2.dex */
public final class c extends com.chad.library.adapter.base.v.c<String> {
    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_only_one_text_empty;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull String data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ((TextView) holder.getView(R.id.tvContent)).setText(data);
    }
}
