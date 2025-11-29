package com.toad.jcchat.view;

import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.SPUtils;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.LoadingDialog;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.widgets.DialogC13974a;

/* loaded from: classes5.dex */
public class CacheSetActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    Toolbar f47683a;

    /* renamed from: b */
    RelativeLayout f47684b;

    /* renamed from: c */
    RelativeLayout f47685c;

    /* renamed from: d */
    TextView f47686d;

    /* renamed from: e */
    TextView f47687e;

    /* renamed from: f */
    DialogC13974a f47688f;

    /* renamed from: a */
    public void m25771a() {
        TextView textView;
        String str;
        int intValue = ((Integer) SPUtils.getData("set_image_load_type", 0)).intValue();
        if (intValue == 1) {
            textView = this.f47686d;
            str = "移动流量";
        } else if (intValue == 2) {
            textView = this.f47686d;
            str = "Wi-Fi+移动流量";
        } else {
            textView = this.f47686d;
            str = "Wi-Fi";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_cacheset);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47683a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("缓存设置");
        this.f47684b = (RelativeLayout) findViewById(C13465R.C13468id.layout_imageLoadType);
        this.f47685c = (RelativeLayout) findViewById(C13465R.C13468id.layout_cacheClean);
        this.f47686d = (TextView) findViewById(C13465R.C13468id.tv_imageLoadType);
        TextView textView = (TextView) findViewById(C13465R.C13468id.tv_cacheClean);
        this.f47687e = textView;
        try {
            textView.setText("" + JCUtil.getTotalCacheSize(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f47684b.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.CacheSetActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CacheSetActivity cacheSetActivity = CacheSetActivity.this;
                cacheSetActivity.f47688f = new DialogC13974a(cacheSetActivity, new DialogC13974a.AbstractC13978a() { // from class: com.toad.jcchat.view.CacheSetActivity.1.1
                    @Override // com.toad.jcchat.widgets.DialogC13974a.AbstractC13978a
                    /* renamed from: a */
                    public void mo25528a(int i) {
                        SPUtils.putData("set_image_load_type", Integer.valueOf(i));
                        CacheSetActivity.this.m25771a();
                    }
                });
                CacheSetActivity.this.f47688f.m25529a();
            }
        });
        this.f47685c.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.CacheSetActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CacheSetActivity.this.showLoadingDialog(LoadingDialog.LoadingType.loading, "清除中…");
                JCUtil.clearAllCache(CacheSetActivity.this);
                new Handler().postDelayed(new Runnable() { // from class: com.toad.jcchat.view.CacheSetActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CacheSetActivity.this.showLoadingDialog(LoadingDialog.LoadingType.success, "清除完成!");
                        try {
                            TextView textView2 = CacheSetActivity.this.f47687e;
                            textView2.setText("" + JCUtil.getTotalCacheSize(CacheSetActivity.this));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }, 1000L);
            }
        });
        m25771a();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
