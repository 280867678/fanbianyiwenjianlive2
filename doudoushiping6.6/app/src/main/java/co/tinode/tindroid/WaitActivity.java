package co.tinode.tindroid;

import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.p022v7.widget.Toolbar;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.JCMyOrderData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

/* loaded from: classes2.dex */
public class WaitActivity extends JCCoreBasicActivity {

    /* renamed from: i */
    public static final String f3845i = "co.tinode.tindroid.WaitActivity";

    /* renamed from: a */
    public TextView f3846a;

    /* renamed from: b */
    public TextView f3847b;

    /* renamed from: c */
    public TextView f3848c;

    /* renamed from: d */
    public Button f3849d;

    /* renamed from: e */
    public CountDownTimer f3850e;

    /* renamed from: f */
    public Toolbar f3851f;

    /* renamed from: g */
    public boolean f3852g = false;

    /* renamed from: h */
    public ClipboardManager f3853h;

    /* renamed from: co.tinode.tindroid.WaitActivity$4 */
    /* loaded from: classes2.dex */
    public class C15384 extends RequestCallback {
        public C15384() {
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, final String str, ResponseBean responseBean) {
            Log.e(WaitActivity.f3845i, "取消订单排队失败");
            WaitActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.WaitActivity.4.2
                @Override // java.lang.Runnable
                public void run() {
                    WaitActivity.this.hideWwatDialog();
                    JCCoreApplication.showJcToast(str);
                    WaitActivity.this.f3849d.setEnabled(true);
                }
            });
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            WaitActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.WaitActivity.4.1
                @Override // java.lang.Runnable
                public void run() {
                    WaitActivity.this.hideWwatDialog();
                    WaitActivity.this.m68519b();
                    JCUIInterface.getInstance().stopJCWait();
                    WaitActivity.this.m68520a();
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public class HrefClickSpan extends ClickableSpan {
        public String href;

        public HrefClickSpan(String str) {
            this.href = "";
            this.href = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            WaitActivity.this.f3853h.setText(this.href);
            JCCoreApplication.showJcToast("复制成功");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
        }
    }

    /* renamed from: a */
    public void m68520a() {
        super.finish();
    }

    /* renamed from: b */
    public void m68519b() {
        CountDownTimer countDownTimer = this.f3850e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f3850e = null;
        }
    }

