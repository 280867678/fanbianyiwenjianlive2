package com.niming.weipa.ui.focus_on.widget;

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
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.adapter.n;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeVideo5NineShortView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001b\u001a\u00020\u0013H\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J(\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0013H\u0002J\b\u0010'\u001a\u00020\u001dH\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo5NineShortView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "isVipTab", "", "(Landroid/content/Context;Z)V", "absHttpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getAbsHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeNineShortVideoAdapter;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "()Z", "setVipTab", "(Z)V", "getViewRes", "initRecyclerView", "", "initView", "startChangeLoadMoreAni", "stopChangeLoadMoreAni", "tabChange", "protocol", "", "module_id", "page", "page_size", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypeVideo5NineShortView extends BaseView<RecommendModel> {
    @NotNull
    public n o0;
    private int p0 = 2;
    @NotNull
    private final com.niming.weipa.e.a q0 = new a();
    private boolean r0;
    private HashMap s0;

    /* compiled from: IndexTypeVideo5NineShortView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            IndexTypeVideo5NineShortView.this.e();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<VideoInfo2> a2 = g.a(result.getData(), VideoInfo2.class);
                if (IndexTypeVideo5NineShortView.this.getCurrentPage() == 1) {
                    if (a2.size() == 0) {
                        ToastUtils.c("换不动了呢", new Object[0]);
                        return;
                    }
                    IndexTypeVideo5NineShortView.this.getAdapter().replaceAll(a2);
                    RecommendModel data = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    data.setVideo_5_data(a2);
                    IndexTypeVideo5NineShortView indexTypeVideo5NineShortView = IndexTypeVideo5NineShortView.this;
                    indexTypeVideo5NineShortView.setCurrentPage(indexTypeVideo5NineShortView.getCurrentPage() + 1);
                } else if (a2.size() == 0) {
                    IndexTypeVideo5NineShortView.this.setCurrentPage(1);
                    IndexTypeVideo5NineShortView indexTypeVideo5NineShortView2 = IndexTypeVideo5NineShortView.this;
                    RecommendModel data2 = IndexTypeVideo5NineShortView.b(indexTypeVideo5NineShortView2);
                    Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                    String protocol = data2.getProtocol();
                    Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
                    RecommendModel data3 = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                    int id = data3.getId();
                    int currentPage = IndexTypeVideo5NineShortView.this.getCurrentPage();
                    RecommendModel data4 = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                    indexTypeVideo5NineShortView2.a(protocol, id, currentPage, data4.getLimit());
                } else {
                    IndexTypeVideo5NineShortView.this.getAdapter().replaceAll(a2);
                    RecommendModel data5 = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                    data5.setVideo_5_data(a2);
                    IndexTypeVideo5NineShortView indexTypeVideo5NineShortView3 = IndexTypeVideo5NineShortView.this;
                    indexTypeVideo5NineShortView3.setCurrentPage(indexTypeVideo5NineShortView3.getCurrentPage() + 1);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo5NineShortView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                ArrayList a2 = j.a(new VideoInfo2[0]);
                RecommendModel data = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                a2.addAll(data.getVideo_5_data());
                com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
                Context context = ((BaseView) IndexTypeVideo5NineShortView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                com.niming.weipa.utils.b.a(bVar, context, a2, i, false, 8, (Object) null);
            }
        }
    }

    /* compiled from: IndexTypeVideo5NineShortView.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            Context context = ((BaseView) IndexTypeVideo5NineShortView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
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

    /* compiled from: IndexTypeVideo5NineShortView.kt */
    /* loaded from: classes2.dex */
    static final class d extends Lambda implements Function1<ImageView, Unit> {
        d() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context context = ((BaseView) IndexTypeVideo5NineShortView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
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

    /* compiled from: IndexTypeVideo5NineShortView.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<View, Unit> {
        e() {
            super(1);
        }

        public final void a(View view) {
            Context context = ((BaseView) IndexTypeVideo5NineShortView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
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

    /* compiled from: IndexTypeVideo5NineShortView.kt */
    /* loaded from: classes2.dex */
    static final class f extends Lambda implements Function1<View, Unit> {
        f() {
            super(1);
        }

        public final void a(View view) {
            IndexTypeVideo5NineShortView indexTypeVideo5NineShortView = IndexTypeVideo5NineShortView.this;
            RecommendModel data = IndexTypeVideo5NineShortView.b(indexTypeVideo5NineShortView);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String protocol = data.getProtocol();
            Intrinsics.checkExpressionValueIsNotNull(protocol, "data.protocol");
            RecommendModel data2 = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            int id = data2.getId();
            int currentPage = IndexTypeVideo5NineShortView.this.getCurrentPage();
            RecommendModel data3 = IndexTypeVideo5NineShortView.b(IndexTypeVideo5NineShortView.this);
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            indexTypeVideo5NineShortView.a(protocol, id, currentPage, data3.getLimit());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo5NineShortView(@NotNull Context context, boolean z) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.r0 = z;
    }

    public static final /* synthetic */ RecommendModel b(IndexTypeVideo5NineShortView indexTypeVideo5NineShortView) {
        return (RecommendModel) indexTypeVideo5NineShortView.data;
    }

    private final void d() {
        View viewChangeBg = a(R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(viewChangeBg, "viewChangeBg");
        viewChangeBg.setEnabled(false);
        ((ImageView) a(R.id.ivFrontChange)).startAnimation(AnimationUtils.loadAnimation(this.context, com.wechat.zeroone_twenty_five_0125.R.anim.rotate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        View viewChangeBg = a(R.id.viewChangeBg);
        Intrinsics.checkExpressionValueIsNotNull(viewChangeBg, "viewChangeBg");
        viewChangeBg.setEnabled(true);
        ((ImageView) a(R.id.ivFrontChange)).clearAnimation();
    }

    public View a(int i) {
        if (this.s0 == null) {
            this.s0 = new HashMap();
        }
        View view = (View) this.s0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.s0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.s0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.e.a getAbsHttpCallback() {
        return this.q0;
    }

    @NotNull
    public final n getAdapter() {
        n nVar = this.o0;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return nVar;
    }

    public final int getCurrentPage() {
        return this.p0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_recommend_video_3;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        c();
        i.a((TextView) a(R.id.tvMore), 0L, new c(), 1, null);
        i.a((ImageView) a(R.id.ivArrowMore), 0L, new d(), 1, null);
        i.a(a(R.id.viewMoreBg), 0L, new e(), 1, null);
        i.a(a(R.id.viewChangeBg), 0L, new f(), 1, null);
    }

    public final void setAdapter(@NotNull n nVar) {
        Intrinsics.checkParameterIsNotNull(nVar, "<set-?>");
        this.o0 = nVar;
    }

    public final void setCurrentPage(int i) {
        this.p0 = i;
    }

    public final void setVipTab(boolean z) {
        this.r0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_5_data() != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (((RecommendModel) data2).getVideo_5_data().size() != 0) {
                n nVar = this.o0;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                nVar.replaceAll(((RecommendModel) data3).getVideo_5_data());
                T data4 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                if (TextUtils.isEmpty(((RecommendModel) data4).getTitle())) {
                    TextView tvModelTitle = (TextView) a(R.id.tvModelTitle);
                    Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
                    tvModelTitle.setVisibility(8);
                    TextView tvMore = (TextView) a(R.id.tvMore);
                    Intrinsics.checkExpressionValueIsNotNull(tvMore, "tvMore");
                    tvMore.setVisibility(8);
                    ImageView ivArrowMore = (ImageView) a(R.id.ivArrowMore);
                    Intrinsics.checkExpressionValueIsNotNull(ivArrowMore, "ivArrowMore");
                    ivArrowMore.setVisibility(8);
                    return;
                }
                TextView tvModelTitle2 = (TextView) a(R.id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle2, "tvModelTitle");
                tvModelTitle2.setVisibility(0);
                TextView tvMore2 = (TextView) a(R.id.tvMore);
                Intrinsics.checkExpressionValueIsNotNull(tvMore2, "tvMore");
                tvMore2.setVisibility(0);
                ImageView ivArrowMore2 = (ImageView) a(R.id.ivArrowMore);
                Intrinsics.checkExpressionValueIsNotNull(ivArrowMore2, "ivArrowMore");
                ivArrowMore2.setVisibility(0);
                TextView tvModelTitle3 = (TextView) a(R.id.tvModelTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvModelTitle3, "tvModelTitle");
                T data5 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                tvModelTitle3.setText(((RecommendModel) data5).getTitle());
                return;
            }
        }
        ConstraintLayout rootContainer3 = (ConstraintLayout) a(R.id.rootContainer3);
        Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
        rootContainer3.setVisibility(8);
    }

    private final void c() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new n(context);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        n nVar = this.o0;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(nVar);
        n nVar2 = this.o0;
        if (nVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        nVar2.setOnItemClickListener(new b());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, 3);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
    }

    public final boolean b() {
        return this.r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, int i, int i2, int i3) {
        d();
        if (this.r0) {
            com.niming.weipa.e.c.b().b(str, i, i2, i3, this.q0);
        } else {
            com.niming.weipa.e.c.b().a(str, i, i2, i3, this.q0);
        }
    }
}
