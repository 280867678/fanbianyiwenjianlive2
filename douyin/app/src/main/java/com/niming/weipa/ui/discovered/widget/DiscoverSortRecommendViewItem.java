package com.niming.weipa.ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.c.a;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverSortRecommendViewItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortRecommendViewItem;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivSortBg", "Landroid/widget/ImageView;", "tvSeries", "Landroid/widget/TextView;", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiscoverSortRecommendViewItem extends BaseAdapterView<DiscoverRecommendModel.DataBean> {
    private TextView o0;
    private ImageView p0;
    private HashMap q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSortRecommendViewItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_item_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.tvSeries);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.tvSeries)");
        this.o0 = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.ivSortBg)");
        this.p0 = (ImageView) findViewById2;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        super.onClick(view);
        DiscoveredDetailActivity2.a aVar = DiscoveredDetailActivity2.u0;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        aVar.a(context, (DiscoverRecommendModel.DataBean) data);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        try {
            TextView textView = this.o0;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSeries");
            }
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            textView.setText(((DiscoverRecommendModel.DataBean) data).getKeys_title());
            Context context = this.context;
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String keys_cover = ((DiscoverRecommendModel.DataBean) data2).getKeys_cover();
            ImageView imageView = this.p0;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
            }
            a.e(context, keys_cover, imageView);
        } catch (Exception e) {
            j.a("--appear error: " + e.getMessage());
        }
    }
}
