package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.SpanUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.LouFengDetailModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengDetailEnvironmentItemview.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LouFengDetailEnvironmentItemview;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LouFengDetailModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.LouFengDetailEnvironmentItemview */
/* loaded from: classes2.dex */
public final class LouFengDetailEnvironmentItemview extends BaseView<LouFengDetailModel> {

    /* renamed from: a */
    private HashMap f27645a;

    /* renamed from: a */
    public View m8120a(int i) {
        if (this.f27645a == null) {
            this.f27645a = new HashMap();
        }
        View view = (View) this.f27645a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27645a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8121a() {
        HashMap hashMap = this.f27645a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.fragment_lou_feng_detail_environment;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LouFengDetailEnvironmentItemview(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        LouFengDetailModel louFengDetailModel = (LouFengDetailModel) this.data;
        SpanUtils spanUtils = new SpanUtils();
        Intrinsics.checkExpressionValueIsNotNull(louFengDetailModel, "louFengDetailModel");
        String milieu = louFengDetailModel.getMilieu();
        if (milieu == null) {
            milieu = "暂无";
        }
        SpannableStringBuilder i = spanUtils.m27460a((CharSequence) milieu).m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m27436i();
        TextView tvEnvironment = (TextView) m8120a(C4800R.C4802id.tvEnvironment);
        Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
        tvEnvironment.setText(i);
    }
}
