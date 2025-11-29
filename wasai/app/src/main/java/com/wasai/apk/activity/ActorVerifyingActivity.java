package com.wasai.apk.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ServiceNumBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class ActorVerifyingActivity extends BaseActivity {
    @BindView
    TextView mWeChatTv;
    String weChatCode;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_actor_verifying_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.actor_verifying);
        initStart();
        getWeChatNumber();
    }

    private void initStart() {
        this.mWeChatTv.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.wasai.apk.activity.ActorVerifyingActivity.1
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) ActorVerifyingActivity.this.getSystemService("clipboard");
                ClipData newPlainText = ClipData.newPlainText("Label", ActorVerifyingActivity.this.weChatCode);
                if (clipboardManager == null) {
                    return false;
                }
                clipboardManager.setPrimaryClip(newPlainText);
                ToastUtil.m3822a(ActorVerifyingActivity.this.getApplicationContext(), (int) R.string.copy_success);
                return false;
            }
        });
    }

    private void getWeChatNumber() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21848bQ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ServiceNumBean>>() { // from class: com.wasai.apk.activity.ActorVerifyingActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<ServiceNumBean> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    String str = baseResponse.m_object.t_service_wx;
                    if (!TextUtils.isEmpty(str)) {
                        ActorVerifyingActivity actorVerifyingActivity = ActorVerifyingActivity.this;
                        actorVerifyingActivity.weChatCode = str;
                        if (actorVerifyingActivity.mWeChatTv != null) {
                            ActorVerifyingActivity.this.mWeChatTv.setText(String.format(ActorVerifyingActivity.this.getString(R.string.verify_des_one), ActorVerifyingActivity.this.weChatCode));
                        }
                    }
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.jump_now_tv) {
            startActivity(new Intent(getApplicationContext(), ModifyUserInfoActivity.class));
            finish();
        }
    }
}
