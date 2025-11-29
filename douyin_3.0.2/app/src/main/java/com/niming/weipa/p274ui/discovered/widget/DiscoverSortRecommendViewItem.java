package com.niming.weipa.p274ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.CommonExt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverSortRecommendViewItem.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortRecommendViewItem;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivSortBg", "Landroid/widget/ImageView;", "tvSeries", "Landroid/widget/TextView;", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverSortRecommendViewItem */
/* loaded from: classes2.dex */
public final class DiscoverSortRecommendViewItem extends BaseAdapterView<DiscoverRecommendModel.DataBean> {

    /* renamed from: a */
    private TextView f27200a;

    /* renamed from: b */
    private ImageView f27201b;

    /* renamed from: c */
    private HashMap f27202c;

    /* renamed from: a */
    public View m8665a(int i) {
        if (this.f27202c == null) {
            this.f27202c = new HashMap();
        }
        View view = (View) this.f27202c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27202c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8666a() {
        HashMap hashMap = this.f27202c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_item_view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSortRecommendViewItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.tvSeries);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.tvSeries)");
        this.f27200a = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.ivSortBg)");
        this.f27201b = (ImageView) findViewById2;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        try {
            TextView textView = this.f27200a;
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
            ImageView imageView = this.f27201b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
            }
            ImageLoaderUtils.m9143f(context, keys_cover, imageView);
        } catch (Exception e) {
            CommonExt.m6457a("--appear error: " + e.getMessage());
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        super.onClick(view);
        DiscoveredDetailActivity2.C4871a aVar = DiscoveredDetailActivity2.f27116c;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        aVar.m8751a(context, (DiscoverRecommendModel.DataBean) data);
    }
}
