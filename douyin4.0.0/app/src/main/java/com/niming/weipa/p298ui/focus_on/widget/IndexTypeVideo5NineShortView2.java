package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.SizeUtils;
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
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypeNineShortVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo5NineShortView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0002J(\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0019H\u0002J\u0010\u00105\u001a\u00020,2\u0006\u00106\u001a\u00020\u0002H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00067"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo5NineShortView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "isVipTab", "", "(Landroid/content/Context;Landroid/view/View;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "()Z", "setVipTab", "(Z)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initRecyclerView", "", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.n  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexTypeVideo5NineShortView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30507a;
    @NotNull

    /* renamed from: b */
    public IndexTypeNineShortVideoAdapter f30508b;

    /* renamed from: c */
    private int f30509c = 2;
    @NotNull

    /* renamed from: d */
    private final AbsHttpCallback f30510d = new C5768a();
    @NotNull

    /* renamed from: e */
    private Context f30511e;
    @NotNull

    /* renamed from: f */
    private View f30512f;

    /* renamed from: g */
    private boolean f30513g;

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.n$1 */
    /* loaded from: classes2.dex */
    static final class C57641 extends Lambda implements Function1<TextView, Unit> {
        C57641() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9333a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9333a(TextView textView) {
            Context e = IndexTypeVideo5NineShortView2.this.m9339e();
            if (e != null) {
                String more_link = IndexTypeVideo5NineShortView2.this.m9353a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) e, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.n$2 */
    /* loaded from: classes2.dex */
    static final class C57652 extends Lambda implements Function1<ImageView, Unit> {
        C57652() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9332a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9332a(ImageView imageView) {
            Context e = IndexTypeVideo5NineShortView2.this.m9339e();
            if (e != null) {
                String more_link = IndexTypeVideo5NineShortView2.this.m9353a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) e, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.n$3 */
    /* loaded from: classes2.dex */
    static final class C57663 extends Lambda implements Function1<View, Unit> {
        C57663() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9331a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9331a(View view) {
            Context e = IndexTypeVideo5NineShortView2.this.m9339e();
            if (e != null) {
                String more_link = IndexTypeVideo5NineShortView2.this.m9353a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) e, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.n$4 */
    /* loaded from: classes2.dex */
    static final class C57674 extends Lambda implements Function1<View, Unit> {
        C57674() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m9330a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9330a(View view) {
            IndexTypeVideo5NineShortView2 nVar = IndexTypeVideo5NineShortView2.this;
            String protocol = nVar.m9353a().getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            nVar.m9344a(protocol, IndexTypeVideo5NineShortView2.this.m9353a().getId(), IndexTypeVideo5NineShortView2.this.m9341c(), IndexTypeVideo5NineShortView2.this.m9353a().getLimit());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo5NineShortView2(@NotNull Context context, @NotNull View view, boolean z) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30511e = context;
        this.f30512f = view;
        this.f30513g = z;
        m9336h();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((TextView) itemView.findViewById(C5205R.C5207id.tvMore), 0L, new C57641(), 1, null);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        C6545i.m6557a((ImageView) itemView2.findViewById(C5205R.C5207id.ivArrowMore), 0L, new C57652(), 1, null);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        C6545i.m6557a(itemView3.findViewById(C5205R.C5207id.viewMoreBg), 0L, new C57663(), 1, null);
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        C6545i.m6557a(itemView4.findViewById(C5205R.C5207id.viewChangeBg), 0L, new C57674(), 1, null);
    }

    /* renamed from: a */
    public final void m9351a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30511e = context;
    }

    /* renamed from: a */
    public final void m9350a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30512f = view;
    }

    /* renamed from: a */
    public final void m9343a(boolean z) {
        this.f30513g = z;
    }

    @NotNull
    /* renamed from: e */
    public final Context m9339e() {
        return this.f30511e;
    }

    @NotNull
    /* renamed from: f */
    public final View m9338f() {
        return this.f30512f;
    }

    /* renamed from: g */
    public final boolean m9337g() {
        return this.f30513g;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9353a() {
        RecommendModel recommendModel = this.f30507a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9348a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30507a = recommendModel;
    }

    /* renamed from: a */
    public final void m9347a(@NotNull IndexTypeNineShortVideoAdapter nVar) {
        Intrinsics.checkParameterIsNotNull(nVar, "<set-?>");
        this.f30508b = nVar;
    }

    @NotNull
    /* renamed from: b */
    public final IndexTypeNineShortVideoAdapter m9342b() {
        IndexTypeNineShortVideoAdapter nVar = this.f30508b;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return nVar;
    }

    /* renamed from: a */
    public final void m9352a(int i) {
        this.f30509c = i;
    }

    /* renamed from: c */
    public final int m9341c() {
        return this.f30509c;
    }

    /* renamed from: h */
    private final void m9336h() {
        this.f30508b = new IndexTypeNineShortVideoAdapter(this.f30511e);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        IndexTypeNineShortVideoAdapter nVar = this.f30508b;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(nVar);
        IndexTypeNineShortVideoAdapter nVar2 = this.f30508b;
        if (nVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        nVar2.setOnItemClickListener(new C5769b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f30511e, 3);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(10.0f));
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
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.n$b */
    /* loaded from: classes2.dex */
    public static final class C5769b implements BaseAdapter.AbstractC5107a {
        C5769b() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                a.addAll(IndexTypeVideo5NineShortView2.this.m9353a().getVideo_5_data());
                ActivityJumpUtil.m6605a(ActivityJumpUtil.f32629a, IndexTypeVideo5NineShortView2.this.m9339e(), a, i, false, 8, null);
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30507a = recommendModel;
        RecommendModel recommendModel2 = this.f30507a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getVideo_5_data() != null) {
            RecommendModel recommendModel3 = this.f30507a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getVideo_5_data().size() != 0) {
                IndexTypeNineShortVideoAdapter nVar = this.f30508b;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f30507a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                nVar.replaceAll(recommendModel4.getVideo_5_data());
                RecommendModel recommendModel5 = this.f30507a;
                if (recommendModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (TextUtils.isEmpty(recommendModel5.getTitle())) {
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
                RecommendModel recommendModel6 = this.f30507a;
                if (recommendModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                textView5.setText(recommendModel6.getTitle());
                return;
            }
        }
        View itemView8 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
        ConstraintLayout constraintLayout = (ConstraintLayout) itemView8.findViewById(C5205R.C5207id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer3");
        constraintLayout.setVisibility(8);
    }

    /* renamed from: i */
    private final void m9335i() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(C5205R.C5207id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(false);
        Animation loadAnimation = AnimationUtils.loadAnimation(this.f30511e, R.anim.rotate);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(C5205R.C5207id.ivFrontChange)).startAnimation(loadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m9334j() {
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
    public final void m9344a(String str, int i, int i2, int i3) {
        m9335i();
        if (this.f30513g) {
            HttpHelper2.m11293a().m11250b(str, i, i2, i3, this.f30510d);
        } else {
            HttpHelper2.m11293a().m11273a(str, i, i2, i3, this.f30510d);
        }
    }

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo5NineShortView2$absHttpCallback$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.n$a */
    /* loaded from: classes2.dex */
    public static final class C5768a extends AbsHttpCallback {
        C5768a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo5NineShortView2.this.m9334j();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo5NineShortView2.this.m9341c() == 1) {
                    if (b.size() == 0) {
                        ToastUtils.m30052a("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo5NineShortView2.this.m9342b().replaceAll(b);
                    IndexTypeVideo5NineShortView2.this.m9353a().setVideo_5_data(b);
                    IndexTypeVideo5NineShortView2 nVar = IndexTypeVideo5NineShortView2.this;
                    nVar.m9352a(nVar.m9341c() + 1);
                } else if (b.size() == 0) {
                    IndexTypeVideo5NineShortView2.this.m9352a(1);
                    IndexTypeVideo5NineShortView2 nVar2 = IndexTypeVideo5NineShortView2.this;
                    String protocol = nVar2.m9353a().getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    nVar2.m9344a(protocol, IndexTypeVideo5NineShortView2.this.m9353a().getId(), IndexTypeVideo5NineShortView2.this.m9341c(), IndexTypeVideo5NineShortView2.this.m9353a().getLimit());
                } else {
                    IndexTypeVideo5NineShortView2.this.m9342b().replaceAll(b);
                    IndexTypeVideo5NineShortView2.this.m9353a().setVideo_5_data(b);
                    IndexTypeVideo5NineShortView2 nVar3 = IndexTypeVideo5NineShortView2.this;
                    nVar3.m9352a(nVar3.m9341c() + 1);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    @NotNull
    /* renamed from: d */
    public final AbsHttpCallback m9340d() {
        return this.f30510d;
    }
}
