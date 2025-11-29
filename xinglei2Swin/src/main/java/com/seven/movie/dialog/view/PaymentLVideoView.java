package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0006\u0010\u0012\u001a\u00020\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\tH\u0002R\u000e\u0010\r\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/seven/movie/dialog/view/PaymentLVideoView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "name", "", "price", "", "isLong", "", "isLand", "(Landroid/content/Context;Ljava/lang/String;DZZ)V", "(Landroid/content/Context;)V", "isAgree", "paymentListener", "Lcom/seven/movie/commonservice/dialog/service/PaymentListener;", "getImplLayoutId", "", "getUpLoadText", "init", "", "initView", "setPaymentListener", "showAgree", "agree", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PaymentLVideoView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private boolean isAgree;
    private boolean isLand;
    private boolean isLong;
    private String name;
    private PaymentListener paymentListener;
    private double price;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public PaymentLVideoView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    public PaymentLVideoView(@NotNull Context context, @NotNull String str, double d, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "name");
        this(context);
        this.name = str;
        this.price = d;
        this.isLong = z;
        this.isLand = z2;
    }

    public /* synthetic */ PaymentLVideoView(Context context, String str, double d, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, d, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    protected int getImplLayoutId() {
        return R.layout.m_payment_video;
    }

    protected void init() {
        super.init();
        initView();
    }

    private final void initView() {
        String name;
        String str;
        ISessionUser iSessionUser;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
        String str2 = "tvTitle";
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("该视频由【");
        stringBuilder.append(this.name);
        stringBuilder.append("】上传，您最终购买价格为");
        textView.setText(stringBuilder.toString());
        if (this.isLand) {
            textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setGravity(1);
        }
        textView = (TextView) _$_findCachedViewById(R.id.tvPrice);
        Intrinsics.checkNotNullExpressionValue(textView, "tvPrice");
        ISessionUser iSessionUser2 = SessionManager.getDefault();
        String str3 = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser2, str3);
        SessionUser sessionUser = iSessionUser2.getSessionUser();
        textView.setText(sessionUser != null ? sessionUser.getBuyRealPrice(this.price) : null);
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, str3);
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("朋友都可以上传");
        stringBuilder2.append(this.isLong ? "长" : "短");
        stringBuilder2.append("视频，分享你的性福生活");
        str2 = stringBuilder2.toString();
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvTips);
        String str4 = "tvTips";
        Intrinsics.checkNotNullExpressionValue(textView2, str4);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append('*');
        if (sessionBrand != null) {
            name = sessionBrand.getName();
            if (name != null) {
                stringBuilder3.append(name);
                stringBuilder3.append(str2);
                textView2.setText(stringBuilder3.toString());
                str = "tvUploadVideo";
                if (!(sessionBrand == null || sessionBrand.isVideoUpFlag() || !this.isLong)) {
                    iSessionUser = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(iSessionUser, str3);
                    if (iSessionUser.isSVIPUP()) {
                        textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
                        Intrinsics.checkNotNullExpressionValue(textView, str);
                        textView.setVisibility(8);
                        textView = (TextView) _$_findCachedViewById(R.id.tvTips);
                        Intrinsics.checkNotNullExpressionValue(textView, str4);
                        textView.setVisibility(4);
                        ((TextView) _$_findCachedViewById(R.id.tvUploadVideo)).setOnClickListener(new PaymentLVideoView$initView$1(this));
                        ((TextView) _$_findCachedViewById(R.id.tvPayment)).setOnClickListener(new PaymentLVideoView$initView$2(this));
                        ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setOnClickListener(new PaymentLVideoView$initView$3(this));
                        ((RelativeLayout) _$_findCachedViewById(R.id.rlBack)).setOnClickListener(new PaymentLVideoView$initView$4(this));
                    }
                }
                if (sessionBrand != null || sessionBrand.isVideoUpFlag() || this.isLong) {
                    if (this.isLand) {
                        textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
                        Intrinsics.checkNotNullExpressionValue(textView, str);
                        textView.setVisibility(0);
                        textView = (TextView) _$_findCachedViewById(R.id.tvTips);
                        Intrinsics.checkNotNullExpressionValue(textView, str4);
                        textView.setVisibility(0);
                        textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
                        if (textView != null) {
                            textView.setText(getUpLoadText());
                        }
                    } else {
                        textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
                        Intrinsics.checkNotNullExpressionValue(textView, str);
                        textView.setVisibility(8);
                        textView = (TextView) _$_findCachedViewById(R.id.tvTips);
                        Intrinsics.checkNotNullExpressionValue(textView, str4);
                        textView.setVisibility(4);
                    }
                    ((TextView) _$_findCachedViewById(R.id.tvUploadVideo)).setOnClickListener(new PaymentLVideoView$initView$1(this));
                    ((TextView) _$_findCachedViewById(R.id.tvPayment)).setOnClickListener(new PaymentLVideoView$initView$2(this));
                    ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setOnClickListener(new PaymentLVideoView$initView$3(this));
                    ((RelativeLayout) _$_findCachedViewById(R.id.rlBack)).setOnClickListener(new PaymentLVideoView$initView$4(this));
                }
                textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
                Intrinsics.checkNotNullExpressionValue(textView, str);
                textView.setVisibility(8);
                textView = (TextView) _$_findCachedViewById(R.id.tvTips);
                Intrinsics.checkNotNullExpressionValue(textView, str4);
                textView.setVisibility(4);
                ((TextView) _$_findCachedViewById(R.id.tvUploadVideo)).setOnClickListener(new PaymentLVideoView$initView$1(this));
                ((TextView) _$_findCachedViewById(R.id.tvPayment)).setOnClickListener(new PaymentLVideoView$initView$2(this));
                ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setOnClickListener(new PaymentLVideoView$initView$3(this));
                ((RelativeLayout) _$_findCachedViewById(R.id.rlBack)).setOnClickListener(new PaymentLVideoView$initView$4(this));
            }
        }
        name = "";
        stringBuilder3.append(name);
        stringBuilder3.append(str2);
        textView2.setText(stringBuilder3.toString());
        str = "tvUploadVideo";
        iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str3);
        if (iSessionUser.isSVIPUP()) {
            textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(8);
            textView = (TextView) _$_findCachedViewById(R.id.tvTips);
            Intrinsics.checkNotNullExpressionValue(textView, str4);
            textView.setVisibility(4);
            ((TextView) _$_findCachedViewById(R.id.tvUploadVideo)).setOnClickListener(new PaymentLVideoView$initView$1(this));
            ((TextView) _$_findCachedViewById(R.id.tvPayment)).setOnClickListener(new PaymentLVideoView$initView$2(this));
            ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setOnClickListener(new PaymentLVideoView$initView$3(this));
            ((RelativeLayout) _$_findCachedViewById(R.id.rlBack)).setOnClickListener(new PaymentLVideoView$initView$4(this));
        }
        if (sessionBrand != null) {
        }
        if (this.isLand) {
            textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(0);
            textView = (TextView) _$_findCachedViewById(R.id.tvTips);
            Intrinsics.checkNotNullExpressionValue(textView, str4);
            textView.setVisibility(0);
            textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
            if (textView != null) {
                textView.setText(getUpLoadText());
            }
        } else {
            textView = (TextView) _$_findCachedViewById(R.id.tvUploadVideo);
            Intrinsics.checkNotNullExpressionValue(textView, str);
            textView.setVisibility(8);
            textView = (TextView) _$_findCachedViewById(R.id.tvTips);
            Intrinsics.checkNotNullExpressionValue(textView, str4);
            textView.setVisibility(4);
        }
        ((TextView) _$_findCachedViewById(R.id.tvUploadVideo)).setOnClickListener(new PaymentLVideoView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tvPayment)).setOnClickListener(new PaymentLVideoView$initView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setOnClickListener(new PaymentLVideoView$initView$3(this));
        ((RelativeLayout) _$_findCachedViewById(R.id.rlBack)).setOnClickListener(new PaymentLVideoView$initView$4(this));
    }

    @NotNull
    public final String getUpLoadText() {
        if (!this.isLong) {
            return "上传短视频";
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        return iSessionUser.isSVIPUP() ? "上传长视频" : "SVIP更优惠";
    }

    private final void showAgree(boolean z) {
        this.isAgree = z ^ 1;
        if (this.isAgree) {
            ToastUtils.showShort("直接扣款，不再提示(若要关闭请至设置关闭)");
        }
        ((ImageView) _$_findCachedViewById(R.id.ivAgree)).setImageResource(this.isAgree ? R.mipmap.common_rb_pre_red : R.mipmap.common_rb_nor_gray);
    }

    public final void setPaymentListener(@Nullable PaymentListener paymentListener) {
        this.paymentListener = paymentListener;
    }
}
