package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.SearchIndexModel;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindHotSearchItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FindHotSearchItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/SearchIndexModel$HotBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.FindHotSearchItemView */
/* loaded from: classes2.dex */
public final class FindHotSearchItemView extends BaseView<SearchIndexModel.HotBean> {

    /* renamed from: a */
    private HashMap f30324a;

    /* renamed from: a */
    public View m9669a(int i) {
        if (this.f30324a == null) {
            this.f30324a = new HashMap();
        }
        View view = (View) this.f30324a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30324a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9670a() {
        HashMap hashMap = this.f30324a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_find_hot_search;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindHotSearchItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvContent = (TextView) m9669a(C5205R.C5207id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        StringBuilder sb = new StringBuilder();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        sb.append(((SearchIndexModel.HotBean) data).getIndex());
        sb.append('.');
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        sb.append(((SearchIndexModel.HotBean) data2).getTitle());
        tvContent.setText(sb.toString());
    }
}
