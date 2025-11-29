package com.niming.weipa.p274ui.focus_on.widget;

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
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.focus_on.MoreModuleVideoActivity;
import com.niming.weipa.p274ui.focus_on.adapter.RecommendedVideo1Adapter;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.xsl.exvideolib.view.XPreviewVideoPlayer;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RecommendModelVideo1View.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0014J\b\u0010#\u001a\u00020!H\u0014J\u0006\u0010$\u001a\u00020!J\u0006\u0010%\u001a\u00020!J\u001a\u0010&\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010(\u001a\u00020\u001fH\u0002J\u0006\u0010)\u001a\u00020!J\b\u0010*\u001a\u00020!H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendModelVideo1View;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo1Adapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo1Adapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo1Adapter;)V", "curPreviewVideoPlayer", "Lcom/xsl/exvideolib/view/XPreviewVideoPlayer;", "getCurPreviewVideoPlayer", "()Lcom/xsl/exvideolib/view/XPreviewVideoPlayer;", "setCurPreviewVideoPlayer", "(Lcom/xsl/exvideolib/view/XPreviewVideoPlayer;)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLinearLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "snapHelper", "Landroidx/recyclerview/widget/SnapHelper;", "getSnapHelper", "()Landroidx/recyclerview/widget/SnapHelper;", "setSnapHelper", "(Landroidx/recyclerview/widget/SnapHelper;)V", "getViewRes", "", "initRecyclerView", "", "initView", "onDetachedFromWindow", "onPuseVideo", "onResumeVideo", "playVideo", "previewVideoPlayer", "position", "relaseVideo", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View */
/* loaded from: classes2.dex */
public final class RecommendModelVideo1View extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public RecommendedVideo1Adapter f27652a;
    @Nullable

    /* renamed from: b */
    private XPreviewVideoPlayer f27653b;
    @Nullable

    /* renamed from: c */
    private SnapHelper f27654c;
    @Nullable

    /* renamed from: d */
    private LinearLayoutManager f27655d;

    /* renamed from: e */
    private HashMap f27656e;

    /* renamed from: a */
    public View m8102a(int i) {
        if (this.f27656e == null) {
            this.f27656e = new HashMap();
        }
        View view = (View) this.f27656e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27656e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m8093d() {
        HashMap hashMap = this.f27656e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendModelVideo1View(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m8095b(RecommendModelVideo1View recommendModelVideo1View) {
        return (RecommendModel) recommendModelVideo1View.data;
    }

    @NotNull
    public final RecommendedVideo1Adapter getAdapter() {
        RecommendedVideo1Adapter oVar = this.f27652a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return oVar;
    }

    public final void setAdapter(@NotNull RecommendedVideo1Adapter oVar) {
        Intrinsics.checkParameterIsNotNull(oVar, "<set-?>");
        this.f27652a = oVar;
    }

    @Nullable
    public final XPreviewVideoPlayer getCurPreviewVideoPlayer() {
        return this.f27653b;
    }

    public final void setCurPreviewVideoPlayer(@Nullable XPreviewVideoPlayer xPreviewVideoPlayer) {
        this.f27653b = xPreviewVideoPlayer;
    }

    @Nullable
    public final SnapHelper getSnapHelper() {
        return this.f27654c;
    }

    public final void setSnapHelper(@Nullable SnapHelper abVar) {
        this.f27654c = abVar;
    }

    @Nullable
    public final LinearLayoutManager getLinearLayoutManager() {
        return this.f27655d;
    }

    public final void setLinearLayoutManager(@Nullable LinearLayoutManager linearLayoutManager) {
        this.f27655d = linearLayoutManager;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m8092e();
    }

    /* renamed from: a */
    public final void m8103a() {
        RecommendedVideo1Adapter oVar = this.f27652a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<VideoInfo2> data = oVar.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
        int size = data.size();
        for (int i = 0; i < size; i++) {
            RecyclerView recyclerView = (RecyclerView) m8102a(C4800R.C4802id.recyclerView);
            View view = null;
            RecyclerView.AbstractC0832u j = recyclerView != null ? recyclerView.m32906j(i) : null;
            if (j != null) {
                view = j.f6243a;
            }
            if (view instanceof RecommendedVideo1ChildView) {
                View view2 = j.f6243a;
                Intrinsics.checkExpressionValueIsNotNull(view2, "viewHolder.itemView");
                ((XPreviewVideoPlayer) view2.findViewById(C4800R.C4802id.previewVideoPlayer)).mo4451a();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XPreviewVideoPlayer xPreviewVideoPlayer = this.f27653b;
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo4451a();
        }
        this.f27654c = null;
        this.f27655d = null;
    }

    /* renamed from: e */
    private final void m8092e() {
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        this.f27652a = new RecommendedVideo1Adapter(context);
        RecyclerView recyclerView = (RecyclerView) m8102a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        RecommendedVideo1Adapter oVar = this.f27652a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(oVar);
        this.f27655d = new LinearLayoutManager(this.context);
        LinearLayoutManager linearLayoutManager = this.f27655d;
        if (linearLayoutManager != null) {
            linearLayoutManager.mo11877b(0);
        }
        LinearLayoutManager linearLayoutManager2 = this.f27655d;
        if (linearLayoutManager2 != null) {
            linearLayoutManager2.m33060f(2);
        }
        RecyclerView recyclerView2 = (RecyclerView) m8102a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(this.f27655d);
        this.f27654c = new C5065a();
        SnapHelper abVar = this.f27654c;
        if (abVar != null) {
            abVar.mo23810a((RecyclerView) m8102a(C4800R.C4802id.recyclerView));
        }
        RecommendedVideo1Adapter oVar2 = this.f27652a;
        if (oVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        oVar2.setOnItemClickListener(new C5066b());
        ((TextView) m8102a(C4800R.C4802id.tvMore)).setOnClickListener(new View$OnClickListenerC5067c());
        ((ImageView) m8102a(C4800R.C4802id.ivArrowMore)).setOnClickListener(new View$OnClickListenerC5068d());
    }

    /* compiled from: RecommendModelVideo1View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, m3936d2 = {"com/niming/weipa/ui/focus_on/widget/RecommendModelVideo1View$initRecyclerView$1", "Landroidx/recyclerview/widget/PagerSnapHelper;", "findTargetSnapPosition", "", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "velocityX", "velocityY", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View$a */
    /* loaded from: classes2.dex */
    public static final class C5065a extends PagerSnapHelper {
        C5065a() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        /* renamed from: a */
        public int mo8091a(@Nullable RecyclerView.AbstractC0811g gVar, int i, int i2) {
            LogUtils.m27672b("findTargetSnapPosition", "findTargetSnapPosition");
            int a = super.mo8091a(gVar, i, i2);
            RecyclerView.AbstractC0832u j = ((RecyclerView) RecommendModelVideo1View.this.m8102a(C4800R.C4802id.recyclerView)).m32906j(a);
            View view = j != null ? j.f6243a : null;
            if (view != null) {
                RecommendModelVideo1View.this.setCurPreviewVideoPlayer(((RecommendedVideo1ChildView) view).getPreviewVideoPlayer());
                RecommendModelVideo1View recommendModelVideo1View = RecommendModelVideo1View.this;
                recommendModelVideo1View.m8097a(recommendModelVideo1View.getCurPreviewVideoPlayer(), a);
                return a;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView");
        }
    }

    /* compiled from: RecommendModelVideo1View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, m3936d2 = {"com/niming/weipa/ui/focus_on/widget/RecommendModelVideo1View$initRecyclerView$2", "Lcom/niming/baseadapter/BaseAdapter$OnItemClickListener;", "onItemClick", "", "position", "", Progress.TAG, "id", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View$b */
    /* loaded from: classes2.dex */
    public static final class C5066b implements BaseAdapter.AbstractC4722a {
        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public void mo6642a(int i, int i2, int i3) {
        }

        C5066b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendModelVideo1View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View$c */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5067c implements View.OnClickListener {
        View$OnClickListenerC5067c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C4976a aVar = MoreModuleVideoActivity.f27431a;
            Context context = RecommendModelVideo1View.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = RecommendModelVideo1View.m8095b(RecommendModelVideo1View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = RecommendModelVideo1View.m8095b(RecommendModelVideo1View.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m8483a(context, valueOf, title, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendModelVideo1View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo1View$d */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5068d implements View.OnClickListener {
        View$OnClickListenerC5068d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C4976a aVar = MoreModuleVideoActivity.f27431a;
            Context context = RecommendModelVideo1View.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = RecommendModelVideo1View.m8095b(RecommendModelVideo1View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = RecommendModelVideo1View.m8095b(RecommendModelVideo1View.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m8483a(context, valueOf, title, true);
        }
    }

    /* renamed from: b */
    public final void m8096b() {
        GSYVideoManager.m5666a().mo5042v();
    }

    /* renamed from: c */
    public final void m8094c() {
        SnapHelper abVar = this.f27654c;
        if (abVar != null && abVar.mo23811a(this.f27655d) != null) {
            SnapHelper abVar2 = this.f27654c;
            View a = abVar2 != null ? abVar2.mo23811a(this.f27655d) : null;
            if (a != null) {
                XPreviewVideoPlayer previewVideoPlayer = ((RecommendedVideo1ChildView) a).getPreviewVideoPlayer();
                if (previewVideoPlayer != null) {
                    previewVideoPlayer.mo4441A();
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.ui.focus_on.widget.RecommendedVideo1ChildView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8097a(XPreviewVideoPlayer xPreviewVideoPlayer, int i) {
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
            xPreviewVideoPlayer.mo5114a(videoInfo2.getSmu(), true, "");
        }
        if (xPreviewVideoPlayer != null) {
            xPreviewVideoPlayer.mo4441A();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_1_data().size() == 0) {
            ConstraintLayout rootContainer = (ConstraintLayout) m8102a(C4800R.C4802id.rootContainer);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer, "rootContainer");
            rootContainer.setVisibility(8);
            return;
        }
        RecommendedVideo1Adapter oVar = this.f27652a;
        if (oVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        oVar.replaceAll(((RecommendModel) data2).getVideo_1_data());
        TextView tvModelTitle = (TextView) m8102a(C4800R.C4802id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvModelTitle.setText(((RecommendModel) data3).getTitle());
    }
}
