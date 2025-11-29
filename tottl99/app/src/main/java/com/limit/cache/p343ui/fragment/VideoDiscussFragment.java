package com.limit.cache.p343ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.widget.C3323f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MoviesCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.VideoReplyEvent;
import com.limit.cache.dialog.MovieDiscussDialog;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment */
/* loaded from: classes.dex */
public final class VideoDiscussFragment extends BaseFragment implements Callback.OnReloadListener, AbstractC6174e {

    /* renamed from: c */
    public static final C5581a f21249c = new C5581a(null);

    /* renamed from: d */
    private MoviesDetail f21250d;

    /* renamed from: e */
    private String f21251e;

    /* renamed from: f */
    private MoviesCommentAdapter f21252f;

    /* renamed from: g */
    private int f21253g;

    /* renamed from: h */
    private LoadService<?> f21254h;

    /* renamed from: i */
    private int f21255i = 1;

    /* renamed from: j */
    private final String f21256j = "2";

    /* renamed from: k */
    private final String f21257k = SdkVersion.MINI_VERSION;

    /* renamed from: l */
    private String f21258l = "2";

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$a */
    /* loaded from: classes.dex */
    public static final class C5581a {
        private C5581a() {
        }

        public /* synthetic */ C5581a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final VideoDiscussFragment mo21284a(MoviesDetail moviesDetail) {
            VideoDiscussFragment videoDiscussFragment = new VideoDiscussFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoDiscussFragment.setArguments(bundle);
            return videoDiscussFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$b */
    /* loaded from: classes.dex */
    public static final class C5582b extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ MoviesComment f21260e;

        /* renamed from: f */
        final /* synthetic */ LikeButton f21261f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5582b(MoviesComment moviesComment, LikeButton likeButton, Activity activity) {
            super(activity, false);
            this.f21260e = moviesComment;
            this.f21261f = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            VideoDiscussFragment.this.m24941T(true);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            int up_num;
            C7234l.m30617e(obj, "o");
            VideoDiscussFragment.this.m24941T(true);
            MoviesComment moviesComment = this.f21260e;
            if (moviesComment != null) {
                LikeButton likeButton = this.f21261f;
                if (moviesComment.getIs_up() != 1) {
                    moviesComment.setIs_up(1);
                    likeButton.setLiked(Boolean.TRUE);
                    up_num = moviesComment.getUp_num() + 1;
                } else {
                    moviesComment.setIs_up(2);
                    likeButton.setLiked(Boolean.FALSE);
                    up_num = moviesComment.getUp_num() - 1;
                }
                moviesComment.setUp_num(up_num);
            }
            MoviesCommentAdapter moviesCommentAdapter = VideoDiscussFragment.this.f21252f;
            if (moviesCommentAdapter == null) {
                return;
            }
            moviesCommentAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$c */
    /* loaded from: classes.dex */
    public static final class C5583c implements AbstractC5378w {
        C5583c() {
        }

        @Override // com.limit.cache.p337d.AbstractC5378w
        /* renamed from: C */
        public void mo20871C(LikeButton likeButton, int i) {
            C7234l.m30617e(likeButton, "likeButton");
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w(VideoDiscussFragment.this.f13543b);
            } else {
                VideoDiscussFragment.this.m24937P(likeButton, i);
            }
        }

        @Override // com.limit.cache.p337d.AbstractC5378w
        /* renamed from: D */
        public void mo20872D(LikeButton likeButton, int i) {
            C7234l.m30617e(likeButton, "likeButton");
            if (!ApplicationC5319b.f20658h.mo12209l()) {
                VideoDiscussFragment.this.m24937P(likeButton, i);
                return;
            }
            C5352i.m23845w(VideoDiscussFragment.this.f13543b);
            likeButton.setLiked(Boolean.FALSE);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$d */
    /* loaded from: classes.dex */
    public static final class C5584d extends AbstractC5445c<ListEntity<MoviesComment>> {

        /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$d$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnGlobalLayoutListenerC5585a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            final /* synthetic */ VideoDiscussFragment f21264a;

            ViewTreeObserver$OnGlobalLayoutListenerC5585a(VideoDiscussFragment videoDiscussFragment) {
                this.f21264a = videoDiscussFragment;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                View view = this.f21264a.getView();
                RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.rv_common));
                if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                MoviesCommentAdapter moviesCommentAdapter = this.f21264a.f21252f;
                if (moviesCommentAdapter == null) {
                    return;
                }
                moviesCommentAdapter.addFooterView(LayoutInflater.from(this.f21264a.f13543b).inflate(R.layout.layout_footer, (ViewGroup) null));
            }
        }

        C5584d(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            VideoDiscussFragment.this.m24941T(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<MoviesComment> listEntity) {
            LoadService loadService;
            ViewTreeObserver viewTreeObserver;
            C7234l.m30617e(listEntity, "moviesComment");
            if (listEntity.getList() != null) {
                LoadService loadService2 = VideoDiscussFragment.this.f21254h;
                if (loadService2 != null) {
                    loadService2.showSuccess();
                }
                boolean z = true;
                VideoDiscussFragment.this.m24941T(true);
                View view = VideoDiscussFragment.this.getView();
                List<MoviesComment> list = null;
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.mo22382r();
                }
                if (VideoDiscussFragment.this.f21255i == 1) {
                    MoviesCommentAdapter moviesCommentAdapter = VideoDiscussFragment.this.f21252f;
                    if (moviesCommentAdapter != null) {
                        moviesCommentAdapter.setNewData(listEntity.getList());
                    }
                } else {
                    MoviesCommentAdapter moviesCommentAdapter2 = VideoDiscussFragment.this.f21252f;
                    if (moviesCommentAdapter2 != null) {
                        moviesCommentAdapter2.addData((Collection) listEntity.getList());
                    }
                }
                MoviesCommentAdapter moviesCommentAdapter3 = VideoDiscussFragment.this.f21252f;
                if (moviesCommentAdapter3 != null) {
                    moviesCommentAdapter3.removeAllFooterView();
                }
                if (listEntity.getList().size() < 20) {
                    View view2 = VideoDiscussFragment.this.getView();
                    ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).mo22350I(false);
                    View view3 = VideoDiscussFragment.this.getView();
                    RecyclerView recyclerView = (RecyclerView) (view3 == null ? null : view3.findViewById(R$id.rv_common));
                    if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5585a(VideoDiscussFragment.this));
                    }
                }
                MoviesCommentAdapter moviesCommentAdapter4 = VideoDiscussFragment.this.f21252f;
                if (moviesCommentAdapter4 != null) {
                    list = moviesCommentAdapter4.getData();
                }
                if (list != null && !list.isEmpty()) {
                    z = false;
                }
                if (!z || (loadService = VideoDiscussFragment.this.f21254h) == null) {
                    return;
                }
                loadService.showCallback(C5328a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public final void m24937P(LikeButton likeButton, int i) {
        m24941T(false);
        MoviesCommentAdapter moviesCommentAdapter = this.f21252f;
        Integer num = null;
        MoviesComment item = moviesCommentAdapter == null ? null : moviesCommentAdapter.getItem(i);
        AbstractC5444b m24297b = C5456i.m24297b();
        String str = this.f21251e;
        StringBuilder sb = new StringBuilder();
        if (item != null) {
            num = Integer.valueOf(item.getId());
        }
        sb.append(num);
        sb.append("");
        m24297b.mo21036g(str, sb.toString()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5582b(item, likeButton, this.f13543b));
    }

    /* renamed from: Q */
    private final void m24938Q() {
        Bundle arguments = getArguments();
        View view = null;
        this.f21250d = (MoviesDetail) (arguments == null ? null : arguments.getSerializable("detail"));
        StringBuilder sb = new StringBuilder();
        MoviesDetail moviesDetail = this.f21250d;
        sb.append(moviesDetail == null ? null : Integer.valueOf(moviesDetail.getComment_num()));
        sb.append((char) 26465);
        String sb2 = sb.toString();
        View view2 = getView();
        C1444i.m7378k(sb2, (TextView) (view2 == null ? null : view2.findViewById(R$id.tv_common_count)));
        MoviesDetail moviesDetail2 = this.f21250d;
        this.f21251e = moviesDetail2 == null ? null : moviesDetail2.getId();
        MoviesDetail moviesDetail3 = this.f21250d;
        this.f21253g = moviesDetail3 == null ? 0 : moviesDetail3.getComment_num();
        View view3 = getView();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22350I(true);
        }
        View view4 = getView();
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22354M(this);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13543b);
        View view5 = getView();
        RecyclerView recyclerView = (RecyclerView) (view5 == null ? null : view5.findViewById(R$id.rv_common));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        View view6 = getView();
        RecyclerView recyclerView2 = (RecyclerView) (view6 == null ? null : view6.findViewById(R$id.rv_common));
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        this.f21252f = new MoviesCommentAdapter(R.layout.item_comment_index, true);
        View view7 = getView();
        RecyclerView recyclerView3 = (RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rv_common));
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f21252f);
        }
        MoviesCommentAdapter moviesCommentAdapter = this.f21252f;
        if (moviesCommentAdapter != null) {
            moviesCommentAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.n0
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view8, int i) {
                    VideoDiscussFragment.m24939R(VideoDiscussFragment.this, baseQuickAdapter, view8, i);
                }
            });
        }
        View view8 = getView();
        if (view8 != null) {
            view = view8.findViewById(R$id.rg_common);
        }
        RadioGroup radioGroup = (RadioGroup) view;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.limit.cache.ui.fragment.o0
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                    VideoDiscussFragment.m24940S(VideoDiscussFragment.this, radioGroup2, i);
                }
            });
        }
        MoviesCommentAdapter moviesCommentAdapter2 = this.f21252f;
        if (moviesCommentAdapter2 != null) {
            moviesCommentAdapter2.mo19277e(new C5583c());
        }
        m24944X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public static final void m24939R(VideoDiscussFragment videoDiscussFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(videoDiscussFragment, "this$0");
        C7234l.m30617e(view, "view");
        int id = view.getId();
        if (id == R.id.iv_reply || id == R.id.layout_comment_item) {
            videoDiscussFragment.m24945Y(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        if (r2 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
        r2.mo22350I(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r2 == null) goto L13;
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m24940S(VideoDiscussFragment videoDiscussFragment, RadioGroup radioGroup, int i) {
        SmartRefreshLayout smartRefreshLayout;
        C7234l.m30617e(videoDiscussFragment, "this$0");
        if (!C3323f.m15249a()) {
            return;
        }
        View view = null;
        switch (i) {
            case R.id.rb_hot /* 2131362556 */:
                videoDiscussFragment.f21255i = 1;
                videoDiscussFragment.f21258l = videoDiscussFragment.f21256j;
                View view2 = videoDiscussFragment.getView();
                if (view2 != null) {
                    view = view2.findViewById(R$id.mRefresh);
                }
                smartRefreshLayout = (SmartRefreshLayout) view;
                break;
            case R.id.rb_new /* 2131362557 */:
                videoDiscussFragment.f21255i = 1;
                videoDiscussFragment.f21258l = videoDiscussFragment.f21257k;
                View view3 = videoDiscussFragment.getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.mRefresh);
                }
                smartRefreshLayout = (SmartRefreshLayout) view;
                break;
            default:
                return;
        }
        videoDiscussFragment.m24944X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public final void m24941T(boolean z) {
        View view = getView();
        View view2 = null;
        RadioButton radioButton = (RadioButton) (view == null ? null : view.findViewById(R$id.rb_hot));
        if (radioButton != null) {
            radioButton.setEnabled(z);
        }
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.rb_new);
        }
        RadioButton radioButton2 = (RadioButton) view2;
        if (radioButton2 == null) {
            return;
        }
        radioButton2.setEnabled(z);
    }

    /* renamed from: X */
    private final void m24944X() {
        m24941T(false);
        C5456i.m24297b().mo21013R0(this.f21251e, this.f21255i, this.f21258l).mo24599k(C1459v.m7425g(this)).mo24598d(new C5584d(this.f13543b));
    }

    /* renamed from: Y */
    private final void m24945Y(int i) {
        MoviesCommentAdapter moviesCommentAdapter = this.f21252f;
        new MovieDiscussDialog(this.f13543b, moviesCommentAdapter == null ? null : moviesCommentAdapter.getItem(i), this.f21251e).show(getChildFragmentManager(), "movieDiscussDialog");
    }

    /* renamed from: W */
    public final void mo21282W() {
        this.f21253g++;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21253g);
        sb.append((char) 26465);
        String sb2 = sb.toString();
        View view = getView();
        C1444i.m7378k(sb2, (TextView) (view == null ? null : view.findViewById(R$id.tv_common_count)));
        m24944X();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_video_discuss, viewGroup, false), this);
        this.f21254h = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        m24944X();
    }

    @AbstractC7775m
    public final void onReplyEvent(VideoReplyEvent videoReplyEvent) {
        C7234l.m30617e(videoReplyEvent, "event");
        MoviesCommentAdapter moviesCommentAdapter = this.f21252f;
        C7234l.m30615c(moviesCommentAdapter);
        for (MoviesComment moviesComment : moviesCommentAdapter.getData()) {
            if (videoReplyEvent.getId() == moviesComment.getId()) {
                moviesComment.setReplys_num(videoReplyEvent.getReplyNum());
                MoviesCommentAdapter moviesCommentAdapter2 = this.f21252f;
                C7234l.m30615c(moviesCommentAdapter2);
                moviesCommentAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        C7759c.m32683c().mo26426p(this);
        m24938Q();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21255i++;
        m24944X();
    }
}
