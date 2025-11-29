package com.toad.jccustomer.view;

import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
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
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.HelpCenterPresenterImpl;
import com.toad.jccustomer.widgets.JCCustomerDialog;
import p477jc.customer.p481c.AbstractC18837h;
import p477jc.customer.p482d.AbstractC18852j;

/* loaded from: classes5.dex */
public class WaitActivity extends JCCoreBasicActivity implements JCCustomerInterface.WaitCallBackListener, AbstractC18852j {

    /* renamed from: a */
    public TextView f48884a;

    /* renamed from: b */
    public AbstractC18837h f48885b;

    /* renamed from: c */
    public Toolbar f48886c;

    /* renamed from: d */
    public Button f48887d;

    /* renamed from: e */
    public TextView f48888e;

    /* renamed from: f */
    public ClipboardManager f48889f;

    /* renamed from: com.toad.jccustomer.view.WaitActivity$4 */
    /* loaded from: classes5.dex */
    public class RunnableC143044 implements Runnable {
        public RunnableC143044() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WaitActivity.this.f48884a.setText("1");
        }
    }

    /* loaded from: classes5.dex */
    public class HrefClickSpan extends ClickableSpan {
        public String href;

        public HrefClickSpan(String str) {
            this.href = "";
            this.href = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            WaitActivity.this.f48889f.setText(this.href);
            JCCoreApplication.showJcToast("复制成功");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(true);
            super.updateDrawState(textPaint);
        }
    }

    /* renamed from: a */
    public void m25289a() {
        super.finish();
    }

    /* renamed from: b */
    public void m25288b() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.WaitActivity.6
            @Override // java.lang.Runnable
            public void run() {
                WaitActivity.this.hideWwatDialog();
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        if (JCCoreInterface.getInstance().getJcCoreUserData().getWorkOrderQueueWay() == 1) {
            JCCustomerDialog.showCancleWaitDialog(this, new DialogInterface.OnClickListener() { // from class: com.toad.jccustomer.view.WaitActivity.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ((HelpCenterPresenterImpl) WaitActivity.this.f48885b).m25362a();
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
        this.f48889f = (ClipboardManager) getSystemService("clipboard");
        setContentView(C14030R.C14034layout.jccustomer_activity_wait);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48886c = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48886c.setTitle("排队中");
        this.f48884a = (TextView) findViewById(C14030R.C14033id.tv_queueNo);
        Button button = (Button) findViewById(C14030R.C14033id.tv_feedback);
        this.f48887d = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.WaitActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WaitActivity waitActivity = WaitActivity.this;
                if (waitActivity != null) {
                    JCCustomerInterface.getInstance().startFeedbackActivity(waitActivity);
                    return;
                }
                throw null;
            }
        });
        if (Build.VERSION.SDK_INT < 21) {
            this.f48887d.setBackgroundResource(C14030R.C14032drawable.jccustomer_button_yellow);
            ViewGroup.LayoutParams layoutParams = this.f48887d.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) JCUtil.dp2px(this, 44.0f);
            }
        }
        this.f48885b = new HelpCenterPresenterImpl(this);
        JCCustomerInterface.getInstance().setWaitCallBackListener(this);
        this.f48888e = (TextView) findViewById(C14030R.C14033id.tv_queueMessage);
        String queueMessage = JCCoreInterface.getInstance().getJcCoreUserData().getQueueMessage();
        if (JCCoreHttpInterface.isNull(queueMessage)) {
            this.f48888e.setVisibility(8);
            return;
        }
        this.f48888e.setVisibility(0);
        this.f48888e.setText(Html.fromHtml(queueMessage));
        this.f48888e.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = this.f48888e.getText();
        if (text instanceof Spannable) {
            int length = text.length();
            Spannable spannable = (Spannable) this.f48888e.getText();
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
                this.f48888e.setText(spannableStringBuilder);
            }
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannable.getSpans(0, length, ForegroundColorSpan.class)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpan.getForegroundColor()), spannable.getSpanStart(foregroundColorSpan), spannable.getSpanEnd(foregroundColorSpan), 33);
                this.f48888e.setText(spannableStringBuilder);
            }
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        if (JCCoreInterface.getInstance().getJcCoreUserData().getWorkOrderQueueWay() != 1) {
            menuInflater.inflate(C14030R.C14035menu.jccustomer_menu_cancle, menu);
            menu.findItem(C14030R.C14033id.id_menu_cancle).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jccustomer.view.WaitActivity.2
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    JCCustomerDialog.showDialog(WaitActivity.this, null, "确定取消排队吗？", "取消", "确定", null, new DialogInterface.OnClickListener() { // from class: com.toad.jccustomer.view.WaitActivity.2.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            ((HelpCenterPresenterImpl) WaitActivity.this.f48885b).m25362a();
                        }
                    });
                    return false;
                }
            });
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        JCCustomerInterface.getInstance().removeWaitCallBackListener(this);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override // com.toad.jccustomer.JCCustomerInterface.WaitCallBackListener
    public void waitCallBack(final OrderWorkBean orderWorkBean) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.WaitActivity.7
            @Override // java.lang.Runnable
            public void run() {
                String str;
                TextView textView = WaitActivity.this.f48884a;
                StringBuilder sb = new StringBuilder();
                sb.append("当前排队人数: ");
                if (orderWorkBean.getWaitingCount() > 0) {
                    str = "" + orderWorkBean.getWaitingCount();
                } else {
                    str = "1";
                }
                sb.append(str);
                textView.setText(sb.toString());
            }
        });
    }

    @Override // com.toad.jccustomer.JCCustomerInterface.WaitCallBackListener
    public void waitNoCustomer() {
        startActivity(new Intent(this, NoCustomerActivity.class));
        super.finish();
    }

    @Override // com.toad.jccustomer.JCCustomerInterface.WaitCallBackListener
    public void waitQueueOver(OrderWorkBean orderWorkBean) {
        AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
        JCCustomerInterface.getInstance().startJCCustomerActivity(this, orderWorkBean.getId());
        super.finish();
    }
}
