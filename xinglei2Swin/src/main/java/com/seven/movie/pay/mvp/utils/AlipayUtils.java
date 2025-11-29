package com.seven.movie.pay.mvp.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.l;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;

public class AlipayUtils {
    private Activity mActivity;
    private Handler mHandler = new Handler() {
        public void handleMessage(Message message) {
            Map map = (Map) message.obj;
            String str = (String) map.get(l.c);
            if (TextUtils.equals((String) map.get(l.a), ConstantUtils.DEFAULT_GIFT_INTERVAL_MILLISECOND) != null) {
                if (AlipayUtils.this.mPayResultListener != null) {
                    AlipayUtils.this.mPayResultListener.paySuccess();
                }
            } else if (AlipayUtils.this.mPayResultListener != null && TextUtils.isEmpty(str) == null) {
                AlipayUtils.this.mPayResultListener.payFiled(str);
            }
        }
    };
    private PayResultListener mPayResultListener;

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

    public void aliPayMent(String str) {
        new Thread(new -$$Lambda$AlipayUtils$e-SwRJzBBhSN2rn05OV76ONq_Ow(this, str)).start();
    }

    public /* synthetic */ void lambda$aliPayMent$0$AlipayUtils(String str) {
        str = new PayTask(this.mActivity).payV2(StringUtils.emptyString(str), true);
        Message message = new Message();
        message.obj = str;
        this.mHandler.sendMessage(message);
    }

    public static boolean checkAliPayInstalled() {
        return new Intent("android.intent.action.VIEW", Uri.parse("alipays://platformapi/startApp")).resolveActivity(AppManager.getAppManager().getTopActivity().getPackageManager()) != null;
    }
}
