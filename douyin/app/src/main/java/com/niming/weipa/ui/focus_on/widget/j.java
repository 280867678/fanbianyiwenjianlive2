package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d0;
import androidx.recyclerview.widget.z;
import com.blankj.utilcode.util.LogUtils;
import com.niming.baseadapter.a;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.adapter.o;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.XPreviewVideoPlayer;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexTypeVideo1PreviewView2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010.\u001a\u00020/H\u0002J\u0006\u00100\u001a\u00020/J\u001a\u00101\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u00010\u00132\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020\u0002H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00067"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "curPreviewVideoPlayer", "Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "getCurPreviewVideoPlayer", "()Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "setCurPreviewVideoPlayer", "(Lcom/niming/weipa/widget/XPreviewVideoPlayer;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "snapHelper", "Landroidx/recyclerview/widget/SnapHelper;", "getSnapHelper", "()Landroidx/recyclerview/widget/SnapHelper;", "setSnapHelper", "(Landroidx/recyclerview/widget/SnapHelper;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initRecyclerView", "", "initUI", "playVideo", "previewVideoPlayer", "position", "", "update", "t", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class j extends com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8712a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public o f8713b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private XPreviewVideoPlayer f8714c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private d0 f8715d;
    @Nullable
    private LinearLayoutManager e;
    @NotNull
    private Context f;
    @NotNull
    private View g;

    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    /* loaded from: classes2.dex */
    public static final class a extends z {
        a() {
        }

        @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.d0
        public int findTargetSnapPosition(@Nullable RecyclerView.m mVar, int i, int i2) {
            LogUtils.b("findTargetSnapPosition", "findTargetSnapPosition");
            int findTargetSnapPosition = super.findTargetSnapPosition(mVar, i, i2);
            View itemView = j.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            RecyclerView.a0 findViewHolderForAdapterPosition = ((RecyclerView) itemView.findViewById(R.id.recyclerView)).findViewHolderForAdapterPosition(findTargetSnapPosition);
            View view = findViewHolderForAdapterPosition != null ? findViewHolderForAdapterPosition.itemView : null;
            if (view != null) {
                j.this.a((XPreviewVideoPlayer) ((IndexTypePreviewVideoChildView) view).a(R.id.previewVideoPlayer));
                j jVar = j.this;
                jVar.a(jVar.c(), findTargetSnapPosition);
                return findTargetSnapPosition;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }

    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    /* loaded from: classes2.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context b2 = j.this.b();
            if (b2 != null) {
                String more_link = j.this.d().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) b2, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    /* loaded from: classes2.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context b2 = j.this.b();
            if (b2 != null) {
                String more_link = j.this.d().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) b2, more_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    /* loaded from: classes2.dex */
    public static final class e extends Lambda implements Function1<TextView, Unit> {
        e() {
            super(1);
        }

        public final void a(TextView textView) {
            Context b2 = j.this.b();
            if (b2 != null) {
                String more_link = j.this.d().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) b2, more_link, false, false, "", 12, (Object) null);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<ImageView, Unit> {
        f() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context b2 = j.this.b();
            if (b2 != null) {
                String more_link = j.this.d().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                com.niming.weipa.utils.b.a((Activity) b2, more_link, false, false, "", 12, (Object) null);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f = context;
        this.g = view;
        h();
    }

    private final void i() {
        Context context = this.f;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.f8713b = new o(context);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        o oVar = this.f8713b;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        this.e = new LinearLayoutManager(this.f);
        LinearLayoutManager linearLayoutManager = this.e;
        if (linearLayoutManager != null) {
            linearLayoutManager.setOrientation(0);
        }
        LinearLayoutManager linearLayoutManager2 = this.e;
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.setInitialPrefetchItemCount(2);
        }
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView2.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(this.e);
        this.f8715d = new a();
        d0 d0Var = this.f8715d;
        if (d0Var != null) {
            View itemView3 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            d0Var.attachToRecyclerView((RecyclerView) itemView3.findViewById(R.id.recyclerView));
        }
        o oVar2 = this.f8713b;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new b());
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        ((TextView) itemView4.findViewById(R.id.tvMore)).setOnClickListener(new c());
        View itemView5 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
        ((ImageView) itemView5.findViewById(R.id.ivArrowMore)).setOnClickListener(new d());
    }

    @NotNull
    public final Context b() {
        return this.f;
    }

    @Nullable
    public final XPreviewVideoPlayer c() {
        return this.f8714c;
    }

    @NotNull
    public final RecommendModel d() {
        RecommendModel recommendModel = this.f8712a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @Nullable
    public final LinearLayoutManager e() {
        return this.e;
    }

    @Nullable
    public final d0 f() {
        return this.f8715d;
    }

    @NotNull
    public final View g() {
        return this.g;
    }

    public final void h() {
        i();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        i.a((TextView) itemView.findViewById(R.id.tvMore), 0L, new e(), 1, null);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        i.a((ImageView) itemView2.findViewById(R.id.ivArrowMore), 0L, new f(), 1, null);
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f = context;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.g = view;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8712a = recommendModel;
    }

    @NotNull
    public final o a() {
        o oVar = this.f8713b;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    public final void a(@NotNull o oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.f8713b = oVar;
    }

    public final void a(@Nullable XPreviewVideoPlayer xPreviewVideoPlayer) {
        this.f8714c = xPreviewVideoPlayer;
    }

    public final void a(@Nullable d0 d0Var) {
        this.f8715d = d0Var;
    }

    public final void a(@Nullable LinearLayoutManager linearLayoutManager) {
        this.e = linearLayoutManager;
    }

    public void a(@NotNull RecommendBinderModel t) {
        List<VideoInfo2> video_1_data;
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f8712a = recommendModel;
        RecommendModel recommendModel2 = this.f8712a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        Integer valueOf = (recommendModel2 == null || (video_1_data = recommendModel2.getVideo_1_data()) == null) ? null : Integer.valueOf(video_1_data.size());
        if (valueOf == null) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            ConstraintLayout constraintLayout = (ConstraintLayout) itemView.findViewById(R.id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer");
            constraintLayout.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            ConstraintLayout constraintLayout2 = (ConstraintLayout) itemView2.findViewById(R.id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "itemView.rootContainer");
            constraintLayout2.setVisibility(8);
            return;
        }
        o oVar = this.f8713b;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        RecommendModel recommendModel3 = this.f8712a;
        if (recommendModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        oVar.replaceAll(recommendModel3.getVideo_1_data());
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        TextView textView = (TextView) itemView3.findViewById(R.id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvModelTitle");
        RecommendModel recommendModel4 = this.f8712a;
        if (recommendModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        textView.setText(recommendModel4.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(XPreviewVideoPlayer xPreviewVideoPlayer, int i) {
        RecommendModel recommendModel = this.f8712a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        VideoInfo2 videoInfo2 = recommendModel.getVideo_1_data().get(i);
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.setPlayTag("RecommendedVideoTAG");
        }
        if (xPreviewVideoPlayer != null) {
            RecommendModel recommendModel2 = this.f8712a;
            if (recommendModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            VideoInfo2 videoInfo22 = recommendModel2.getVideo_1_data().get(i);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "data.video_1_data[position]");
            xPreviewVideoPlayer.setPlayPosition(videoInfo22.getId());
        }
        if (xPreviewVideoPlayer != null) {
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "videoInfo2");
            xPreviewVideoPlayer.a(videoInfo2.getSmu(), true, "");
        }
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.L();
        }
    }
}
