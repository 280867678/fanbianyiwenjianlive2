package com.one.tomato.p083ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p002v4.app.FragmentTransaction;
import android.view.View;
import com.one.tomato.base.BaseActivity;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_my_share)
/* renamed from: com.one.tomato.ui.mine.MyShareActivity */
public class MyShareActivity extends BaseActivity {
    private MyShareFragment myShareFragment;

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, MyShareActivity.class));
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.my_spread_title);
        this.rightTV.setVisibility(0);
        this.rightTV.setText(R.string.my_spread_sub_title);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        this.myShareFragment = new MyShareFragment();
        beginTransaction.add(R.id.framelayout, this.myShareFragment);
        beginTransaction.commitAllowingStateLoss();
        this.rightTV.setOnClickListener(new View.OnClickListener() {
            /* class com.one.tomato.p083ui.mine.MyShareActivity.View$OnClickListenerC25791 */

            public void onClick(View view) {
                MyShareListActivity.startActivity(((BaseActivity) MyShareActivity.this).mContext);
            }
        });
    }
}
