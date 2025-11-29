package com.niming.weipa.p298ui.focus_on.widget;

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
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo4OneFourLongView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010@\u001a\u00020A2\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010B\u001a\u00020AH\u0002J\b\u0010C\u001a\u00020AH\u0002J\u000e\u0010D\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020EJ\b\u0010F\u001a\u00020AH\u0002J\b\u0010G\u001a\u00020AH\u0002J(\u0010H\u001a\u00020A2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0019H\u0002J\u0010\u0010N\u001a\u00020A2\u0006\u0010O\u001a\u00020\u0002H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u000e\u00100\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006P"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo4OneFourLongView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "isVipTab", "", "(Landroid/content/Context;Landroid/view/View;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeSixLongVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "()Z", "setVipTab", "(Z)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "ivLike", "llDiamondContainer", "Lcom/niming/weipa/widget/DiamondLabelView;", "oneFourHeaderView", "tvLikeNum", "Landroid/widget/TextView;", "tvNickname", "tvVideoTime", "tvVideoTitle", "tv_play_num", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "viewBottom", "viewInterval", "initHeaderView", "", "initRecyclerView", "initRecyclerViewHeader", "renderHeaderUI", "Lcom/niming/weipa/model/VideoInfo2;", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.m  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexTypeVideo4OneFourLongView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30484a;
    @NotNull

    /* renamed from: b */
    public IndexTypeSixLongVideoAdapter f30485b;
    @NotNull

    /* renamed from: c */
    public ImageView f30486c;
    @NotNull

    /* renamed from: d */
    public ImageView f30487d;

    /* renamed from: f */
    private ImageView f30489f;

    /* renamed from: g */
    private TextView f30490g;

    /* renamed from: h */
    private TextView f30491h;

    /* renamed from: i */
    private TextView f30492i;

    /* renamed from: j */
    private TextView f30493j;

    /* renamed from: k */
    private TextView f30494k;

    /* renamed from: l */
    private View f30495l;

    /* renamed from: m */
    private View f30496m;

    /* renamed from: n */
    private View f30497n;

    /* renamed from: o */
    private DiamondLabelView f30498o;
    @NotNull

    /* renamed from: q */
    private Context f30500q;
    @NotNull

    /* renamed from: r */
    private View f30501r;

    /* renamed from: s */
    private boolean f30502s;

    /* renamed from: e */
    private int f30488e = 2;
    @NotNull

    /* renamed from: p */
    private final AbsHttpCallback f30499p = new C5761a();

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$1 */
    /* loaded from: classes2.dex */
    static final class C57571 extends Lambda implements Function1<TextView, Unit> {
        C57571() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9357a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9357a(TextView textView) {
            Context g = IndexTypeVideo4OneFourLongView2.this.m9364g();
            if (g != null) {
                String more_link = IndexTypeVideo4OneFourLongView2.this.m9384a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$2 */
    /* loaded from: classes2.dex */
    static final class C57582 extends Lambda implements Function1<ImageView, Unit> {
        C57582() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9356a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9356a(ImageView imageView) {
            Context g = IndexTypeVideo4OneFourLongView2.this.m9364g();
            if (g != null) {
                String more_link = IndexTypeVideo4OneFourLongView2.this.m9384a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$3 */
    /* loaded from: classes2.dex */
    static final class C57593 extends Lambda implements Function1<View, Unit> {
        C57593() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9355a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9355a(View view) {
            Context g = IndexTypeVideo4OneFourLongView2.this.m9364g();
            if (g != null) {
                String more_link = IndexTypeVideo4OneFourLongView2.this.m9384a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$4 */
    /* loaded from: classes2.dex */
    static final class C57604 extends Lambda implements Function1<View, Unit> {
        C57604() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9354a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9354a(View view) {
            IndexTypeVideo4OneFourLongView2 mVar = IndexTypeVideo4OneFourLongView2.this;
            String protocol = mVar.m9384a().getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            mVar.m9373a(protocol, IndexTypeVideo4OneFourLongView2.this.m9384a().getId(), IndexTypeVideo4OneFourLongView2.this.m9368c(), IndexTypeVideo4OneFourLongView2.this.m9384a().getLimit());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo4OneFourLongView2(@NotNull Context context, @NotNull View view, boolean z) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30500q = context;
        this.f30501r = view;
        this.f30502s = z;
        m9361j();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((TextView) itemView.findViewById(C5205R.C5207id.tvMore), 0L, new C57571(), 1, null);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        C6545i.m6557a((ImageView) itemView2.findViewById(C5205R.C5207id.ivArrowMore), 0L, new C57582(), 1, null);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        C6545i.m6557a(itemView3.findViewById(C5205R.C5207id.viewMoreBg), 0L, new C57593(), 1, null);
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        C6545i.m6557a(itemView4.findViewById(C5205R.C5207id.viewChangeBg), 0L, new C57604(), 1, null);
    }

    /* renamed from: a */
    public final void m9382a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30500q = context;
    }

    /* renamed from: a */
    public final void m9372a(boolean z) {
        this.f30502s = z;
    }

    /* renamed from: b */
    public final void m9370b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30501r = view;
    }

    @NotNull
    /* renamed from: g */
    public final Context m9364g() {
        return this.f30500q;
    }

    @NotNull
    /* renamed from: h */
    public final View m9363h() {
        return this.f30501r;
    }

    /* renamed from: i */
    public final boolean m9362i() {
        return this.f30502s;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9384a() {
        RecommendModel recommendModel = this.f30484a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9378a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30484a = recommendModel;
    }

    /* renamed from: a */
    public final void m9376a(@NotNull IndexTypeSixLongVideoAdapter qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f30485b = qVar;
    }

    @NotNull
    /* renamed from: b */
    public final IndexTypeSixLongVideoAdapter m9371b() {
        IndexTypeSixLongVideoAdapter qVar = this.f30485b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    /* renamed from: a */
    public final void m9383a(int i) {
        this.f30488e = i;
    }

    /* renamed from: c */
    public final int m9368c() {
        return this.f30488e;
    }

    /* renamed from: j */
    private final void m9361j() {
        this.f30485b = new IndexTypeSixLongVideoAdapter(this.f30500q);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        IndexTypeSixLongVideoAdapter qVar = this.f30485b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        IndexTypeSixLongVideoAdapter qVar2 = this.f30485b;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new C5762b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f30500q, 2);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((RecyclerView) itemView2.findViewById(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView3.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        m9360k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$b */
    /* loaded from: classes2.dex */
    public static final class C5762b implements BaseAdapter.AbstractC5107a {
        C5762b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                Context g = IndexTypeVideo4OneFourLongView2.this.m9364g();
                VideoInfo2 videoInfo2 = IndexTypeVideo4OneFourLongView2.this.m9384a().getVideo_4_data().get(i + 1);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[position + 1]");
                VideoDetailActivity.C5539a.m10228a(aVar, g, videoInfo2, 0, 4, null);
            }
        }
    }

    /* renamed from: a */
    public final void m9380a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f30486c = imageView;
    }

    @NotNull
    /* renamed from: d */
    public final ImageView m9367d() {
        ImageView imageView = this.f30486c;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    /* renamed from: b */
    public final void m9369b(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f30487d = imageView;
    }

    @NotNull
    /* renamed from: e */
    public final ImageView m9366e() {
        ImageView imageView = this.f30487d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    /* renamed from: a */
    public final void m9381a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View findViewById = view.findViewById(R.id.iv_cover);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.iv_cover)");
        this.f30486c = (ImageView) findViewById;
        View findViewById2 = view.findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.ivAvatar)");
        this.f30487d = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.tv_like_num)");
        this.f30490g = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tvNickname)");
        this.f30494k = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.tv_play_num)");
        this.f30491h = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.tvVideoTitle)");
        this.f30492i = (TextView) findViewById6;
        View findViewById7 = view.findViewById(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.tvVideoTime)");
        this.f30493j = (TextView) findViewById7;
        View findViewById8 = view.findViewById(R.id.llDiamondContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "view.findViewById(R.id.llDiamondContainer)");
        this.f30498o = (DiamondLabelView) findViewById8;
        View findViewById9 = view.findViewById(R.id.viewBottom);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "view.findViewById(R.id.viewBottom)");
        this.f30497n = findViewById9;
        View findViewById10 = view.findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById10, "view.findViewById(R.id.iv_like)");
        this.f30489f = (ImageView) findViewById10;
        View findViewById11 = view.findViewById(R.id.viewInterval);
        Intrinsics.checkExpressionValueIsNotNull(findViewById11, "view.findViewById(R.id.viewInterval)");
        this.f30495l = findViewById11;
        View findViewById12 = view.findViewById(R.id.oneFourHeaderView);
        Intrinsics.checkExpressionValueIsNotNull(findViewById12, "view.findViewById(R.id.oneFourHeaderView)");
        this.f30496m = findViewById12;
    }

    /* renamed from: k */
    private final void m9360k() {
        View headerView = LayoutInflater.from(this.f30500q).inflate(R.layout.view_item_long_video, (ViewGroup) null);
        IndexTypeSixLongVideoAdapter qVar = this.f30485b;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar.addHeaderView(headerView);
        Intrinsics.checkExpressionValueIsNotNull(headerView, "headerView");
        m9381a(headerView);
    }

    /* renamed from: a */
    public final void m9377a(@NotNull VideoInfo2 data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        View view = this.f30497n;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBottom");
        }
        boolean z = false;
        view.setVisibility(0);
        Context applicationContext = this.f30500q.getApplicationContext();
        String cover = data.getCover();
        ImageView imageView = this.f30486c;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        ImageLoaderUtils.m11497g(applicationContext, cover, imageView);
        TextView textView = this.f30490g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(data.getHot() < 0 ? 0 : data.getHot()));
        sb.append("");
        textView.setText(NumericFormatUtils.m6673a(sb.toString()));
        TextView textView2 = this.f30491h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_play_num");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(data.getPlay() < 0 ? 0 : data.getPlay()));
        sb2.append("");
        textView2.setText(NumericFormatUtils.m6673a(sb2.toString()));
        TextView textView3 = this.f30492i;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        textView3.setText(data.getTitle());
        TextView textView4 = this.f30493j;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        textView4.setText(CommonUtil.m5519a(data.getDuration()));
        DiamondLabelView diamondLabelView = this.f30498o;
        if (diamondLabelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDiamondContainer");
        }
        int coins = data.getCoins();
        if (data.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.m6321a(coins, z);
        View view2 = this.f30496m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("oneFourHeaderView");
        }
        view2.setOnClickListener(new View$OnClickListenerC5763c(data));
        if (data.getUser() != null) {
            Context context = this.f30500q;
            VideoInfo2.UserBean user = data.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
            String avatar = user.getAvatar();
            ImageView imageView2 = this.f30487d;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            ImageLoaderUtils.m11498f(context, avatar, imageView2);
            TextView textView5 = this.f30494k;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
            }
            VideoInfo2.UserBean user2 = data.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            textView5.setText(user2.getNick());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5763c implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ VideoInfo2 f30506b;

        View$OnClickListenerC5763c(VideoInfo2 videoInfo2) {
            this.f30506b = videoInfo2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoDetailActivity.C5539a.m10228a(VideoDetailActivity.f29995c, IndexTypeVideo4OneFourLongView2.this.m9364g(), this.f30506b, 0, 4, null);
        }
    }

    /* renamed from: l */
    private final void m9359l() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(C5205R.C5207id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(false);
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f30500q, R.anim.rotate);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(C5205R.C5207id.ivFrontChange)).startAnimation(loadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public final void m9358m() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(C5205R.C5207id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(true);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(C5205R.C5207id.ivFrontChange)).clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9373a(String str, int i, int i2, int i3) {
        m9359l();
        if (this.f30502s) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f30499p);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f30499p);
        }
    }

    /* compiled from: IndexTypeVideo4OneFourLongView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo4OneFourLongView2$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.m$a */
    /* loaded from: classes2.dex */
    public static final class C5761a extends AbsHttpCallback {
        C5761a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo4OneFourLongView2.this.m9358m();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo4OneFourLongView2.this.m9368c() == 1) {
                    if (b.size() == 0) {
                        ToastUtils.m30052a("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo4OneFourLongView2.this.m9371b().replaceAll(b.subList(1, b.size()));
                    IndexTypeVideo4OneFourLongView2.this.m9384a().setVideo_4_data(b);
                    IndexTypeVideo4OneFourLongView2 mVar = IndexTypeVideo4OneFourLongView2.this;
                    VideoInfo2 videoInfo2 = b.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "parseArray[0]");
                    mVar.m9377a(videoInfo2);
                    IndexTypeVideo4OneFourLongView2 mVar2 = IndexTypeVideo4OneFourLongView2.this;
                    mVar2.m9383a(mVar2.m9368c() + 1);
                } else if (b.size() == 0) {
                    IndexTypeVideo4OneFourLongView2.this.m9383a(1);
                    IndexTypeVideo4OneFourLongView2 mVar3 = IndexTypeVideo4OneFourLongView2.this;
                    String protocol = mVar3.m9384a().getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    mVar3.m9373a(protocol, IndexTypeVideo4OneFourLongView2.this.m9384a().getId(), IndexTypeVideo4OneFourLongView2.this.m9368c(), IndexTypeVideo4OneFourLongView2.this.m9384a().getLimit());
                } else {
                    IndexTypeVideo4OneFourLongView2.this.m9371b().replaceAll(b.subList(1, b.size()));
                    IndexTypeVideo4OneFourLongView2.this.m9384a().setVideo_4_data(b);
                    IndexTypeVideo4OneFourLongView2 mVar4 = IndexTypeVideo4OneFourLongView2.this;
                    VideoInfo2 videoInfo22 = b.get(0);
                    Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "parseArray[0]");
                    mVar4.m9377a(videoInfo22);
                    IndexTypeVideo4OneFourLongView2 mVar5 = IndexTypeVideo4OneFourLongView2.this;
                    mVar5.m9383a(mVar5.m9368c() + 1);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    @NotNull
    /* renamed from: f */
    public final AbsHttpCallback m9365f() {
        return this.f30499p;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30484a = recommendModel;
        RecommendModel recommendModel2 = this.f30484a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getVideo_4_data() != null) {
            RecommendModel recommendModel3 = this.f30484a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getVideo_4_data().size() != 0) {
                IndexTypeSixLongVideoAdapter qVar = this.f30485b;
                if (qVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f30484a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                List<VideoInfo2> video_4_data = recommendModel4.getVideo_4_data();
                RecommendModel recommendModel5 = this.f30484a;
                if (recommendModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                qVar.replaceAll(video_4_data.subList(1, recommendModel5.getVideo_4_data().size()));
                RecommendModel recommendModel6 = this.f30484a;
                if (recommendModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                VideoInfo2 videoInfo2 = recommendModel6.getVideo_4_data().get(0);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_4_data[0]");
                m9377a(videoInfo2);
                RecommendModel recommendModel7 = this.f30484a;
                if (recommendModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (TextUtils.isEmpty(recommendModel7.getTitle())) {
                    View itemView = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
                    TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvModelTitle");
                    textView.setVisibility(8);
                    View itemView2 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                    TextView textView2 = (TextView) itemView2.findViewById(C5205R.C5207id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvMore");
                    textView2.setVisibility(8);
                    View itemView3 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
                    ImageView imageView = (ImageView) itemView3.findViewById(C5205R.C5207id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivArrowMore");
                    imageView.setVisibility(8);
                    return;
                }
                View itemView4 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
                TextView textView3 = (TextView) itemView4.findViewById(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvModelTitle");
                textView3.setVisibility(0);
                View itemView5 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
                TextView textView4 = (TextView) itemView5.findViewById(C5205R.C5207id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvMore");
                textView4.setVisibility(0);
                View itemView6 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
                ImageView imageView2 = (ImageView) itemView6.findViewById(C5205R.C5207id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivArrowMore");
                imageView2.setVisibility(0);
                View itemView7 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
                TextView textView5 = (TextView) itemView7.findViewById(C5205R.C5207id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvModelTitle");
                RecommendModel recommendModel8 = this.f30484a;
                if (recommendModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                textView5.setText(recommendModel8.getTitle());
                return;
            }
        }
        View itemView8 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
        ConstraintLayout constraintLayout = (ConstraintLayout) itemView8.findViewById(C5205R.C5207id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer3");
        constraintLayout.setVisibility(8);
    }
}
