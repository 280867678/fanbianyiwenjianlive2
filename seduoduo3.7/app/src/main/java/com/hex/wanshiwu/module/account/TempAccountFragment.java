package com.hex.wanshiwu.module.account;

import android.widget.TextView;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.base.ContainerBaseFragment;
import com.hex.wanshiwu.ui.CommonNavBar;
import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.v2.repository.SPRepo;

/* loaded from: classes2.dex */
public class TempAccountFragment extends ContainerBaseFragment {
    public TextView accountUI;
    public TextView pwUI;

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ja */
    public void mo14760Ja() {
    }

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ma */
    public int mo14759Ma() {
        return R.layout.fragment_temp_account;
    }

    @Override // com.hex.wanshiwu.base.ContainerBaseFragment
    /* renamed from: a */
    public void mo14758a(CommonNavBar commonNavBar) {
        this.f28540ea.setbg(R.drawable.recharge_top);
        commonNavBar.setTitle(R.string.login_title);
        commonNavBar.setOnNavbarClickListener(new CommonNavBar.OnNavBarClicked() { // from class: com.hex.wanshiwu.module.account.TempAccountFragment.1
            @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
            /* renamed from: a */
            public void mo14731a() {
                TempAccountFragment.this.m38814Ca().finish();
            }

            @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
            /* renamed from: b */
            public void mo14730b() {
            }
        });
        Account c = AccountRepo.m9074b().m9072c();
        TextView textView = this.accountUI;
        textView.setText("账号:" + c.accountName);
        TextView textView2 = this.pwUI;
        textView2.setText("密码: " + SPRepo.m9034S().m9055G());
    }
}
