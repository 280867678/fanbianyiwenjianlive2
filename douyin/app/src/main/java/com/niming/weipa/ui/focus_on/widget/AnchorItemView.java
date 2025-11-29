package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseView;
import com.niming.weipa.f.b.b.e;
import com.niming.weipa.model.AnchorHotModel;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.ui.focus_on.activity.AnchorMoreActivity;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AnchorItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/AnchorItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/AnchorHotModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class AnchorItemView extends BaseView<AnchorHotModel> {
    @Nullable
    private e o0;
    private HashMap p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorItemView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
                Context context = ((BaseView) AnchorItemView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                e adapter = AnchorItemView.this.getAdapter();
                aVar.a(context, (adapter == null || (data = adapter.getData()) == null || (relationListBean = data.get(i)) == null) ? null : relationListBean.getCode());
            }
        }
    }

    /* compiled from: AnchorItemView.kt */
    /* loaded from: classes2.dex */
    static final class b extends Lambda implements Function1<TextView, Unit> {
        b() {
            super(1);
        }

        public final void a(TextView textView) {
            AnchorMoreActivity.a aVar = AnchorMoreActivity.r0;
            Context context = ((BaseView) AnchorItemView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AnchorHotModel data = AnchorItemView.b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            int id = data.getId();
            AnchorHotModel data2 = AnchorItemView.b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.a(context, id, title);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AnchorItemView.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<ImageView, Unit> {
        c() {
            super(1);
        }

        public final void a(ImageView imageView) {
            AnchorMoreActivity.a aVar = AnchorMoreActivity.r0;
            Context context = ((BaseView) AnchorItemView.this).context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AnchorHotModel data = AnchorItemView.b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            int id = data.getId();
            AnchorHotModel data2 = AnchorItemView.b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.a(context, id, title);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ AnchorHotModel b(AnchorItemView anchorItemView) {
        return (AnchorHotModel) anchorItemView.data;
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

    @Nullable
    public final e getAdapter() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_anchor;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        b();
        i.a((TextView) a(com.niming.weipa.R.id.tvMore), 0L, new b(), 1, null);
        i.a((ImageView) a(com.niming.weipa.R.id.ivArrowMore), 0L, new c(), 1, null);
    }

    public final void setAdapter(@Nullable e eVar) {
        this.o0 = eVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        e eVar = this.o0;
        if (eVar != null) {
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            eVar.replaceAll(((AnchorHotModel) data).getMember());
        }
        TextView tvAnchorTitle = (TextView) a(com.niming.weipa.R.id.tvAnchorTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvAnchorTitle, "tvAnchorTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvAnchorTitle.setText(((AnchorHotModel) data2).getTitle());
    }

    private final void b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new e(context);
        RecyclerView recyclerView = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.o0);
        RecyclerView recyclerView2 = (RecyclerView) a(com.niming.weipa.R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.context));
        f fVar = new f(z0.a(17.0f));
        fVar.d(true);
        fVar.b(false);
        ((RecyclerView) a(com.niming.weipa.R.id.recyclerView)).addItemDecoration(fVar);
        e eVar = this.o0;
        if (eVar != null) {
            eVar.setOnItemClickListener(new a());
        }
    }
}
