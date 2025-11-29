package com.one.cucumber.adapter.square.child;

import android.support.annotation.AbstractC0208af;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;

/* loaded from: classes4.dex */
public class CommentReplayAdapter extends QuickListRecyclerAdapter<CommentListBean.ReplysBean> {
    public CommentReplayAdapter() {
        super(C8607R.C8611layout.item_comment_reply);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, CommentListBean.ReplysBean replysBean) {
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_reply)).setText(String.format("%s: %s", replysBean.getNickName(), replysBean.getMsg()));
    }
}
