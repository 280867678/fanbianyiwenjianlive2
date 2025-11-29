package com.wasai.apk.activity;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jpush.android.local.JPushConstants;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.open.SocialConstants;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.yalantis.ucrop.UCrop;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ApplyVerifyOneActivity extends BaseActivity {
    private final int REQUEST_CODE_ID_CARD = 256;
    private final int REQUEST_CODE_SELF = 512;
    private final int UCROP_ID_CARD = 768;
    private final int UCROP_SELF = 1024;
    @BindView
    ImageView mHeadImgIv;
    private QServiceCfg mQServiceCfg;
    private String mSelectIdCardLocalPath;
    private String mSelectSelfLocalPath;
    @BindView
    ImageView mSelfIv;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_apply_verify_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.apply_verify);
        this.mQServiceCfg = QServiceCfg.m3977a(getApplicationContext());
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.agree_tv) {
            Intent intent = new Intent(getApplicationContext(), CommonWebViewActivity.class);
            intent.putExtra("title", getResources().getString(R.string.green_agree));
            intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/green.html");
            startActivity(intent);
        } else if (id == R.id.head_img_iv) {
            ImageHelper.m4402b(this, 256);
        } else if (id == R.id.self_iv) {
            ImageHelper.m4402b(this, 512);
        } else if (id == R.id.submit_now_tv) {
            submitVerify();
        }
    }

    private void submitVerify() {
        if (TextUtils.isEmpty(this.mSelectIdCardLocalPath)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.id_card_picture_not_choose);
        } else if (!new File(this.mSelectIdCardLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_not_exist);
        } else if (TextUtils.isEmpty(this.mSelectSelfLocalPath)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.self_picture_not_choose);
        } else if (!new File(this.mSelectSelfLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_not_exist);
        } else {
            uploadIdCardFileWithQQ();
        }
    }

    private void uploadIdCardFileWithQQ() {
        if (!new File(this.mSelectIdCardLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
            return;
        }
        String str = this.mSelectIdCardLocalPath;
        String substring = str.substring(str.length() - 17);
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/verify/" + substring, this.mSelectIdCardLocalPath);
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.1
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        showLoadingDialog();
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.2
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("身份证正面 认证=  " + cosXmlResult.accessUrl);
                String str2 = cosXmlResult.accessUrl;
                if (!str2.contains("http") || !str2.contains(HttpConstants.Scheme.HTTPS)) {
                    str2 = JPushConstants.HTTPS_PRE + str2;
                }
                ApplyVerifyOneActivity.this.uploadSelfFileWithQQ(str2);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                ApplyVerifyOneActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ToastUtil.m3822a(ApplyVerifyOneActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                        ApplyVerifyOneActivity.this.dismissLoadingDialog();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadSelfFileWithQQ(final String str) {
        if (!new File(this.mSelectSelfLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
            dismissLoadingDialog();
            return;
        }
        String str2 = this.mSelectSelfLocalPath;
        String substring = str2.substring(str2.length() - 17);
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/verify/" + substring, this.mSelectSelfLocalPath);
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.3
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.4
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("本人正面=  " + cosXmlResult.accessUrl);
                String str3 = cosXmlResult.accessUrl;
                if (!str3.contains("http") || !str3.contains(HttpConstants.Scheme.HTTPS)) {
                    str3 = JPushConstants.HTTPS_PRE + str3;
                }
                ApplyVerifyOneActivity.this.uploadVerifyInfo(str, str3);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                ApplyVerifyOneActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ToastUtil.m3822a(ApplyVerifyOneActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                        ApplyVerifyOneActivity.this.dismissLoadingDialog();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadVerifyInfo(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.choose_again);
            dismissLoadingDialog();
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_user_photo", str2);
        hashMap.put("t_user_video", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21759H).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ApplyVerifyOneActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null) {
                    ToastUtil.m3822a(ApplyVerifyOneActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                } else if (baseResponse.m_istatus == 1) {
                    ToastUtil.m3822a(ApplyVerifyOneActivity.this.getApplicationContext(), (int) R.string.verify_success);
                    ApplyVerifyOneActivity.this.startActivity(new Intent(ApplyVerifyOneActivity.this.getApplicationContext(), ActorVerifyingActivity.class));
                    ApplyVerifyOneActivity.this.finish();
                } else {
                    String str3 = baseResponse.m_strMessage;
                    if (!TextUtils.isEmpty(str3)) {
                        ToastUtil.m3821a(ApplyVerifyOneActivity.this.getApplicationContext(), str3);
                    } else {
                        ToastUtil.m3822a(ApplyVerifyOneActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                    }
                }
                ApplyVerifyOneActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(ApplyVerifyOneActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                ApplyVerifyOneActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 256 && i2 == -1) {
            List<Uri> obtainResult = Matisse.obtainResult(intent);
            C6047k.m3849b("==--", "身份证mSelected: " + obtainResult);
            dealFile(obtainResult, true);
        } else if (i == 512 && i2 == -1) {
            List<Uri> obtainResult2 = Matisse.obtainResult(intent);
            C6047k.m3849b("==--", "本人正面mSelected: " + obtainResult2);
            dealFile(obtainResult2, false);
        } else if (i2 == -1 && (i == 768 || i == 1024)) {
            Uri output = UCrop.getOutput(intent);
            if (output != null) {
                int a = DevicesUtil.m3873a(getApplicationContext(), 179.0f);
                int a2 = DevicesUtil.m3873a(getApplicationContext(), 115.0f);
                if (i == 768) {
                    ImageLoadHelper.m4397a(this, output, this.mHeadImgIv, a, a2);
                    this.mSelectIdCardLocalPath = output.getPath();
                    return;
                }
                ImageLoadHelper.m4397a(this, output, this.mSelfIv, a, a2);
                this.mSelectSelfLocalPath = output.getPath();
            }
        } else if (i2 == 96) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.choose_picture_failed);
        }
    }

    private void dealFile(List<Uri> list, boolean z) {
        if (list != null && list.size() > 0) {
            try {
                Uri uri = list.get(0);
                String a = C6043h.m3870a(this, uri);
                if (!TextUtils.isEmpty(a)) {
                    File file = new File(a);
                    C6047k.m3849b("==--", "file大小: " + (file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
                    cutWithUCrop(uri, z);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void cutWithUCrop(Uri uri, boolean z) {
        File file = new File(C6043h.f23064b);
        if (file.exists() || file.mkdir()) {
            File file2 = new File(Constant.f21963b);
            if (file2.exists() || file2.mkdir()) {
                UCrop.m398of(uri, Uri.fromFile(new File(file2.getPath() + File.separator + System.currentTimeMillis() + ".jpg"))).withAspectRatio(1280.0f, 960.0f).withMaxResultSize(1280, 960).start(this, z ? 768 : 1024);
                return;
            }
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
            return;
        }
        ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21963b);
    }
}
