package com.hex.wanshiwu.module.login;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.aiyouni.sdd67.R;
import com.awesomedialog.blennersilva.awesomedialoglibrary.AwesomeProgressDialog;
import com.fanchen.imovie.util.DeviceUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.entity.UserLogin;
import com.hex.specific.api.SpecificApi;
import com.hex.specific.config.SpecificConfig;
import com.hex.wanshiwu.base.ContainerActivityWithNavbar;
import com.hex.wanshiwu.base.ContainerBaseFragment;
import com.hex.wanshiwu.http.Result;
import com.hex.wanshiwu.http.RetrofitClient;
import com.hex.wanshiwu.ui.CommonNavBar;
import com.hex.wanshiwu.v2.event.LoginSuccessEvent;
import com.hex.wanshiwu.v2.fuck.Fuck;
import com.hex.wanshiwu.v2.model.account.Account;
import com.hex.wanshiwu.v2.p353na.NativeInvoker;
import com.hex.wanshiwu.v2.repository.AccountRepo;
import com.hex.wanshiwu.v2.repository.SPRepo;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.MD5;
import com.hex.wanshiwu.util.RouterUtil;
import com.hex.wanshiwu.util.ToastUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public class LoginFragment extends ContainerBaseFragment {
    public EditText accountEdit;
    public View btnRegister;

    /* renamed from: ka */
    public AwesomeProgressDialog f28667ka;
    public Button loginBtn;
    public EditText passwordEdit;

    /* renamed from: la */
    public Gson f28668la = new Gson();

    /* renamed from: ma */
    public CompositeDisposable f28669ma = new CompositeDisposable();

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ja */
    public void mo14760Ja() {
    }

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ma */
    public int mo14759Ma() {
        return R.layout.fragment_login;
    }

    /* renamed from: Oa */
    public final void m14805Oa() {
        this.f28667ka.m33244c();
    }

    /* renamed from: Pa */
    public final void m14804Pa() {
        this.f28667ka = new AwesomeProgressDialog(m38814Ca());
        this.f28667ka.m33245b("登录中").m33248a("请稍后").m33247a(false);
    }

    /* renamed from: Qa */
    public final void m14803Qa() {
        String obj = this.accountEdit.getText().toString();
        String obj2 = this.passwordEdit.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            this.accountEdit.requestFocus();
            ToastUtils.m14679a(this.accountEdit.getHint().toString());
        } else if (TextUtils.isEmpty(obj2)) {
            this.passwordEdit.requestFocus();
            ToastUtils.m14679a(this.passwordEdit.getHint().toString());
        } else {
            if (!SpecificConfig.f28516i) {
                obj = MD5.m14692a(obj);
            }
            m14800a(obj, MD5.m14692a(obj2), NativeInvoker.m14379a(), DeviceUtil.m31520e(this.f28537ba));
        }
    }

    /* renamed from: Ra */
    public final void m14802Ra() {
        this.f28667ka.m33242d();
    }

    /* renamed from: e */
    public /* synthetic */ void m14797e(View view) {
        ContainerActivityWithNavbar.startRegisterFragment(this.f28537ba);
        m38814Ca().finish();
    }

    /* renamed from: f */
    public /* synthetic */ void m14796f(View view) {
        m14803Qa();
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: ja */
    public void mo10742ja() {
        m14805Oa();
        super.mo10742ja();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        this.f28669ma.mo124a();
        super.mo9833la();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
    }

    /* renamed from: a */
    public void m14800a(final String str, final String str2, String str3, String str4) {
        m14802Ra();
        RetrofitClient.m14846a().m14827d(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(SpecificApi.m14987a(str, str2, str3, str4).toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.module.login.LoginFragment.1
            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                LoginFragment.this.m14805Oa();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NonNull Disposable disposable) {
                LoginFragment.this.f28669ma.mo5602b(disposable);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NonNull ResponseBody responseBody) {
                try {
                    Result result = (Result) LoginFragment.this.f28668la.m15431a(Fuck.m14508a(responseBody.m3104a()), new TypeToken<Result<UserLogin>>() { // from class: com.hex.wanshiwu.module.login.LoginFragment.1.1
                    }.getType());
                    if (Integer.valueOf(result.f28653a).intValue() == 200) {
                        Account account = new Account(str, str2, LoginFragment.this.accountEdit.getText().toString());
                        AccountRepo.m9074b().m9073b(account);
                        RouterUtil.f28741e = (UserLogin) result.f28655c;
                        RouterUtil.f28741e.username = account.accountName;
                        SPRepo.m9034S().m9012e(RouterUtil.f28741e.expired);
                        ToastUtil.m8893a("登录成功");
                        LoginFragment.this.f28537ba.finish();
                        EventBus.m420a().m418a(new LoginSuccessEvent());
                    } else {
                        ToastUtil.m8893a(result.f28654b);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                LoginFragment.this.m14805Oa();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NonNull Throwable th) {
                LoginFragment.this.m14805Oa();
            }
        });
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m14804Pa();
    }

    @Override // com.hex.wanshiwu.base.ContainerBaseFragment
    /* renamed from: a */
    public void mo14758a(CommonNavBar commonNavBar) {
        this.f28540ea.setbg(R.drawable.recharge_top);
        commonNavBar.setTitle(R.string.login_title);
        commonNavBar.setOnNavbarClickListener(new CommonNavBar.OnNavBarClicked() { // from class: com.hex.wanshiwu.module.login.LoginFragment.2
            @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
            /* renamed from: a */
            public void mo14731a() {
                LoginFragment.this.m38814Ca().finish();
            }

            @Override // com.hex.wanshiwu.p344ui.CommonNavBar.OnNavBarClicked
            /* renamed from: b */
            public void mo14730b() {
                ContainerActivityWithNavbar.startRegisterFragment(LoginFragment.this.f28537ba);
            }
        });
        this.btnRegister.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.c.b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.this.m14797e(view);
            }
        });
        this.loginBtn.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.c.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.this.m14796f(view);
            }
        });
    }
}