    /* renamed from: c */
    public void m68518c() {
        if (JCUIInterface.getInstance().getJcMyOrderData() == null) {
            super.finish();
        } else if (!isFinishing() && !isDestroyed()) {
            TextView textView = this.f3846a;
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append(JCUIInterface.getInstance().getJcMyOrderData().getWaitingCount() > 0 ? JCUIInterface.getInstance().getJcMyOrderData().getWaitingCount() : 1);
            textView.setText(sb.toString());
            this.f3849d.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.WaitActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    WaitActivity waitActivity = WaitActivity.this;
                    waitActivity.f3849d.setEnabled(false);
                    waitActivity.showWaitDialog();
                    JCCoreHttpInterface.getInstance().orderCancelQueue(new C15384());
                }
            });
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.f3852g) {
            super.finish();
        } else if (JCCoreInterface.getInstance().getJcCoreUserData().getOrderQueueWay() == 1) {
            DialogUtil.showCancleWaitDialog(this, new DialogInterface.OnClickListener() { // from class: co.tinode.tindroid.WaitActivity.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    WaitActivity waitActivity = WaitActivity.this;
                    waitActivity.f3849d.setEnabled(false);
                    waitActivity.showWaitDialog();
                    JCCoreHttpInterface.getInstance().orderCancelQueue(new C15384());
                }
            });
        } else {
            super.finish();
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ForegroundColorSpan[] foregroundColorSpanArr;
        UnderlineSpan underlineSpan;
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        this.f3853h = (ClipboardManager) getSystemService("clipboard");
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_wait);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3851f = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("排队中");
        this.f3846a = (TextView) findViewById(C1528R.C1531id.tv_queueNo);
        this.f3849d = (Button) findViewById(C1528R.C1531id.tv_cancle);
        this.f3847b = (TextView) findViewById(C1528R.C1531id.tv_fangpian_title_tips);
        this.f3848c = (TextView) findViewById(C1528R.C1531id.tv_fangpian_tips);
        String orderQueueTitle = JCCoreInterface.getInstance().getJcCoreUserData().getOrderQueueTitle();
        TextView textView = this.f3847b;
        if (JCCoreHttpInterface.isNull(orderQueueTitle)) {
            orderQueueTitle = "防骗小提示";
        }
        textView.setText(orderQueueTitle);
        String orderQueueMessage = JCCoreInterface.getInstance().getJcCoreUserData().getOrderQueueMessage();
        if (JCCoreHttpInterface.isNull(orderQueueMessage)) {
            orderQueueMessage = "敬告各位用户，充值时认准官方app内部充值渠道 ，任何代充，私下转账，让您提供登陆账号密码的行为均为欺诈行为！禁止任何代充，私下转账。让您提供登陆账号密码的行为。";
        }
        this.f3848c.setText(Html.fromHtml(orderQueueMessage));
        this.f3848c.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = this.f3848c.getText();
        if (text instanceof Spannable) {
            int length = text.length();
            Spannable spannable = (Spannable) this.f3848c.getText();
            URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, length, URLSpan.class);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            spannableStringBuilder.clearSpans();
            for (URLSpan uRLSpan : uRLSpanArr) {
                String url = uRLSpan.getURL();
                if (url == null || !url.startsWith("copy://")) {
                    spannableStringBuilder.setSpan(new URLSpan(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                    underlineSpan = new UnderlineSpan();
                } else {
                    spannableStringBuilder.setSpan(new HrefClickSpan(url.substring(7, url.length())), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                    underlineSpan = new UnderlineSpan();
                }
                spannableStringBuilder.setSpan(underlineSpan, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 33);
                this.f3848c.setText(spannableStringBuilder);
            }
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannable.getSpans(0, length, ForegroundColorSpan.class)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpan.getForegroundColor()), spannable.getSpanStart(foregroundColorSpan), spannable.getSpanEnd(foregroundColorSpan), 33);
                this.f3848c.setText(spannableStringBuilder);
            }
        }
        if (Build.VERSION.SDK_INT < 21) {
            this.f3849d.setBackgroundResource(JCUITemplateUtil.getInstance().getThemeButtonBg());
            ViewGroup.LayoutParams layoutParams = this.f3849d.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) JCUtil.dp2px(this, 44.0f);
            }
        }
        m68518c();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m68519b();
        Cache.getTinode().setListener(null);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f3850e != null) {
            m68519b();
        }
        CountDownTimer countDownTimer = new CountDownTimer(604800000L, 8000L) { // from class: co.tinode.tindroid.WaitActivity.3
            @Override // android.os.CountDownTimer
            public void onFinish() {
                WaitActivity.this.f3850e = null;
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                final WaitActivity waitActivity = WaitActivity.this;
                if (waitActivity == null) {
                    throw null;
                } else if (JCUIInterface.getInstance().getJcMyOrderData() == null) {
                    waitActivity.finish();
                } else {
                    JCCoreHttpInterface.getInstance().orderAdd(JCUIInterface.getInstance().getJcMyOrderData().getSkuId(), JCUIInterface.getInstance().getJcMyOrderData().getAmount(), JCUIInterface.getInstance().getJcMyOrderData().getBuyNum(), new RequestCallback() { // from class: co.tinode.tindroid.WaitActivity.5
                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onFailure(final int i, final String str, ResponseBean responseBean) {
                            String str2 = WaitActivity.f3845i;
                            Log.e(str2, "下单失败" + i + str);
                            WaitActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.WaitActivity.5.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    WaitActivity.this.hideWwatDialog();
                                    int i2 = i;
                                    if (100501 == i2 || 100408 == i2) {
                                        WaitActivity.this.m68519b();
                                        JCUIInterface.getInstance().stopJCWait();
                                        WaitActivity.this.f3852g = true;
                                        return;
                                    }
                                    JCCoreApplication.showJcToast(str);
                                }
                            });
                        }

                        @Override // co.tinode.tinodesdk.http.RequestCallback
                        public void onSuccess(final ResponseBean responseBean) {
                            WaitActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.WaitActivity.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    JCMyOrderData jCMyOrderData = (JCMyOrderData) new Gson().fromJson(responseBean.getData(), new TypeToken<JCMyOrderData>() { // from class: co.tinode.tindroid.WaitActivity.5.1.1
                                    }.getType());
                                    if (jCMyOrderData.getResultStatus() == 0) {
                                        WaitActivity.this.m68519b();
                                        JCUIInterface.getInstance().stopJCWait();
                                        JCUIInterface.getInstance().startJCMsgActivity(WaitActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                                        JCUIInterface.getInstance().loadOrders();
                                    } else if (jCMyOrderData.getResultStatus() == 1 || jCMyOrderData.getResultStatus() == 3) {
                                        if (JCUIInterface.getInstance().getJcMyOrderData() != null) {
                                            JCUIInterface.getInstance().getJcMyOrderData().setWaitingCount(jCMyOrderData.getWaitingCount());
                                        }
                                        WaitActivity.this.m68518c();
                                        return;
                                    } else if (jCMyOrderData.getResultStatus() == 2) {
                                        WaitActivity.this.m68519b();
                                        JCUIInterface.getInstance().stopJCWait();
                                        JCUIInterface.getInstance().startJCMsgActivity(WaitActivity.this, jCMyOrderData.getAgentTinodeIdEncode(), jCMyOrderData.getId(), jCMyOrderData.getOrderType());
                                    } else {
                                        JCCoreApplication.showJcToast("下单失败");
                                        return;
                                    }
                                    JCUIInterface.getInstance().setHasCreateOrder(true);
                                    WaitActivity.this.m68520a();
                                }
                            });
                        }
                    });
                }
            }
        };
        this.f3850e = countDownTimer;
        countDownTimer.start();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
