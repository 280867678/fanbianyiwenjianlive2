package com.wasai.apk.activity;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.p438b.FileUploadManager;
import com.wasai.apk.p436j.p438b.UploadTask;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.Arrays;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class ApplyUploadVideoActivity extends BaseActivity {
    UploadTask uploadTask;
    @BindView
    TextView videoInfoTv;
    @BindView
    ImageView videoIv;
    String videoUrl;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_apply_upload_video);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle("视频认证");
        this.videoInfoTv.setText(String.format("请正对摄像头，大声朗读以下内容：\n你好，我在哇塞的ID是%s，快来找我聊天吧！", Integer.valueOf(AppManager.m4489h().m4491f().getIdCard())));
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.done_tv) {
            if (id == R.id.select_iv) {
                VideoRecordActivity.m4570a(this);
            }
        } else if (this.uploadTask == null) {
            ToastUtil.m3820a("请上传自拍认证视频");
        } else {
            commit();
        }
    }

    private void commit() {
        showLoadingDialog();
        FileUploadManager.m3920a(Arrays.asList(this.uploadTask), new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.ApplyUploadVideoActivity.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(Boolean bool) {
                if (!ApplyUploadVideoActivity.this.isFinishing()) {
                    if (bool.booleanValue()) {
                        ApplyUploadVideoActivity applyUploadVideoActivity = ApplyUploadVideoActivity.this;
                        applyUploadVideoActivity.uploadVerifyInfo(applyUploadVideoActivity.uploadTask.f23049b);
                    }
                    ApplyUploadVideoActivity.this.dismissLoadingDialog();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadVerifyInfo(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_user_video", str);
        hashMap.put("t_type", 1);
        OkHttpUtils.m387e().m380a(ChatApi.f21759H).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ApplyUploadVideoActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!ApplyUploadVideoActivity.this.isFinishing()) {
                    ApplyUploadVideoActivity.this.dismissLoadingDialog();
                    boolean z = true;
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        z = false;
                    }
                    ToastUtil.m3821a(ApplyUploadVideoActivity.this.getApplicationContext(), z ? "提交成功" : "提交失败");
                    if (z) {
                        ApplyUploadVideoActivity.this.finish();
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (!ApplyUploadVideoActivity.this.isFinishing()) {
                    super.onError(eVar, exc, i);
                    ApplyUploadVideoActivity.this.dismissLoadingDialog();
                    ToastUtil.m3821a(ApplyUploadVideoActivity.this.getApplicationContext(), "提交失败");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1010 && i2 == 102) {
            String stringExtra = intent.getStringExtra("imagePath");
            this.videoUrl = intent.getStringExtra("videoUrl");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(this.videoUrl)) {
                this.uploadTask = new UploadTask(true);
                UploadTask cVar = this.uploadTask;
                String str = this.videoUrl;
                cVar.f23054g = str;
                cVar.f23050c = stringExtra;
                ImageLoadHelper.m4395a(this, str, this.videoIv, ScreenUtils.m10269b(this), C6042e.m3875a(this, 200.0f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21963b);
    }
}
