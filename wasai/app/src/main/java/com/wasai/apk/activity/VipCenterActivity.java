package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.support.p025v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.fragment.SVipFragment;
import com.wasai.apk.fragment.VipFragment;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.view.VipViewHolder;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;

/* loaded from: classes2.dex */
public class VipCenterActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected boolean isImmersionBarEnabled() {
        return true;
    }

    public static void start(Context context, boolean z) {
        Intent intent = new Intent(context, VipCenterActivity.class);
        intent.putExtra("svip", z);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_vip);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AppManager.m4489h().m4485l();
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        ViewPager viewPager = (ViewPager) findViewById(R.id.content_vp);
        TabPagerLayout tabPagerLayout = (TabPagerLayout) findViewById(R.id.vip_tab);
        tabPagerLayout.setGravity(17);
        VipViewHolder aVar = new VipViewHolder(tabPagerLayout);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aVar.f23486a.getLayoutParams();
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        marginLayoutParams.leftMargin = C6042e.m3875a(this, 90.0f);
        aVar.f23486a.setLayoutParams(marginLayoutParams);
        new TabFragmentAdapter(getSupportFragmentManager(), viewPager).m3439a(getIntent().getBooleanExtra("svip", false) ? 1 : 0, FragmentParamBuilder.m3451a().m3447a("普通VIP").m3448a(VipFragment.class).m3449a(new VipViewHolder(tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a("超级VIP").m3448a(SVipFragment.class).m3449a(aVar).m3445c());
        tabPagerLayout.m3461a(viewPager);
        if (!TextUtils.isEmpty(AppManager.m4489h().m4491f().headUrl)) {
            ImageLoadHelper.m4390c(this.mContext, AppManager.m4489h().m4491f().headUrl, (ImageView) findViewById(R.id.head_iv));
        }
    }

    @OnClick
    public void onClick() {
        finish();
    }
}
