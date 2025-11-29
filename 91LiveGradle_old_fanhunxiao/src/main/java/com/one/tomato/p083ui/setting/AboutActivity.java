package com.one.tomato.p083ui.setting;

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
/* renamed from: com.one.tomato.ui.setting.AboutActivity */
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

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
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
        this.tv_offical.setOnClickListener(new View.OnClickListener(this) {
            /* class com.one.tomato.p083ui.setting.AboutActivity.View$OnClickListenerC25881 */

            public void onClick(View view) {
                AppUtil.startBrowseView(DomainServer.getInstance().getWebsiteUrl());
            }
        });
    }
}
