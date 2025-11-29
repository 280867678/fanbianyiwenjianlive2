package com.one.tomato.p083ui.income;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p002v4.app.FragmentTransaction;
import com.one.tomato.base.BaseActivity;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_cash_list)
/* renamed from: com.one.tomato.ui.income.CashListActivity */
public class CashListActivity extends BaseActivity {
    public static void startActivity(Context context, int i) {
        Intent intent = new Intent();
        intent.setClass(context, CashListActivity.class);
        intent.putExtra("accountType", i);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.income_cash_recode_title);
        int intExtra = getIntent().getIntExtra("accountType", 0);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(R.id.frameLayout, CashListFragment.getInstance(intExtra));
        beginTransaction.commitAllowingStateLoss();
    }
}
