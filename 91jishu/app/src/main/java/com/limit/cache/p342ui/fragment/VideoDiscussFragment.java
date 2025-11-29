package com.limit.cache.p342ui.fragment;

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
import com.basics.frame.widget.C3341f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MoviesCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.VideoReplyEvent;
import com.limit.cache.dialog.MovieDiscussDialog;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment */
/* loaded from: classes.dex */
public final class VideoDiscussFragment extends BaseFragment implements Callback.OnReloadListener, AbstractC6201e {

    /* renamed from: c */
    public static final C5607a f23401c = new C5607a(null);

    /* renamed from: d */
    private MoviesDetail f23402d;

    /* renamed from: e */
    private String f23403e;

    /* renamed from: f */
    private MoviesCommentAdapter f23404f;

    /* renamed from: g */
    private int f23405g;

    /* renamed from: h */
    private LoadService<?> f23406h;

    /* renamed from: i */
    private int f23407i = 1;

    /* renamed from: j */
    private final String f23408j = "2";

    /* renamed from: k */
    private final String f23409k = SdkVersion.MINI_VERSION;

    /* renamed from: l */
    private String f23410l = "2";

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$a */
    /* loaded from: classes.dex */
    public static final class C5607a {
        private C5607a() {
        }

        public /* synthetic */ C5607a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final VideoDiscussFragment m6621a(MoviesDetail moviesDetail) {
            VideoDiscussFragment videoDiscussFragment = new VideoDiscussFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoDiscussFragment.setArguments(bundle);
            return videoDiscussFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$b */
    /* loaded from: classes.dex */
    public static final class C5608b extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ MoviesComment f23412e;

        /* renamed from: f */
        final /* synthetic */ LikeButton f23413f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5608b(MoviesComment moviesComment, LikeButton likeButton, Activity activity) {
            super(activity, false);
            this.f23412e = moviesComment;
            this.f23413f = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            VideoDiscussFragment.this.m6627T(true);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            int up_num;
            C7261l.m1863e(obj, "o");
            VideoDiscussFragment.this.m6627T(true);
            MoviesComment moviesComment = this.f23412e;
            if (moviesComment != null) {
                LikeButton likeButton = this.f23413f;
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
            MoviesCommentAdapter moviesCommentAdapter = VideoDiscussFragment.this.f23404f;
            if (moviesCommentAdapter == null) {
                return;
            }
            moviesCommentAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$c */
    /* loaded from: classes.dex */
    public static final class C5609c implements AbstractC5403w {
        C5609c() {
        }

        @Override // com.limit.cache.p336d.AbstractC5403w
        /* renamed from: C */
        public void mo5537C(LikeButton likeButton, int i) {
            C7261l.m1863e(likeButton, "likeButton");
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w(VideoDiscussFragment.this.f13549b);
            } else {
                VideoDiscussFragment.this.m6631P(likeButton, i);
            }
        }

        @Override // com.limit.cache.p336d.AbstractC5403w
        /* renamed from: D */
        public void mo5535D(LikeButton likeButton, int i) {
            C7261l.m1863e(likeButton, "likeButton");
            if (!ApplicationC5344b.f22811h.m14597l()) {
                VideoDiscussFragment.this.m6631P(likeButton, i);
                return;
            }
            C5377i.m7491w(VideoDiscussFragment.this.f13549b);
            likeButton.setLiked(Boolean.FALSE);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$d */
    /* loaded from: classes.dex */
    public static final class C5610d extends AbstractC5471c<ListEntity<MoviesComment>> {

        /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$d$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnGlobalLayoutListenerC5611a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            final /* synthetic */ VideoDiscussFragment f23416a;

            ViewTreeObserver$OnGlobalLayoutListenerC5611a(VideoDiscussFragment videoDiscussFragment) {
                this.f23416a = videoDiscussFragment;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                View view = this.f23416a.getView();
                RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.rv_common));
                if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                MoviesCommentAdapter moviesCommentAdapter = this.f23416a.f23404f;
                if (moviesCommentAdapter == null) {
                    return;
                }
                moviesCommentAdapter.addFooterView(LayoutInflater.from(this.f23416a.f13549b).inflate(R.layout.layout_footer, (ViewGroup) null));
            }
        }

        C5610d(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            VideoDiscussFragment.this.m6627T(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<MoviesComment> listEntity) {
            LoadService loadService;
            ViewTreeObserver viewTreeObserver;
            C7261l.m1863e(listEntity, "moviesComment");
            if (listEntity.getList() != null) {
                LoadService loadService2 = VideoDiscussFragment.this.f23406h;
                if (loadService2 != null) {
                    loadService2.showSuccess();
                }
                boolean z = true;
                VideoDiscussFragment.this.m6627T(true);
                View view = VideoDiscussFragment.this.getView();
                List<MoviesComment> list = null;
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.m5120r();
                }
                if (VideoDiscussFragment.this.f23407i == 1) {
                    MoviesCommentAdapter moviesCommentAdapter = VideoDiscussFragment.this.f23404f;
                    if (moviesCommentAdapter != null) {
                        moviesCommentAdapter.setNewData(listEntity.getList());
                    }
                } else {
                    MoviesCommentAdapter moviesCommentAdapter2 = VideoDiscussFragment.this.f23404f;
                    if (moviesCommentAdapter2 != null) {
                        moviesCommentAdapter2.addData((Collection) listEntity.getList());
                    }
                }
                MoviesCommentAdapter moviesCommentAdapter3 = VideoDiscussFragment.this.f23404f;
                if (moviesCommentAdapter3 != null) {
                    moviesCommentAdapter3.removeAllFooterView();
                }
                if (listEntity.getList().size() < 20) {
                    View view2 = VideoDiscussFragment.this.getView();
                    ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5142I(false);
                    View view3 = VideoDiscussFragment.this.getView();
                    RecyclerView recyclerView = (RecyclerView) (view3 == null ? null : view3.findViewById(R$id.rv_common));
                    if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5611a(VideoDiscussFragment.this));
                    }
                }
                MoviesCommentAdapter moviesCommentAdapter4 = VideoDiscussFragment.this.f23404f;
                if (moviesCommentAdapter4 != null) {
                    list = moviesCommentAdapter4.getData();
                }
                if (list != null && !list.isEmpty()) {
                    z = false;
                }
                if (!z || (loadService = VideoDiscussFragment.this.f23406h) == null) {
                    return;
                }
                loadService.showCallback(C5353a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public final void m6631P(LikeButton likeButton, int i) {
        m6627T(false);
        MoviesCommentAdapter moviesCommentAdapter = this.f23404f;
        Integer num = null;
        MoviesComment item = moviesCommentAdapter == null ? null : moviesCommentAdapter.getItem(i);
        AbstractC5470b m7101b = C5482i.m7101b();
        String str = this.f23403e;
        StringBuilder sb = new StringBuilder();
        if (item != null) {
            num = Integer.valueOf(item.getId());
        }
        sb.append(num);
        sb.append("");
        m7101b.m7155g(str, sb.toString()).m2454k(C1477v.m20620g(this)).mo2376d(new C5608b(item, likeButton, this.f13549b));
    }

    /* renamed from: Q */
    private final void m6630Q() {
        Bundle arguments = getArguments();
        View view = null;
        this.f23402d = (MoviesDetail) (arguments == null ? null : arguments.getSerializable("detail"));
        StringBuilder sb = new StringBuilder();
        MoviesDetail moviesDetail = this.f23402d;
        sb.append(moviesDetail == null ? null : Integer.valueOf(moviesDetail.getComment_num()));
        sb.append((char) 26465);
        String sb2 = sb.toString();
        View view2 = getView();
        C1462i.m20662k(sb2, (TextView) (view2 == null ? null : view2.findViewById(R$id.tv_common_count)));
        MoviesDetail moviesDetail2 = this.f23402d;
        this.f23403e = moviesDetail2 == null ? null : moviesDetail2.getId();
        MoviesDetail moviesDetail3 = this.f23402d;
        this.f23405g = moviesDetail3 == null ? 0 : moviesDetail3.getComment_num();
        View view3 = getView();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5142I(true);
        }
        View view4 = getView();
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5138M(this);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13549b);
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
        this.f23404f = new MoviesCommentAdapter(R.layout.item_comment_index, true);
        View view7 = getView();
        RecyclerView recyclerView3 = (RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rv_common));
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f23404f);
        }
        MoviesCommentAdapter moviesCommentAdapter = this.f23404f;
        if (moviesCommentAdapter != null) {
            moviesCommentAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.n0
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view8, int i) {
                    VideoDiscussFragment.m6629R(VideoDiscussFragment.this, baseQuickAdapter, view8, i);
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
                    VideoDiscussFragment.m6628S(VideoDiscussFragment.this, radioGroup2, i);
                }
            });
        }
        MoviesCommentAdapter moviesCommentAdapter2 = this.f23404f;
        if (moviesCommentAdapter2 != null) {
            moviesCommentAdapter2.m7768e(new C5609c());
        }
        m6623X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public static final void m6629R(VideoDiscussFragment videoDiscussFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(videoDiscussFragment, "this$0");
        C7261l.m1863e(view, "view");
        int id = view.getId();
        if (id == R.id.iv_reply || id == R.id.layout_comment_item) {
            videoDiscussFragment.m6622Y(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        if (r2 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
        r2.m5142I(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r2 == null) goto L13;
     */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6628S(VideoDiscussFragment videoDiscussFragment, RadioGroup radioGroup, int i) {
        SmartRefreshLayout smartRefreshLayout;
        C7261l.m1863e(videoDiscussFragment, "this$0");
        if (!C3341f.m14558a()) {
            return;
        }
        View view = null;
        switch (i) {
            case R.id.rb_hot /* 2131362556 */:
                videoDiscussFragment.f23407i = 1;
                videoDiscussFragment.f23410l = videoDiscussFragment.f23408j;
                View view2 = videoDiscussFragment.getView();
                if (view2 != null) {
                    view = view2.findViewById(R$id.mRefresh);
                }
                smartRefreshLayout = (SmartRefreshLayout) view;
                break;
            case R.id.rb_new /* 2131362557 */:
                videoDiscussFragment.f23407i = 1;
                videoDiscussFragment.f23410l = videoDiscussFragment.f23409k;
                View view3 = videoDiscussFragment.getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.mRefresh);
                }
                smartRefreshLayout = (SmartRefreshLayout) view;
                break;
            default:
                return;
        }
        videoDiscussFragment.m6623X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public final void m6627T(boolean z) {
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
    private final void m6623X() {
        m6627T(false);
        C5482i.m7101b().m7178R0(this.f23403e, this.f23407i, this.f23410l).m2454k(C1477v.m20620g(this)).mo2376d(new C5610d(this.f13549b));
    }

    /* renamed from: Y */
    private final void m6622Y(int i) {
        MoviesCommentAdapter moviesCommentAdapter = this.f23404f;
        new MovieDiscussDialog(this.f13549b, moviesCommentAdapter == null ? null : moviesCommentAdapter.getItem(i), this.f23403e).show(getChildFragmentManager(), "movieDiscussDialog");
    }

    /* renamed from: W */
    public final void m6624W() {
        this.f23405g++;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23405g);
        sb.append((char) 26465);
        String sb2 = sb.toString();
        View view = getView();
        C1462i.m20662k(sb2, (TextView) (view == null ? null : view.findViewById(R$id.tv_common_count)));
        m6623X();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_video_discuss, viewGroup, false), this);
        this.f23406h = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        m6623X();
    }

    @AbstractC7802m
    public final void onReplyEvent(VideoReplyEvent videoReplyEvent) {
        C7261l.m1863e(videoReplyEvent, "event");
        MoviesCommentAdapter moviesCommentAdapter = this.f23404f;
        C7261l.m1865c(moviesCommentAdapter);
        for (MoviesComment moviesComment : moviesCommentAdapter.getData()) {
            if (videoReplyEvent.getId() == moviesComment.getId()) {
                moviesComment.setReplys_num(videoReplyEvent.getReplyNum());
                MoviesCommentAdapter moviesCommentAdapter2 = this.f23404f;
                C7261l.m1865c(moviesCommentAdapter2);
                moviesCommentAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        C7786c.m177c().m164p(this);
        m6630Q();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23407i++;
        m6623X();
    }
}
