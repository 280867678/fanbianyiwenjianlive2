package com.one.tomato.utils;

import android.content.Context;
import android.support.p002v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import com.one.tomato.utils.post.VideoPlayCountUtils;
import com.totfq.liverr.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* compiled from: PostUtils.kt */
public final class PostUtils$showImageNeedPayDialog$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ String $articleId;
    final /* synthetic */ Functions $cancleCallBack;
    final /* synthetic */ Functions $confimCallBack;
    final /* synthetic */ Context $mContext;
    final /* synthetic */ String $needPay;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PostUtils$showImageNeedPayDialog$1(Context context, Functions function0, String str, String str2, Functions function02) {
        super(1);
        this.$mContext = context;
        this.$cancleCallBack = function0;
        this.$articleId = str;
        this.$needPay = str2;
        this.$confimCallBack = function02;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(final String str) {
        Intrinsics.checkParameterIsNotNull(str, "tomatoBalance");
        final CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.$mContext, false);
        customAlertDialog.setCancleButtonBackgroundDrable(ContextCompat.getDrawable(this.$mContext, R.drawable.common_shape_solid_corner5_disable));
        customAlertDialog.setConfirmButtonBackgroundDrable(ContextCompat.getDrawable(this.$mContext, R.drawable.common_shape_solid_corner5_coloraccent80));
        customAlertDialog.setConfirmButtonTextColor(R.color.white);
        customAlertDialog.setCancelButtonTextColor(R.color.white);
        customAlertDialog.setCancelButton(AppUtil.getString(R.string.post_need_pay_cancle), new View.OnClickListener(this) {
            /* class com.one.tomato.utils.PostUtils$showImageNeedPayDialog$1.View$OnClickListenerC26601 */
            final /* synthetic */ PostUtils$showImageNeedPayDialog$1 this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                customAlertDialog.cancel();
                this.this$0.$cancleCallBack.invoke();
            }
        });
        customAlertDialog.setConfirmButton(AppUtil.getString(R.string.post_need_pay_confim), new View.OnClickListener(this) {
            /* class com.one.tomato.utils.PostUtils$showImageNeedPayDialog$1.View$OnClickListenerC26612 */
            final /* synthetic */ PostUtils$showImageNeedPayDialog$1 this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                if (!TextUtils.isEmpty(this.this$0.$articleId)) {
                    PostRewardPayUtils postRewardPayUtils = PostRewardPayUtils.INSTANCE;
                    String str = this.this$0.$articleId;
                    if (str == null) {
                        Intrinsics.throwNpe();
                        throw null;
                    } else if (postRewardPayUtils.isAreadlyPay(Integer.parseInt(str))) {
                        ToastUtil.showCenterToast(AppUtil.getString(R.string.post_isareadly_pay));
                        customAlertDialog.dismiss();
                    } else {
                        double parseDouble = Double.parseDouble(str);
                        String str2 = this.this$0.$needPay;
                        if (parseDouble < (str2 != null ? Double.parseDouble(str2) : 0.0d)) {
                            RechargeActivity.Companion.startActivity(this.this$0.$mContext);
                            return;
                        }
                        RelativeLayout relate_post_need_pay = customAlertDialog.getRelate_post_need_pay();
                        Intrinsics.checkExpressionValueIsNotNull(relate_post_need_pay, "relatePostNeedPay");
                        relate_post_need_pay.setBackground(ContextCompat.getDrawable(this.this$0.$mContext, R.drawable.common_shape_solid_corner5_coloraccent80));
                        TextView tv_post_currency_play = customAlertDialog.getTv_post_currency_play();
                        customAlertDialog.setLoadingVisiby(true);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
                        linkedHashMap.put("articleId", this.this$0.$articleId);
                        linkedHashMap.put("money", this.this$0.$needPay);
                        VideoPlayCountUtils.getInstance().postRewardPay(this.this$0.$mContext, linkedHashMap, new C2658xabf88be5(tv_post_currency_play, this), new C2659xabf88be6(this));
                    }
                }
            }
        });
        customAlertDialog.setTitle(AppUtil.getString(R.string.post_need_pay_title));
        customAlertDialog.setTitleLineVisible(false);
        customAlertDialog.setTitleBackgroundDrawable(ContextCompat.getDrawable(this.$mContext, R.drawable.common_shape_solid_corner12_white));
        customAlertDialog.setBottomHorizontalLineVisible(false);
        customAlertDialog.setBottomVerticalLineVisible(false);
        String string = AppUtil.getString(R.string.post_need_pay_messge);
        Intrinsics.checkExpressionValueIsNotNull(string, "string");
        Object[] objArr = {FormatUtil.formatTomato2RMB(this.$needPay), FormatUtil.formatTomato2RMB(str)};
        String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(this, *args)");
        customAlertDialog.setMessage(format);
        if (RexUtils.isNumber(this.$needPay)) {
            String str2 = this.$needPay;
            if (str2 != null) {
                if (Double.parseDouble(str) < Double.parseDouble(str2)) {
                    String string2 = AppUtil.getString(R.string.post_video_consume_tip7);
                    TextView confirmButton = customAlertDialog.getConfirmButton();
                    if (confirmButton != null) {
                        confirmButton.setText(string2);
                    }
                }
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        customAlertDialog.show();
    }
}
