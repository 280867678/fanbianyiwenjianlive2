package com.wasai.apk.activity;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import butterknife.OnClick;
import com.p168a.p169a.JSON;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class ChooseGenderActivity extends BaseActivity {
    @BindView
    ImageView mBoyIv;
    @BindView
    ImageView mGirlIv;
    private final int BOY = 1;
    private final int GIRL = 0;
    private int mSelectGender = -1;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_choose_gender_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.choose_gender);
        setRightText(R.string.confirm);
        setBackVisibility(8);
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.boy_iv) {
            setGenderSelect(1);
        } else if (id == R.id.girl_iv) {
            setGenderSelect(0);
        } else if (id == R.id.right_text) {
            chooseGender();
        }
    }

    private void setGenderSelect(int i) {
        if (i == 1) {
            if (!this.mBoyIv.isSelected()) {
                this.mSelectGender = 1;
                this.mBoyIv.setSelected(true);
                this.mBoyIv.setImageResource(R.drawable.boy);
                this.mGirlIv.setSelected(false);
                this.mGirlIv.setImageResource(R.drawable.gril_not);
            }
        } else if (i == 0 && !this.mGirlIv.isSelected()) {
            this.mSelectGender = 0;
            this.mGirlIv.setSelected(true);
            this.mGirlIv.setImageResource(R.drawable.girl);
            this.mBoyIv.setSelected(false);
            this.mBoyIv.setImageResource(R.drawable.boy_not);
        }
    }

    private void chooseGender() {
        if (this.mSelectGender == -1) {
            ToastUtil.m3820a("请选择性别");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("sex", String.valueOf(this.mSelectGender));
        OkHttpUtils.m387e().m380a(ChatApi.f21942g).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ChatUserInfo>>() { // from class: com.wasai.apk.activity.ChooseGenderActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<ChatUserInfo> baseResponse, int i) {
                C6047k.m3851a("选择性别: " + JSON.m17447a(baseResponse));
                ChooseGenderActivity.this.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ChooseGenderActivity.this.getApplicationContext(), (int) R.string.system_error);
                    return;
                }
                ToastUtil.m3822a(ChooseGenderActivity.this.getApplicationContext(), (int) R.string.choose_success);
                if (AppManager.m4489h().m4491f() != null) {
                    AppManager.m4489h().m4491f().t_sex = ChooseGenderActivity.this.mSelectGender;
                }
                SharedPreferenceHelper.m4354a(ChooseGenderActivity.this.getApplicationContext(), ChooseGenderActivity.this.mSelectGender);
                ChooseGenderActivity.this.startActivity(new Intent(ChooseGenderActivity.this.getApplicationContext(), MainActivity.class));
                ChooseGenderActivity.this.finish();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i) {
                super.onBefore(aaVar, i);
                ChooseGenderActivity.this.showLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ChooseGenderActivity.this.dismissLoadingDialog();
                ToastUtil.m3822a(ChooseGenderActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }
}
