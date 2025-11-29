package com.niming.weipa.p298ui.profile.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.model.MessageListItem;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.feedback.ChatMessageActivity;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MyMessageViewBinder.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/MyMessageViewBinder;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/MessageListItem;", "()V", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onClick", "view", "Landroid/view/View;", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MyMessageViewBinder extends QuickItemBinder<MessageListItem> {
    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_my_message_list;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull MessageListItem data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ImageView imageView = (ImageView) holder.getView(R.id.ivAvatar);
        TextView textView = (TextView) holder.getView(R.id.tvNickname);
        TextView textView2 = (TextView) holder.getView(R.id.tvTime);
        TextView textView3 = (TextView) holder.getView(R.id.tvContent);
        TextView textView4 = (TextView) holder.getView(R.id.tvUnRead);
        if (Intrinsics.areEqual(data.getTalk_id(), MessageListItem.NOTICE)) {
            ImageLoaderUtils.m11505c(m27143d(), (int) R.drawable.message_officail_notice, imageView);
        } else if (Intrinsics.areEqual(data.getTalk_id(), MessageListItem.FEEDBACK)) {
            ImageLoaderUtils.m11505c(m27143d(), (int) R.drawable.message_feedback_center, imageView);
        } else {
            ImageLoaderUtils.m11498f(m27143d(), data.getUser_avatar(), imageView);
        }
        textView.setText(data.getUser_nick());
        textView2.setText(data.getTime());
        if (Intrinsics.areEqual(data.getMsg_type(), ChatMessageBean.TYPE_IMG)) {
            textView3.setText("[图片]");
        } else if (!Intrinsics.areEqual(data.getTalk_id(), MessageListItem.FEEDBACK)) {
            textView3.setText(data.getMsg_content());
        } else if (TextUtils.isEmpty(data.getMsg_content())) {
            textView3.setText("您好，请问有什么可以帮您？");
        } else {
            textView3.setText(data.getMsg_content());
        }
        textView4.setVisibility(data.getIs_reply() == 0 ? 0 : 8);
    }

    /* renamed from: a */
    public void mo7866a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull MessageListItem data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo7866a((MyMessageViewBinder) holder, view, (View) data, i);
        if (Intrinsics.areEqual(CommonExt.m6550a().getCode(), data.getUser_code())) {
            ToastUtils.m30052a("不能私信自己呢", new Object[0]);
        } else if (Intrinsics.areEqual(data.getTalk_id(), MessageListItem.FEEDBACK)) {
            FeedbackReplyActivity.m10755a((Activity) m27143d());
        } else if (Intrinsics.areEqual(data.getTalk_id(), MessageListItem.NOTICE)) {
            FeedbackReplyActivity.m10754a((Activity) m27143d(), true);
        } else if (Intrinsics.areEqual(CommonExt.m6550a().getIs_vip(), "y")) {
            ChatMessageActivity.f29636a.m10757a(m27143d(), data.getUser_code(), data.getUser_nick(), data.getUser_avatar());
        } else {
            MyAppUtil vVar = MyAppUtil.f32702a;
            Context d = m27143d();
            Context d2 = m27143d();
            if (d2 != null) {
                FragmentManager supportFragmentManager = ((FragmentActivity) d2).getSupportFragmentManager();
                Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "(context as FragmentActi…y).supportFragmentManager");
                vVar.m6434a("会员用户才能发私信呢", d, supportFragmentManager);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }
}
