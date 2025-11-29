package com.niming.weipa.ui.focus_on.widget;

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
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.j;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0002J(\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0019H\u0002J\u0010\u00105\u001a\u00020,2\u0006\u00106\u001a\u00020\u0002H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u00067"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo5NineShortView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "isVipTab", "", "(Landroid/content/Context;Landroid/view/View;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "()Z", "setVipTab", "(Z)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initRecyclerView", "", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "t", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class n extends com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8734a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public com.niming.weipa.ui.focus_on.adapter.n f8735b;

    /* renamed from: c  reason: collision with root package name */
    private int f8736c = 2;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final com.niming.weipa.e.a f8737d = new e();
    @NotNull
    private Context e;
    @NotNull
    private View f;
    private boolean g;

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<TextView, Unit> {
        a() {
            super(1);
        }

        public final void a(TextView textView) {
            Context c2 = n.this.c();
            if (c2 != null) {
                String more_link = n.this.e().getMore_link();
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

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    /* loaded from: classes2.dex */
    static final class b extends Lambda implements Function1<ImageView, Unit> {
        b() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context c2 = n.this.c();
            if (c2 != null) {
                String more_link = n.this.e().getMore_link();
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

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<View, Unit> {
        c() {
            super(1);
        }

        public final void a(View view) {
            Context c2 = n.this.c();
            if (c2 != null) {
                String more_link = n.this.e().getMore_link();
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

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<View, Unit> {
        d() {
            super(1);
        }

        public final void a(View view) {
            n nVar = n.this;
            String protocol = nVar.e().getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            nVar.a(protocol, n.this.e().getId(), n.this.d(), n.this.e().getLimit());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            n.this.j();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> a2 = g.a(result.getData(), VideoInfo2.class);
                if (n.this.d() == 1) {
                    if (a2.size() == 0) {
                        ToastUtils.c("换不动了呢", new Object[0]);
                        return;
                    }
                    n.this.b().replaceAll(a2);
                    n.this.e().setVideo_5_data(a2);
                    n nVar = n.this;
                    nVar.a(nVar.d() + 1);
                } else if (a2.size() == 0) {
                    n.this.a(1);
                    n nVar2 = n.this;
                    String protocol = nVar2.e().getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    nVar2.a(protocol, n.this.e().getId(), n.this.d(), n.this.e().getLimit());
                } else {
                    n.this.b().replaceAll(a2);
                    n.this.e().setVideo_5_data(a2);
                    n nVar3 = n.this;
                    nVar3.a(nVar3.d() + 1);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo5NineShortView2.kt */
    /* loaded from: classes2.dex */
    public static final class f implements a.b {
        f() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                ArrayList a2 = j.a(new VideoInfo2[0]);
                a2.addAll(n.this.e().getVideo_5_data());
                com.niming.weipa.utils.b.a(com.niming.weipa.utils.b.f9284a, n.this.c(), a2, i, false, 8, (Object) null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull Context context, @NotNull View view, boolean z) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.e = context;
        this.f = view;
        this.g = z;
        h();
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

    private final void h() {
        this.f8735b = new com.niming.weipa.ui.focus_on.adapter.n(this.e);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        com.niming.weipa.ui.focus_on.adapter.n nVar = this.f8735b;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(nVar);
        com.niming.weipa.ui.focus_on.adapter.n nVar2 = this.f8735b;
        if (nVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        nVar2.setOnItemClickListener(new f());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.e, 3);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(10.0f));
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
    }

    private final void i() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(false);
        Animation loadAnimation = AnimationUtils.loadAnimation(this.e, com.wechat.zeroone_twenty_five_0125.R.anim.rotate);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(R.id.ivFrontChange)).startAnimation(loadAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        View findViewById = itemView.findViewById(R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewChangeBg");
        findViewById.setEnabled(true);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        ((ImageView) itemView2.findViewById(R.id.ivFrontChange)).clearAnimation();
    }

    @NotNull
    public final com.niming.weipa.ui.focus_on.adapter.n b() {
        com.niming.weipa.ui.focus_on.adapter.n nVar = this.f8735b;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return nVar;
    }

    @NotNull
    public final Context c() {
        return this.e;
    }

    public final int d() {
        return this.f8736c;
    }

    @NotNull
    public final RecommendModel e() {
        RecommendModel recommendModel = this.f8734a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @NotNull
    public final View f() {
        return this.f;
    }

    public final boolean g() {
        return this.g;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.e = context;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f = view;
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8734a = recommendModel;
    }

    public final void a(@NotNull com.niming.weipa.ui.focus_on.adapter.n nVar) {
        Intrinsics.checkParameterIsNotNull(nVar, "<set-?>");
        this.f8735b = nVar;
    }

    public final void a(int i) {
        this.f8736c = i;
    }

    public void a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f8734a = recommendModel;
        RecommendModel recommendModel2 = this.f8734a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getVideo_5_data() != null) {
            RecommendModel recommendModel3 = this.f8734a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getVideo_5_data().size() != 0) {
                com.niming.weipa.ui.focus_on.adapter.n nVar = this.f8735b;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f8734a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                nVar.replaceAll(recommendModel4.getVideo_5_data());
                RecommendModel recommendModel5 = this.f8734a;
                if (recommendModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (TextUtils.isEmpty(recommendModel5.getTitle())) {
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
                RecommendModel recommendModel6 = this.f8734a;
                if (recommendModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                textView5.setText(recommendModel6.getTitle());
                return;
            }
        }
        View itemView8 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
        ConstraintLayout constraintLayout = (ConstraintLayout) itemView8.findViewById(R.id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer3");
        constraintLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i, int i2, int i3) {
        i();
        if (this.g) {
            com.niming.weipa.e.c.b().b(str, i, i2, i3, this.f8737d);
        } else {
            com.niming.weipa.e.c.b().a(str, i, i2, i3, this.f8737d);
        }
    }

    @NotNull
    public final com.niming.weipa.e.a a() {
        return this.f8737d;
    }
}
