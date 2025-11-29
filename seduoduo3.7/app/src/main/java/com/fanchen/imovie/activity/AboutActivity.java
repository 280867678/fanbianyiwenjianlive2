package com.fanchen.imovie.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.base.BaseActivity;
import com.fanchen.imovie.base.BaseToolbarActivity;
import com.fanchen.imovie.util.AppUtil;
import com.fanchen.imovie.util.SystemUtil;

/* loaded from: classes.dex */
public class AboutActivity extends BaseToolbarActivity implements View.OnClickListener {
    public RelativeLayout mEmailRelativeLayout;
    public RelativeLayout mKfRelativeLayout;
    public RelativeLayout mMsRelativeLayout;
    public RelativeLayout mQQRelativeLayout;
    public TextView mVersionTextView;

    @Override // com.fanchen.imovie.base.BaseToolbarActivity, com.fanchen.imovie.base.BaseActivity
    /* renamed from: a */
    public void mo10678a(Bundle bundle, LayoutInflater layoutInflater) {
        super.mo10678a(bundle, layoutInflater);
        this.mVersionTextView.setText(String.format(getString(R.string.version_format), AppUtil.m31532c(this), Integer.valueOf(AppUtil.m31533b(this))));
    }

    @Override // com.fanchen.imovie.base.BaseActivity
    /* renamed from: g */
    public int mo10656g() {
        return R.layout.activity_about;
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity
    public String getActivityTitle() {
        return getString(R.string.about);
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity, com.fanchen.imovie.base.BaseActivity
    /* renamed from: j */
    public void mo31586j() {
        super.mo31586j();
        this.mMsRelativeLayout.setOnClickListener(this);
        this.mQQRelativeLayout.setOnClickListener(this);
        this.mKfRelativeLayout.setOnClickListener(this);
        this.mEmailRelativeLayout.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.rl_btn_emailadress /* 2131362445 */:
                try {
                    String charSequence = ((TextView) this.mEmailRelativeLayout.getChildAt(1)).getText().toString();
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("message/rfc822");
                    intent.putExtra("android.intent.extra.EMAIL", charSequence);
                    intent.putExtra("android.intent.extra.CC", charSequence);
                    intent.putExtra("android.intent.extra.SUBJECT", "这是邮件的主题部分");
                    intent.putExtra("android.intent.extra.TEXT", "这是邮件的正文部分");
                    startActivity(Intent.createChooser(intent, "请选择邮件类应用"));
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    showSnackbar(getString(R.string.activity_not_found));
                    return;
                }
            case R.id.rl_btn_phonenum /* 2131362446 */:
            case R.id.rl_btn_web /* 2131362448 */:
            default:
                return;
            case R.id.rl_btn_qqnum /* 2131362447 */:
                showToast("正在打开QQ...");
                SystemUtil.m31505a((BaseActivity) this, "mqqapi://card/show_pslcard?src_type=internal&version=1&uin=541361788&card_type=group&source=qrcode");
                return;
        }
    }
}
