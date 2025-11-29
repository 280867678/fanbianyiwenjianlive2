package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.adapter.p;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.j;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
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

/* compiled from: IndexTypeVideo2RowView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo2RowView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeRowVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeRowVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeRowVideoAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class IndexTypeVideo2RowView extends BaseView<RecommendModel> {
    @NotNull
    public p o0;
    private HashMap p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo2RowView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                ArrayList a2 = j.a(new VideoInfo2[0]);
                RecommendModel data = IndexTypeVideo2RowView.b(IndexTypeVideo2RowView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                a2.addAll(data.getVideo_2_data());
                com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
                Context context = ((BaseView) IndexTypeVideo2RowView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                com.niming.weipa.utils.b.a(bVar, context, a2, i, false, 8, (Object) null);
            }
        }
    }

    /* compiled from: IndexTypeVideo2RowView.kt */
    /* loaded from: classes2.dex */
    static final class b extends Lambda implements Function1<TextView, Unit> {
        b() {
            super(1);
        }

        public final void a(TextView textView) {
            Context context = ((BaseView) IndexTypeVideo2RowView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo2RowView.b(IndexTypeVideo2RowView.this);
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

    /* compiled from: IndexTypeVideo2RowView.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<ImageView, Unit> {
        c() {
            super(1);
        }

        public final void a(ImageView imageView) {
            Context context = ((BaseView) IndexTypeVideo2RowView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo2RowView.b(IndexTypeVideo2RowView.this);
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
    public IndexTypeVideo2RowView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ RecommendModel b(IndexTypeVideo2RowView indexTypeVideo2RowView) {
        return (RecommendModel) indexTypeVideo2RowView.data;
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final p getAdapter() {
        p pVar = this.o0;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return pVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_2;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        b();
        i.a((TextView) a(com.niming.weipa.R.id.tvMore), 0L, new b(), 1, null);
        i.a((ImageView) a(com.niming.weipa.R.id.ivArrowMore), 0L, new c(), 1, null);
    }

    public final void setAdapter(@NotNull p pVar) {
        Intrinsics.checkParameterIsNotNull(pVar, "<set-?>");
        this.o0 = pVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<VideoInfo2> video_2_data;
        RecommendModel recommendModel = (RecommendModel) this.data;
        Integer valueOf = (recommendModel == null || (video_2_data = recommendModel.getVideo_2_data()) == null) ? null : Integer.valueOf(video_2_data.size());
        if (valueOf == null) {
            ConstraintLayout rootContainer2 = (ConstraintLayout) a(com.niming.weipa.R.id.rootContainer2);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer2, "rootContainer2");
            rootContainer2.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            ConstraintLayout rootContainer22 = (ConstraintLayout) a(com.niming.weipa.R.id.rootContainer2);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer22, "rootContainer2");
            rootContainer22.setVisibility(8);
            return;
        }
        TextView tvModelTitle = (TextView) a(com.niming.weipa.R.id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvModelTitle.setText(((RecommendModel) data).getTitle());
        p pVar = this.o0;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        pVar.replaceAll(((RecommendModel) data2).getVideo_2_data());
    }

    private final void b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new p(context);
        RecyclerView recyclerView = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        p pVar = this.o0;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(pVar);
        p pVar2 = this.o0;
        if (pVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        pVar2.setOnItemClickListener(new a());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        RecyclerView recyclerView2 = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(linearLayoutManager);
        f fVar = new f(t.a(10.0f));
        fVar.b(false);
        fVar.d(false);
        ((RecyclerView) a(com.niming.weipa.R.id.recyclerView)).addItemDecoration(fVar);
    }
}
