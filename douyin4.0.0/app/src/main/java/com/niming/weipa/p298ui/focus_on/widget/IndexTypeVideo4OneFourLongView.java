package com.niming.weipa.p298ui.focus_on.widget;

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
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypeSixLongVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010.\u001a\u00020\u0013H\u0014J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020(J\b\u00102\u001a\u000200H\u0002J\b\u00103\u001a\u000200H\u0002J\b\u00104\u001a\u000200H\u0014J\u000e\u00105\u001a\u0002002\u0006\u00106\u001a\u000207J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0002J(\u0010:\u001a\u0002002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0002J\b\u0010@\u001a\u000200H\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u000e\u0010$\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000¨\u0006A"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo4OneFourLongView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "()Z", "setVipTab", "(Z)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "ivLike", "llDiamondContainer", "Lcom/niming/weipa/widget/DiamondLabelView;", "oneFourHeaderView", "Landroid/view/View;", "tvLikeNum", "Landroid/widget/TextView;", "tvVideoTime", "tvVideoTitle", "viewInterval", "getViewRes", "initHeaderView", "", "view", "initRecyclerView", "initRecyclerViewHeader", "initView", "renderHeaderUI", "data", "Lcom/niming/weipa/model/VideoInfo2;", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView */
/* loaded from: classes2.dex */
public final class IndexTypeVideo4OneFourLongView extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public IndexTypeSixLongVideoAdapter f30364a;
    @NotNull

    /* renamed from: b */
    public ImageView f30365b;
    @NotNull

    /* renamed from: c */
    public ImageView f30366c;

    /* renamed from: e */
    private ImageView f30368e;

    /* renamed from: f */
    private TextView f30369f;

    /* renamed from: g */
    private TextView f30370g;

    /* renamed from: h */
    private TextView f30371h;

    /* renamed from: i */
    private View f30372i;

    /* renamed from: j */
    private View f30373j;

    /* renamed from: k */
    private DiamondLabelView f30374k;

    /* renamed from: m */
    private boolean f30376m;

    /* renamed from: n */
    private HashMap f30377n;

    /* renamed from: d */
    private int f30367d = 2;
    @NotNull

    /* renamed from: l */
    private final AbsHttpCallback f30375l = new C5701a();

    /* renamed from: a */
    public View m9596a(int i) {
        if (this.f30377n == null) {
            this.f30377n = new HashMap();
        }
        View view = (View) this.f30377n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30377n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m9588b() {
        HashMap hashMap = this.f30377n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_3;
    }

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$c */
    /* loaded from: classes2.dex */
    static final class C5703c extends Lambda implements Function1<TextView, Unit> {
        C5703c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9581a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9581a(TextView textView) {
            Context context = IndexTypeVideo4OneFourLongView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$d */
    /* loaded from: classes2.dex */
    static final class C5704d extends Lambda implements Function1<ImageView, Unit> {
        C5704d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9580a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9580a(ImageView imageView) {
            Context context = IndexTypeVideo4OneFourLongView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$e */
    /* loaded from: classes2.dex */
    static final class C5705e extends Lambda implements Function1<View, Unit> {
        C5705e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9579a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9579a(View view) {
            Context context = IndexTypeVideo4OneFourLongView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$f */
    /* loaded from: classes2.dex */
    static final class C5706f extends Lambda implements Function1<View, Unit> {
        C5706f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9578a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9578a(View view) {
            IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView = IndexTypeVideo4OneFourLongView.this;
            RecommendModel data = IndexTypeVideo4OneFourLongView.m9587b(indexTypeVideo4OneFourLongView);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String protocol = data.getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            RecommendModel data2 = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            int id = data2.getId();
            int currentPage = IndexTypeVideo4OneFourLongView.this.getCurrentPage();
            RecommendModel data3 = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            indexTypeVideo4OneFourLongView.m9589a(protocol, id, currentPage, data3.getLimit());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo4OneFourLongView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30376m = z;
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m9587b(IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView) {
        return (RecommendModel) indexTypeVideo4OneFourLongView.data;
    }

    /* renamed from: a */
    public final boolean m9597a() {
        return this.f30376m;
    }

    public final void setVipTab(boolean z) {
        this.f30376m = z;
    }

    @NotNull
    public final IndexTypeSixLongVideoAdapter getAdapter() {
        IndexTypeSixLongVideoAdapter qVar = this.f30364a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    public final void setAdapter(@NotNull IndexTypeSixLongVideoAdapter qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f30364a = qVar;
    }

    public final int getCurrentPage() {
        return this.f30367d;
    }

    public final void setCurrentPage(int i) {
        this.f30367d = i;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9586c();
        C6545i.m6557a((TextView) m9596a(C5205R.C5207id.tvMore), 0L, new C5703c(), 1, null);
        C6545i.m6557a((ImageView) m9596a(C5205R.C5207id.ivArrowMore), 0L, new C5704d(), 1, null);
        C6545i.m6557a(m9596a(C5205R.C5207id.viewMoreBg), 0L, new C5705e(), 1, null);
        C6545i.m6557a(m9596a(C5205R.C5207id.viewChangeBg), 0L, new C5706f(), 1, null);
    }

    /* renamed from: c */
    private final void m9586c() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30364a = new IndexTypeSixLongVideoAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9596a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        IndexTypeSixLongVideoAdapter qVar = this.f30364a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        IndexTypeSixLongVideoAdapter qVar2 = this.f30364a;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new C5702b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, 2);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9596a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        RecyclerView recyclerView2 = (RecyclerView) m9596a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        m9584d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$b */
    /* loaded from: classes2.dex */
    public static final class C5702b implements BaseAdapter.AbstractC5107a {
        C5702b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Context context = IndexTypeVideo4OneFourLongView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                RecommendModel data = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                VideoInfo2 videoInfo2 = data.getVideo_4_data().get(i + 1);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[position + 1]");
                VideoDetailActivity.C5539a.m10228a(aVar, context, videoInfo2, 0, 4, null);
            }
        }
    }

    @NotNull
    public final ImageView getIvCover() {
        ImageView imageView = this.f30365b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    public final void setIvCover(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f30365b = imageView;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f30366c;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f30366c = imageView;
    }

    /* renamed from: a */
    public final void m9595a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.iv_cover);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.iv_cover)");
        this.f30365b = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.ivAvatar)");
        this.f30366c = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tv_like_num)");
        this.f30369f = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvVideoTitle)");
        this.f30370g = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.tvVideoTime)");
        this.f30371h = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.llDiamondContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.llDiamondContainer)");
        this.f30374k = (DiamondLabelView) findViewById6;
        View findViewById7 = view.findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.iv_like)");
        this.f30368e = (ImageView) findViewById7;
        View findViewById8 = view.findViewById(R.id.viewInterval);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "view.findViewById(R.id.viewInterval)");
        this.f30372i = findViewById8;
        View findViewById9 = view.findViewById(R.id.oneFourHeaderView);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "view.findViewById(R.id.oneFourHeaderView)");
        this.f30373j = findViewById9;
    }

    /* renamed from: d */
    private final void m9584d() {
        View headerView = LayoutInflater.from(this.context).inflate(R.layout.view_item_long_video, (ViewGroup) this, false);
        IndexTypeSixLongVideoAdapter qVar = this.f30364a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar.addHeaderView(headerView);
        Intrinsics.checkExpressionValueIsNotNull(headerView, "headerView");
        m9595a(headerView);
    }

    /* renamed from: a */
    public final void m9594a(@NotNull VideoInfo2 data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        String cover = data.getCover();
        ImageView imageView = this.f30365b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        ImageLoaderUtils.m11497g(applicationContext, cover, imageView);
        TextView textView = this.f30369f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        sb.append(String.valueOf(data.getHot() < 0 ? 0 : data.getHot()));
        sb.append("");
        textView.setText(NumericFormatUtils.m6673a(sb.toString()));
        TextView textView2 = this.f30370g;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        textView2.setText(data.getTitle());
        TextView textView3 = this.f30371h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        textView3.setText(CommonUtil.m5519a(data.getDuration()));
        ImageView imageView2 = this.f30366c;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        imageView2.setVisibility(8);
        View view = this.f30372i;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewInterval");
        }
        view.setVisibility(8);
        DiamondLabelView diamondLabelView = this.f30374k;
        if (diamondLabelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDiamondContainer");
        }
        int coins = data.getCoins();
        if (data.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.m6321a(coins, z);
        View view2 = this.f30373j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneFourHeaderView");
        }
        view2.setOnClickListener(new View$OnClickListenerC5707g(data));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$g */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5707g implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ VideoInfo2 f30381b;

        View$OnClickListenerC5707g(VideoInfo2 videoInfo2) {
            this.f30381b = videoInfo2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
            Context context = IndexTypeVideo4OneFourLongView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            VideoDetailActivity.C5539a.m10228a(aVar, context, this.f30381b, 0, 4, null);
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_4_data() != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (((RecommendModel) data2).getVideo_4_data().size() != 0) {
                IndexTypeSixLongVideoAdapter qVar = this.f30364a;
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
                m9594a(videoInfo2);
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                if (TextUtils.isEmpty(((RecommendModel) data6).getTitle())) {
                    TextView tvModelTitle = (TextView) m9596a(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
                    tvModelTitle.setVisibility(8);
                    TextView tvMore = (TextView) m9596a(C5205R.C5207id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(tvMore, "tvMore");
                    tvMore.setVisibility(8);
                    ImageView ivArrowMore = (ImageView) m9596a(C5205R.C5207id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(ivArrowMore, "ivArrowMore");
                    ivArrowMore.setVisibility(8);
                    return;
                }
                TextView tvModelTitle2 = (TextView) m9596a(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle2, "tvModelTitle");
                tvModelTitle2.setVisibility(0);
                TextView tvMore2 = (TextView) m9596a(C5205R.C5207id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(tvMore2, "tvMore");
                tvMore2.setVisibility(0);
                ImageView ivArrowMore2 = (ImageView) m9596a(C5205R.C5207id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(ivArrowMore2, "ivArrowMore");
                ivArrowMore2.setVisibility(0);
                TextView tvModelTitle3 = (TextView) m9596a(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle3, "tvModelTitle");
                T data7 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data7, "data");
                tvModelTitle3.setText(((RecommendModel) data7).getTitle());
                return;
            }
        }
        ConstraintLayout rootContainer3 = (ConstraintLayout) m9596a(C5205R.C5207id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
        rootContainer3.setVisibility(8);
    }

    /* renamed from: e */
    private final void m9583e() {
        View viewChangeBg = m9596a(C5205R.C5207id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(viewChangeBg, "viewChangeBg");
        viewChangeBg.setEnabled(false);
        ((ImageView) m9596a(C5205R.C5207id.ivFrontChange)).startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.rotate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m9582f() {
        View viewChangeBg = m9596a(C5205R.C5207id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(viewChangeBg, "viewChangeBg");
        viewChangeBg.setEnabled(true);
        ((ImageView) m9596a(C5205R.C5207id.ivFrontChange)).clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9589a(String str, int i, int i2, int i3) {
        m9583e();
        if (this.f30376m) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f30375l);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f30375l);
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo4OneFourLongView$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo4OneFourLongView$a */
    /* loaded from: classes2.dex */
    public static final class C5701a extends AbsHttpCallback {
        C5701a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo4OneFourLongView.this.m9582f();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo4OneFourLongView.this.getCurrentPage() == 1) {
                    if (b.size() == 0) {
                        ToastUtils.m30052a("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo4OneFourLongView.this.getAdapter().replaceAll(b.subList(1, b.size()));
                    RecommendModel data = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    data.setVideo_4_data(b);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView = IndexTypeVideo4OneFourLongView.this;
                    VideoInfo2 videoInfo2 = b.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "parseArray[0]");
                    indexTypeVideo4OneFourLongView.m9594a(videoInfo2);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView2 = IndexTypeVideo4OneFourLongView.this;
                    indexTypeVideo4OneFourLongView2.setCurrentPage(indexTypeVideo4OneFourLongView2.getCurrentPage() + 1);
                } else if (b.size() == 0) {
                    IndexTypeVideo4OneFourLongView.this.setCurrentPage(1);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView3 = IndexTypeVideo4OneFourLongView.this;
                    RecommendModel data2 = IndexTypeVideo4OneFourLongView.m9587b(indexTypeVideo4OneFourLongView3);
                    Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                    String protocol = data2.getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    RecommendModel data3 = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                    int id = data3.getId();
                    int currentPage = IndexTypeVideo4OneFourLongView.this.getCurrentPage();
                    RecommendModel data4 = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                    indexTypeVideo4OneFourLongView3.m9589a(protocol, id, currentPage, data4.getLimit());
                } else {
                    IndexTypeVideo4OneFourLongView.this.getAdapter().replaceAll(b.subList(1, b.size()));
                    RecommendModel data5 = IndexTypeVideo4OneFourLongView.m9587b(IndexTypeVideo4OneFourLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                    data5.setVideo_4_data(b);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView4 = IndexTypeVideo4OneFourLongView.this;
                    VideoInfo2 videoInfo22 = b.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "parseArray[0]");
                    indexTypeVideo4OneFourLongView4.m9594a(videoInfo22);
                    IndexTypeVideo4OneFourLongView indexTypeVideo4OneFourLongView5 = IndexTypeVideo4OneFourLongView.this;
                    indexTypeVideo4OneFourLongView5.setCurrentPage(indexTypeVideo4OneFourLongView5.getCurrentPage() + 1);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    @NotNull
    public final AbsHttpCallback getAbsHttpCallback() {
        return this.f30375l;
    }
}
