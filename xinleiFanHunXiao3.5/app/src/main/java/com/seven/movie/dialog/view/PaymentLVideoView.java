package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u0006\u0010\u0012\u001a\u00020\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\tH\u0002R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m104d2 = {"Lcom/seven/movie/dialog/view/PaymentLVideoView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "name", "", ApiConstant.PRICE, "", "isLong", "", "isLand", "(Landroid/content/Context;Ljava/lang/String;DZZ)V", "(Landroid/content/Context;)V", "isAgree", "paymentListener", "Lcom/seven/movie/commonservice/dialog/service/PaymentListener;", "getImplLayoutId", "", "getUpLoadText", "init", "", "initView", "setPaymentListener", "showAgree", "agree", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentLVideoView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaymentLVideoView(@NotNull Context context, @NotNull String name, double d, boolean z, boolean z2) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.price = d;
        this.isLong = z;
        this.isLand = z2;
    }

    public /* synthetic */ PaymentLVideoView(Context context, String str, double d, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, d, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_payment_video;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    private final void initView() {
        String str;
        TextView tvTitle = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        tvTitle.setText("该视频由【" + this.name + "】上传，您最终购买价格为");
        if (this.isLand) {
            TextView tvTitle2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTitle);
            Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
            tvTitle2.setGravity(1);
        }
        TextView tvPrice = (TextView) _$_findCachedViewById(C4417R.C4422id.tvPrice);
        Intrinsics.checkNotNullExpressionValue(tvPrice, "tvPrice");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        tvPrice.setText(sessionUser != null ? sessionUser.getBuyRealPrice(this.price) : null);
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager2.getSessionBrand();
        StringBuilder sb = new StringBuilder();
        sb.append("朋友都可以上传");
        sb.append(this.isLong ? "长" : "短");
        sb.append("视频，分享你的性福生活");
        String sb2 = sb.toString();
        TextView tvTips = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTips);
        Intrinsics.checkNotNullExpressionValue(tvTips, "tvTips");
        StringBuilder sb3 = new StringBuilder();
        sb3.append('*');
        if (sessionBrand == null || (str = sessionBrand.getName()) == null) {
            str = "";
        }
        sb3.append(str);
        sb3.append(sb2);
        tvTips.setText(sb3.toString());
        if (sessionBrand != null && !sessionBrand.isVideoUpFlag() && this.isLong) {
            SessionManager sessionManager3 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager3, "MMKVSessionManager.getDefault()");
            if (sessionManager3.isSVIPUP()) {
                TextView tvUploadVideo = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo);
                Intrinsics.checkNotNullExpressionValue(tvUploadVideo, "tvUploadVideo");
                tvUploadVideo.setVisibility(8);
                TextView tvTips2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTips);
                Intrinsics.checkNotNullExpressionValue(tvTips2, "tvTips");
                tvTips2.setVisibility(4);
                ((TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        boolean z;
                        PaymentListener paymentListener;
                        PaymentListener paymentListener2;
                        PaymentLVideoView.this.dismiss();
                        z = PaymentLVideoView.this.isLong;
                        if (z) {
                            SessionManager sessionManager4 = SessionManager.getDefault();
                            Intrinsics.checkNotNullExpressionValue(sessionManager4, "MMKVSessionManager.getDefault()");
                            if (sessionManager4.isSVIPUP()) {
                                paymentListener2 = PaymentLVideoView.this.paymentListener;
                                if (paymentListener2 != null) {
                                    paymentListener2.uploadVideo();
                                    return;
                                }
                                return;
                            }
                            StartActivityUtils.promotionVIPBuy();
                            return;
                        }
                        paymentListener = PaymentLVideoView.this.paymentListener;
                        if (paymentListener != null) {
                            paymentListener.uploadVideo();
                        }
                    }
                });
                ((TextView) _$_findCachedViewById(C4417R.C4422id.tvPayment)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaymentListener paymentListener;
                        PaymentLVideoView.this.dismiss();
                        paymentListener = PaymentLVideoView.this.paymentListener;
                        if (paymentListener != null) {
                            paymentListener.payment();
                        }
                    }
                });
                ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivAgree)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        boolean z;
                        PaymentListener paymentListener;
                        boolean z2;
                        PaymentLVideoView paymentLVideoView = PaymentLVideoView.this;
                        z = paymentLVideoView.isAgree;
                        paymentLVideoView.showAgree(z);
                        paymentListener = PaymentLVideoView.this.paymentListener;
                        if (paymentListener != null) {
                            z2 = PaymentLVideoView.this.isAgree;
                            paymentListener.agree(z2);
                        }
                    }
                });
                ((RelativeLayout) _$_findCachedViewById(C4417R.C4422id.rlBack)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaymentLVideoView.this.dismiss();
                    }
                });
            }
        }
        if (sessionBrand != null && !sessionBrand.isVideoUpFlag() && !this.isLong) {
            TextView tvUploadVideo2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo);
            Intrinsics.checkNotNullExpressionValue(tvUploadVideo2, "tvUploadVideo");
            tvUploadVideo2.setVisibility(8);
            TextView tvTips3 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTips);
            Intrinsics.checkNotNullExpressionValue(tvTips3, "tvTips");
            tvTips3.setVisibility(4);
        } else if (this.isLand) {
            TextView tvUploadVideo3 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo);
            Intrinsics.checkNotNullExpressionValue(tvUploadVideo3, "tvUploadVideo");
            tvUploadVideo3.setVisibility(8);
            TextView tvTips4 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTips);
            Intrinsics.checkNotNullExpressionValue(tvTips4, "tvTips");
            tvTips4.setVisibility(4);
        } else {
            TextView tvUploadVideo4 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo);
            Intrinsics.checkNotNullExpressionValue(tvUploadVideo4, "tvUploadVideo");
            tvUploadVideo4.setVisibility(0);
            TextView tvTips5 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTips);
            Intrinsics.checkNotNullExpressionValue(tvTips5, "tvTips");
            tvTips5.setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo);
            if (textView != null) {
                textView.setText(getUpLoadText());
            }
        }
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvUploadVideo)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                PaymentListener paymentListener;
                PaymentListener paymentListener2;
                PaymentLVideoView.this.dismiss();
                z = PaymentLVideoView.this.isLong;
                if (z) {
                    SessionManager sessionManager4 = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager4, "MMKVSessionManager.getDefault()");
                    if (sessionManager4.isSVIPUP()) {
                        paymentListener2 = PaymentLVideoView.this.paymentListener;
                        if (paymentListener2 != null) {
                            paymentListener2.uploadVideo();
                            return;
                        }
                        return;
                    }
                    StartActivityUtils.promotionVIPBuy();
                    return;
                }
                paymentListener = PaymentLVideoView.this.paymentListener;
                if (paymentListener != null) {
                    paymentListener.uploadVideo();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvPayment)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentListener paymentListener;
                PaymentLVideoView.this.dismiss();
                paymentListener = PaymentLVideoView.this.paymentListener;
                if (paymentListener != null) {
                    paymentListener.payment();
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivAgree)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                PaymentListener paymentListener;
                boolean z2;
                PaymentLVideoView paymentLVideoView = PaymentLVideoView.this;
                z = paymentLVideoView.isAgree;
                paymentLVideoView.showAgree(z);
                paymentListener = PaymentLVideoView.this.paymentListener;
                if (paymentListener != null) {
                    z2 = PaymentLVideoView.this.isAgree;
                    paymentListener.agree(z2);
                }
            }
        });
        ((RelativeLayout) _$_findCachedViewById(C4417R.C4422id.rlBack)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentLVideoView$initView$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentLVideoView.this.dismiss();
            }
        });
    }

    @NotNull
    public final String getUpLoadText() {
        if (!this.isLong) {
            return "上传短视频";
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        return sessionManager.isSVIPUP() ? "上传长视频" : "SVIP更优惠";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAgree(boolean z) {
        this.isAgree = !z;
        if (this.isAgree) {
            ToastUtils.showShort("直接扣款，不再提示(若要关闭请至设置关闭)");
        }
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivAgree)).setImageResource(this.isAgree ? C4417R.mipmap.common_rb_pre_red : C4417R.mipmap.common_rb_nor_gray);
    }

    public final void setPaymentListener(@Nullable PaymentListener paymentListener) {
        this.paymentListener = paymentListener;
    }
}
