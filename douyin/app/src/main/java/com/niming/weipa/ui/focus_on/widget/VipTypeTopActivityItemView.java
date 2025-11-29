package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.utils.b;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VipTypeTopActivityItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeTopActivityItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/Ad2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VipTypeTopActivityItemView extends BaseView<Ad2> {
    private HashMap o0;

    /* compiled from: VipTypeTopActivityItemView.kt */
    /* loaded from: classes2.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = ((BaseView) VipTypeTopActivityItemView.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                Ad2 data = VipTypeTopActivityItemView.b(VipTypeTopActivityItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String link = data.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.link");
                Ad2 data2 = VipTypeTopActivityItemView.b(VipTypeTopActivityItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                b.a(activity, link, false, false, data2.getPosition(), 8, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeTopActivityItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ Ad2 b(VipTypeTopActivityItemView vipTypeTopActivityItemView) {
        return (Ad2) vipTypeTopActivityItemView.data;
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_type_top_activity;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ConstraintLayout) a(com.niming.weipa.R.id.viewRoot)).setOnClickListener(new a());
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        com.niming.weipa.c.a.e(context, ((Ad2) data).getCover(), (ImageView) a(com.niming.weipa.R.id.ivCopy));
        TextView tvContent = (TextView) a(com.niming.weipa.R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvContent.setText(((Ad2) data2).getTitle());
    }
}
