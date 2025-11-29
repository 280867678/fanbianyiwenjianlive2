package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.LouFengDetailModel;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LouFengDetailServiceItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/LouFengDetailServiceItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LouFengDetailModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LouFengDetailServiceItemView extends BaseView<LouFengDetailModel> {
    private HashMap o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LouFengDetailServiceItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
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
        return R.layout.fragment_lou_feng_detail_service;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        LouFengDetailModel louFengDetailModel = (LouFengDetailModel) this.data;
        SpanUtils a2 = new SpanUtils().a((CharSequence) "发布时间: ").d().a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white)));
        Intrinsics.checkExpressionValueIsNotNull(louFengDetailModel, "louFengDetailModel");
        SpannableStringBuilder b2 = a2.a((CharSequence) louFengDetailModel.getCreated_at()).a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).b();
        TextView tvPublishTime = (TextView) a(com.niming.weipa.R.id.tvPublishTime);
        Intrinsics.checkExpressionValueIsNotNull(tvPublishTime, "tvPublishTime");
        tvPublishTime.setText(b2);
        SpannableStringBuilder b3 = new SpanUtils().a((CharSequence) "MM人数: ").d().a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).a((CharSequence) louFengDetailModel.getPeople()).a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).b();
        TextView tvMMNum = (TextView) a(com.niming.weipa.R.id.tvMMNum);
        Intrinsics.checkExpressionValueIsNotNull(tvMMNum, "tvMMNum");
        tvMMNum.setText(b3);
        SpannableStringBuilder b4 = new SpanUtils().a((CharSequence) "MM年龄: ").d().a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).a((CharSequence) louFengDetailModel.getAge()).a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).b();
        TextView tvMMAge = (TextView) a(com.niming.weipa.R.id.tvMMAge);
        Intrinsics.checkExpressionValueIsNotNull(tvMMAge, "tvMMAge");
        tvMMAge.setText(b4);
        SpannableStringBuilder b5 = new SpanUtils().a((CharSequence) "MM质量: ").d().a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).a((CharSequence) louFengDetailModel.getQuality()).a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).b();
        TextView tvMMValue = (TextView) a(com.niming.weipa.R.id.tvMMValue);
        Intrinsics.checkExpressionValueIsNotNull(tvMMValue, "tvMMValue");
        tvMMValue.setText(b5);
        LogUtils.b("louFengDetailModel.serving_intro = " + louFengDetailModel.getServing_intro());
        SpannableStringBuilder b6 = new SpanUtils().a((CharSequence) "寻欢细节: ").d().a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).a((CharSequence) (TextUtils.isEmpty(louFengDetailModel.getServing_intro()) ? "" : louFengDetailModel.getServing_intro())).a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_gray))).b();
        TextView tvHappyDetail = (TextView) a(com.niming.weipa.R.id.tvHappyDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvHappyDetail, "tvHappyDetail");
        tvHappyDetail.setText(b6);
    }
}
