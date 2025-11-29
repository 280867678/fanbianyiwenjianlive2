package com.one.cucumber.adapter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.UserMessageBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.usernotification.UserMessageCommentActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import com.one.cucumber.widget.UserBadgeView;

/* loaded from: classes4.dex */
public class UserMessageAdapter extends BaseRecyclerViewAdapter<UserMessageBean> {

    /* renamed from: a */
    private Context f28422a;

    /* renamed from: b */
    private int f28423b;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo35595b(int i) {
    }

    public UserMessageAdapter(Context context, int i) {
        super(context, i);
        this.f28422a = context;
    }

    /* renamed from: a */
    public void m41695a(int i) {
        this.f28423b = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, UserMessageBean userMessageBean) {
        super.convert(baseViewHolder, userMessageBean);
        if (userMessageBean != null) {
            ImageView imageView = (ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_user_message_red);
            TextView textView = (TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_check);
            C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.image_item_user_message_user), userMessageBean.getIcon());
            ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35136a(userMessageBean);
            ((TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_name)).setText(userMessageBean.getNickName());
            ((TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_time)).setText(userMessageBean.getStrTime());
            ((TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_content)).setText(userMessageBean.getMsg());
            ((TextView) baseViewHolder.getView(C8607R.C8610id.text_item_user_message_replay)).setText(userMessageBean.getMsgOfMine());
            if (userMessageBean.getType() == 1) {
                textView.setText(this.f28422a.getString(C8607R.string.user_comment_reply_message));
            } else {
                textView.setText(this.f28422a.getString(C8607R.string.user_comment_reply_message_two));
            }
            if (userMessageBean.getIsNew() == 1) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo36967a(baseQuickAdapter, view, i);
        C8932e.m41311a("通知", C9025c.C9102z.C9113k.f30180l, C9025c.C9102z.C9113k.f30180l);
        UserMessageBean userMessageBean = (UserMessageBean) baseQuickAdapter.getItem(i);
        ImageView imageView = (ImageView) view.findViewById(C8607R.C8610id.image_item_user_message_red);
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("firstid", userMessageBean.getFirstId());
        bundle.putInt("movId", userMessageBean.getMovId());
        bundle.putInt("switchtalk", this.f28423b);
        bundle.putInt("channel_type", userMessageBean.getDiscuzChannel());
        Intent intent = new Intent(this.f28422a, UserMessageCommentActivity.class);
        intent.putExtras(bundle);
        this.f28422a.startActivity(intent);
    }
}
