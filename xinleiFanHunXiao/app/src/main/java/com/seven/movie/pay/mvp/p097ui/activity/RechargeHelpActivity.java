package com.seven.movie.pay.mvp.p097ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.C5080R;

@Route(path = RouterHub.PAY_HELP)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.RechargeHelpActivity */
/* loaded from: classes3.dex */
public class RechargeHelpActivity extends AppCompatActivity {
    @BindView(2131427954)
    StatusBar sbUserTitle;
    @BindView(2131428186)
    TextView tvName;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5080R.C5087layout.activity_pay_help);
        ButterKnife.bind(this);
        initTitle();
        TextView textView = this.tvName;
        textView.setText("请您不要接受他人以代充为借口向您索要账号密码的行为，任何情况不要将密码泄露给他人。" + SessionManager.getDefault().getSessionBrand().getName() + " VIP/代理员/代理员兑换码的APP充值入口，请不要相信通过其他渠道传达的代充行为，以避免因不被保护的充值行为给您造成资金损失！");
    }

    public void initTitle() {
        this.sbUserTitle.setWhiteToBlackImmersive(this);
        this.sbUserTitle.setTitleColor(C5080R.C5083color.text_title);
        this.sbUserTitle.setImageResId(C5080R.mipmap.common_nav_back_black);
        this.sbUserTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.-$$Lambda$RechargeHelpActivity$aDdxIq6E45DWB7-zBHzpTCdIRGc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RechargeHelpActivity.this.lambda$initTitle$0$RechargeHelpActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initTitle$0$RechargeHelpActivity(View view) {
        finish();
    }
}
