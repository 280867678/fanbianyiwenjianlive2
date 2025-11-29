package com.slzhibo.library.ui.activity.home;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.blankj.utilcode.util.AppUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.FastLoginEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class FastAuthLoginActivity extends BaseActivity {
    private String accessToken;
    private ImageView ivTypeLogo;

    protected BasePresenter createPresenter() {
        return null;
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_fast_auth_login;
    }

    public void initView(Bundle bundle) {
        this.accessToken = getIntent().getStringExtra(ConstantUtils.LOGIN_ACCESS_TOKEN);
        bundle = getIntent().getStringExtra(ConstantUtils.LOGIN_TYPE_LOGO);
        this.ivTypeLogo = (ImageView) findViewById(R.id.iv_type_logo);
        if (!TextUtils.isEmpty(bundle)) {
            GlideUtils.loadAvatar(this.mContext, this.ivTypeLogo, bundle, R.drawable.fq_ic_login_sapgui);
        }
    }

    public void initListener() {
        super.initListener();
        findViewById(R.id.tv_auth_login).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (TextUtils.isEmpty(FastAuthLoginActivity.this.accessToken) == null) {
                    FastAuthLoginActivity.this.initFastLoginRequest();
                } else {
                    FastAuthLoginActivity.this.dealFailLogin();
                }
            }
        });
    }

    private void initFastLoginRequest() {
        ApiRetrofit.getInstance().getApiService().authorizedLoginService(new RequestParams().getAuthorizedLoginParams(this.accessToken)).map(new ServerResultFunction<FastLoginEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<FastLoginEntity>(false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(FastLoginEntity fastLoginEntity) {
                if (fastLoginEntity != null) {
                    FastAuthLoginActivity.this.toStartLive(fastLoginEntity.accessToken);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                FastAuthLoginActivity.this.dealFailLogin();
            }
        });
    }

    private void toStartLive(String str) {
        String str2 = "com.livesdk.login.library.LoginActivity";
        String str3 = "com.livesdk.livebroadcast";
        if (AppUtils.isAppInstalled(str3)) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(str3, str2));
                intent.putExtra(ConstantUtils.LOGIN_ACCESS_TOKEN, str);
                startActivity(intent);
                finish();
                return;
            } catch (String str4) {
                str4.printStackTrace();
                dealFailLogin();
                return;
            }
        }
        dealFailLogin();
    }

    private void dealFailLogin() {
        showToast(R.string.fq_fast_auth_login_error_tips);
        finish();
    }
}
