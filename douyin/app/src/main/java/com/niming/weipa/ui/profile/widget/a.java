package com.niming.weipa.ui.profile.widget;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.FloorAuthority;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AuthorityViewBind.kt */
/* loaded from: classes2.dex */
public final class a extends c<FloorAuthority> {
    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_authority;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull FloorAuthority data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        com.niming.weipa.c.a.a(d(), data.getCover(), (ImageView) holder.getView(R.id.ivItemOne));
        ((TextView) holder.getView(R.id.tvItemStr)).setText(data.getTitle());
        ((TextView) holder.getView(R.id.tvItemStrSec)).setText(data.getRemark());
    }
}
