package com.one.cucumber.adapter.square.holder;

import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.child.CommentReplayAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.one.cucumber.widget.UserBadgeView;
import java.util.Collection;

/* loaded from: classes4.dex */
public class CommentViewHolder extends RecyclerViewHolder {

    /* renamed from: a */
    private RecyclerView.Adapter<?> f28629a;

    /* renamed from: m */
    private CommentReplayAdapter f28641m = new CommentReplayAdapter();

    /* renamed from: b */
    private ImageView f28630b = (ImageView) m40604d(C8607R.C8610id.iv_avatar);

    /* renamed from: c */
    private TextView f28631c = (TextView) m40604d(C8607R.C8610id.tv_nickname);

    /* renamed from: d */
    private UserBadgeView f28632d = (UserBadgeView) m40604d(C8607R.C8610id.badge_view);

    /* renamed from: e */
    private TextView f28633e = (TextView) m40604d(C8607R.C8610id.tv_time);

    /* renamed from: f */
    private TextView f28634f = (TextView) m40604d(C8607R.C8610id.tv_like_count);

    /* renamed from: g */
    private ImageView f28635g = (ImageView) m40604d(C8607R.C8610id.iv_like);

    /* renamed from: h */
    private TextView f28636h = (TextView) m40604d(C8607R.C8610id.tv_comment);

    /* renamed from: i */
    private LinearLayout f28637i = (LinearLayout) m40604d(C8607R.C8610id.layout_reply);

    /* renamed from: j */
    private RecyclerView f28638j = (RecyclerView) m40604d(C8607R.C8610id.recycler_reply);

    /* renamed from: k */
    private LinearLayout f28639k = (LinearLayout) m40604d(C8607R.C8610id.layout_more_reply);

    /* renamed from: l */
    private TextView f28640l = (TextView) m40604d(C8607R.C8610id.tv_reply_count);

    public CommentViewHolder(@AbstractC0208af RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup) {
        super(viewGroup, C8607R.C8611layout.item_comment);
        this.f28629a = adapter;
        this.f28638j.setLayoutManager(new LinearLayoutManager(m40605b(), 1, false));
        this.f28638j.setAdapter(this.f28641m);
        this.f28638j.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.square.holder.CommentViewHolder.1

            /* renamed from: b */
            private final int f28643b;

            {
                this.f28643b = CommentViewHolder.this.m40607a().getDimensionPixelOffset(C8607R.dimen.dp_12);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                rect.bottom = this.f28643b;
            }
        });
    }

    /* renamed from: a */
    public void m41596a(final int i, final CommentListBean commentListBean) {
        C8930b.m41342a(this.f28630b, commentListBean.getIcon());
        this.f28631c.setText(commentListBean.getNickName());
        TextView textView = this.f28633e;
        textView.setText(textView.getResources().getString(C8607R.string.f_publish_time, commentListBean.getStrTime()));
        this.f28632d.m35145a(commentListBean);
        this.f28636h.setText(commentListBean.getMsg());
        this.f28634f.setText(C10724x.m35986e(commentListBean.getUpCnt()));
        if (commentListBean.getIAmUped() == 1) {
            this.f28635g.setImageResource(C8607R.C8609drawable.video_comment_like_icon_selected);
            this.f28635g.setOnClickListener(null);
        } else {
            this.f28635g.setImageResource(C8607R.C8609drawable.video_comment_like_icon_normal);
            this.f28635g.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.CommentViewHolder.2
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    CommentViewHolder.this.m41593b(i, commentListBean);
                }
            });
        }
        if (C10708m.m36153a(commentListBean.getReplys())) {
            this.f28637i.setVisibility(0);
            this.f28641m.mo40618a((Collection) commentListBean.getReplys());
            if (commentListBean.getSubCnt() > 2) {
                this.f28639k.setVisibility(0);
                this.f28640l.setText(C10708m.m36164a(m40605b(), C8607R.string.f_more_reply, Integer.valueOf(commentListBean.getSubCnt())));
                return;
            }
            this.f28639k.setVisibility(8);
            return;
        }
        this.f28637i.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m41593b(final int i, final CommentListBean commentListBean) {
        C8967c.m41225a(C8987b.C9017f.C9018a.f29721g);
        if (C10537c.m36867b(m40605b())) {
            commentListBean.setIAmUped(1);
            commentListBean.setUpCnt(commentListBean.getUpCnt() + 1);
            this.f28629a.notifyItemChanged(i);
            C8940b.m41302c(C8915i.f29140aI, Object.class).m41250a("id", Integer.valueOf(commentListBean.getId())).m41253a(new RequestCallback<Object>() { // from class: com.one.cucumber.adapter.square.holder.CommentViewHolder.3
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<Object> baseModel2, boolean z) {
                    C10650ay.m36468a(CommentViewHolder.this.m40605b(), CommentViewHolder.this.m40603e(C8607R.string.like_success), 1);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<Object> baseModel2, Throwable th) {
                    C10650ay.m36468a(CommentViewHolder.this.m40605b(), TextUtils.isEmpty(baseModel2.msg) ? CommentViewHolder.this.m40603e(C8607R.string.like_failed) : baseModel2.msg, 1);
                    commentListBean.setIAmUped(0);
                    CommentListBean commentListBean2 = commentListBean;
                    commentListBean2.setUpCnt(commentListBean2.getUpCnt() - 1);
                    CommentViewHolder.this.f28629a.notifyItemChanged(i);
                }
            });
        }
    }
}
