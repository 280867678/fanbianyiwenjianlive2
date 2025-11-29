package com.limit.cache.p348ui.fragment;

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
import com.basics.frame.widget.C3412i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MoviesCommentAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.VideoReplyEvent;
import com.limit.cache.dialog.MovieDiscussDialog;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment */
/* loaded from: classes.dex */
public final class VideoDiscussFragment extends BaseFragment implements Callback.OnReloadListener, AbstractC6543e {

    /* renamed from: c */
    public static final C5769a f23812c = new C5769a(null);

    /* renamed from: d */
    private MoviesDetail f23813d;

    /* renamed from: e */
    private String f23814e;

    /* renamed from: f */
    private MoviesCommentAdapter f23815f;

    /* renamed from: g */
    private int f23816g;

    /* renamed from: h */
    private LoadService<?> f23817h;

    /* renamed from: i */
    private int f23818i = 1;

    /* renamed from: j */
    private final String f23819j = "2";

    /* renamed from: k */
    private final String f23820k = SdkVersion.MINI_VERSION;

    /* renamed from: l */
    private String f23821l = "2";

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$a */
    /* loaded from: classes.dex */
    public static final class C5769a {
        private C5769a() {
        }

        public /* synthetic */ C5769a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final VideoDiscussFragment m7175a(MoviesDetail moviesDetail) {
            VideoDiscussFragment videoDiscussFragment = new VideoDiscussFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoDiscussFragment.setArguments(bundle);
            return videoDiscussFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$b */
    /* loaded from: classes.dex */
    public static final class C5770b extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ MoviesComment f23823e;

        /* renamed from: f */
        final /* synthetic */ LikeButton f23824f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5770b(MoviesComment moviesComment, LikeButton likeButton, Activity activity) {
            super(activity, false);
            this.f23823e = moviesComment;
            this.f23824f = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            VideoDiscussFragment.this.m7181Y(true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            int up_num;
            C7603l.m1980e(obj, "o");
            VideoDiscussFragment.this.m7181Y(true);
            MoviesComment moviesComment = this.f23823e;
            if (moviesComment != null) {
                LikeButton likeButton = this.f23824f;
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
            MoviesCommentAdapter moviesCommentAdapter = VideoDiscussFragment.this.f23815f;
            if (moviesCommentAdapter == null) {
                return;
            }
            moviesCommentAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$c */
    /* loaded from: classes.dex */
    public static final class C5771c implements AbstractC5464b0 {
        C5771c() {
        }

        @Override // com.limit.cache.p341d.AbstractC5464b0
        /* renamed from: E */
        public void mo5609E(LikeButton likeButton, int i) {
            C7603l.m1980e(likeButton, "likeButton");
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B(VideoDiscussFragment.this.f13691b);
            } else {
                VideoDiscussFragment.this.m7185U(likeButton, i);
            }
        }

        @Override // com.limit.cache.p341d.AbstractC5464b0
        /* renamed from: G */
        public void mo5608G(LikeButton likeButton, int i) {
            C7603l.m1980e(likeButton, "likeButton");
            if (!ApplicationC5437b.f23061h.m15534l()) {
                VideoDiscussFragment.this.m7185U(likeButton, i);
                return;
            }
            C5477j.m8341B(VideoDiscussFragment.this.f13691b);
            likeButton.setLiked(Boolean.FALSE);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$d */
    /* loaded from: classes.dex */
    public static final class C5772d extends AbstractC5583c<ListEntity<MoviesComment>> {

        /* renamed from: com.limit.cache.ui.fragment.VideoDiscussFragment$d$a */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnGlobalLayoutListenerC5773a implements ViewTreeObserver.OnGlobalLayoutListener {

            /* renamed from: a */
            final /* synthetic */ VideoDiscussFragment f23827a;

            ViewTreeObserver$OnGlobalLayoutListenerC5773a(VideoDiscussFragment videoDiscussFragment) {
                this.f23827a = videoDiscussFragment;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                View view = this.f23827a.getView();
                RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.rv_common));
                if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                MoviesCommentAdapter moviesCommentAdapter = this.f23827a.f23815f;
                if (moviesCommentAdapter == null) {
                    return;
                }
                moviesCommentAdapter.addFooterView(LayoutInflater.from(this.f23827a.f13691b).inflate(R.layout.layout_footer, (ViewGroup) null));
            }
        }

        C5772d(Activity activity) {
            super(activity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            VideoDiscussFragment.this.m7181Y(true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MoviesComment> listEntity) {
            LoadService loadService;
            ViewTreeObserver viewTreeObserver;
            C7603l.m1980e(listEntity, "moviesComment");
            if (listEntity.getList() != null) {
                LoadService loadService2 = VideoDiscussFragment.this.f23817h;
                if (loadService2 != null) {
                    loadService2.showSuccess();
                }
                boolean z = true;
                VideoDiscussFragment.this.m7181Y(true);
                View view = VideoDiscussFragment.this.getView();
                List<MoviesComment> list = null;
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.m5247r();
                }
                if (VideoDiscussFragment.this.f23818i == 1) {
                    MoviesCommentAdapter moviesCommentAdapter = VideoDiscussFragment.this.f23815f;
                    if (moviesCommentAdapter != null) {
                        moviesCommentAdapter.setNewData(listEntity.getList());
                    }
                } else {
                    MoviesCommentAdapter moviesCommentAdapter2 = VideoDiscussFragment.this.f23815f;
                    if (moviesCommentAdapter2 != null) {
                        moviesCommentAdapter2.addData((Collection) listEntity.getList());
                    }
                }
                MoviesCommentAdapter moviesCommentAdapter3 = VideoDiscussFragment.this.f23815f;
                if (moviesCommentAdapter3 != null) {
                    moviesCommentAdapter3.removeAllFooterView();
                }
                if (listEntity.getList().size() < 20) {
                    View view2 = VideoDiscussFragment.this.getView();
                    ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.mRefresh))).m5269I(false);
                    View view3 = VideoDiscussFragment.this.getView();
                    RecyclerView recyclerView = (RecyclerView) (view3 == null ? null : view3.findViewById(R$id.rv_common));
                    if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5773a(VideoDiscussFragment.this));
                    }
                }
                MoviesCommentAdapter moviesCommentAdapter4 = VideoDiscussFragment.this.f23815f;
                if (moviesCommentAdapter4 != null) {
                    list = moviesCommentAdapter4.getData();
                }
                if (list != null && !list.isEmpty()) {
                    z = false;
                }
                if (!z || (loadService = VideoDiscussFragment.this.f23817h) == null) {
                    return;
                }
                loadService.showCallback(C5446a.class);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public final void m7185U(LikeButton likeButton, int i) {
        m7181Y(false);
        MoviesCommentAdapter moviesCommentAdapter = this.f23815f;
        Integer num = null;
        MoviesComment item = moviesCommentAdapter == null ? null : moviesCommentAdapter.getItem(i);
        AbstractC5582b m7839b = C5594i.m7839b();
        String str = this.f23814e;
        StringBuilder sb = new StringBuilder();
        if (item != null) {
            num = Integer.valueOf(item.getId());
        }
        sb.append(num);
        sb.append("");
        m7839b.m7904g(str, sb.toString()).m2583k(C1493w.m21633g(this)).mo2505d(new C5770b(item, likeButton, this.f13691b));
    }

    /* renamed from: V */
    private final void m7184V() {
        Bundle arguments = getArguments();
        View view = null;
        this.f23813d = (MoviesDetail) (arguments == null ? null : arguments.getSerializable("detail"));
        StringBuilder sb = new StringBuilder();
        MoviesDetail moviesDetail = this.f23813d;
        sb.append(moviesDetail == null ? null : Integer.valueOf(moviesDetail.getComment_num()));
        sb.append((char) 26465);
        String sb2 = sb.toString();
        View view2 = getView();
        C1478j.m21679o(sb2, (TextView) (view2 == null ? null : view2.findViewById(R$id.tv_common_count)));
        MoviesDetail moviesDetail2 = this.f23813d;
        this.f23814e = moviesDetail2 == null ? null : moviesDetail2.getId();
        MoviesDetail moviesDetail3 = this.f23813d;
        this.f23816g = moviesDetail3 == null ? 0 : moviesDetail3.getComment_num();
        View view3 = getView();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(true);
        }
        View view4 = getView();
        SmartRefreshLayout smartRefreshLayout2 = (SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh));
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5265M(this);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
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
        this.f23815f = new MoviesCommentAdapter(R.layout.item_comment_index, true);
        View view7 = getView();
        RecyclerView recyclerView3 = (RecyclerView) (view7 == null ? null : view7.findViewById(R$id.rv_common));
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f23815f);
        }
        MoviesCommentAdapter moviesCommentAdapter = this.f23815f;
        if (moviesCommentAdapter != null) {
            moviesCommentAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.h1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
                public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view8, int i) {
                    VideoDiscussFragment.m7183W(VideoDiscussFragment.this, baseQuickAdapter, view8, i);
                }
            });
        }
        View view8 = getView();
        if (view8 != null) {
            view = view8.findViewById(R$id.rg_common);
        }
        RadioGroup radioGroup = (RadioGroup) view;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.limit.cache.ui.fragment.i1
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                    VideoDiscussFragment.m7182X(VideoDiscussFragment.this, radioGroup2, i);
                }
            });
        }
        MoviesCommentAdapter moviesCommentAdapter2 = this.f23815f;
        if (moviesCommentAdapter2 != null) {
            moviesCommentAdapter2.m8657e(new C5771c());
        }
        m7177c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public static final void m7183W(VideoDiscussFragment videoDiscussFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(videoDiscussFragment, "this$0");
        C7603l.m1980e(view, "view");
        int id = view.getId();
        if (id == R.id.iv_reply || id == R.id.layout_comment_item) {
            videoDiscussFragment.m7176d0(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        if (r2 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
        r2.m5269I(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r2 == null) goto L13;
     */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7182X(VideoDiscussFragment videoDiscussFragment, RadioGroup radioGroup, int i) {
        SmartRefreshLayout smartRefreshLayout;
        C7603l.m1980e(videoDiscussFragment, "this$0");
        if (!C3412i.m15482a()) {
            return;
        }
        View view = null;
        switch (i) {
            case R.id.rb_hot /* 2131362692 */:
                videoDiscussFragment.f23818i = 1;
                videoDiscussFragment.f23821l = videoDiscussFragment.f23819j;
                View view2 = videoDiscussFragment.getView();
                if (view2 != null) {
                    view = view2.findViewById(R$id.mRefresh);
                }
                smartRefreshLayout = (SmartRefreshLayout) view;
                break;
            case R.id.rb_new /* 2131362693 */:
                videoDiscussFragment.f23818i = 1;
                videoDiscussFragment.f23821l = videoDiscussFragment.f23820k;
                View view3 = videoDiscussFragment.getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.mRefresh);
                }
                smartRefreshLayout = (SmartRefreshLayout) view;
                break;
            default:
                return;
        }
        videoDiscussFragment.m7177c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public final void m7181Y(boolean z) {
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

    /* renamed from: c0 */
    private final void m7177c0() {
        m7181Y(false);
        C5594i.m7839b().m7878o1(this.f23814e, this.f23818i, this.f23821l).m2583k(C1493w.m21633g(this)).mo2505d(new C5772d(this.f13691b));
    }

    /* renamed from: d0 */
    private final void m7176d0(int i) {
        MoviesCommentAdapter moviesCommentAdapter = this.f23815f;
        new MovieDiscussDialog(this.f13691b, moviesCommentAdapter == null ? null : moviesCommentAdapter.getItem(i), this.f23814e).show(getChildFragmentManager(), "movieDiscussDialog");
    }

    /* renamed from: b0 */
    public final void m7178b0() {
        this.f23816g++;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23816g);
        sb.append((char) 26465);
        String sb2 = sb.toString();
        View view = getView();
        C1478j.m21679o(sb2, (TextView) (view == null ? null : view.findViewById(R$id.tv_common_count)));
        m7177c0();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23818i++;
        m7177c0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_video_discuss, viewGroup, false), this);
        this.f23817h = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        m7177c0();
    }

    @AbstractC8178m
    public final void onReplyEvent(VideoReplyEvent videoReplyEvent) {
        C7603l.m1980e(videoReplyEvent, "event");
        MoviesCommentAdapter moviesCommentAdapter = this.f23815f;
        C7603l.m1982c(moviesCommentAdapter);
        for (MoviesComment moviesComment : moviesCommentAdapter.getData()) {
            if (videoReplyEvent.getId() == moviesComment.getId()) {
                moviesComment.setReplys_num(videoReplyEvent.getReplyNum());
                MoviesCommentAdapter moviesCommentAdapter2 = this.f23815f;
                C7603l.m1982c(moviesCommentAdapter2);
                moviesCommentAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        C8162c.m177c().m164p(this);
        m7184V();
    }
}
