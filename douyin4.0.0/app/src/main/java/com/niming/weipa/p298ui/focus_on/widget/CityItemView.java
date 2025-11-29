package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.CityModel;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CityItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CityItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/CityModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.CityItemView */
/* loaded from: classes2.dex */
public final class CityItemView extends BaseAdapterView<CityModel> {

    /* renamed from: a */
    private HashMap f30323a;

    /* renamed from: a */
    public View m9671a(int i) {
        if (this.f30323a == null) {
            this.f30323a = new HashMap();
        }
        View view = (View) this.f30323a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30323a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9672a() {
        HashMap hashMap = this.f30323a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_city;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CityItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvCityName = (TextView) m9671a(C5205R.C5207id.tvCityName);
        Intrinsics.checkExpressionValueIsNotNull(tvCityName, "tvCityName");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvCityName.setText(((CityModel) data).getName());
        TextView tvCityName2 = (TextView) m9671a(C5205R.C5207id.tvCityName);
        Intrinsics.checkExpressionValueIsNotNull(tvCityName2, "tvCityName");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvCityName2.setSelected(((CityModel) data2).isSelected());
    }
}
