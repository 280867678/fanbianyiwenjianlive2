package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.focus_on.adapter.IndexTypeRowVideoAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeVideo2RowView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeRowVideoAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeRowVideoAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/IndexTypeRowVideoAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView */
/* loaded from: classes2.dex */
public final class IndexTypeVideo2RowView extends BaseView<RecommendModel> {
    @NotNull

    /* renamed from: a */
    public IndexTypeRowVideoAdapter f30354a;

    /* renamed from: b */
    private HashMap f30355b;

    /* renamed from: a */
    public View m9622a(int i) {
        if (this.f30355b == null) {
            this.f30355b = new HashMap();
        }
        View view = (View) this.f30355b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30355b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9623a() {
        HashMap hashMap = this.f30355b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_video_2;
    }

    /* compiled from: IndexTypeVideo2RowView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView$b */
    /* loaded from: classes2.dex */
    static final class C5693b extends Lambda implements Function1<TextView, Unit> {
        C5693b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9616a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9616a(TextView textView) {
            Context context = IndexTypeVideo2RowView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo2RowView.m9617b(IndexTypeVideo2RowView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String more_link = data.getMore_link();
                Intrinsics.checkExpressionValueIsNotNull(more_link, "data.more_link");
                ActivityJumpUtil.m6610a(activity, more_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: IndexTypeVideo2RowView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView$c */
    /* loaded from: classes2.dex */
    static final class C5694c extends Lambda implements Function1<ImageView, Unit> {
        C5694c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9615a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9615a(ImageView imageView) {
            Context context = IndexTypeVideo2RowView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = IndexTypeVideo2RowView.m9617b(IndexTypeVideo2RowView.this);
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
    public IndexTypeVideo2RowView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m9617b(IndexTypeVideo2RowView indexTypeVideo2RowView) {
        return (RecommendModel) indexTypeVideo2RowView.data;
    }

    @NotNull
    public final IndexTypeRowVideoAdapter getAdapter() {
        IndexTypeRowVideoAdapter pVar = this.f30354a;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return pVar;
    }

    public final void setAdapter(@NotNull IndexTypeRowVideoAdapter pVar) {
        Intrinsics.checkParameterIsNotNull(pVar, "<set-?>");
        this.f30354a = pVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9618b();
        C6545i.m6557a((TextView) m9622a(C5205R.C5207id.tvMore), 0L, new C5693b(), 1, null);
        C6545i.m6557a((ImageView) m9622a(C5205R.C5207id.ivArrowMore), 0L, new C5694c(), 1, null);
    }

    /* renamed from: b */
    private final void m9618b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30354a = new IndexTypeRowVideoAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9622a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        IndexTypeRowVideoAdapter pVar = this.f30354a;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(pVar);
        IndexTypeRowVideoAdapter pVar2 = this.f30354a;
        if (pVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        pVar2.setOnItemClickListener(new C5692a());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        RecyclerView recyclerView2 = (RecyclerView) m9622a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(linearLayoutManager);
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        ((RecyclerView) m9622a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexTypeVideo2RowView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.IndexTypeVideo2RowView$a */
    /* loaded from: classes2.dex */
    public static final class C5692a implements BaseAdapter.AbstractC5107a {
        C5692a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                RecommendModel data = IndexTypeVideo2RowView.m9617b(IndexTypeVideo2RowView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                a.addAll(data.getVideo_2_data());
                ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
                Context context = IndexTypeVideo2RowView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                ActivityJumpUtil.m6605a(bVar, context, a, i, false, 8, null);
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<VideoInfo2> video_2_data;
        RecommendModel recommendModel = (RecommendModel) this.data;
        Integer valueOf = (recommendModel == null || (video_2_data = recommendModel.getVideo_2_data()) == null) ? null : Integer.valueOf(video_2_data.size());
        if (valueOf == null) {
            ConstraintLayout rootContainer2 = (ConstraintLayout) m9622a(C5205R.C5207id.rootContainer2);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer2, "rootContainer2");
            rootContainer2.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            ConstraintLayout rootContainer22 = (ConstraintLayout) m9622a(C5205R.C5207id.rootContainer2);
            Intrinsics.checkExpressionValueIsNotNull(rootContainer22, "rootContainer2");
            rootContainer22.setVisibility(8);
            return;
        }
        TextView tvModelTitle = (TextView) m9622a(C5205R.C5207id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvModelTitle, "tvModelTitle");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvModelTitle.setText(((RecommendModel) data).getTitle());
        IndexTypeRowVideoAdapter pVar = this.f30354a;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        pVar.replaceAll(((RecommendModel) data2).getVideo_2_data());
    }
}
