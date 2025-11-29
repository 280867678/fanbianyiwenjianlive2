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
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.MoreModuleVideoActivity;
import com.niming.weipa.ui.focus_on.adapter.o;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.XPreviewVideoPlayer;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexTypeVideo1PreviewView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0014J\b\u0010#\u001a\u00020!H\u0014J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020!J\u001a\u0010&\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010(\u001a\u00020\u001fH\u0002J\u0006\u0010)\u001a\u00020!J\b\u0010*\u001a\u00020!H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;)V", "curPreviewVideoPlayer", "Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "getCurPreviewVideoPlayer", "()Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "setCurPreviewVideoPlayer", "(Lcom/niming/weipa/widget/XPreviewVideoPlayer;)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "snapHelper", "Landroidx/recyclerview/widget/SnapHelper;", "getSnapHelper", "()Landroidx/recyclerview/widget/SnapHelper;", "setSnapHelper", "(Landroidx/recyclerview/widget/SnapHelper;)V", "getViewRes", "", "initRecyclerView", "", "initView", "onDetachedFromWindow", "onPuseVideo", "onResumeVideo", "playVideo", "previewVideoPlayer", "position", "relaseVideo", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypeVideo1PreviewView extends BaseView<RecommendModel> {
    @NotNull
    public o o0;
    @Nullable
    private XPreviewVideoPlayer p0;
    @Nullable
    private d0 q0;
    @Nullable
    private LinearLayoutManager r0;
    private HashMap s0;

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends z {
        a() {
        }

        @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.d0
        public int findTargetSnapPosition(@Nullable RecyclerView.m mVar, int i, int i2) {
            LogUtils.b("findTargetSnapPosition", "findTargetSnapPosition");
            int findTargetSnapPosition = super.findTargetSnapPosition(mVar, i, i2);
            RecyclerView.a0 findViewHolderForAdapterPosition = ((RecyclerView) IndexTypeVideo1PreviewView.this.a(R.id.recyclerView)).findViewHolderForAdapterPosition(findTargetSnapPosition);
            View view = findViewHolderForAdapterPosition != null ? findViewHolderForAdapterPosition.itemView : null;
            if (view != null) {
                IndexTypeVideo1PreviewView.this.setCurPreviewVideoPlayer((XPreviewVideoPlayer) ((IndexTypePreviewVideoChildView) view).a(R.id.previewVideoPlayer));
                IndexTypeVideo1PreviewView indexTypeVideo1PreviewView = IndexTypeVideo1PreviewView.this;
                indexTypeVideo1PreviewView.a(indexTypeVideo1PreviewView.getCurPreviewVideoPlayer(), findTargetSnapPosition);
                return findTargetSnapPosition;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView.kt */
    /* loaded from: classes2.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.a aVar = MoreModuleVideoActivity.p0;
            Context context = ((BaseView) IndexTypeVideo1PreviewView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = IndexTypeVideo1PreviewView.b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = IndexTypeVideo1PreviewView.b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.a(context, valueOf, title, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView.kt */
    /* loaded from: classes2.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.a aVar = MoreModuleVideoActivity.p0;
            Context context = ((BaseView) IndexTypeVideo1PreviewView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = IndexTypeVideo1PreviewView.b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = IndexTypeVideo1PreviewView.b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.a(context, valueOf, title, true);
        }
    }

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    /* loaded from: classes2.dex */
    static final class e extends Lambda implements Function1<TextView, Unit> {
        e() {
            super(1);
        }

        public final void a(TextView textView) {
            Context context = ((BaseView) IndexTypeVideo1PreviewView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo1PreviewView.b(IndexTypeVideo1PreviewView.this);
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

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    /* loaded from: classes2.dex */
    static final class f extends Lambda implements Function1<ImageView, Unit> {
        f() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context context = ((BaseView) IndexTypeVideo1PreviewView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo1PreviewView.b(IndexTypeVideo1PreviewView.this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo1PreviewView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ RecommendModel b(IndexTypeVideo1PreviewView indexTypeVideo1PreviewView) {
        return (RecommendModel) indexTypeVideo1PreviewView.data;
    }

    private final void e() {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.o0 = new o(context);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        this.r0 = new LinearLayoutManager(this.context);
        LinearLayoutManager linearLayoutManager = this.r0;
        if (linearLayoutManager != null) {
            linearLayoutManager.setOrientation(0);
        }
        LinearLayoutManager linearLayoutManager2 = this.r0;
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.setInitialPrefetchItemCount(2);
        }
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(this.r0);
        this.q0 = new a();
        d0 d0Var = this.q0;
        if (d0Var != null) {
            d0Var.attachToRecyclerView((RecyclerView) a(R.id.recyclerView));
        }
        o oVar2 = this.o0;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new b());
        ((TextView) a(R.id.tvMore)).setOnClickListener(new c());
        ((ImageView) a(R.id.ivArrowMore)).setOnClickListener(new d());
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

    public final void c() {
        d0 d0Var = this.q0;
        if (d0Var != null && d0Var.findSnapView(this.r0) != null) {
            d0 d0Var2 = this.q0;
            View findSnapView = d0Var2 != null ? d0Var2.findSnapView(this.r0) : null;
            if (findSnapView != null) {
                XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) ((IndexTypePreviewVideoChildView) findSnapView).a(R.id.previewVideoPlayer);
                if (xPreviewVideoPlayer != null) {
                    xPreviewVideoPlayer.L();
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }

    public final void d() {
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<VideoInfo2> data = oVar.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
        int size = data.size();
        for (int i = 0; i < size; i++) {
            RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
            View view = null;
            RecyclerView.a0 findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
            if (findViewHolderForAdapterPosition != null) {
                view = findViewHolderForAdapterPosition.itemView;
            }
            if (view instanceof IndexTypePreviewVideoChildView) {
                View view2 = findViewHolderForAdapterPosition.itemView;
                Intrinsics.checkExpressionValueIsNotNull(view2, "viewHolder.itemView");
                ((XPreviewVideoPlayer) view2.findViewById(R.id.previewVideoPlayer)).I();
            }
        }
    }

    @NotNull
    public final o getAdapter() {
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    @Nullable
    public final XPreviewVideoPlayer getCurPreviewVideoPlayer() {
        return this.p0;
    }

    @Nullable
    public final LinearLayoutManager getLinearLayoutManager() {
        return this.r0;
    }

    @Nullable
    public final d0 getSnapHelper() {
        return this.q0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_recommend_video_1;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        e();
        i.a((TextView) a(R.id.tvMore), 0L, new e(), 1, null);
        i.a((ImageView) a(R.id.ivArrowMore), 0L, new f(), 1, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XPreviewVideoPlayer xPreviewVideoPlayer = this.p0;
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.I();
        }
        this.q0 = null;
        this.r0 = null;
    }

    public final void setAdapter(@NotNull o oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.o0 = oVar;
    }

    public final void setCurPreviewVideoPlayer(@Nullable XPreviewVideoPlayer xPreviewVideoPlayer) {
        this.p0 = xPreviewVideoPlayer;
    }

    public final void setLinearLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.r0 = linearLayoutManager;
    }

    public final void setSnapHelper(@Nullable d0 d0Var) {
        this.q0 = d0Var;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<VideoInfo2> video_1_data;
        RecommendModel recommendModel = (RecommendModel) this.data;
        Integer valueOf = (recommendModel == null || (video_1_data = recommendModel.getVideo_1_data()) == null) ? null : Integer.valueOf(video_1_data.size());
        if (valueOf == null) {
            ConstraintLayout rootContainer = (ConstraintLayout) a(R.id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer, "rootContainer");
            rootContainer.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            ConstraintLayout rootContainer2 = (ConstraintLayout) a(R.id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer2, "rootContainer");
            rootContainer2.setVisibility(8);
            return;
        }
        o oVar = this.o0;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        oVar.replaceAll(((RecommendModel) data).getVideo_1_data());
        TextView tvModelTitle = (TextView) a(R.id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvModelTitle.setText(((RecommendModel) data2).getTitle());
    }

    public final void b() {
        com.shuyu.gsyvideoplayer.d.z().pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(XPreviewVideoPlayer xPreviewVideoPlayer, int i) {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        VideoInfo2 videoInfo2 = ((RecommendModel) data).getVideo_1_data().get(i);
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.setPlayTag("RecommendedVideoTAG");
        }
        if (xPreviewVideoPlayer != null) {
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            VideoInfo2 videoInfo22 = ((RecommendModel) data2).getVideo_1_data().get(i);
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
