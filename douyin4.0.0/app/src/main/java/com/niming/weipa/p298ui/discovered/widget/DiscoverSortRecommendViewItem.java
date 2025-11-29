package com.niming.weipa.p298ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverSortRecommendViewItem.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\rH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortRecommendViewItem;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivSortBg", "Landroid/widget/ImageView;", "tvSeries", "Landroid/widget/TextView;", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverSortRecommendViewItem */
/* loaded from: classes2.dex */
public final class DiscoverSortRecommendViewItem extends BaseAdapterView<DiscoverRecommendModel.DataBean> {

    /* renamed from: a */
    private TextView f29540a;

    /* renamed from: b */
    private ImageView f29541b;

    /* renamed from: c */
    private HashMap f29542c;

    /* renamed from: a */
    public View m10875a(int i) {
        if (this.f29542c == null) {
            this.f29542c = new HashMap();
        }
        View view = (View) this.f29542c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29542c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m10876a() {
        HashMap hashMap = this.f29542c;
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
        this.f29540a = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.ivSortBg)");
        this.f29541b = (ImageView) findViewById2;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        try {
            TextView textView = this.f29540a;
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
            ImageView imageView = this.f29541b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
            }
            ImageLoaderUtils.m11497g(context, keys_cover, imageView);
        } catch (Exception e) {
            CommonExt.m6542a("--appear error: " + e.getMessage());
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        super.onClick(view);
        DiscoveredDetailActivity2.C5314a aVar = DiscoveredDetailActivity2.f29447c;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        aVar.m10961a(context, (DiscoverRecommendModel.DataBean) data);
    }
}
