package com.wasai.apk.activity;

import android.text.TextUtils;
import android.view.View;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class YoungModeActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_young_mode_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.young_mode);
        this.mHeadLineV.setVisibility(4);
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.open_tv) {
            getInfo();
        }
    }

    private void getInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.activity.YoungModeActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(YoungModeActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                UserCenterBean userCenterBean = baseResponse.m_object;
                if (userCenterBean != null) {
                    if (TextUtils.isEmpty(userCenterBean.t_phone)) {
                        ToastUtil.m3822a(YoungModeActivity.this.getApplicationContext(), (int) R.string.bind_phone);
                        PhoneVerifyActivity.startPhoneVerifyActivity(YoungModeActivity.this, 1);
                    } else {
                        YoungModePasswordActivity.startYoungPasswordActivity(YoungModeActivity.this, false);
                    }
                    YoungModeActivity.this.finish();
                    return;
                }
                ToastUtil.m3822a(YoungModeActivity.this.getApplicationContext(), (int) R.string.system_error);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(YoungModeActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }
}
