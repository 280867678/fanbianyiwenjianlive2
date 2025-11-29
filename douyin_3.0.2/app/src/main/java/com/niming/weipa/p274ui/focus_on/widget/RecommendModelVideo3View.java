package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.focus_on.MoreModuleVideoActivity;
import com.niming.weipa.p274ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p274ui.focus_on.adapter.RecommendedVideo3Adapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendModelVideo3View.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendModelVideo3View;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo3Adapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo3Adapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo3Adapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo3View */
/* loaded from: classes2.dex */
public final class RecommendModelVideo3View extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public RecommendedVideo3Adapter f27665a;

    /* renamed from: b */
    private HashMap f27666b;

    /* renamed from: a */
    public View m8082a(int i) {
        if (this.f27666b == null) {
            this.f27666b = new HashMap();
        }
        View view = (View) this.f27666b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27666b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8083a() {
        HashMap hashMap = this.f27666b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendModelVideo3View(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m8077b(RecommendModelVideo3View recommendModelVideo3View) {
        return (RecommendModel) recommendModelVideo3View.data;
    }

    @NotNull
    public final RecommendedVideo3Adapter getAdapter() {
        RecommendedVideo3Adapter qVar = this.f27665a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return qVar;
    }

    public final void setAdapter(@NotNull RecommendedVideo3Adapter qVar) {
        Intrinsics.checkParameterIsNotNull(qVar, "<set-?>");
        this.f27665a = qVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m8078b();
        ((TextView) m8082a(C4800R.C4802id.tvMore)).setOnClickListener(new View$OnClickListenerC5073b());
        ((ImageView) m8082a(C4800R.C4802id.ivArrowMore)).setOnClickListener(new View$OnClickListenerC5074c());
    }

    /* compiled from: RecommendModelVideo3View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo3View$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5073b implements View.OnClickListener {
        View$OnClickListenerC5073b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C4976a aVar = MoreModuleVideoActivity.f27431a;
            Context context = RecommendModelVideo3View.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = RecommendModelVideo3View.m8077b(RecommendModelVideo3View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = RecommendModelVideo3View.m8077b(RecommendModelVideo3View.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m8483a(context, valueOf, title, true);
        }
    }

    /* compiled from: RecommendModelVideo3View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo3View$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5074c implements View.OnClickListener {
        View$OnClickListenerC5074c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C4976a aVar = MoreModuleVideoActivity.f27431a;
            Context context = RecommendModelVideo3View.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = RecommendModelVideo3View.m8077b(RecommendModelVideo3View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = RecommendModelVideo3View.m8077b(RecommendModelVideo3View.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m8483a(context, valueOf, title, true);
        }
    }

    /* renamed from: b */
    private final void m8078b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f27665a = new RecommendedVideo3Adapter(context);
        RecyclerView recyclerView = (RecyclerView) m8082a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        RecommendedVideo3Adapter qVar = this.f27665a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(qVar);
        RecommendedVideo3Adapter qVar2 = this.f27665a;
        if (qVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        qVar2.setOnItemClickListener(new C5072a());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.context, 2);
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(8.0f));
        cVar.m6141a(true);
        cVar.m6140b(false);
        ((RecyclerView) m8082a(C4800R.C4802id.recyclerView)).m32970a(cVar);
        RecyclerView recyclerView2 = (RecyclerView) m8082a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendModelVideo3View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo3View$a */
    /* loaded from: classes2.dex */
    public static final class C5072a implements BaseAdapter.AbstractC4722a {
        C5072a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            RecommendModel data = RecommendModelVideo3View.m8077b(RecommendModelVideo3View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            if (i < data.getVideo_3_data().size()) {
                VideoDetailActivity.C5001a aVar = VideoDetailActivity.f27502c;
                Context context = RecommendModelVideo3View.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                RecommendModel data2 = RecommendModelVideo3View.m8077b(RecommendModelVideo3View.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                VideoInfo2 videoInfo2 = data2.getVideo_3_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "data.video_3_data[position]");
                aVar.m8349a(context, videoInfo2);
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_3_data().size() == 0) {
            ConstraintLayout rootContainer3 = (ConstraintLayout) m8082a(C4800R.C4802id.rootContainer3);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer3, "rootContainer3");
            rootContainer3.setVisibility(8);
            return;
        }
        TextView tvModelTitle = (TextView) m8082a(C4800R.C4802id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvModelTitle.setText(((RecommendModel) data2).getTitle());
        RecommendedVideo3Adapter qVar = this.f27665a;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        qVar.replaceAll(((RecommendModel) data3).getVideo_3_data());
    }
}
