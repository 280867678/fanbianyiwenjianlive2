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
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.focus_on.MoreModuleVideoActivity;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypePreviewVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.XPreviewVideoPlayer;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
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
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexTypeVideo1PreviewView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0014J\b\u0010#\u001a\u00020!H\u0014J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020!J\u001a\u0010&\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010(\u001a\u00020\u001fH\u0002J\u0006\u0010)\u001a\u00020!J\b\u0010*\u001a\u00020!H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypePreviewVideoAdapter;)V", "curPreviewVideoPlayer", "Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "getCurPreviewVideoPlayer", "()Lcom/niming/weipa/widget/XPreviewVideoPlayer;", "setCurPreviewVideoPlayer", "(Lcom/niming/weipa/widget/XPreviewVideoPlayer;)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "snapHelper", "Landroidx/recyclerview/widget/SnapHelper;", "getSnapHelper", "()Landroidx/recyclerview/widget/SnapHelper;", "setSnapHelper", "(Landroidx/recyclerview/widget/SnapHelper;)V", "getViewRes", "", "initRecyclerView", "", "initView", "onDetachedFromWindow", "onPuseVideo", "onResumeVideo", "playVideo", "previewVideoPlayer", "position", "relaseVideo", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView */
/* loaded from: classes2.dex */
public final class IndexTypeVideo1PreviewView extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public IndexTypePreviewVideoAdapter f30346a;
    @Nullable

    /* renamed from: b */
    private XPreviewVideoPlayer f30347b;
    @Nullable

    /* renamed from: c */
    private SnapHelper f30348c;
    @Nullable

    /* renamed from: d */
    private LinearLayoutManager f30349d;

    /* renamed from: e */
    private HashMap f30350e;

    /* renamed from: a */
    public View m9636a(int i) {
        if (this.f30350e == null) {
            this.f30350e = new HashMap();
        }
        View view = (View) this.f30350e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30350e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m9627d() {
        HashMap hashMap = this.f30350e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_1;
    }

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView$e */
    /* loaded from: classes2.dex */
    static final class C5690e extends Lambda implements Function1<TextView, Unit> {
        C5690e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9625a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9625a(TextView textView) {
            Context context = IndexTypeVideo1PreviewView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo1PreviewView.m9629b(IndexTypeVideo1PreviewView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView$f */
    /* loaded from: classes2.dex */
    static final class C5691f extends Lambda implements Function1<ImageView, Unit> {
        C5691f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9624a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9624a(ImageView imageView) {
            Context context = IndexTypeVideo1PreviewView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo1PreviewView.m9629b(IndexTypeVideo1PreviewView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeVideo1PreviewView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m9629b(IndexTypeVideo1PreviewView indexTypeVideo1PreviewView) {
        return (RecommendModel) indexTypeVideo1PreviewView.data;
    }

    @NotNull
    public final IndexTypePreviewVideoAdapter getAdapter() {
        IndexTypePreviewVideoAdapter oVar = this.f30346a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    public final void setAdapter(@NotNull IndexTypePreviewVideoAdapter oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.f30346a = oVar;
    }

    @Nullable
    public final XPreviewVideoPlayer getCurPreviewVideoPlayer() {
        return this.f30347b;
    }

    public final void setCurPreviewVideoPlayer(@Nullable XPreviewVideoPlayer xPreviewVideoPlayer) {
        this.f30347b = xPreviewVideoPlayer;
    }

    @Nullable
    public final SnapHelper getSnapHelper() {
        return this.f30348c;
    }

    public final void setSnapHelper(@Nullable SnapHelper adVar) {
        this.f30348c = adVar;
    }

    @Nullable
    public final LinearLayoutManager getLinearLayoutManager() {
        return this.f30349d;
    }

    public final void setLinearLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.f30349d = linearLayoutManager;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9626e();
        C6545i.m6557a((TextView) m9636a(C5205R.C5207id.tvMore), 0L, new C5690e(), 1, null);
        C6545i.m6557a((ImageView) m9636a(C5205R.C5207id.ivArrowMore), 0L, new C5691f(), 1, null);
    }

    /* renamed from: a */
    public final void m9637a() {
        IndexTypePreviewVideoAdapter oVar = this.f30346a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<VideoInfo2> data = oVar.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
        int size = data.size();
        for (int i = 0; i < size; i++) {
            RecyclerView recyclerView = (RecyclerView) m9636a(C5205R.C5207id.recyclerView);
            View view = null;
            RecyclerView.AbstractC0959t findViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(i) : null;
            if (findViewHolderForAdapterPosition != null) {
                view = findViewHolderForAdapterPosition.itemView;
            }
            if (view instanceof IndexTypePreviewVideoChildView) {
                View view2 = findViewHolderForAdapterPosition.itemView;
                Intrinsics.checkExpressionValueIsNotNull(view2, "viewHolder.itemView");
                ((XPreviewVideoPlayer) view2.findViewById(C5205R.C5207id.previewVideoPlayer)).mo5033a();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XPreviewVideoPlayer xPreviewVideoPlayer = this.f30347b;
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo5033a();
        }
        this.f30348c = null;
        this.f30349d = null;
    }

    /* renamed from: e */
    private final void m9626e() {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.f30346a = new IndexTypePreviewVideoAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9636a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        IndexTypePreviewVideoAdapter oVar = this.f30346a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        this.f30349d = new LinearLayoutManager(this.context);
        LinearLayoutManager linearLayoutManager = this.f30349d;
        if (linearLayoutManager != null) {
            linearLayoutManager.setOrientation(0);
        }
        LinearLayoutManager linearLayoutManager2 = this.f30349d;
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.setInitialPrefetchItemCount(2);
        }
        RecyclerView recyclerView2 = (RecyclerView) m9636a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(this.f30349d);
        this.f30348c = new C5686a();
        SnapHelper adVar = this.f30348c;
        if (adVar != null) {
            adVar.attachToRecyclerView((RecyclerView) m9636a(C5205R.C5207id.recyclerView));
        }
        IndexTypePreviewVideoAdapter oVar2 = this.f30346a;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new C5687b());
        ((TextView) m9636a(C5205R.C5207id.tvMore)).setOnClickListener(new View$OnClickListenerC5688c());
        ((ImageView) m9636a(C5205R.C5207id.ivArrowMore)).setOnClickListener(new View$OnClickListenerC5689d());
    }

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView$initRecyclerView$1", "Landroidx/recyclerview/widget/PagerSnapHelper;", "findTargetSnapPosition", "", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "velocityX", "velocityY", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView$a */
    /* loaded from: classes2.dex */
    public static final class C5686a extends PagerSnapHelper {
        C5686a() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public int findTargetSnapPosition(@Nullable RecyclerView.AbstractC0938f fVar, int i, int i2) {
            LogUtils.m31414b("findTargetSnapPosition", "findTargetSnapPosition");
            int findTargetSnapPosition = super.findTargetSnapPosition(fVar, i, i2);
            RecyclerView.AbstractC0959t findViewHolderForAdapterPosition = ((RecyclerView) IndexTypeVideo1PreviewView.this.m9636a(C5205R.C5207id.recyclerView)).findViewHolderForAdapterPosition(findTargetSnapPosition);
            View view = findViewHolderForAdapterPosition != null ? findViewHolderForAdapterPosition.itemView : null;
            if (view != null) {
                IndexTypeVideo1PreviewView.this.setCurPreviewVideoPlayer((XPreviewVideoPlayer) ((IndexTypePreviewVideoChildView) view).m9648a(C5205R.C5207id.previewVideoPlayer));
                IndexTypeVideo1PreviewView indexTypeVideo1PreviewView = IndexTypeVideo1PreviewView.this;
                indexTypeVideo1PreviewView.m9631a(indexTypeVideo1PreviewView.getCurPreviewVideoPlayer(), findTargetSnapPosition);
                return findTargetSnapPosition;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }

    /* compiled from: IndexTypeVideo1PreviewView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/IndexTypeVideo1PreviewView$initRecyclerView$2", "Lcom/niming/baseadapter/BaseAdapter$OnItemClickListener;", "onItemClick", "", "position", "", Progress.TAG, "id", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView$b */
    /* loaded from: classes2.dex */
    public static final class C5687b implements BaseAdapter.AbstractC5107a {
        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public void mo6818a(int i, int i2, int i3) {
        }

        C5687b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5688c implements View.OnClickListener {
        View$OnClickListenerC5688c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C5460a aVar = MoreModuleVideoActivity.f29828a;
            Context context = IndexTypeVideo1PreviewView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = IndexTypeVideo1PreviewView.m9629b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = IndexTypeVideo1PreviewView.m9629b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m10632a(context, valueOf, title, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo1PreviewView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo1PreviewView$d */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5689d implements View.OnClickListener {
        View$OnClickListenerC5689d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C5460a aVar = MoreModuleVideoActivity.f29828a;
            Context context = IndexTypeVideo1PreviewView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = IndexTypeVideo1PreviewView.m9629b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = IndexTypeVideo1PreviewView.m9629b(IndexTypeVideo1PreviewView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m10632a(context, valueOf, title, true);
        }
    }

    /* renamed from: b */
    public final void m9630b() {
        GSYVideoManager.m5587a().mo4958v();
    }

    /* renamed from: c */
    public final void m9628c() {
        SnapHelper adVar = this.f30348c;
        if (adVar != null && adVar.findSnapView(this.f30349d) != null) {
            SnapHelper adVar2 = this.f30348c;
            View findSnapView = adVar2 != null ? adVar2.findSnapView(this.f30349d) : null;
            if (findSnapView != null) {
                XPreviewVideoPlayer xPreviewVideoPlayer = (XPreviewVideoPlayer) ((IndexTypePreviewVideoChildView) findSnapView).m9648a(C5205R.C5207id.previewVideoPlayer);
                if (xPreviewVideoPlayer != null) {
                    xPreviewVideoPlayer.mo4357U_();
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.IndexTypePreviewVideoChildView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9631a(XPreviewVideoPlayer xPreviewVideoPlayer, int i) {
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
            xPreviewVideoPlayer.mo5029a(videoInfo2.getSmu(), true, "");
        }
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo4357U_();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<VideoInfo2> video_1_data;
        RecommendModel recommendModel = (RecommendModel) this.data;
        Integer valueOf = (recommendModel == null || (video_1_data = recommendModel.getVideo_1_data()) == null) ? null : Integer.valueOf(video_1_data.size());
        if (valueOf == null) {
            ConstraintLayout rootContainer = (ConstraintLayout) m9636a(C5205R.C5207id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer, "rootContainer");
            rootContainer.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            ConstraintLayout rootContainer2 = (ConstraintLayout) m9636a(C5205R.C5207id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer2, "rootContainer");
            rootContainer2.setVisibility(8);
            return;
        }
        IndexTypePreviewVideoAdapter oVar = this.f30346a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        oVar.replaceAll(((RecommendModel) data).getVideo_1_data());
        TextView tvModelTitle = (TextView) m9636a(C5205R.C5207id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvModelTitle.setText(((RecommendModel) data2).getTitle());
    }
}
