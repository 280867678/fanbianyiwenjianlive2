package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VipTypeTopActivityItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeTopActivityItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/Ad2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeTopActivityItemView */
/* loaded from: classes2.dex */
public final class VipTypeTopActivityItemView extends BaseView<Ad2> {

    /* renamed from: a */
    private HashMap f30414a;

    /* renamed from: a */
    public View m9522a(int i) {
        if (this.f30414a == null) {
            this.f30414a = new HashMap();
        }
        View view = (View) this.f30414a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30414a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9523a() {
        HashMap hashMap = this.f30414a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_type_top_activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeTopActivityItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ Ad2 m9518b(VipTypeTopActivityItemView vipTypeTopActivityItemView) {
        return (Ad2) vipTypeTopActivityItemView.data;
    }

    /* compiled from: VipTypeTopActivityItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeTopActivityItemView$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5724a implements View.OnClickListener {
        View$OnClickListenerC5724a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = VipTypeTopActivityItemView.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                Ad2 data = VipTypeTopActivityItemView.m9518b(VipTypeTopActivityItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                String link = data.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.link");
                ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ConstraintLayout) m9522a(C5205R.C5207id.viewRoot)).setOnClickListener(new View$OnClickListenerC5724a());
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m11497g(context, ((Ad2) data).getCover(), (ImageView) m9522a(C5205R.C5207id.ivCopy));
        TextView tvContent = (TextView) m9522a(C5205R.C5207id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvContent.setText(((Ad2) data2).getTitle());
    }
}
