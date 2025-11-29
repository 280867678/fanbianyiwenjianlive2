package com.wasai.apk.activity;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import butterknife.OnClick;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.p438b.FileUploadManager;
import com.wasai.apk.p436j.p438b.UploadTask;
import com.yalantis.ucrop.UCrop;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class VerifyIdentityActivity extends BaseActivity {
    private int chooserId;
    private String filePath1;
    private String filePath2;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_apply_upload_idcard);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle("申请认证");
        C6043h.m3865a(Constant.f21963b);
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() != R.id.next_tv) {
            this.chooserId = view.getId();
            ImageHelper.m4402b(this, 1001);
        } else if (TextUtils.isEmpty(this.filePath1)) {
            ToastUtil.m3820a("请上传身份证人像面");
        } else if (TextUtils.isEmpty(this.filePath2)) {
            ToastUtil.m3820a("请上传身份证国徽面");
        } else {
            commit();
        }
    }

    private void commit() {
        final UploadTask cVar = new UploadTask();
        cVar.f23054g = this.filePath1;
        final UploadTask cVar2 = new UploadTask();
        cVar2.f23054g = this.filePath2;
        showLoadingDialog();
        FileUploadManager.m3920a(Arrays.asList(cVar, cVar2), new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.VerifyIdentityActivity.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(Boolean bool) {
                if (!VerifyIdentityActivity.this.isFinishing()) {
                    if (bool.booleanValue()) {
                        VerifyIdentityActivity.this.uploadVerifyInfo(cVar.f23049b, cVar2.f23049b);
                    } else {
                        VerifyIdentityActivity.this.dismissLoadingDialog();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadVerifyInfo(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_card_face", str);
        hashMap.put("t_card_back", str2);
        hashMap.put("t_type", 3);
        OkHttpUtils.m387e().m380a(ChatApi.f21759H).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.VerifyIdentityActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!VerifyIdentityActivity.this.isFinishing()) {
                    VerifyIdentityActivity.this.dismissLoadingDialog();
                    if (baseResponse == null) {
                        ToastUtil.m3821a(VerifyIdentityActivity.this.mContext, "提交失败");
                    } else if (baseResponse.m_istatus == 1) {
                        ToastUtil.m3820a("提交成功");
                        VerifyIdentityActivity.this.finish();
                    } else {
                        String str3 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str3)) {
                            ToastUtil.m3821a(VerifyIdentityActivity.this.mContext, str3);
                        } else {
                            ToastUtil.m3821a(VerifyIdentityActivity.this.mContext, "提交失败");
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                if (!VerifyIdentityActivity.this.isFinishing()) {
                    VerifyIdentityActivity.this.dismissLoadingDialog();
                    ToastUtil.m3821a(VerifyIdentityActivity.this.mContext, "提交失败");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri output;
        super.onActivityResult(i, i2, intent);
        if (i == 1001 && i2 == -1) {
            uCrop(Matisse.obtainResult(intent));
        } else if (i == 1002 && i2 == -1 && (output = UCrop.getOutput(intent)) != null) {
            ImageLoadHelper.m4397a(this, output, (ImageView) findViewById(this.chooserId), DevicesUtil.m3873a(getApplicationContext(), 300.0f), DevicesUtil.m3873a(getApplicationContext(), 200.0f));
            if (this.chooserId == R.id.inside_iv) {
                this.filePath1 = output.getPath();
            } else {
                this.filePath2 = output.getPath();
            }
        }
    }

    private void uCrop(List<Uri> list) {
        Uri uri = null;
        if (list != null && list.size() > 0) {
            try {
                Uri uri2 = list.get(0);
                if (!TextUtils.isEmpty(C6043h.m3870a(this, uri2))) {
                    uri = uri2;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (uri != null) {
            File file = new File(C6043h.f23064b);
            if (file.exists() || file.mkdir()) {
                File file2 = new File(Constant.f21963b);
                if (file2.exists() || file2.mkdir()) {
                    UCrop.m398of(uri, Uri.fromFile(new File(file2.getPath() + File.separator + System.currentTimeMillis() + ".jpg"))).withAspectRatio(600.0f, 400.0f).withMaxResultSize(600, TIMGroupMemberRoleType.ROLE_TYPE_OWNER).start(this, 1002);
                    return;
                }
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
                return;
            }
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
        }
    }
}
