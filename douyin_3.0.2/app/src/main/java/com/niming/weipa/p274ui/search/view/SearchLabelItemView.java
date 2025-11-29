package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.p274ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.FireBaseUtil;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLabelItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m3936d2 = {"Lcom/niming/weipa/ui/search/view/SearchLabelItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/LabelModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "tvTitle", "Landroid/widget/TextView;", "tvVideoNum", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.view.SearchLabelItemView */
/* loaded from: classes2.dex */
public final class SearchLabelItemView extends BaseAdapterView<LabelModel> {

    /* renamed from: a */
    private TextView f28644a;

    /* renamed from: b */
    private TextView f28645b;

    /* renamed from: c */
    private HashMap f28646c;

    /* renamed from: a */
    public View m6903a(int i) {
        if (this.f28646c == null) {
            this.f28646c = new HashMap();
        }
        View view = (View) this.f28646c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28646c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6904a() {
        HashMap hashMap = this.f28646c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_label_type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLabelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ LabelModel m6902a(SearchLabelItemView searchLabelItemView) {
        return (LabelModel) searchLabelItemView.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.tvTitle)");
        this.f28644a = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.tvVideoNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvVideoNum)");
        this.f28645b = (TextView) findViewById2;
        TextView textView = this.f28644a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        textView.setOnClickListener(new View$OnClickListenerC5347a());
    }

    /* compiled from: SearchLabelItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.SearchLabelItemView$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5347a implements View.OnClickListener {
        View$OnClickListenerC5347a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6407a().m6404a("搜索-点击进入类型");
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            LabelModel data = SearchLabelItemView.m6902a(SearchLabelItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            dataBean.setKeys_title(data.getTitle());
            LabelModel data2 = SearchLabelItemView.m6902a(SearchLabelItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            dataBean.setKey_id(data2.getId());
            DiscoveredDetailActivity2.C4871a aVar = DiscoveredDetailActivity2.f27116c;
            Context context = SearchLabelItemView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            aVar.m8751a(context, dataBean);
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.f28644a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        textView.setText(((LabelModel) data).getTitle());
        TextView textView2 = this.f28645b;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoNum");
        }
        StringBuilder sb = new StringBuilder();
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        sb.append(((LabelModel) data2).getVideo_count());
        sb.append("个视频");
        textView2.setText(sb.toString());
    }
}
