package com.one.cucumber.adapter.square.holder;

import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0220ap;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.adapter.square.child.LabelChildAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.LabelsBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import java.util.Collection;

/* loaded from: classes4.dex */
public abstract class AbstractSquareViewHolder extends BaseSquareViewHolder {

    /* renamed from: o */
    private LabelChildAdapter f28596o = new LabelChildAdapter();

    /* renamed from: a */
    private ImageView f28582a = (ImageView) m40604d(C8607R.C8610id.iv_avatar);

    /* renamed from: b */
    private TextView f28583b = (TextView) m40604d(C8607R.C8610id.tv_nickname);

    /* renamed from: c */
    private UserBadgeView f28584c = (UserBadgeView) m40604d(C8607R.C8610id.badge_view);

    /* renamed from: d */
    private TextView f28585d = (TextView) m40604d(C8607R.C8610id.tv_time);

    /* renamed from: e */
    private AttentionStateButton f28586e = (AttentionStateButton) m40604d(C8607R.C8610id.btn_attention);

    /* renamed from: f */
    private TextView f28587f = (TextView) m40604d(C8607R.C8610id.tv_topic);

    /* renamed from: g */
    private RecyclerView f28588g = (RecyclerView) m40604d(C8607R.C8610id.recycler_labels);

    /* renamed from: h */
    private TextView f28589h = (TextView) m40604d(C8607R.C8610id.tv_function);

    /* renamed from: i */
    private LinearLayout f28590i = (LinearLayout) m40604d(C8607R.C8610id.layout_download);

    /* renamed from: j */
    private TextView f28591j = (TextView) m40604d(C8607R.C8610id.tv_download_count);

    /* renamed from: k */
    private TextView f28592k = (TextView) m40604d(C8607R.C8610id.tv_comment_count);

    /* renamed from: l */
    private LinearLayout f28593l = (LinearLayout) m40604d(C8607R.C8610id.layout_favorite);

    /* renamed from: m */
    private ImageView f28594m = (ImageView) m40604d(C8607R.C8610id.iv_favorite);

    /* renamed from: n */
    private TextView f28595n = (TextView) m40604d(C8607R.C8610id.tv_favorite_count);

    /* renamed from: b */
    protected void mo41578b(SquareBean squareBean, int i) {
    }

    /* renamed from: c */
    protected void mo41577c(SquareBean squareBean, int i) {
    }

