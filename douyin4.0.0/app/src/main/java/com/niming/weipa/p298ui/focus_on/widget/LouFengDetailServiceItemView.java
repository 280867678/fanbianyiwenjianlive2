package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LouFengDetailModel;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengDetailServiceItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LouFengDetailServiceItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LouFengDetailModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.LouFengDetailServiceItemView */
/* loaded from: classes2.dex */
public final class LouFengDetailServiceItemView extends BaseView<LouFengDetailModel> {

    /* renamed from: a */
    private HashMap f30409a;

    /* renamed from: a */
    public View m9533a(int i) {
        if (this.f30409a == null) {
            this.f30409a = new HashMap();
        }
        View view = (View) this.f30409a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30409a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9534a() {
        HashMap hashMap = this.f30409a;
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
        SpanUtils a = new SpanUtils().m31160a((CharSequence) "发布时间: ").m31144e().m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white)));
        Intrinsics.checkExpressionValueIsNotNull(louFengDetailModel, "louFengDetailModel");
        SpannableStringBuilder j = a.m31160a((CharSequence) louFengDetailModel.getCreated_at()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m31134j();
        TextView tvPublishTime = (TextView) m9533a(C5205R.C5207id.tvPublishTime);
        Intrinsics.checkExpressionValueIsNotNull(tvPublishTime, "tvPublishTime");
        tvPublishTime.setText(j);
        SpannableStringBuilder j2 = new SpanUtils().m31160a((CharSequence) "MM人数: ").m31144e().m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) louFengDetailModel.getPeople()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m31134j();
        TextView tvMMNum = (TextView) m9533a(C5205R.C5207id.tvMMNum);
        Intrinsics.checkExpressionValueIsNotNull(tvMMNum, "tvMMNum");
        tvMMNum.setText(j2);
        SpannableStringBuilder j3 = new SpanUtils().m31160a((CharSequence) "MM年龄: ").m31144e().m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) louFengDetailModel.getAge()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m31134j();
        TextView tvMMAge = (TextView) m9533a(C5205R.C5207id.tvMMAge);
        Intrinsics.checkExpressionValueIsNotNull(tvMMAge, "tvMMAge");
        tvMMAge.setText(j3);
        SpannableStringBuilder j4 = new SpanUtils().m31160a((CharSequence) "MM质量: ").m31144e().m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) louFengDetailModel.getQuality()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m31134j();
        TextView tvMMValue = (TextView) m9533a(C5205R.C5207id.tvMMValue);
        Intrinsics.checkExpressionValueIsNotNull(tvMMValue, "tvMMValue");
        tvMMValue.setText(j4);
        LogUtils.m31413b("louFengDetailModel.serving_intro = " + louFengDetailModel.getServing_intro());
        SpannableStringBuilder j5 = new SpanUtils().m31160a((CharSequence) "寻欢细节: ").m31144e().m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) (TextUtils.isEmpty(louFengDetailModel.getServing_intro()) ? "" : louFengDetailModel.getServing_intro())).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).m31134j();
        TextView tvHappyDetail = (TextView) m9533a(C5205R.C5207id.tvHappyDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvHappyDetail, "tvHappyDetail");
        tvHappyDetail.setText(j5);
    }
}
