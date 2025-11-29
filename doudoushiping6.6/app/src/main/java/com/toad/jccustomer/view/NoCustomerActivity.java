package com.toad.jccustomer.view;

import android.content.ClipboardManager;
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
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;

/* loaded from: classes5.dex */
public class NoCustomerActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    public TextView f48844a;

    /* renamed from: b */
    public TextView f48845b;

    /* renamed from: c */
    public Toolbar f48846c;

    /* renamed from: d */
    public Button f48847d;

    /* renamed from: e */
    public ClipboardManager f48848e;

    /* loaded from: classes5.dex */
    public class HrefClickSpan extends ClickableSpan {
        public String href;

        public HrefClickSpan(String str) {
            this.href = "";
            this.href = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            NoCustomerActivity.this.f48848e.setText(this.href);
            JCCoreApplication.showJcToast("复制成功");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setUnderlineText(true);
            super.updateDrawState(textPaint);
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
        setContentView(C14030R.C14034layout.jccustomer_activity_nocustomer);
        this.f48848e = (ClipboardManager) getSystemService("clipboard");
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48846c = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48846c.setTitle("暂无客服值班");
        this.f48847d = (Button) findViewById(C14030R.C14033id.tv_feedback);
        this.f48844a = (TextView) findViewById(C14030R.C14033id.tv_tip);
        StringBuilder sb = new StringBuilder();
        sb.append("抱歉，当前没有客服值班\n客服值班时间：");
        sb.append(JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcAppLoginData().getCustomerWorkTime()) ? "9：00至21：00" : JCCoreInterface.getInstance().getJcAppLoginData().getCustomerWorkTime());
        sb.append("\n您也先可以反馈问题给客服，客服当值后会联系您处理");
        this.f48844a.setText("" + sb.toString());
        this.f48847d.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.NoCustomerActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCCustomerInterface.getInstance().startFeedbackActivity(NoCustomerActivity.this);
            }
        });
        this.f48845b = (TextView) findViewById(C14030R.C14033id.tv_queueMessage);
        String queueMessage = JCCoreInterface.getInstance().getJcCoreUserData().getQueueMessage();
        if (JCCoreHttpInterface.isNull(queueMessage)) {
            this.f48845b.setVisibility(8);
            return;
        }
        this.f48845b.setVisibility(0);
        this.f48845b.setText(Html.fromHtml(queueMessage));
        this.f48845b.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence text = this.f48845b.getText();
        if (text instanceof Spannable) {
            int length = text.length();
            Spannable spannable = (Spannable) this.f48845b.getText();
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
                this.f48845b.setText(spannableStringBuilder);
            }
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannable.getSpans(0, length, ForegroundColorSpan.class)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(foregroundColorSpan.getForegroundColor()), spannable.getSpanStart(foregroundColorSpan), spannable.getSpanEnd(foregroundColorSpan), 33);
                this.f48845b.setText(spannableStringBuilder);
            }
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
