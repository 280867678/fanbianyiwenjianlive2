package com.wasai.apk.activity;

import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.socket.ConnectManager;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class SendAllEditedActivity extends BaseActivity {
    EditText cEditText;
    TextView tvNum;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_send_all_edited);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.send_all);
        setRightText(R.string.audit_msg);
        this.mRightTv.setTextColor(Color.parseColor("#F20758"));
        ((RelativeLayout.LayoutParams) this.mRightTv.getLayoutParams()).rightMargin = DevicesUtil.m3873a(getApplicationContext(), 12.0f);
        this.mRightTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.SendAllEditedActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HashMap hashMap = new HashMap();
                hashMap.put(ConnectManager.MESSAGE, SendAllEditedActivity.this.cEditText.getText().toString());
                hashMap.put("userId", SendAllEditedActivity.this.mContext.getUserId());
                OkHttpUtils.m387e().m380a(ChatApi.f21904cT).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.SendAllEditedActivity.1.1
                    /* renamed from: a */
                    public void onResponse(BaseResponse baseResponse, int i) {
                        if (baseResponse == null || baseResponse.m_istatus != 1) {
                            ToastUtil.m3822a(SendAllEditedActivity.this, (int) R.string.limt_10);
                            return;
                        }
                        ToastUtil.m3821a(SendAllEditedActivity.this, baseResponse.m_strMessage);
                        SendAllEditedActivity.this.finish();
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i) {
                        super.onError(eVar, exc, i);
                    }
                });
            }
        });
        this.cEditText = (EditText) findViewById(R.id.msg_et);
        this.tvNum = (TextView) findViewById(R.id.tv_msg_num);
        this.cEditText.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.SendAllEditedActivity.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (i3 < 120) {
                    SendAllEditedActivity.this.tvNum.setText(String.format("%d/120", Integer.valueOf(i3)));
                } else {
                    SendAllEditedActivity.this.cEditText.setText(charSequence.subSequence(0, 120));
                }
            }
        });
    }
}
