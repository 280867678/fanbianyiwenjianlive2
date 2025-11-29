package com.one.tomato.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_about)
/* loaded from: classes3.dex */
public class AboutActivity extends BaseActivity {
    @ViewInject(R.id.tv_offical)
    private TextView tv_offical;
    @ViewInject(R.id.tv_version)
    private TextView tv_version;

    public static void startActivity(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, AboutActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.about_app);
        TextView textView = this.tv_version;
        textView.setText(AppUtil.getString(R.string.about_app_version) + AppUtil.getVersionName());
        if ("A018".equals(BaseApplication.instance.getApkSortId())) {
            this.tv_offical.setVisibility(8);
        }
        TextView textView2 = this.tv_offical;
        textView2.setText(AppUtil.getString(R.string.common_offcial_url) + DomainServer.getInstance().getWebsiteUrl());
        this.tv_offical.setOnClickListener(new View.OnClickListener(this) { // from class: com.one.tomato.ui.setting.AboutActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AppUtil.startBrowseView(DomainServer.getInstance().getWebsiteUrl());
            }
        });
    }
}
