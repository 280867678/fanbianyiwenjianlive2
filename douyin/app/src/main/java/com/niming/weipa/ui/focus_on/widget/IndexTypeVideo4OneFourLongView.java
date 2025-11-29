package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.focus_on.adapter.q;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.DiamondLabelView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo4OneFourLongView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010.\u001a\u00020\u0013H\u0014J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020(J\b\u00102\u001a\u000200H\u0002J\b\u00103\u001a\u000200H\u0002J\b\u00104\u001a\u000200H\u0014J\u000e\u00105\u001a\u0002002\u0006\u00106\u001a\u000207J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0002J(\u0010:\u001a\u0002002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0002J\b\u0010@\u001a\u000200H\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u000e\u0010$\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo4OneFourLongView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "()Z", "setVipTab", "(Z)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "ivLike", "llDiamondContainer", "Lcom/niming/weipa/widget/DiamondLabelView;", "oneFourHeaderView", "Landroid/view/View;", "tvLikeNum", "Landroid/widget/TextView;", "tvVideoTime", "tvVideoTitle", "viewInterval", "getViewRes", "initHeaderView", "", "view", "initRecyclerView", "initRecyclerViewHeader", "initView", "renderHeaderUI", "data", "Lcom/niming/weipa/model/VideoInfo2;", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypeVideo4OneFourLongView extends BaseView<RecommendModel> {
    private boolean A0;
    private HashMap B0;
    @NotNull
    public q o0;
    private ImageView q0;
    @NotNull
    public ImageView r0;
    @NotNull
    public ImageView s0;
    private TextView t0;
    private TextView u0;
    private TextView v0;
    private View w0;
    private View x0;
    private DiamondLabelView y0;
    private int p0 = 2;
    @NotNull
    private final com.niming.weipa.e.a z0 = new a();

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo4OneFourLongView.this.f();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo4OneFourLongView.this.getCurrentPage() == 1) {
                    if (a2.size() == 0) {
                        ToastUtils.c("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo4OneFourLongView.this.getAdapter().replaceAll(a2.subList(1, a2.size()));
                    RecommendModel data = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    data.setVideo_4_data(a2);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView = IndexTypeVideo4OneFourLongView.this;
                    VideoInfo2 videoInfo2 = a2.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "parseArray[0]");
                    indexTypeVideo4OneFourLongView.a(videoInfo2);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView2 = IndexTypeVideo4OneFourLongView.this;
                    indexTypeVideo4OneFourLongView2.setCurrentPage(indexTypeVideo4OneFourLongView2.getCurrentPage() + 1);
                } else if (a2.size() == 0) {
                    IndexTypeVideo4OneFourLongView.this.setCurrentPage(1);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView3 = IndexTypeVideo4OneFourLongView.this;
                    RecommendModel data2 = IndexTypeVideo4OneFourLongView.b(indexTypeVideo4OneFourLongView3);
                    Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                    String protocol = data2.getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    RecommendModel data3 = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                    int id = data3.getId();
                    int currentPage = IndexTypeVideo4OneFourLongView.this.getCurrentPage();
                    RecommendModel data4 = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                    indexTypeVideo4OneFourLongView3.a(protocol, id, currentPage, data4.getLimit());
                } else {
                    IndexTypeVideo4OneFourLongView.this.getAdapter().replaceAll(a2.subList(1, a2.size()));
                    RecommendModel data5 = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                    data5.setVideo_4_data(a2);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView4 = IndexTypeVideo4OneFourLongView.this;
                    VideoInfo2 videoInfo22 = a2.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "parseArray[0]");
                    indexTypeVideo4OneFourLongView4.a(videoInfo22);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView5 = IndexTypeVideo4OneFourLongView.this;
                    indexTypeVideo4OneFourLongView5.setCurrentPage(indexTypeVideo4OneFourLongView5.getCurrentPage() + 1);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                Context context = ((BaseView) IndexTypeVideo4OneFourLongView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                RecommendModel data = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                VideoInfo2 videoInfo2 = data.getVideo_4_data().get(i + 1);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[position + 1]");
                VideoDetailActivity.a.a(aVar, context, videoInfo2, 0, 4, null);
            }
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            Context context = ((BaseView) IndexTypeVideo4OneFourLongView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a(activity, more_link, false, false, "", 12, (Object) null);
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

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<ImageView, Unit> {
        d() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context context = ((BaseView) IndexTypeVideo4OneFourLongView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a(activity, more_link, false, false, "", 12, (Object) null);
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

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<View, Unit> {
        e() {
            super(1);
        }

        public final void a(View view) {
            Context context = ((BaseView) IndexTypeVideo4OneFourLongView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a(activity, more_link, false, false, "", 12, (Object) null);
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

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    static final class f extends Lambda implements Function1<View, Unit> {
        f() {
            super(1);
        }

        public final void a(View view) {
            IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView = IndexTypeVideo4OneFourLongView.this;
            RecommendModel data = IndexTypeVideo4OneFourLongView.b(indexTypeVideo4OneFourLongView);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String protocol = data.getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            RecommendModel data2 = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            int id = data2.getId();
            int currentPage = IndexTypeVideo4OneFourLongView.this.getCurrentPage();
            RecommendModel data3 = IndexTypeVideo4OneFourLongView.b(IndexTypeVideo4OneFourLongView.this);
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            indexTypeVideo4OneFourLongView.a(protocol, id, currentPage, data3.getLimit());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    /* loaded from: classes2.dex */
    public static final class g implements View.OnClickListener {
        final /* synthetic */ VideoInfo2 p0;

        g(VideoInfo2 videoInfo2) {
            this.p0 = videoInfo2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoDetailActivity.a aVar = VideoDetailActivity.C0;
            Context context = ((BaseView) IndexTypeVideo4OneFourLongView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            VideoDetailActivity.a.a(aVar, context, this.p0, 0, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo4OneFourLongView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.A0 = z;
    }

    public static final /* synthetic */ RecommendModel b(IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView) {
        return (RecommendModel) indexTypeVideo4OneFourLongView.data;
    }

    private final void d() {
        View headerView = LayoutInflater.from(this.context).inflate(R.layout.view_item_long_video, (ViewGroup) this, false);
        q qVar = this.o0;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar.addHeaderView(headerView);
        Intrinsics.checkExpressionValueIsNotNull(headerView, "headerView");
        a(headerView);
    }

    private final void e() {
        View viewChangeBg = a(com.niming.weipa.R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(viewChangeBg, "viewChangeBg");
        viewChangeBg.setEnabled(false);
        ((ImageView) a(com.niming.weipa.R.id.ivFrontChange)).startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.rotate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        View viewChangeBg = a(com.niming.weipa.R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(viewChangeBg, "viewChangeBg");
        viewChangeBg.setEnabled(true);
        ((ImageView) a(com.niming.weipa.R.id.ivFrontChange)).clearAnimation();
    }

    public View a(int i) {
        if (this.B0 == null) {
            this.B0 = new HashMap();
        }
        View view = (View) this.B0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.B0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.B0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.e.a getAbsHttpCallback() {
        return this.z0;
    }

    @NotNull
    public final q getAdapter() {
        q qVar = this.o0;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    public final int getCurrentPage() {
        return this.p0;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.s0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    @NotNull
    public final ImageView getIvCover() {
        ImageView imageView = this.r0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_3;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        c();
        i.a((TextView) a(com.niming.weipa.R.id.tvMore), 0L, new c(), 1, null);
        i.a((ImageView) a(com.niming.weipa.R.id.ivArrowMore), 0L, new d(), 1, null);
        i.a(a(com.niming.weipa.R.id.viewMoreBg), 0L, new e(), 1, null);
        i.a(a(com.niming.weipa.R.id.viewChangeBg), 0L, new f(), 1, null);
    }

    public final void setAdapter(@NotNull q qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.o0 = qVar;
    }

    public final void setCurrentPage(int i) {
        this.p0 = i;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.s0 = imageView;
    }

    public final void setIvCover(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.r0 = imageView;
    }

    public final void setVipTab(boolean z) {
        this.A0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_4_data() != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (((RecommendModel) data2).getVideo_4_data().size() != 0) {
                q qVar = this.o0;
                if (qVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                List<VideoInfo2> video_4_data = ((RecommendModel) data3).getVideo_4_data();
                T data4 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                qVar.replaceAll(video_4_data.subList(1, ((RecommendModel) data4).getVideo_4_data().size()));
                T data5 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                VideoInfo2 videoInfo2 = ((RecommendModel) data5).getVideo_4_data().get(0);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[0]");
                a(videoInfo2);
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                if (TextUtils.isEmpty(((RecommendModel) data6).getTitle())) {
                    TextView tvModelTitle = (TextView) a(com.niming.weipa.R.id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
                    tvModelTitle.setVisibility(8);
                    TextView tvMore = (TextView) a(com.niming.weipa.R.id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(tvMore, "tvMore");
                    tvMore.setVisibility(8);
                    ImageView ivArrowMore = (ImageView) a(com.niming.weipa.R.id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(ivArrowMore, "ivArrowMore");
                    ivArrowMore.setVisibility(8);
                    return;
                }
                TextView tvModelTitle2 = (TextView) a(com.niming.weipa.R.id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle2, "tvModelTitle");
                tvModelTitle2.setVisibility(0);
                TextView tvMore2 = (TextView) a(com.niming.weipa.R.id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(tvMore2, "tvMore");
                tvMore2.setVisibility(0);
                ImageView ivArrowMore2 = (ImageView) a(com.niming.weipa.R.id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(ivArrowMore2, "ivArrowMore");
                ivArrowMore2.setVisibility(0);
                TextView tvModelTitle3 = (TextView) a(com.niming.weipa.R.id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle3, "tvModelTitle");
                T data7 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data7, "data");
                tvModelTitle3.setText(((RecommendModel) data7).getTitle());
                return;
            }
        }
        ConstraintLayout rootContainer3 = (ConstraintLayout) a(com.niming.weipa.R.id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
        rootContainer3.setVisibility(8);
    }

    private final void c() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new q(context);
        RecyclerView recyclerView = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        q qVar = this.o0;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        q qVar2 = this.o0;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, 2);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(com.niming.weipa.R.id.recyclerView)).addItemDecoration(fVar);
        RecyclerView recyclerView2 = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        d();
    }

    public final boolean b() {
        return this.A0;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.iv_cover);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.iv_cover)");
        this.r0 = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.ivAvatar)");
        this.s0 = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tv_like_num)");
        this.t0 = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvVideoTitle)");
        this.u0 = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.tvVideoTime)");
        this.v0 = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.llDiamondContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.llDiamondContainer)");
        this.y0 = (DiamondLabelView) findViewById6;
        View findViewById7 = view.findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.iv_like)");
        this.q0 = (ImageView) findViewById7;
        View findViewById8 = view.findViewById(R.id.viewInterval);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "view.findViewById(R.id.viewInterval)");
        this.w0 = findViewById8;
        View findViewById9 = view.findViewById(R.id.oneFourHeaderView);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "view.findViewById(R.id.oneFourHeaderView)");
        this.x0 = findViewById9;
    }

    public final void a(@NotNull VideoInfo2 data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        String cover = data.getCover();
        ImageView imageView = this.r0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        com.niming.weipa.c.a.e(applicationContext, cover, imageView);
        TextView textView = this.t0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        sb.append(String.valueOf(data.getHot() < 0 ? 0 : data.getHot()));
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
        TextView textView2 = this.u0;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        textView2.setText(data.getTitle());
        TextView textView3 = this.v0;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        textView3.setText(com.shuyu.gsyvideoplayer.k.b.a(data.getDuration()));
        ImageView imageView2 = this.s0;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        imageView2.setVisibility(8);
        View view = this.w0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewInterval");
        }
        view.setVisibility(8);
        DiamondLabelView diamondLabelView = this.y0;
        if (diamondLabelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDiamondContainer");
        }
        int coins = data.getCoins();
        if (data.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.a(coins, z);
        View view2 = this.x0;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneFourHeaderView");
        }
        view2.setOnClickListener(new g(data));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i, int i2, int i3) {
        e();
        if (this.A0) {
            com.niming.weipa.e.c.b().b(str, i, i2, i3, this.z0);
        } else {
            com.niming.weipa.e.c.b().a(str, i, i2, i3, this.z0);
        }
    }
}
