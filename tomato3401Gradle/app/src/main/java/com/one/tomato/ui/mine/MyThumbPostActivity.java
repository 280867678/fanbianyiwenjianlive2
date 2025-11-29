package com.one.tomato.ui.mine;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import com.broccoli.bh.R;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.mvp.ui.post.view.MyHomePagePostFragment;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_thumb_post)
/* loaded from: classes3.dex */
public class MyThumbPostActivity extends BaseActivity {
    public static void startActivity(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, MyThumbPostActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.my_thumb_post_list);
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.add(R.id.framelayout, MyHomePagePostFragment.Companion.getInstance(-1, "thumb", true));
        beginTransaction.commit();
    }
}
