package com.hex.wanshiwu.module.register;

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
import com.hex.entity.UserReg;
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
public class RegisterFragment extends ContainerBaseFragment {
    public Button btnlogin;

    /* renamed from: ka */
    public AwesomeProgressDialog f28673ka;
    public EditText login_account;
    public Button registerBtn;
    public EditText reset_password;
    public EditText reset_password_again;

    /* renamed from: la */
    public Gson f28674la = new Gson();

    /* renamed from: ma */
    public CompositeDisposable f28675ma = new CompositeDisposable();

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ja */
    public void mo14760Ja() {
    }

    @Override // com.hex.wanshiwu.base.BaseFragment
    /* renamed from: Ma */
    public int mo14759Ma() {
        return R.layout.fragment_register2;
    }

    /* renamed from: Oa */
    public final void m14794Oa() {
        String obj = this.login_account.getText().toString();
        String obj2 = this.reset_password.getText().toString();
        String obj3 = this.reset_password_again.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m14679a("请输入账号");
        } else if (obj.toString().length() < 6) {
            ToastUtils.m14679a("账号长度必须6位以上");
        } else if (TextUtils.isEmpty(obj2)) {
            ToastUtils.m14679a("请输入密码");
        } else if (obj2.length() < 6) {
            ToastUtils.m14679a("密码长度必须6位以上");
        } else if (TextUtils.isEmpty(obj3)) {
            ToastUtils.m14679a(" 请输入密码");
        } else if (!obj2.equals(obj3)) {
            ToastUtils.m14679a(" 两次密码输入不一致");
        } else if (obj2.length() < 6) {
            ToastUtils.m14679a("密码长度需要6为以上");
        } else {
            if (!SpecificConfig.f28516i) {
                obj = MD5.m14692a(obj);
            }
            m14789a(obj, MD5.m14692a(obj2), NativeInvoker.m14379a(), DeviceUtil.m31520e(this.f28537ba));
        }
    }

    /* renamed from: Pa */
    public final void m14793Pa() {
        this.f28673ka.m33244c();
    }

    /* renamed from: Qa */
    public final void m14792Qa() {
        this.f28673ka = new AwesomeProgressDialog(m38814Ca());
        this.f28673ka.m33245b("注册中").m33248a("请稍后").m33247a(false);
    }

    /* renamed from: Ra */
    public final void m14791Ra() {
        this.f28673ka.m33242d();
    }

    /* renamed from: e */
    public /* synthetic */ void m14785e(View view) {
        m14794Oa();
    }

    /* renamed from: f */
    public /* synthetic */ void m14784f(View view) {
        ContainerActivityWithNavbar.startLoginFragment(this.f28537ba);
        m38814Ca().finish();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: la */
    public void mo9833la() {
        this.f28675ma.mo124a();
        super.mo9833la();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: oa */
    public void mo360oa() {
        super.mo360oa();
    }

    /* renamed from: a */
    public void m14789a(final String str, final String str2, String str3, String str4) {
        m14791Ra();
        RetrofitClient.m14846a().m14820h(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(SpecificApi.m14986b(str, str2, str3, str4).toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.module.register.RegisterFragment.1
            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NonNull Disposable disposable) {
                RegisterFragment.this.f28675ma.mo5602b(disposable);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NonNull ResponseBody responseBody) {
                try {
                    Result result = (Result) RegisterFragment.this.f28674la.m15431a(Fuck.m14508a(responseBody.m3104a()), new TypeToken<Result<UserReg>>() { // from class: com.hex.wanshiwu.module.register.RegisterFragment.1.1
                    }.getType());
                    if (Integer.valueOf(result.f28653a).intValue() == 200) {
                        RegisterFragment.this.m14788a(str, str2, NativeInvoker.m14379a(), DeviceUtil.m31520e(RegisterFragment.this.f28537ba), RegisterFragment.this.login_account.getText().toString());
                    } else {
                        RegisterFragment.this.m14793Pa();
                        ToastUtil.m8893a(result.f28654b);
                    }
                } catch (IOException e) {
                    RegisterFragment.this.m14793Pa();
                    e.printStackTrace();
                }
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NonNull Throwable th) {
                RegisterFragment.this.m14793Pa();
            }
        });
    }

    @Override // com.hex.wanshiwu.base.BaseFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        m14792Qa();
    }

    /* renamed from: a */
    public void m14788a(final String str, final String str2, String str3, String str4, final String str5) {
        RetrofitClient.m14846a().m14827d(NativeInvoker.m14375b(), RequestBody.m3142a(MediaType.m3229b("application/octet-stream"), NativeInvoker.m14378a(SpecificApi.m14987a(str, str2, str3, str4).toString()))).m5688b(Schedulers.m4529b()).m5703a(AndroidSchedulers.m5648a()).mo4970a(new Observer<ResponseBody>() { // from class: com.hex.wanshiwu.module.register.RegisterFragment.2
            @Override // io.reactivex.Observer
            /* renamed from: c */
            public void mo115c() {
                RegisterFragment.this.m14793Pa();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo119a(@NonNull Disposable disposable) {
                RegisterFragment.this.f28675ma.mo5602b(disposable);
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo118a(@NonNull ResponseBody responseBody) {
                try {
                    Result result = (Result) RegisterFragment.this.f28674la.m15431a(Fuck.m14508a(responseBody.m3104a()), new TypeToken<Result<UserLogin>>() { // from class: com.hex.wanshiwu.module.register.RegisterFragment.2.1
                    }.getType());
                    if (Integer.valueOf(result.f28653a).intValue() == 200) {
                        Account account = new Account(str, str2, str5);
                        AccountRepo.m9074b().m9073b(account);
                        RouterUtil.f28741e = (UserLogin) result.f28655c;
                        RouterUtil.f28741e.username = account.accountName;
                        SPRepo.m9034S().m9012e(RouterUtil.f28741e.expired);
                        SPRepo.m9034S().m9060D("");
                        ToastUtil.m8893a("登录成功");
                        RegisterFragment.this.f28537ba.finish();
                        EventBus.m420a().m418a(new LoginSuccessEvent());
                    } else {
                        ToastUtil.m8893a(result.f28654b);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                RegisterFragment.this.m14793Pa();
            }

            @Override // io.reactivex.Observer
            /* renamed from: a */
            public void mo117a(@NonNull Throwable th) {
                RegisterFragment.this.m14793Pa();
            }
        });
    }

    @Override // com.hex.wanshiwu.base.ContainerBaseFragment
    /* renamed from: a */
    public void mo14758a(CommonNavBar commonNavBar) {
        commonNavBar.setbg(R.drawable.recharge_top);
        commonNavBar.setTitle("注册账号");
        this.registerBtn.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.c.c.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragment.this.m14785e(view);
            }
        });
        this.btnlogin.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.c.c.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragment.this.m14784f(view);
            }
        });
    }
}
