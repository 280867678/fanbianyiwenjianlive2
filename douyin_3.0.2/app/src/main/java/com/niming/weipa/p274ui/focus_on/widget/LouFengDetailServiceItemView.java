package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.LouFengDetailModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengDetailServiceItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LouFengDetailServiceItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LouFengDetailModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.LouFengDetailServiceItemView */
/* loaded from: classes2.dex */
public final class LouFengDetailServiceItemView extends BaseView<LouFengDetailModel> {

    /* renamed from: a */
    private HashMap f27647a;

    /* renamed from: a */
    public View m8116a(int i) {
        if (this.f27647a == null) {
            this.f27647a = new HashMap();
        }
        View view = (View) this.f27647a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27647a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8117a() {
        HashMap hashMap = this.f27647a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.fragment_lou_feng_detail_service;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LouFengDetailServiceItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        LouFengDetailModel louFengDetailModel = (LouFengDetailModel) this.data;
        SpanUtils a = new SpanUtils().m27460a((CharSequence) "发布时间: ").m27444e().m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white)));
        Intrinsics.checkExpressionValueIsNotNull(louFengDetailModel, "louFengDetailModel");
        SpannableStringBuilder i = a.m27460a((CharSequence) louFengDetailModel.getCreated_at()).m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m27436i();
        TextView tvPublishTime = (TextView) m8116a(C4800R.C4802id.tvPublishTime);
        Intrinsics.checkExpressionValueIsNotNull(tvPublishTime, "tvPublishTime");
        tvPublishTime.setText(i);
        SpannableStringBuilder i2 = new SpanUtils().m27460a((CharSequence) "MM人数: ").m27444e().m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m27460a((CharSequence) louFengDetailModel.getPeople()).m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m27436i();
        TextView tvMMNum = (TextView) m8116a(C4800R.C4802id.tvMMNum);
        Intrinsics.checkExpressionValueIsNotNull(tvMMNum, "tvMMNum");
        tvMMNum.setText(i2);
        SpannableStringBuilder i3 = new SpanUtils().m27460a((CharSequence) "MM年龄: ").m27444e().m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m27460a((CharSequence) louFengDetailModel.getAge()).m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m27436i();
        TextView tvMMAge = (TextView) m8116a(C4800R.C4802id.tvMMAge);
        Intrinsics.checkExpressionValueIsNotNull(tvMMAge, "tvMMAge");
        tvMMAge.setText(i3);
        SpannableStringBuilder i4 = new SpanUtils().m27460a((CharSequence) "MM质量: ").m27444e().m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m27460a((CharSequence) louFengDetailModel.getQuality()).m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m27436i();
        TextView tvMMValue = (TextView) m8116a(C4800R.C4802id.tvMMValue);
        Intrinsics.checkExpressionValueIsNotNull(tvMMValue, "tvMMValue");
        tvMMValue.setText(i4);
        LogUtils.m27671b("louFengDetailModel.serving_intro = " + louFengDetailModel.getServing_intro());
        SpannableStringBuilder i5 = new SpanUtils().m27460a((CharSequence) "寻欢细节: ").m27444e().m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m27460a((CharSequence) (TextUtils.isEmpty(louFengDetailModel.getServing_intro()) ? "" : louFengDetailModel.getServing_intro())).m27458a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m27436i();
        TextView tvHappyDetail = (TextView) m8116a(C4800R.C4802id.tvHappyDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvHappyDetail, "tvHappyDetail");
        tvHappyDetail.setText(i5);
    }
}