    public AbstractSquareViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup, int i) {
        super(adapter, viewGroup, i);
        this.f28588g.setNestedScrollingEnabled(false);
        this.f28588g.setFocusable(false);
        this.f28588g.setLayoutManager(new LinearLayoutManager(m40605b(), 0, false));
        this.f28588g.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.1

            /* renamed from: b */
            private final int f28598b;

            {
                this.f28598b = AbstractSquareViewHolder.this.f28588g.getResources().getDimensionPixelOffset(C8607R.dimen.dp_8);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                rect.left = this.f28598b;
            }
        });
        this.f28596o.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.4
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i2, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                C8967c.m41225a(C8987b.C9017f.C9018a.f29715a);
                LabelsBean labelsBean = (LabelsBean) listRecyclerAdapter.mo40616b(i2);
                SearchActivity.m38173a(AbstractSquareViewHolder.this.m40605b(), labelsBean.getId(), labelsBean.getName());
            }
        });
        this.f28588g.setAdapter(this.f28596o);
    }

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(final SquareBean squareBean, final int i) {
        this.itemView.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.5
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                SquareDetailActivity.m38009a(view.getContext(), squareBean);
            }
        });
        C8930b.m41342a(this.f28582a, squareBean.getIcon());
        this.f28582a.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.6
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
                UserSpaceActivity.m38662a(AbstractSquareViewHolder.this.m40605b(), squareBean.getMyInviteCode());
            }
        });
        this.f28583b.setText(squareBean.getAliasName());
        TextView textView = this.f28585d;
        textView.setText(textView.getResources().getString(C8607R.string.f_publish_time, squareBean.getPublishTime()));
        this.f28584c.m35140a(squareBean);
        if (squareBean.getUploadUserId() == C10633an.m36595a().m36557m()) {
            this.f28586e.setVisibility(4);
        } else {
            this.f28586e.setVisibility(0);
            if (squareBean.isHasAtten()) {
                this.f28586e.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
            } else {
                this.f28586e.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
            }
            this.f28586e.setOnClickListener(new AbstractView$OnClickListenerC10675b(C6676a.f21793f) { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.7
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    C8967c.m41225a(C8987b.C9017f.C9018a.f29722h);
                    AbstractSquareViewHolder.this.m41599e(squareBean, i);
                }
            });
        }
        int i2 = 8;
        if (TextUtils.isEmpty(squareBean.getTopicName())) {
            this.f28587f.setVisibility(8);
            this.f28587f.setOnClickListener(null);
        } else {
            this.f28587f.setVisibility(0);
            this.f28587f.setText(m40607a().getString(C8607R.string.f_topic_simple, squareBean.getTopicName()));
            this.f28587f.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.8
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
                    TopicDetailsActivity.m37940a(AbstractSquareViewHolder.this.m40605b(), squareBean.getTopicId());
                }
            });
        }
        this.f28596o.mo40618a((Collection) squareBean.getTagName());
        RecyclerView recyclerView = this.f28588g;
        if (!this.f28596o.m40611d()) {
            i2 = 0;
        }
        recyclerView.setVisibility(i2);
        this.f28589h.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.9
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                AbstractSquareViewHolder.this.mo41578b(squareBean, i);
            }
        });
        if (this.f28590i.getVisibility() == 0) {
            this.f28591j.setText(C10724x.m35986e(squareBean.getDownCnt()));
            this.f28590i.setOnClickListener(new AbstractView$OnClickListenerC10675b(C6676a.f21793f) { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.10
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    AbstractSquareViewHolder.this.mo41577c(squareBean, i);
                }
            });
        }
        this.f28592k.setText(C10724x.m35986e(squareBean.getDisCnt()));
        this.f28595n.setText(C10724x.m35986e(squareBean.getFavoCnt()));
        if (squareBean.isHasFavo()) {
            this.f28594m.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f28593l.setOnClickListener(null);
            return;
        }
        this.f28594m.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
        this.f28593l.setOnClickListener(new AbstractView$OnClickListenerC10675b(1000L) { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.11
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                AbstractSquareViewHolder.this.m41597d(squareBean, i);
            }
        });
    }

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public boolean mo41579a(final SquareBean squareBean, Object obj, final int i) {
        if (TextUtils.equals(SquareAdapter.C8783a.f28568a, obj.toString())) {
            if (squareBean.isHasAtten()) {
                this.f28586e.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
            } else {
                this.f28586e.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
            }
            return true;
        } else if (TextUtils.equals(SquareAdapter.C8783a.f28569b, obj.toString())) {
            if (squareBean.isHasFavo()) {
                this.f28595n.setText(C10724x.m35986e(squareBean.getFavoCnt() + 1));
                this.f28594m.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
                this.f28593l.setOnClickListener(null);
            } else {
                this.f28595n.setText(C10724x.m35986e(squareBean.getFavoCnt()));
                this.f28594m.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
                this.f28593l.setOnClickListener(new AbstractView$OnClickListenerC10675b(1000L) { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.2
                    @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                    public void onSafeClick(View view) {
                        AbstractSquareViewHolder.this.m41597d(squareBean, i);
                    }
                });
            }
            return true;
        } else if (!TextUtils.equals(SquareAdapter.C8783a.f28570c, obj.toString())) {
            return false;
        } else {
            this.f28591j.setText(C10724x.m35986e(squareBean.getDownCnt()));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41607a(int i) {
        this.f28589h.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m41601b(@AbstractC0220ap int i) {
        this.f28589h.setText(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m41600c(int i) {
        this.f28590i.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41602a(boolean z) {
        this.f28590i.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m41599e(final SquareBean squareBean, final int i) {
        if (squareBean.isHasAtten()) {
            new DialogC8835a(m40605b()).m41574a(C8607R.string.cancel_attention).m41560c(new View.OnClickListener() { // from class: com.one.cucumber.adapter.square.holder.-$$Lambda$AbstractSquareViewHolder$4Eqpq38rRno6uttlJzNxqYSj30M
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractSquareViewHolder.this.m41604a(squareBean, i, view);
                }
            }).show();
        } else {
            m41603a(squareBean, i, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41604a(SquareBean squareBean, int i, View view) {
        m41603a(squareBean, i, false);
    }

    /* renamed from: a */
    private void m41603a(final SquareBean squareBean, final int i, final boolean z) {
        C8940b.m41302c(C8915i.f29206bV, String.class).m41250a("attentionInviteCode", squareBean.getMyInviteCode()).m41250a("type", Integer.valueOf(z ? 1 : 0)).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z2) {
                SquareBean squareBean2 = squareBean;
                if (squareBean2 != null) {
                    squareBean2.setHasAtten(z);
                    AbstractSquareViewHolder.this.m41598a(i, SquareAdapter.C8783a.f28568a);
                }
            }
        });
    }
}
