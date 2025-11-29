package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.blankj.utilcode.util.LogUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypePreviewVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010.\u001a\u00020/H\u0002J\u0006\u00100\u001a\u00020/J\u001a\u00101\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u00010\u00132\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020\u0002H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00067"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "curPreviewVideoPlayer", "Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "getCurPreviewVideoPlayer", "()Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "setCurPreviewVideoPlayer", "(Lcom/niming/weipa/widget/XPreviewVideoPlayer;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "snapHelper", "Landroidx/recyclerview/widget/SnapHelper;", "getSnapHelper", "()Landroidx/recyclerview/widget/SnapHelper;", "setSnapHelper", "(Landroidx/recyclerview/widget/SnapHelper;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initRecyclerView", "", "initUI", "playVideo", "previewVideoPlayer", "position", "", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.j  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexTypeVideo1PreviewView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30460a;
    @NotNull

    /* renamed from: b */
    public IndexTypePreviewVideoAdapter f30461b;
    @Nullable

    /* renamed from: c */
    private XPreviewVideoPlayer f30462c;
    @Nullable

    /* renamed from: d */
    private SnapHelper f30463d;
    @Nullable

    /* renamed from: e */
    private LinearLayoutManager f30464e;
    @NotNull

    /* renamed from: f */
    private Context f30465f;
    @NotNull

    /* renamed from: g */
    private View f30466g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.j$e */
    /* loaded from: classes2.dex */
    public static final class C5746e extends Lambda implements Function1<TextView, Unit> {
        C5746e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9422a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9422a(TextView textView) {
            Context g = IndexTypeVideo1PreviewView2.this.m9425g();
            if (g != null) {
                String more_link = IndexTypeVideo1PreviewView2.this.m9441a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.j$f */
    /* loaded from: classes2.dex */
    public static final class C5747f extends Lambda implements Function1<ImageView, Unit> {
        C5747f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9421a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9421a(ImageView imageView) {
            Context g = IndexTypeVideo1PreviewView2.this.m9425g();
            if (g != null) {
                String more_link = IndexTypeVideo1PreviewView2.this.m9441a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo1PreviewView2(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30465f = context;
        this.f30466g = view;
        m9426f();
    }

    /* renamed from: a */
    public final void m9440a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30465f = context;
    }

    /* renamed from: a */
    public final void m9439a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30466g = view;
    }

    @NotNull
    /* renamed from: g */
    public final Context m9425g() {
        return this.f30465f;
    }

    @NotNull
    /* renamed from: h */
    public final View m9424h() {
        return this.f30466g;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9441a() {
        RecommendModel recommendModel = this.f30460a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9435a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30460a = recommendModel;
    }

    /* renamed from: a */
    public final void m9434a(@NotNull IndexTypePreviewVideoAdapter oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.f30461b = oVar;
    }

    @NotNull
    /* renamed from: b */
    public final IndexTypePreviewVideoAdapter m9430b() {
        IndexTypePreviewVideoAdapter oVar = this.f30461b;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    /* renamed from: a */
    public final void m9432a(@Nullable XPreviewVideoPlayer xPreviewVideoPlayer) {
        this.f30462c = xPreviewVideoPlayer;
    }

    @Nullable
    /* renamed from: c */
    public final XPreviewVideoPlayer m9429c() {
        return this.f30462c;
    }

    /* renamed from: a */
    public final void m9437a(@Nullable SnapHelper adVar) {
        this.f30463d = adVar;
    }

    @Nullable
    /* renamed from: d */
    public final SnapHelper m9428d() {
        return this.f30463d;
    }

    /* renamed from: a */
    public final void m9438a(@Nullable LinearLayoutManager linearLayoutManager) {
        this.f30464e = linearLayoutManager;
    }

    @Nullable
    /* renamed from: e */
    public final LinearLayoutManager m9427e() {
        return this.f30464e;
    }

    /* renamed from: f */
    public final void m9426f() {
        m9423i();
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((TextView) itemView.findViewById(C5205R.C5207id.tvMore), 0L, new C5746e(), 1, null);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        C6545i.m6557a((ImageView) itemView2.findViewById(C5205R.C5207id.ivArrowMore), 0L, new C5747f(), 1, null);
    }

    /* renamed from: i */
    private final void m9423i() {
        Context context = this.f30465f;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.f30461b = new IndexTypePreviewVideoAdapter(context);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        IndexTypePreviewVideoAdapter oVar = this.f30461b;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        this.f30464e = new LinearLayoutManager(this.f30465f);
        LinearLayoutManager linearLayoutManager = this.f30464e;
        if (linearLayoutManager != null) {
            linearLayoutManager.setOrientation(0);
        }
        LinearLayoutManager linearLayoutManager2 = this.f30464e;
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.setInitialPrefetchItemCount(2);
        }
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView2.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(this.f30464e);
        this.f30463d = new C5742a();
        SnapHelper adVar = this.f30463d;
        if (adVar != null) {
            View itemView3 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            adVar.attachToRecyclerView((RecyclerView) itemView3.findViewById(C5205R.C5207id.recyclerView));
        }
        IndexTypePreviewVideoAdapter oVar2 = this.f30461b;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new C5743b());
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        ((TextView) itemView4.findViewById(C5205R.C5207id.tvMore)).setOnClickListener(new View$OnClickListenerC5744c());
        View itemView5 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
        ((ImageView) itemView5.findViewById(C5205R.C5207id.ivArrowMore)).setOnClickListener(new View$OnClickListenerC5745d());
    }

    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView2$initRecyclerView$1", "Landroidx/recyclerview/widget/PagerSnapHelper;", "findTargetSnapPosition", "", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "velocityX", "velocityY", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.j$a */
    /* loaded from: classes2.dex */
    public static final class C5742a extends PagerSnapHelper {
        C5742a() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public int findTargetSnapPosition(@Nullable RecyclerView.AbstractC0938f fVar, int i, int i2) {
            LogUtils.m31414b("findTargetSnapPosition", "findTargetSnapPosition");
            int findTargetSnapPosition = super.findTargetSnapPosition(fVar, i, i2);
            View itemView = IndexTypeVideo1PreviewView2.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            RecyclerView.AbstractC0959t findViewHolderForAdapterPosition = ((RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView)).findViewHolderForAdapterPosition(findTargetSnapPosition);
            View view = findViewHolderForAdapterPosition != null ? findViewHolderForAdapterPosition.itemView : null;
            if (view != null) {
                IndexTypeVideo1PreviewView2.this.m9432a((XPreviewVideoPlayer) ((IndexTypePreviewVideoChildView) view).m9648a(C5205R.C5207id.previewVideoPlayer));
                IndexTypeVideo1PreviewView2 jVar = IndexTypeVideo1PreviewView2.this;
                jVar.m9431a(jVar.m9429c(), findTargetSnapPosition);
                return findTargetSnapPosition;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }

    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView2$initRecyclerView$2", "Lcom/niming/baseadapter/BaseAdapter$OnItemClickListener;", "onItemClick", "", "position", "", Progress.TAG, "id", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.j$b */
    /* loaded from: classes2.dex */
    public static final class C5743b implements BaseAdapter.AbstractC5107a {
        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public void mo6818a(int i, int i2, int i3) {
        }

        C5743b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.j$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5744c implements View.OnClickListener {
        View$OnClickListenerC5744c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context g = IndexTypeVideo1PreviewView2.this.m9425g();
            if (g != null) {
                String more_link = IndexTypeVideo1PreviewView2.this.m9441a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.j$d */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5745d implements View.OnClickListener {
        View$OnClickListenerC5745d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context g = IndexTypeVideo1PreviewView2.this.m9425g();
            if (g != null) {
                String more_link = IndexTypeVideo1PreviewView2.this.m9441a().getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a((Activity) g, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        List<VideoInfo2> video_1_data;
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30460a = recommendModel;
        RecommendModel recommendModel2 = this.f30460a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        Integer valueOf = (recommendModel2 == null || (video_1_data = recommendModel2.getVideo_1_data()) == null) ? null : Integer.valueOf(video_1_data.size());
        if (valueOf == null) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            ConstraintLayout constraintLayout = (ConstraintLayout) itemView.findViewById(C5205R.C5207id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "itemView.rootContainer");
            constraintLayout.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            ConstraintLayout constraintLayout2 = (ConstraintLayout) itemView2.findViewById(C5205R.C5207id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout2, "itemView.rootContainer");
            constraintLayout2.setVisibility(8);
            return;
        }
        IndexTypePreviewVideoAdapter oVar = this.f30461b;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        RecommendModel recommendModel3 = this.f30460a;
        if (recommendModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        oVar.replaceAll(recommendModel3.getVideo_1_data());
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        TextView textView = (TextView) itemView3.findViewById(C5205R.C5207id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvModelTitle");
        RecommendModel recommendModel4 = this.f30460a;
        if (recommendModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        textView.setText(recommendModel4.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9431a(XPreviewVideoPlayer xPreviewVideoPlayer, int i) {
        RecommendModel recommendModel = this.f30460a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        VideoInfo2 videoInfo2 = recommendModel.getVideo_1_data().get(i);
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.setPlayTag("RecommendedVideoTAG");
        }
        if (xPreviewVideoPlayer != null) {
            RecommendModel recommendModel2 = this.f30460a;
            if (recommendModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            VideoInfo2 videoInfo22 = recommendModel2.getVideo_1_data().get(i);
            Intrinsics.checkExpressionValueIsNotNull(videoInfo22, "data.video_1_data[position]");
            xPreviewVideoPlayer.setPlayPosition(videoInfo22.getId());
        }
        if (xPreviewVideoPlayer != null) {
            Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "videoInfo2");
            xPreviewVideoPlayer.mo5029a(videoInfo2.getSmu(), true, "");
        }
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo4357U_();
        }
    }
}
