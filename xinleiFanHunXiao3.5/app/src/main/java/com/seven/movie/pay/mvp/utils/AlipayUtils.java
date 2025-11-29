package com.seven.movie.pay.mvp.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.C1050l;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public class AlipayUtils {
    private Activity mActivity;
    private Handler mHandler = new Handler() { // from class: com.seven.movie.pay.mvp.utils.AlipayUtils.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Map map = (Map) message.obj;
            String str = (String) map.get(C1050l.f661c);
            if (TextUtils.equals((String) map.get(C1050l.f659a), ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND)) {
                if (AlipayUtils.this.mPayResultListener != null) {
                    AlipayUtils.this.mPayResultListener.paySuccess();
                }
            } else if (AlipayUtils.this.mPayResultListener != null && !TextUtils.isEmpty(str)) {
                AlipayUtils.this.mPayResultListener.payFiled(str);
            }
        }
    };
    private PayResultListener mPayResultListener;

    /* loaded from: classes2.dex */
    public interface PayResultListener {
        void payFiled(String str);

        void paySuccess();
    }

    public AlipayUtils(Activity activity) {
        this.mActivity = activity;
    }

    public void setPayResultListener(PayResultListener payResultListener) {
        this.mPayResultListener = payResultListener;
    }

    public void aliPayMent(final String str) {
        new Thread(new Runnable() { // from class: com.seven.movie.pay.mvp.utils.-$$Lambda$AlipayUtils$e-SwRJzBBhSN2rn05OV76ONq_Ow
            @Override // java.lang.Runnable
            public final void run() {
                AlipayUtils.this.lambda$aliPayMent$0$AlipayUtils(str);
            }
        }).start();
    }

    public /* synthetic */ void lambda$aliPayMent$0$AlipayUtils(String str) {
        Map<String, String> payV2 = new PayTask(this.mActivity).payV2(StringUtils.emptyString(str), true);
        Message message = new Message();
        message.obj = payV2;
        this.mHandler.sendMessage(message);
    }

    public static boolean checkAliPayInstalled() {
        return new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startApp")).resolveActivity(AppManager.getAppManager().getTopActivity().getPackageManager()) != null;
    }
}
