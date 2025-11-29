package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloorLabelItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FloorLabelItemView;", "Lcom/niming/framework/base/BaseView;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isServing", "", "()Z", "setServing", "(Z)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FloorLabelItemView extends BaseView<String> {
    private boolean o0;
    private HashMap p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloorLabelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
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

    public final boolean b() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_floor_label;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    public final void setServing(boolean z) {
        this.o0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.o0) {
            ((TextView) a(com.niming.weipa.R.id.tvContent)).setBackgroundResource(R.drawable.shape_255_88_77_radiu_2);
        } else {
            ((TextView) a(com.niming.weipa.R.id.tvContent)).setBackgroundResource(R.drawable.shape_label_blue_radiu_2);
        }
        TextView tvContent = (TextView) a(com.niming.weipa.R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        tvContent.setText((CharSequence) this.data);
    }
}
