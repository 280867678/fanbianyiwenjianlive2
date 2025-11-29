package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lili.dwalulu.R;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p274ui.focus_on.MoreModuleVideoActivity;
import com.niming.weipa.p274ui.focus_on.adapter.RecommendedVideo2Adapter;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendModelVideo2View.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendModelVideo2View;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo2Adapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo2Adapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/RecommendedVideo2Adapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo2View */
/* loaded from: classes2.dex */
public final class RecommendModelVideo2View extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public RecommendedVideo2Adapter f27660a;

    /* renamed from: b */
    private HashMap f27661b;

    /* renamed from: a */
    public View m8089a(int i) {
        if (this.f27661b == null) {
            this.f27661b = new HashMap();
        }
        View view = (View) this.f27661b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27661b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8090a() {
        HashMap hashMap = this.f27661b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendModelVideo2View(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m8084b(RecommendModelVideo2View recommendModelVideo2View) {
        return (RecommendModel) recommendModelVideo2View.data;
    }

    @NotNull
    public final RecommendedVideo2Adapter getAdapter() {
        RecommendedVideo2Adapter pVar = this.f27660a;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return pVar;
    }

    public final void setAdapter(@NotNull RecommendedVideo2Adapter pVar) {
        Intrinsics.checkParameterIsNotNull(pVar, "<set-?>");
        this.f27660a = pVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m8085b();
        ((TextView) m8089a(C4800R.C4802id.tvMore)).setOnClickListener(new View$OnClickListenerC5070b());
        ((ImageView) m8089a(C4800R.C4802id.ivArrowMore)).setOnClickListener(new View$OnClickListenerC5071c());
    }

    /* compiled from: RecommendModelVideo2View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo2View$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5070b implements View.OnClickListener {
        View$OnClickListenerC5070b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C4976a aVar = MoreModuleVideoActivity.f27431a;
            Context context = RecommendModelVideo2View.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = RecommendModelVideo2View.m8084b(RecommendModelVideo2View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = RecommendModelVideo2View.m8084b(RecommendModelVideo2View.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m8483a(context, valueOf, title, false);
        }
    }

    /* compiled from: RecommendModelVideo2View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo2View$c */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5071c implements View.OnClickListener {
        View$OnClickListenerC5071c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MoreModuleVideoActivity.C4976a aVar = MoreModuleVideoActivity.f27431a;
            Context context = RecommendModelVideo2View.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            RecommendModel data = RecommendModelVideo2View.m8084b(RecommendModelVideo2View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            String valueOf = String.valueOf(data.getId());
            RecommendModel data2 = RecommendModelVideo2View.m8084b(RecommendModelVideo2View.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m8483a(context, valueOf, title, false);
        }
    }

    /* renamed from: b */
    private final void m8085b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f27660a = new RecommendedVideo2Adapter(context);
        RecyclerView recyclerView = (RecyclerView) m8089a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        RecommendedVideo2Adapter pVar = this.f27660a;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(pVar);
        RecommendedVideo2Adapter pVar2 = this.f27660a;
        if (pVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        pVar2.setOnItemClickListener(new C5069a());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.mo11877b(0);
        RecyclerView recyclerView2 = (RecyclerView) m8089a(C4800R.C4802id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(linearLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendModelVideo2View.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelVideo2View$a */
    /* loaded from: classes2.dex */
    public static final class C5069a implements BaseAdapter.AbstractC4722a {
        C5069a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
        /* renamed from: a */
        public final void mo6642a(int i, int i2, int i3) {
            Context context = RecommendModelVideo2View.this.context;
            RecommendModel data = RecommendModelVideo2View.m8084b(RecommendModelVideo2View.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            VideoListActivity.m8047a(context, (ArrayList) data.getVideo_2_data(), i);
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((RecommendModel) data).getVideo_2_data().size() == 0) {
            ConstraintLayout rootContainer2 = (ConstraintLayout) m8089a(C4800R.C4802id.rootContainer2);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer2, "rootContainer2");
            rootContainer2.setVisibility(8);
            return;
        }
        TextView tvModelTitle = (TextView) m8089a(C4800R.C4802id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvModelTitle.setText(((RecommendModel) data2).getTitle());
        RecommendedVideo2Adapter pVar = this.f27660a;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        pVar.replaceAll(((RecommendModel) data3).getVideo_2_data());
    }
}
