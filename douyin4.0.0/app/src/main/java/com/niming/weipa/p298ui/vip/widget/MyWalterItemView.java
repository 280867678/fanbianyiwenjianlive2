package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VipListsModel;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MyWalterItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/widget/MyWalterItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VipListsModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.widget.MyWalterItemView */
/* loaded from: classes2.dex */
public final class MyWalterItemView extends BaseView<VipListsModel> {

    /* renamed from: a */
    private HashMap f32350a;

    /* renamed from: a */
    public View m6865a(int i) {
        if (this.f32350a == null) {
            this.f32350a = new HashMap();
        }
        View view = (View) this.f32350a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32350a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6866a() {
        HashMap hashMap = this.f32350a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_my_walter;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyWalterItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvVipMoney = (TextView) m6865a(C5205R.C5207id.tvVipMoney);
        Intrinsics.checkExpressionValueIsNotNull(tvVipMoney, "tvVipMoney");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvVipMoney.setText(((VipListsModel) data).getTitle());
        TextView tvIntro = (TextView) m6865a(C5205R.C5207id.tvIntro);
        Intrinsics.checkExpressionValueIsNotNull(tvIntro, "tvIntro");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvIntro.setText(((VipListsModel) data2).getIntro());
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        setSelected(((VipListsModel) data3).isSelected());
    }
}
