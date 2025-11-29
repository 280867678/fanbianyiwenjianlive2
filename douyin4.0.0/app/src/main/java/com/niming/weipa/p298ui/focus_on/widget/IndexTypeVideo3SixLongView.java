package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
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
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypeSixLongVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.SpaceViewItemLine;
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

/* compiled from: IndexTypeVideo3SixLongView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001b\u001a\u00020\u0013H\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J(\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0002J\b\u0010'\u001a\u00020\u001dH\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo3SixLongView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "()Z", "setVipTab", "(Z)V", "getViewRes", "initRecyclerView", "", "initView", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView */
/* loaded from: classes2.dex */
public final class IndexTypeVideo3SixLongView extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public IndexTypeSixLongVideoAdapter f30357a;

    /* renamed from: b */
    private int f30358b = 2;
    @NotNull

    /* renamed from: c */
    private final AbsHttpCallback f30359c = new C5695a();

    /* renamed from: d */
    private boolean f30360d;

    /* renamed from: e */
    private HashMap f30361e;

    /* renamed from: a */
    public View m9613a(int i) {
        if (this.f30361e == null) {
            this.f30361e = new HashMap();
        }
        View view = (View) this.f30361e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30361e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m9607b() {
        HashMap hashMap = this.f30361e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_3;
    }

    /* compiled from: IndexTypeVideo3SixLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView$c */
    /* loaded from: classes2.dex */
    static final class C5697c extends Lambda implements Function1<TextView, Unit> {
        C5697c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9601a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9601a(TextView textView) {
            Context context = IndexTypeVideo3SixLongView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView$d */
    /* loaded from: classes2.dex */
    static final class C5698d extends Lambda implements Function1<ImageView, Unit> {
        C5698d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9600a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9600a(ImageView imageView) {
            Context context = IndexTypeVideo3SixLongView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView$e */
    /* loaded from: classes2.dex */
    static final class C5699e extends Lambda implements Function1<View, Unit> {
        C5699e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9599a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9599a(View view) {
            Context context = IndexTypeVideo3SixLongView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView$f */
    /* loaded from: classes2.dex */
    static final class C5700f extends Lambda implements Function1<View, Unit> {
        C5700f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9598a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9598a(View view) {
            IndexTypeVideo3SixLongView indexTypeVideo3SixLongView = IndexTypeVideo3SixLongView.this;
            RecommendModel data = IndexTypeVideo3SixLongView.m9606b(indexTypeVideo3SixLongView);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String protocol = data.getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            RecommendModel data2 = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            int id = data2.getId();
            int currentPage = IndexTypeVideo3SixLongView.this.getCurrentPage();
            RecommendModel data3 = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            indexTypeVideo3SixLongView.m9608a(protocol, id, currentPage, data3.getLimit());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo3SixLongView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f30360d = z;
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m9606b(IndexTypeVideo3SixLongView indexTypeVideo3SixLongView) {
        return (RecommendModel) indexTypeVideo3SixLongView.data;
    }

    /* renamed from: a */
    public final boolean m9614a() {
        return this.f30360d;
    }

    public final void setVipTab(boolean z) {
        this.f30360d = z;
    }

    @NotNull
    public final IndexTypeSixLongVideoAdapter getAdapter() {
        IndexTypeSixLongVideoAdapter qVar = this.f30357a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    public final void setAdapter(@NotNull IndexTypeSixLongVideoAdapter qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f30357a = qVar;
    }

    public final int getCurrentPage() {
        return this.f30358b;
    }

    public final void setCurrentPage(int i) {
        this.f30358b = i;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9605c();
        C6545i.m6557a((TextView) m9613a(C5205R.C5207id.tvMore), 0L, new C5697c(), 1, null);
        C6545i.m6557a((ImageView) m9613a(C5205R.C5207id.ivArrowMore), 0L, new C5698d(), 1, null);
        C6545i.m6557a(m9613a(C5205R.C5207id.viewMoreBg), 0L, new C5699e(), 1, null);
        C6545i.m6557a(m9613a(C5205R.C5207id.viewChangeBg), 0L, new C5700f(), 1, null);
    }

    /* renamed from: c */
    private final void m9605c() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30357a = new IndexTypeSixLongVideoAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9613a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        IndexTypeSixLongVideoAdapter qVar = this.f30357a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        IndexTypeSixLongVideoAdapter qVar2 = this.f30357a;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new C5696b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, 2);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9613a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        RecyclerView recyclerView2 = (RecyclerView) m9613a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo3SixLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView$b */
    /* loaded from: classes2.dex */
    public static final class C5696b implements BaseAdapter.AbstractC5107a {
        C5696b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                RecommendModel data = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                if (i < data.getVideo_3_data().size()) {
                    VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                    Context context = IndexTypeVideo3SixLongView.this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    RecommendModel data2 = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                    VideoInfo2 videoInfo2 = data2.getVideo_3_data().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_3_data[position]");
                    VideoDetailActivity.C5539a.m10228a(aVar, context, videoInfo2, 0, 4, null);
                }
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_3_data() != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (((RecommendModel) data2).getVideo_3_data().size() != 0) {
                IndexTypeSixLongVideoAdapter qVar = this.f30357a;
                if (qVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                qVar.replaceAll(((RecommendModel) data3).getVideo_3_data());
                T data4 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                if (TextUtils.isEmpty(((RecommendModel) data4).getTitle())) {
                    TextView tvModelTitle = (TextView) m9613a(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
                    tvModelTitle.setVisibility(8);
                    TextView tvMore = (TextView) m9613a(C5205R.C5207id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(tvMore, "tvMore");
                    tvMore.setVisibility(8);
                    ImageView ivArrowMore = (ImageView) m9613a(C5205R.C5207id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(ivArrowMore, "ivArrowMore");
                    ivArrowMore.setVisibility(8);
                    return;
                }
                TextView tvModelTitle2 = (TextView) m9613a(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle2, "tvModelTitle");
                tvModelTitle2.setVisibility(0);
                TextView tvMore2 = (TextView) m9613a(C5205R.C5207id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(tvMore2, "tvMore");
                tvMore2.setVisibility(0);
                ImageView ivArrowMore2 = (ImageView) m9613a(C5205R.C5207id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(ivArrowMore2, "ivArrowMore");
                ivArrowMore2.setVisibility(0);
                TextView tvModelTitle3 = (TextView) m9613a(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle3, "tvModelTitle");
                T data5 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                tvModelTitle3.setText(((RecommendModel) data5).getTitle());
                return;
            }
        }
        ConstraintLayout rootContainer3 = (ConstraintLayout) m9613a(C5205R.C5207id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
        rootContainer3.setVisibility(8);
    }

    /* renamed from: d */
    private final void m9603d() {
        ((ImageView) m9613a(C5205R.C5207id.ivFrontChange)).startAnimation(AnimationUtils.loadAnimation(this.context, R.anim.rotate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m9602e() {
        ((ImageView) m9613a(C5205R.C5207id.ivFrontChange)).clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9608a(String str, int i, int i2, int i3) {
        m9603d();
        if (this.f30360d) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f30359c);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f30359c);
        }
    }

    /* compiled from: IndexTypeVideo3SixLongView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo3SixLongView$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo3SixLongView$a */
    /* loaded from: classes2.dex */
    public static final class C5695a extends AbsHttpCallback {
        C5695a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo3SixLongView.this.m9602e();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo3SixLongView.this.getCurrentPage() == 1) {
                    if (b.size() == 0) {
                        ToastUtils.m30052a("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo3SixLongView.this.getAdapter().replaceAll(b);
                    RecommendModel data = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    data.setVideo_3_data(b);
                    IndexTypeVideo3SixLongView indexTypeVideo3SixLongView = IndexTypeVideo3SixLongView.this;
                    indexTypeVideo3SixLongView.setCurrentPage(indexTypeVideo3SixLongView.getCurrentPage() + 1);
                } else if (b.size() == 0) {
                    IndexTypeVideo3SixLongView.this.setCurrentPage(1);
                    IndexTypeVideo3SixLongView indexTypeVideo3SixLongView2 = IndexTypeVideo3SixLongView.this;
                    RecommendModel data2 = IndexTypeVideo3SixLongView.m9606b(indexTypeVideo3SixLongView2);
                    Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                    String protocol = data2.getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    RecommendModel data3 = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                    int id = data3.getId();
                    int currentPage = IndexTypeVideo3SixLongView.this.getCurrentPage();
                    RecommendModel data4 = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                    indexTypeVideo3SixLongView2.m9608a(protocol, id, currentPage, data4.getLimit());
                } else {
                    IndexTypeVideo3SixLongView.this.getAdapter().replaceAll(b);
                    RecommendModel data5 = IndexTypeVideo3SixLongView.m9606b(IndexTypeVideo3SixLongView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                    data5.setVideo_3_data(b);
                    IndexTypeVideo3SixLongView indexTypeVideo3SixLongView3 = IndexTypeVideo3SixLongView.this;
                    indexTypeVideo3SixLongView3.setCurrentPage(indexTypeVideo3SixLongView3.getCurrentPage() + 1);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    @NotNull
    public final AbsHttpCallback getAbsHttpCallback() {
        return this.f30359c;
    }
}
