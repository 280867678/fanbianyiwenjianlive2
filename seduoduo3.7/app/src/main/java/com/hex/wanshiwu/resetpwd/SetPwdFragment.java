package com.hex.wanshiwu.resetpwd;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.base.C4194L;
import com.hex.wanshiwu.base.ContainerBaseFragment;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitResultObserver;
import com.hex.wanshiwu.http.api.BDHttpApi;
import com.hex.wanshiwu.ui.CommonNavBar;
import com.hex.wanshiwu.v2.event.LoginSuccessEvent;
import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.password.model.ResetPasswordResponse;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.MD5;
import com.hex.wanshiwu.util.RouterUtil;
import com.hjq.toast.ToastUtils;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public class SetPwdFragment extends ContainerBaseFragment {
    public EditText reResetEdit;
    public Button resetBtn;
    public EditText resetEdit;

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ja */
    public void mo14760Ja() {
    }

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ma */
    public int mo14759Ma() {
        return R.layout.fragment_reset_pwd2;
    }

    @Override // com.hex.wanshiwu.base.ContainerBaseFragment
    /* renamed from: a */
    public void mo14758a(CommonNavBar commonNavBar) {
        commonNavBar.setTitle("重置登录密码");
        commonNavBar.setbg(R.color.dui_huan_top_bg);
        this.resetBtn.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.d.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetPwdFragment.this.m14756e(view);
            }
        });
    }

    /* renamed from: c */
    public final void m14757c(String str) {
        if (RouterUtil.f28741e == null) {
            ToastUtils.m8718a((CharSequence) "密码修改失败请稍后重试");
            return;
        }
        final Account c = AccountRepo.m9074b().m9072c();
        String str2 = AccountRepo.m9071c(c) ? c.password : "";
        final String a = MD5.m14692a(str);
        BDHttpApi.m14815a(new RetrofitResultObserver<ResetPasswordResponse>() { // from class: com.hex.wanshiwu.resetpwd.SetPwdFragment.1
            /* renamed from: a */
            public void mo9087b(ResetPasswordResponse resetPasswordResponse) {
                C4194L.m14954a("");
            }

            @Override // com.hex.wanshiwu.http.RetrofitResultObserver
            /* renamed from: a */
            public void mo9090a(int i, Result<ResetPasswordResponse> result) {
                super.mo9090a(i, result);
                if (result.f28653a.equals("200")) {
                    c.password = a;
                    AccountRepo.m9074b().m9073b(c);
                    SPRepo.m9034S().m9060D("");
                    EventBus.m420a().m418a(new LoginSuccessEvent());
                    ToastUtil.m8893a("密码修改成功");
                    SetPwdFragment.this.m38814Ca().finish();
                }
            }
        }, str2, a);
    }

    /* renamed from: e */
    public /* synthetic */ void m14756e(View view) {
        String obj = this.resetEdit.getText().toString();
        String obj2 = this.reResetEdit.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.resetEdit.requestFocus();
            com.hex.wanshiwu.util.ToastUtils.m14679a(this.resetEdit.getHint().toString());
        } else if (TextUtils.isEmpty(obj2)) {
            this.reResetEdit.requestFocus();
            com.hex.wanshiwu.util.ToastUtils.m14679a(this.reResetEdit.getHint().toString());
        } else if (!obj.equals(obj2)) {
            com.hex.wanshiwu.util.ToastUtils.m14680a((int) R.string.password_no_acc);
        } else {
            m14757c(obj);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
    }
}
