package com.hex.wanshiwu.v2.nidongde.tjj.style;

import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.util.ResUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TJJStyleAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.style.TJJStyleAdapter */
/* loaded from: classes2.dex */
public final class TJJStyleAdapter extends BaseQuickAdapter<String, BaseViewHolder> implements LoadMoreModule {
    public TJJStyleAdapter(int i) {
        super(i, null, 2, null);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull String item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.content);
        textView.setText(item);
        textView.setBackground(ResUtil.m8909b(R.drawable.tjj_style_content_bg));
    }
}
