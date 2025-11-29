package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.CommentsDataBean;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommentsBindView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CommentsBindView;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/CommentsDataBean;", "()V", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onChildClick", "view", "Landroid/view/View;", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CommentsBindView extends QuickItemBinder<CommentsDataBean> {
    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_comments;
    }

    public CommentsBindView() {
        m27150a(R.id.ivUserHeader);
        m27150a(R.id.tvUserName);
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull CommentsDataBean data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        Context d = m27143d();
        CommentsDataBean.UserInfoBeanX user_info = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        ImageLoaderUtils.m11498f(d, user_info.getAvatar(), (ImageView) holder.getView(R.id.ivUserHeader));
        CommentsDataBean.UserInfoBeanX user_info2 = data.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        ((TextView) holder.getView(R.id.tvUserName)).setText(user_info2.getNick());
        ((TextView) holder.getView(R.id.tvContent)).setText(data.getComment_msg());
        ((TextView) holder.getView(R.id.tvTime)).setText(data.getTime_string());
    }

    /* renamed from: a */
    public void mo6121c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull CommentsDataBean data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo6121c(holder, view, data, i);
    }
}
