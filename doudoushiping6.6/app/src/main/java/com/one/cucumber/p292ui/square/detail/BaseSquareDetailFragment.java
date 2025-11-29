package com.one.cucumber.p292ui.square.detail;

import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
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
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.square.child.LabelChildAdapter;
import com.one.cucumber.adapter.square.holder.CommentViewHolder;
import com.one.cucumber.adapter.square.holder.QiuFanCommentViewHolder;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.CommentListBean;
import com.one.cucumber.entity.GIfBean;
import com.one.cucumber.entity.LabelsBean;
import com.one.cucumber.entity.ShinfanCommentBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.entity.event.AttentionChangedEvent;
import com.one.cucumber.entity.event.AttentionEvent;
import com.one.cucumber.entity.type.CommentChannel;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p277b.DialogC8835a;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.comment.VideoCommentDetailDialogFragment;
import com.one.cucumber.p292ui.function.DownloadImageActivity;
import com.one.cucumber.p292ui.mine.C9989d;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.square.C10117a;
import com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment;
import com.one.cucumber.p292ui.square.detail.CommentInputDialogFragment;
import com.one.cucumber.p292ui.topic.TopicDetailsActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10712p;
import com.one.cucumber.utils.C10721u;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.tomatolive.library.http.RequestParams;
import java.util.Collection;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment */
/* loaded from: classes4.dex */
public abstract class BaseSquareDetailFragment extends BaseLazyFragment {

    /* renamed from: a */
    private static final int f34075a = 0;

    /* renamed from: b */
    private static final int f34076b = 1;

    /* renamed from: c */
    private static final int f34077c = 2;

    /* renamed from: B */
    private ListRecyclerAdapter f34079B;

    /* renamed from: C */
    private int f34080C;

    /* renamed from: D */
    private PageStatus f34081D;

    /* renamed from: F */
    private CommentInputDialogFragment f34083F;

    /* renamed from: d */
    private ImageView f34084d;

    /* renamed from: e */
    private TextView f34085e;

    /* renamed from: f */
    private UserBadgeView f34086f;

    /* renamed from: g */
    private TextView f34087g;

    /* renamed from: h */
    private AttentionStateButton f34088h;

    /* renamed from: i */
    private TextView f34089i;

    /* renamed from: j */
    private RecyclerView f34090j;

    /* renamed from: k */
    private TextView f34091k;

    /* renamed from: l */
    private LinearLayout f34092l;

    /* renamed from: m */
    private ImageView f34093m;

    /* renamed from: n */
    private TextView f34094n;

    /* renamed from: o */
    private LinearLayout f34095o;

    /* renamed from: p */
    private ImageView f34096p;

    /* renamed from: q */
    private TextView f34097q;

    /* renamed from: r */
    private TextView f34098r;

    /* renamed from: s */
    private TextView f34099s;

    /* renamed from: t */
    private TextView f34100t;

    /* renamed from: u */
    private SmartRefreshLayout f34101u;

    /* renamed from: v */
    private RecyclerView f34102v;

    /* renamed from: w */
    private LinearLayout f34103w;

    /* renamed from: x */
    private TextView f34104x;

    /* renamed from: y */
    private SquareBean f34105y;

    /* renamed from: z */
    private int f34106z = Integer.MIN_VALUE;

    /* renamed from: A */
    private LabelChildAdapter f34078A = new LabelChildAdapter();

    /* renamed from: E */
    private boolean f34082E = false;

    /* renamed from: a */
    protected abstract void mo37995a(@AbstractC0208af SquareBean squareBean);

