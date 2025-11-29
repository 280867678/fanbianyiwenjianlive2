package com.wasai.apk.activity;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class ModifyTwoActivity extends BaseActivity {
    private int mFromType;
    @BindView
    EditText mInputEt;
    private final int NICK = 0;
    private final int WE_CHAT = 1;
    private final int SIGN = 2;

    /* renamed from: QQ */
    private final int f20632QQ = 3;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_modify_two_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        this.mFromType = getIntent().getIntExtra("modify_two", 0);
        initText();
    }

    private void initText() {
        int i = this.mFromType;
        if (i == 0) {
            setTitle(R.string.nick);
            this.mInputEt.setHint(R.string.please_input_nick_des);
        } else if (i == 1) {
            setTitle(R.string.we_chat_number);
            this.mInputEt.setHint(R.string.please_input_we_chat);
        } else if (i == 2) {
            setTitle(R.string.sign);
            this.mInputEt.setHint(R.string.please_input_sign_one);
        } else if (i == 3) {
            setTitle(R.string.qq_number);
            this.mInputEt.setHint(R.string.please_input_qq);
            this.mInputEt.setInputType(2);
        }
        String stringExtra = getIntent().getStringExtra("modify_content");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.mInputEt.setText(stringExtra);
        }
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.finish_tv) {
            finishBack();
        }
    }

    private void finishBack() {
        String trim = this.mInputEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            int i = this.mFromType;
            if (i == 0) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_nick_des);
            } else if (i == 1) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_we_chat);
            } else if (i == 2) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_sign_one);
            } else if (i == 3) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_qq);
            }
        } else if (this.mFromType != 0) {
            Intent intent = new Intent();
            intent.putExtra("modify_content", trim);
            setResult(-1, intent);
            finish();
        } else if (trim.length() > 10) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.nick_length);
        } else {
            checkNickName();
        }
    }

    private void checkNickName() {
        final String trim = this.mInputEt.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            hashMap.put("nickName", trim);
            OkHttpUtils.m387e().m380a(ChatApi.f21957v).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Boolean>>() { // from class: com.wasai.apk.activity.ModifyTwoActivity.1
                /* renamed from: a */
                public void onResponse(BaseResponse<Boolean> baseResponse, int i) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        Intent intent = new Intent();
                        intent.putExtra("modify_content", trim);
                        ModifyTwoActivity.this.setResult(-1, intent);
                        ModifyTwoActivity.this.finish();
                    } else if (!baseResponse.m_object.booleanValue()) {
                        ToastUtil.m3822a(ModifyTwoActivity.this.getApplicationContext(), (int) R.string.nick_repeat);
                    } else {
                        Intent intent2 = new Intent();
                        intent2.putExtra("modify_content", trim);
                        ModifyTwoActivity.this.setResult(-1, intent2);
                        ModifyTwoActivity.this.finish();
                    }
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    Intent intent = new Intent();
                    intent.putExtra("modify_content", trim);
                    ModifyTwoActivity.this.setResult(-1, intent);
                    ModifyTwoActivity.this.finish();
                }
            });
        }
    }
}
