package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.focus_on.adapter.q;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.DiamondLabelView;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo4OneFourLongView2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010@\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010B\u001a\u00020AH\u0002J\b\u0010C\u001a\u00020AH\u0002J\u000e\u0010D\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020EJ\b\u0010F\u001a\u00020AH\u0002J\b\u0010G\u001a\u00020AH\u0002J(\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0019H\u0002J\u0010\u0010N\u001a\u00020A2\u0006\u0010O\u001a\u00020\u0002H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u000e\u00100\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo4OneFourLongView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "isVipTab", "", "(Landroid/content/Context;Landroid/view/View;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "()Z", "setVipTab", "(Z)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "ivLike", "llDiamondContainer", "Lcom/niming/weipa/widget/DiamondLabelView;", "oneFourHeaderView", "tvLikeNum", "Landroid/widget/TextView;", "tvNickname", "tvVideoTime", "tvVideoTitle", "tv_play_num", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "viewBottom", "viewInterval", "initHeaderView", "", "initRecyclerView", "initRecyclerViewHeader", "renderHeaderUI", "Lcom/niming/weipa/model/VideoInfo2;", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "t", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class m extends com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8728a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public q f8729b;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f8731d;
    @NotNull
    public ImageView e;
    @NotNull
    public ImageView f;
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private View l;
    private View m;
    private View n;
    private DiamondLabelView o;
    @NotNull
    private Context q;
    @NotNull
    private View r;
    private boolean s;

    /* renamed from: c  reason: collision with root package name */
    private int f8730c = 2;
    @NotNull
    private final com.niming.weipa.e.a p = new e();

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<TextView, Unit> {
        a() {
            super(1);
        }

        public final void a(TextView textView) {
            Context c2 = m.this.c();
            if (c2 != null) {
                String more_link = m.this.e().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) c2, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    static final class b extends Lambda implements Function1<ImageView, Unit> {
        b() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context c2 = m.this.c();
            if (c2 != null) {
                String more_link = m.this.e().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) c2, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<View, Unit> {
        c() {
            super(1);
        }

        public final void a(View view) {
            Context c2 = m.this.c();
            if (c2 != null) {
                String more_link = m.this.e().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) c2, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<View, Unit> {
        d() {
            super(1);
        }

        public final void a(View view) {
            m mVar = m.this;
            String protocol = mVar.e().getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            mVar.a(protocol, m.this.e().getId(), m.this.d(), m.this.e().getLimit());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            m.this.m();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (m.this.d() == 1) {
                    if (a2.size() == 0) {
                        ToastUtils.c("换不动了呢", new Object[0]);
                        return;
                    }
                    m.this.b().replaceAll(a2.subList(1, a2.size()));
                    m.this.e().setVideo_4_data(a2);
                    m mVar = m.this;
                    VideoInfo2 videoInfo2 = a2.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "parseArray[0]");
                    mVar.a(videoInfo2);
                    m mVar2 = m.this;
                    mVar2.a(mVar2.d() + 1);
                } else if (a2.size() == 0) {
                    m.this.a(1);
                    m mVar3 = m.this;
                    String protocol = mVar3.e().getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    mVar3.a(protocol, m.this.e().getId(), m.this.d(), m.this.e().getLimit());
                } else {
                    m.this.b().replaceAll(a2.subList(1, a2.size()));
                    m.this.e().setVideo_4_data(a2);
                    m mVar4 = m.this;
                    VideoInfo2 videoInfo22 = a2.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "parseArray[0]");
                    mVar4.a(videoInfo22);
                    m mVar5 = m.this;
                    mVar5.a(mVar5.d() + 1);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    public static final class f implements a.b {
        f() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Context c2 = m.this.c();
                VideoInfo2 videoInfo2 = m.this.e().getVideo_4_data().get(i + 1);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[position + 1]");
                VideoDetailActivity.a.a(aVar, c2, videoInfo2, 0, 4, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    /* loaded from: classes2.dex */
    public static final class g implements View.OnClickListener {
        final /* synthetic */ VideoInfo2 p0;

        g(VideoInfo2 videoInfo2) {
            this.p0 = videoInfo2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoDetailActivity.a.a(VideoDetailActivity.C0, m.this.c(), this.p0, 0, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull View view, boolean z) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.q = context;
        this.r = view;
        this.s = z;
        j();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        i.a((TextView) itemView.findViewById(R.id.tvMore), 0L, new a(), 1, null);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        i.a((ImageView) itemView2.findViewById(R.id.ivArrowMore), 0L, new b(), 1, null);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        i.a(itemView3.findViewById(R.id.viewMoreBg), 0L, new c(), 1, null);
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        i.a(itemView4.findViewById(R.id.viewChangeBg), 0L, new d(), 1, null);
    }

    private final void j() {
        this.f8729b = new q(this.q);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        q qVar = this.f8729b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        q qVar2 = this.f8729b;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new f());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.q, 2);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((RecyclerView) itemView2.findViewById(R.id.recyclerView)).addItemDecoration(fVar);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView3.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        k();
    }

    private final void k() {
        View headerView = LayoutInflater.from(this.q).inflate(com.wechat.zeroone_twenty_five_0125.R.layout.view_item_long_video, (ViewGroup) null);
        q qVar = this.f8729b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar.addHeaderView(headerView);
        Intrinsics.checkExpressionValueIsNotNull(headerView, "headerView");
        a(headerView);
    }

    private final void l() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(false);
        Animation loadAnimation = AnimationUtils.loadAnimation(this.q, com.wechat.zeroone_twenty_five_0125.R.anim.rotate);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(R.id.ivFrontChange)).startAnimation(loadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(true);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(R.id.ivFrontChange)).clearAnimation();
    }

    public final void b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.r = view;
    }

    @NotNull
    public final Context c() {
        return this.q;
    }

    public final int d() {
        return this.f8730c;
    }

    @NotNull
    public final RecommendModel e() {
        RecommendModel recommendModel = this.f8728a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @NotNull
    public final ImageView f() {
        ImageView imageView = this.f;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    @NotNull
    public final ImageView g() {
        ImageView imageView = this.e;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    @NotNull
    public final View h() {
        return this.r;
    }

    public final boolean i() {
        return this.s;
    }

    @NotNull
    public final q b() {
        q qVar = this.f8729b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.q = context;
    }

    public final void b(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.e = imageView;
    }

    public final void a(boolean z) {
        this.s = z;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8728a = recommendModel;
    }

    public final void a(@NotNull q qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f8729b = qVar;
    }

    public final void a(int i) {
        this.f8730c = i;
    }

    public final void a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f = imageView;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.iv_cover);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.iv_cover)");
        this.e = (ImageView) findViewById;
        View findViewById2 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.ivAvatar)");
        this.f = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tv_like_num)");
        this.g = (TextView) findViewById3;
        View findViewById4 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvNickname)");
        this.k = (TextView) findViewById4;
        View findViewById5 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.tv_play_num)");
        this.h = (TextView) findViewById5;
        View findViewById6 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.tvVideoTitle)");
        this.i = (TextView) findViewById6;
        View findViewById7 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.tvVideoTime)");
        this.j = (TextView) findViewById7;
        View findViewById8 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.llDiamondContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "view.findViewById(R.id.llDiamondContainer)");
        this.o = (DiamondLabelView) findViewById8;
        View findViewById9 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.viewBottom);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "view.findViewById(R.id.viewBottom)");
        this.n = findViewById9;
        View findViewById10 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById10, "view.findViewById(R.id.iv_like)");
        this.f8731d = (ImageView) findViewById10;
        View findViewById11 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.viewInterval);
        Intrinsics.checkExpressionValueIsNotNull(findViewById11, "view.findViewById(R.id.viewInterval)");
        this.l = findViewById11;
        View findViewById12 = view.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.oneFourHeaderView);
        Intrinsics.checkExpressionValueIsNotNull(findViewById12, "view.findViewById(R.id.oneFourHeaderView)");
        this.m = findViewById12;
    }

    public final void a(@NotNull VideoInfo2 data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        View view = this.n;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBottom");
        }
        boolean z = false;
        view.setVisibility(0);
        Context applicationContext = this.q.getApplicationContext();
        String cover = data.getCover();
        ImageView imageView = this.e;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        com.niming.weipa.c.a.e(applicationContext, cover, imageView);
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(data.getHot() < 0 ? 0 : data.getHot()));
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
        TextView textView2 = this.h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_play_num");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(data.getPlay() < 0 ? 0 : data.getPlay()));
        sb2.append("");
        textView2.setText(NumericFormatUtils.a(sb2.toString()));
        TextView textView3 = this.i;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        textView3.setText(data.getTitle());
        TextView textView4 = this.j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        textView4.setText(com.shuyu.gsyvideoplayer.k.b.a(data.getDuration()));
        DiamondLabelView diamondLabelView = this.o;
        if (diamondLabelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDiamondContainer");
        }
        int coins = data.getCoins();
        if (data.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.a(coins, z);
        View view2 = this.m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneFourHeaderView");
        }
        view2.setOnClickListener(new g(data));
        if (data.getUser() != null) {
            Context context = this.q;
            VideoInfo2.UserBean user = data.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
            String avatar = user.getAvatar();
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            com.niming.weipa.c.a.a(context, avatar, imageView2);
            TextView textView5 = this.k;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
            }
            VideoInfo2.UserBean user2 = data.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            textView5.setText(user2.getNick());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i, int i2, int i3) {
        l();
        if (this.s) {
            com.niming.weipa.e.c.b().b(str, i, i2, i3, this.p);
        } else {
            com.niming.weipa.e.c.b().a(str, i, i2, i3, this.p);
        }
    }

    @NotNull
    public final com.niming.weipa.e.a a() {
        return this.p;
    }

    public void a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f8728a = recommendModel;
        RecommendModel recommendModel2 = this.f8728a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getVideo_4_data() != null) {
            RecommendModel recommendModel3 = this.f8728a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getVideo_4_data().size() != 0) {
                q qVar = this.f8729b;
                if (qVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f8728a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                List<VideoInfo2> video_4_data = recommendModel4.getVideo_4_data();
                RecommendModel recommendModel5 = this.f8728a;
                if (recommendModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                qVar.replaceAll(video_4_data.subList(1, recommendModel5.getVideo_4_data().size()));
                RecommendModel recommendModel6 = this.f8728a;
                if (recommendModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                VideoInfo2 videoInfo2 = recommendModel6.getVideo_4_data().get(0);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[0]");
                a(videoInfo2);
                RecommendModel recommendModel7 = this.f8728a;
                if (recommendModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (TextUtils.isEmpty(recommendModel7.getTitle())) {
                    View itemView = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
                    TextView textView = (TextView) itemView.findViewById(R.id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvModelTitle");
                    textView.setVisibility(8);
                    View itemView2 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                    TextView textView2 = (TextView) itemView2.findViewById(R.id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvMore");
                    textView2.setVisibility(8);
                    View itemView3 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
                    ImageView imageView = (ImageView) itemView3.findViewById(R.id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivArrowMore");
                    imageView.setVisibility(8);
                    return;
                }
                View itemView4 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
                TextView textView3 = (TextView) itemView4.findViewById(R.id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvModelTitle");
                textView3.setVisibility(0);
                View itemView5 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
                TextView textView4 = (TextView) itemView5.findViewById(R.id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvMore");
                textView4.setVisibility(0);
                View itemView6 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
                ImageView imageView2 = (ImageView) itemView6.findViewById(R.id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivArrowMore");
                imageView2.setVisibility(0);
                View itemView7 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
                TextView textView5 = (TextView) itemView7.findViewById(R.id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvModelTitle");
                RecommendModel recommendModel8 = this.f8728a;
                if (recommendModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                textView5.setText(recommendModel8.getTitle());
                return;
            }
        }
        View itemView8 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
        ConstraintLayout constraintLayout = (ConstraintLayout) itemView8.findViewById(R.id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer3");
        constraintLayout.setVisibility(8);
    }
}
