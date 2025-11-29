package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.c.a;
import com.niming.weipa.model.CommentsDataBean;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommentsBindView.kt */
/* loaded from: classes2.dex */
public final class g extends c<CommentsDataBean> {
    public g() {
        a(R.id.ivUserHeader);
        a(R.id.tvUserName);
    }

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_comments;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull CommentsDataBean data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Context d2 = d();
        CommentsDataBean.UserInfoBeanX user_info = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        a.a(d2, user_info.getAvatar(), (ImageView) holder.getView(R.id.ivUserHeader));
        CommentsDataBean.UserInfoBeanX user_info2 = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        ((TextView) holder.getView(R.id.tvUserName)).setText(user_info2.getNick());
        ((TextView) holder.getView(R.id.tvContent)).setText(data.getComment_msg());
        ((TextView) holder.getView(R.id.tvTime)).setText(data.getTime_string());
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull CommentsDataBean data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.a((g) holder, view, (View) data, i);
    }
}
