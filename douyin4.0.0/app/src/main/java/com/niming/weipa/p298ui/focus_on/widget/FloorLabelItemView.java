package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloorLabelItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FloorLabelItemView;", "Lcom/niming/framework/base/BaseView;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isServing", "", "()Z", "setServing", "(Z)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.FloorLabelItemView */
/* loaded from: classes2.dex */
public final class FloorLabelItemView extends BaseView<String> {

    /* renamed from: a */
    private boolean f30328a;

    /* renamed from: b */
    private HashMap f30329b;

    /* renamed from: a */
    public View m9664a(int i) {
        if (this.f30329b == null) {
            this.f30329b = new HashMap();
        }
        View view = (View) this.f30329b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30329b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m9663b() {
        HashMap hashMap = this.f30329b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_floor_label;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloorLabelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public final boolean m9665a() {
        return this.f30328a;
    }

    public final void setServing(boolean z) {
        this.f30328a = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.f30328a) {
            ((TextView) m9664a(C5205R.C5207id.tvContent)).setBackgroundResource(R.drawable.shape_255_88_77_radiu_2);
        } else {
            ((TextView) m9664a(C5205R.C5207id.tvContent)).setBackgroundResource(R.drawable.shape_label_blue_radiu_2);
        }
        TextView tvContent = (TextView) m9664a(C5205R.C5207id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        tvContent.setText((CharSequence) this.data);
    }
}