    /* renamed from: i */
    static /* synthetic */ int m38059i(BaseSquareDetailFragment baseSquareDetailFragment) {
        int i = baseSquareDetailFragment.f34080C;
        baseSquareDetailFragment.f34080C = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: a */
    public boolean mo38079a(@AbstractC0209ag Bundle bundle) {
        this.f34105y = (SquareBean) ((Bundle) Objects.requireNonNull(bundle)).getSerializable("bean");
        return super.mo38079a(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        this.f34084d = (ImageView) m41497c(C8607R.C8610id.iv_avatar);
        this.f34085e = (TextView) m41497c(C8607R.C8610id.tv_nickname);
        this.f34086f = (UserBadgeView) m41497c(C8607R.C8610id.badge_view);
        this.f34087g = (TextView) m41497c(C8607R.C8610id.tv_time);
        this.f34088h = (AttentionStateButton) m41497c(C8607R.C8610id.btn_attention);
        this.f34089i = (TextView) m41497c(C8607R.C8610id.tv_topic);
        this.f34090j = (RecyclerView) m41497c(C8607R.C8610id.recycler_labels);
        this.f34091k = (TextView) m41497c(C8607R.C8610id.btn_comment);
        this.f34092l = (LinearLayout) m41497c(C8607R.C8610id.layout_favorite);
        this.f34093m = (ImageView) m41497c(C8607R.C8610id.iv_favorite);
        this.f34094n = (TextView) m41497c(C8607R.C8610id.tv_favorite_count);
        this.f34095o = (LinearLayout) m41497c(C8607R.C8610id.layout_download);
        this.f34096p = (ImageView) m41497c(C8607R.C8610id.iv_download);
        this.f34097q = (TextView) m41497c(C8607R.C8610id.tv_download_count);
        this.f34098r = (TextView) m41497c(C8607R.C8610id.tv_comment_count);
        this.f34099s = (TextView) m41497c(C8607R.C8610id.btn_hot_comment);
        this.f34100t = (TextView) m41497c(C8607R.C8610id.btn_new_comment);
        this.f34101u = (SmartRefreshLayout) m41497c(C8607R.C8610id.refresh_layout);
        this.f34102v = (RecyclerView) m41497c(C8607R.C8610id.recycler_comment);
        this.f34103w = (LinearLayout) m41497c(C8607R.C8610id.layout_marquee);
        this.f34104x = (TextView) m41497c(C8607R.C8610id.tv_marquee);
        this.f34090j.setNestedScrollingEnabled(false);
        RecyclerView recyclerView = this.f34090j;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        this.f34090j.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.1

            /* renamed from: b */
            private final int f34108b;

            {
                this.f34108b = BaseSquareDetailFragment.this.f34090j.getResources().getDimensionPixelOffset(C8607R.dimen.dp_8);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                rect.left = this.f34108b;
            }
        });
        this.f34090j.setAdapter(this.f34078A);
        this.f34102v.setNestedScrollingEnabled(false);
        this.f34102v.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f34081D = PageStatus.with(this).retry(new Runnable() { // from class: com.one.cucumber.ui.square.detail.-$$Lambda$BaseSquareDetailFragment$WKOWszBhLiRTvKhA8Mk3kHkfGQE
            @Override // java.lang.Runnable
            public final void run() {
                BaseSquareDetailFragment.this.m38046t();
            }
        }).statusHeight(-2).loadingHeight(-2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        m41505a(C8607R.C8610id.layout_favorite, C8607R.C8610id.layout_download, C8607R.C8610id.btn_hot_comment, C8607R.C8610id.btn_new_comment, C8607R.C8610id.btn_comment, C8607R.C8610id.tv_topic, C8607R.C8610id.iv_avatar, C8607R.C8610id.iv_close_marquee);
        this.f34088h.setOnClickListener(new C101285(C6676a.f21793f));
        this.f34078A.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.6
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                C8967c.m41225a(C8987b.C9017f.C9018a.f29715a);
                LabelsBean labelsBean = (LabelsBean) listRecyclerAdapter.mo40616b(i);
                SearchActivity.m38173a(BaseSquareDetailFragment.this.getContext(), labelsBean.getId(), labelsBean.getName());
            }
        });
        this.f34101u.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.square.detail.-$$Lambda$BaseSquareDetailFragment$JlTcPgS5qfhaMGI5Di5MF8kONwM
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                BaseSquareDetailFragment.this.m38072a(jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment$5 */
    /* loaded from: classes4.dex */
    public class C101285 extends AbstractView$OnClickListenerC10675b {
        C101285(long j) {
            super(j);
        }

        @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
        public void onSafeClick(View view) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29718d);
            if (BaseSquareDetailFragment.this.f34105y.isHasAtten()) {
                BaseSquareDetailFragment.this.m41515a(new DialogC8835a(BaseSquareDetailFragment.this.getContext()).m41574a(C8607R.string.warm_tips).m41568b(C8607R.string.cancel_attention).m41560c(new View.OnClickListener() { // from class: com.one.cucumber.ui.square.detail.-$$Lambda$BaseSquareDetailFragment$5$_CiCcqKi_f9ytG5VP-S4dQlE_38
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        BaseSquareDetailFragment.C101285.this.m38043a(view2);
                    }
                }));
                return;
            }
            AttentionEvent.changeAttention(BaseSquareDetailFragment.this.f34105y.getMyInviteCode(), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m38043a(View view) {
            AttentionEvent.changeAttention(BaseSquareDetailFragment.this.f34105y.getMyInviteCode(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m38072a(AbstractC11536j jVar) {
        m38046t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: i */
    public void mo37956i() {
        m38071b(this.f34105y);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        C10721u.m36065b(this);
        m38068b(true);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        C10721u.m36064c(this);
        m38068b(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37953b(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.iv_avatar) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29717c);
            UserSpaceActivity.m38662a(getContext(), this.f34105y.getMyInviteCode());
        } else if (id == C8607R.C8610id.layout_favorite) {
            if (C10537c.m36867b(getContext()) && !this.f34105y.isHasFavo()) {
                m38049q();
            }
        } else if (id == C8607R.C8610id.layout_download) {
            m38054n();
        } else if (id == C8607R.C8610id.btn_hot_comment) {
            m38064e(1);
        } else if (id == C8607R.C8610id.btn_new_comment) {
            m38064e(0);
        } else if (id == C8607R.C8610id.btn_comment) {
            m38045u();
        } else if (id == C8607R.C8610id.tv_topic) {
            C8967c.m41225a(C8987b.C9017f.C9018a.f29716b);
            TopicDetailsActivity.m37940a(getContext(), this.f34105y.getTopicId());
        } else if (id == C8607R.C8610id.btn_origin_video) {
            VideoPlayActivity.m37182a(getContext(), m38052o().getOriginalMovid());
        } else if (id == C8607R.C8610id.iv_close_marquee) {
            this.f34103w.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void m38054n() {
        if (this.f34105y.getType() != 11 && this.f34105y.getType() != 7) {
            DownloadImageActivity.m39892a(getContext(), this.f34105y.getId());
            SquareBean squareBean = this.f34105y;
            squareBean.setDownCnt(squareBean.getDownCnt() + 1);
            this.f34097q.setText(C10724x.m35986e(this.f34105y.getDownCnt()));
        } else if (C10537c.m36867b(getContext())) {
            m38044v();
        }
    }

    public void onEventMainThread(AttentionChangedEvent attentionChangedEvent) {
        if (TextUtils.equals(attentionChangedEvent.getInviteCode(), this.f34105y.getMyInviteCode())) {
            this.f34105y.setHasAtten(attentionChangedEvent.attention());
            m38047s();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public SquareBean m38052o() {
        return this.f34105y;
    }

    @C10117a.AbstractC10120c
    /* renamed from: p */
    protected int m38050p() {
        return this.f34105y.getType();
    }

    /* renamed from: b */
    private void m38071b(SquareBean squareBean) {
        boolean z;
        C8930b.m41342a(this.f34084d, squareBean.getIcon());
        this.f34085e.setText(squareBean.getAliasName());
        TextView textView = this.f34087g;
        textView.setText(textView.getResources().getString(C8607R.string.f_publish_time, squareBean.getPublishTime()));
        this.f34086f.m35129b(squareBean);
        if (squareBean.getUploadUserId() == C10633an.m36595a().m36557m()) {
            this.f34088h.setVisibility(4);
        } else {
            this.f34088h.setVisibility(0);
            m38047s();
        }
        this.f34078A.mo40618a((Collection) squareBean.getTagName());
        this.f34090j.setVisibility(this.f34078A.m40611d() ? 8 : 0);
        if (TextUtils.isEmpty(squareBean.getTopicName())) {
            this.f34089i.setVisibility(8);
        } else {
            this.f34089i.setVisibility(0);
            this.f34089i.setText(getResources().getString(C8607R.string.f_topic_simple, squareBean.getTopicName()));
        }
        m38048r();
        int type = squareBean.getType();
        this.f34097q.setText(C10724x.m35986e(squareBean.getDownCnt()));
        int i = 2;
        if (type == 2 || type == 4) {
            this.f34095o.setVisibility(0);
        } else if (type == 11 || type == 7) {
            this.f34095o.setVisibility(0);
            if (C10712p.m36126a(squareBean.getId())) {
                this.f34095o.setEnabled(false);
                this.f34096p.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
            } else {
                this.f34095o.setEnabled(true);
                this.f34096p.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_normal);
            }
        }
        this.f34082E = type == 4 || type == 5;
        if (this.f34082E) {
            this.f34091k.setText(C8607R.string.submit_av_num_hint);
            this.f34099s.setVisibility(4);
            this.f34100t.setVisibility(4);
            if (squareBean.getOriginalMovid() > 0) {
                TextView textView2 = (TextView) m41497c(C8607R.C8610id.btn_origin_video);
                textView2.setVisibility(0);
                m41504a(textView2);
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(squareBean.getMovSnOri())) {
                TextView textView3 = (TextView) m41497c(C8607R.C8610id.tv_av_num);
                textView3.setVisibility(0);
                textView3.setText(C10708m.m36164a(getContext(), C8607R.string.f_av_num, squareBean.getMovSnOri()));
                z = true;
            }
            if (z) {
                m41497c(C8607R.C8610id.layout_av_num_bar).setVisibility(0);
            }
            LinearLayout linearLayout = this.f34103w;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                this.f34104x.setText(C8607R.string.qiu_fan_detail_marquee);
            }
        } else if (type == 3 && squareBean.getOriginalMovid() > 0) {
            m41497c(C8607R.C8610id.layout_av_num_bar).setVisibility(0);
            TextView textView4 = (TextView) m41497c(C8607R.C8610id.btn_origin_video);
            textView4.setVisibility(0);
            textView4.setText(C8607R.string.text_watch_whole_movie);
            m41504a(textView4);
        }
        this.f34079B = m38066c(this.f34082E);
        this.f34079B.setOnChildItemClickListener(new ListRecyclerAdapter.AbstractC9263c(C6676a.f21793f) { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.7
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i2, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
            }
        });
        this.f34102v.setAdapter(this.f34079B);
        if (!this.f34082E) {
            i = 0;
        }
        m38064e(i);
        mo37995a(squareBean);
    }

    /* renamed from: b */
    private void m38068b(boolean z) {
        LinearLayout linearLayout = this.f34103w;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            if (z) {
                this.f34104x.requestFocus();
            } else {
                this.f34104x.clearFocus();
            }
        }
    }

    /* renamed from: c */
    private ListRecyclerAdapter<?, ?> m38066c(final boolean z) {
        ListRecyclerAdapter<?, ?> listRecyclerAdapter;
        if (z) {
            listRecyclerAdapter = new ListRecyclerAdapter<ShinfanCommentBean, QiuFanCommentViewHolder>() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.8
                @AbstractC0208af
                /* renamed from: a */
                public QiuFanCommentViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
                    return new QiuFanCommentViewHolder(this, viewGroup);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo38040a(@AbstractC0208af QiuFanCommentViewHolder qiuFanCommentViewHolder, int i, ShinfanCommentBean shinfanCommentBean) {
                    qiuFanCommentViewHolder.m41586a(i, shinfanCommentBean);
                }
            };
        } else {
            listRecyclerAdapter = new ListRecyclerAdapter<CommentListBean, CommentViewHolder>() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.9
                @AbstractC0208af
                /* renamed from: a */
                public CommentViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
                    return new CommentViewHolder(this, viewGroup);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo38040a(@AbstractC0208af CommentViewHolder commentViewHolder, int i, CommentListBean commentListBean) {
                    commentViewHolder.m41596a(i, commentListBean);
                }
            };
        }
        listRecyclerAdapter.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.10
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter2) {
                if (z) {
                    BaseSquareDetailFragment.this.m38045u();
                    return;
                }
                BaseSquareDetailFragment baseSquareDetailFragment = BaseSquareDetailFragment.this;
                baseSquareDetailFragment.m38078a((CommentListBean) baseSquareDetailFragment.f34079B.mo40616b(i));
            }
        });
        return listRecyclerAdapter;
    }

    /* renamed from: q */
    protected void m38049q() {
        this.f34105y.setHasFavo(true);
        SquareBean squareBean = this.f34105y;
        squareBean.setFavoCnt(squareBean.getFavoCnt() + 1);
        m38048r();
        C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f34105y.getId())).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.11
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                if (!TextUtils.equals("不能重复操作", baseModel2.msg)) {
                    BaseSquareDetailFragment.this.m41508a(baseModel2.msg, C8607R.string.favorite_failed);
                    BaseSquareDetailFragment.this.f34105y.setHasFavo(false);
                    BaseSquareDetailFragment.this.f34105y.setFavoCnt(BaseSquareDetailFragment.this.f34105y.getFavoCnt() - 1);
                    BaseSquareDetailFragment.this.m38048r();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m38048r() {
        if (this.f34105y.isHasFavo()) {
            this.f34093m.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f34092l.setEnabled(false);
        } else {
            this.f34092l.setEnabled(true);
            this.f34093m.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
        }
        this.f34094n.setText(C10724x.m35986e(this.f34105y.getFavoCnt()));
    }

    /* renamed from: s */
    private void m38047s() {
        if (this.f34105y.isHasAtten()) {
            this.f34088h.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        } else {
            this.f34088h.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        }
    }

    /* renamed from: e */
    private void m38064e(int i) {
        if (this.f34106z != i) {
            this.f34106z = i;
            if (i != 2) {
                if (i == 0) {
                    this.f34100t.setBackgroundResource(C8607R.C8609drawable.shape_30_theme);
                    this.f34099s.setBackgroundColor(0);
                } else {
                    this.f34099s.setBackgroundResource(C8607R.C8609drawable.shape_30_theme);
                    this.f34100t.setBackgroundColor(0);
                }
            }
            this.f34080C = 1;
            m38046t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m38046t() {
        C8949d dVar;
        int i;
        if (this.f34080C == 1) {
            this.f34098r.setText(C8607R.string.zero);
            this.f34079B.m40609e();
            this.f34081D.showLoading();
            this.f34101u.mo33328t(false);
            m41495d().requestLayout();
        }
        if (this.f34106z == 2) {
            C8940b.m41306a(C8915i.f29249cL, ShinfanCommentBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f34080C)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f34105y.getId())).m41253a(new C10133a<ShinfanCommentBean>() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.12
                @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment.C10133a, com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<ShinfanCommentBean> baseModel2, boolean z) {
                    super.onSuccess(baseModel2, z);
                    try {
                        BaseSquareDetailFragment.this.f34098r.setText(C10724x.m35986e(new JSONObject(baseModel2.result).optInt("count", 0)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            return;
        }
        this.f34099s.setEnabled(false);
        this.f34100t.setEnabled(false);
        if (this.f34106z == 1) {
            dVar = C8940b.m41306a(C8915i.f29135aD, CommentListBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f34080C));
        } else {
            C8949d a = C8940b.m41306a(C8915i.f29134aC, CommentListBean.class);
            if (this.f34079B.m40611d()) {
                i = -1;
            } else {
                ListRecyclerAdapter listRecyclerAdapter = this.f34079B;
                i = ((CommentListBean) listRecyclerAdapter.mo40616b(listRecyclerAdapter.getItemCount() - 1)).getId();
            }
            dVar = a.m41250a("maxId", Integer.valueOf(i));
        }
        dVar.m41250a("movId", Integer.valueOf(this.f34105y.getId())).m41250a("channel", (Object) 2).m41253a(new C10133a<CommentListBean>() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.2
            @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment.C10133a, com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<CommentListBean> baseModel2, boolean z) {
                super.onSuccess(baseModel2, z);
                try {
                    BaseSquareDetailFragment.this.f34098r.setText(C10724x.m35986e(new JSONObject(baseModel2.result).getJSONObject("dataExt").optInt("cnt", 0)));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment$a */
    /* loaded from: classes4.dex */
    private class C10133a<T> extends RequestCallback<T> {
        private C10133a() {
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onSuccess(BaseModel2<T> baseModel2, boolean z) {
            int i;
            if (C10708m.m36158a((BaseModel2<?>) baseModel2)) {
                i = baseModel2.dataList.size();
                BaseSquareDetailFragment.this.f34079B.m40613b((Collection) baseModel2.dataList);
            } else {
                i = 0;
            }
            if (BaseSquareDetailFragment.this.f34079B.m40611d()) {
                BaseSquareDetailFragment.this.f34081D.showEmptyComment();
                BaseSquareDetailFragment.this.f34101u.mo33368b(false);
                return;
            }
            BaseSquareDetailFragment.this.f34081D.hide();
            if (i >= 10) {
                BaseSquareDetailFragment.m38059i(BaseSquareDetailFragment.this);
                BaseSquareDetailFragment.this.f34101u.mo33368b(true);
                return;
            }
            BaseSquareDetailFragment.this.f34101u.mo33368b(false);
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onFail(BaseModel2<T> baseModel2, Throwable th) {
            if (BaseSquareDetailFragment.this.f34079B.m40611d()) {
                BaseSquareDetailFragment.this.f34081D.showLoadFailed();
                return;
            }
            BaseSquareDetailFragment.this.f34081D.hide();
            BaseSquareDetailFragment.this.m41509a(baseModel2.msg);
        }

        @Override // com.one.cucumber.net.net2.RequestCallback
        public void onFinish() {
            if (BaseSquareDetailFragment.this.f34101u.getState() == RefreshState.Loading) {
                BaseSquareDetailFragment.this.f34101u.mo33363d();
            }
            BaseSquareDetailFragment.this.f34099s.setEnabled(true);
            BaseSquareDetailFragment.this.f34100t.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m38045u() {
        if (C10537c.m36867b(getContext())) {
            int i = 2;
            C8932e.m41311a("视频详情", C9025c.C9044an.C9045a.f29828a, C9025c.C9044an.C9045a.f29832e, String.valueOf(this.f34105y.getId()));
            if (this.f34083F == null) {
                int id = this.f34105y.getId();
                if (!this.f34082E) {
                    i = 1;
                }
                this.f34083F = CommentInputDialogFragment.m38035a(id, i, new CommentInputDialogFragment.AbstractC10140a() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.3
                    @Override // com.one.cucumber.p292ui.square.detail.CommentInputDialogFragment.AbstractC10140a
                    /* renamed from: a */
                    public void mo38023a(@CommentInputDialogFragment.AbstractC10141b int i2, CommentListBean commentListBean) {
                        if (BaseSquareDetailFragment.this.f34106z != 1) {
                            if (i2 == 2) {
                                ShinfanCommentBean shinfanCommentBean = new ShinfanCommentBean();
                                shinfanCommentBean.setAliasName(commentListBean.getNickName());
                                shinfanCommentBean.setGmtCreate(commentListBean.getStrTime());
                                shinfanCommentBean.setId(commentListBean.getId());
                                shinfanCommentBean.setIcon(commentListBean.getIcon());
                                shinfanCommentBean.setGender(commentListBean.getSex());
                                shinfanCommentBean.setMsg(commentListBean.getMsg());
                                shinfanCommentBean.setSnori(commentListBean.getMovName());
                                shinfanCommentBean.setVipLogo(commentListBean.getVipLogo());
                                shinfanCommentBean.setIsMcn(commentListBean.getIsMcn());
                                shinfanCommentBean.setIsUper(commentListBean.getIsUper());
                                shinfanCommentBean.setIsWanghong(commentListBean.getIsWanghong());
                                shinfanCommentBean.setIsZhenren(commentListBean.getIsZhenren());
                                shinfanCommentBean.setIsZhubo(commentListBean.getIsZhubo());
                                BaseSquareDetailFragment.this.f34079B.m40623a(0, (int) shinfanCommentBean);
                            } else {
                                BaseSquareDetailFragment.this.f34079B.m40623a(0, (int) commentListBean);
                            }
                            BaseSquareDetailFragment.this.f34081D.hide();
                        }
                    }
                });
            }
            this.f34083F.show(getChildFragmentManager(), m41493e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38078a(CommentListBean commentListBean) {
        VideoCommentDetailDialogFragment a = VideoCommentDetailDialogFragment.m40079a((getResources().getDisplayMetrics().widthPixels * 9) / 16, commentListBean, 1, 0, null, null, null, null);
        a.m40076a(CommentChannel.COMMUNITY);
        a.show(getChildFragmentManager(), "detailcomment");
    }

    /* renamed from: v */
    private void m38044v() {
        this.f34095o.setEnabled(false);
        C8940b.m41306a(C8915i.f29246cI, GIfBean.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(this.f34105y.getId())).m41253a(new RequestCallback<GIfBean>() { // from class: com.one.cucumber.ui.square.detail.BaseSquareDetailFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<GIfBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    GIfBean gIfBean = baseModel2.dataList.get(0);
                    BaseSquareDetailFragment.this.f34096p.setImageResource(C8607R.C8609drawable.common_shortvideo_icon_download_selected);
                    BaseSquareDetailFragment.this.f34097q.setText(C10724x.m35986e(BaseSquareDetailFragment.this.f34105y.getDownCnt() + 1));
                    C9989d.m38529a().m38515b(BaseSquareDetailFragment.this.f34105y.getTitle(), BaseSquareDetailFragment.this.f34105y.getId(), 0, BaseSquareDetailFragment.this.f34105y.getCover().get(0), gIfBean.getSize(), gIfBean.getDownAddr(), "0", 0, BaseSquareDetailFragment.this.f34105y.getMins());
                    return;
                }
                BaseSquareDetailFragment.this.m41494d(C8607R.string.download_url_error);
                BaseSquareDetailFragment.this.f34095o.setEnabled(true);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<GIfBean> baseModel2, Throwable th) {
                BaseSquareDetailFragment.this.f34095o.setEnabled(true);
                BaseSquareDetailFragment.this.m41508a(baseModel2.msg, C8607R.string.download_url_error);
            }
        });
    }
}
