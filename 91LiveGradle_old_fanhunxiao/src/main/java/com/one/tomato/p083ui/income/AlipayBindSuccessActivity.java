package com.one.tomato.p083ui.income;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.utils.recharge.AlipayUtils;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.Event;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_alipay_bind_success)
/* renamed from: com.one.tomato.ui.income.AlipayBindSuccessActivity */
public class AlipayBindSuccessActivity extends BaseActivity {
    private String alipayAccount;
    @ViewInject(R.id.tv_alipay_bind_account)
    private TextView tv_alipay_bind_account;

    public static void startActivity(Context context, String str) {
        Intent intent = new Intent();
        intent.putExtra("alipay_account", str);
        intent.setClass(context, AlipayBindSuccessActivity.class);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        init();
        fetchIntentArg();
    }

    private void init() {
        this.titleTV.setText(R.string.alipay_bind_title);
    }

    private void fetchIntentArg() {
        Intent intent = getIntent();
        if (intent != null && intent.getExtras().containsKey("alipay_account")) {
            this.alipayAccount = intent.getExtras().getString("alipay_account");
            setAlipayAccount(this.alipayAccount);
        }
    }

    private void setAlipayAccount(String str) {
        this.tv_alipay_bind_account.setText(AlipayUtils.getInstance().hideAlipayAccount(str));
    }

    @Event({R.id.tv_alipay_update})
    private void onClick(View view) {
        if (view.getId() == R.id.tv_alipay_update) {
            AlipayBindActivity.startActivity(this, true);
            finish();
        }
    }
}
