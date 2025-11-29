package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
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
import com.wasai.apk.p436j.DialogUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VerifyUtils;
import com.yalantis.ucrop.UCrop;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ApplyCompanyActivity extends BaseActivity {
    @BindView
    ImageView mAgreeIv;
    @BindView
    EditText mApplyCountEt;
    @BindView
    EditText mApplyNameEt;
    @BindView
    EditText mCompanyNameEt;
    @BindView
    EditText mContactEt;
    private Dialog mDialog;
    private Dialog mDialogLoading;
    @BindView
    ImageView mHeadImgIv;
    @BindView
    EditText mIdCardEt;
    private String mIdNumber;
    private QServiceCfg mQServiceCfg;
    private String mRealName;
    private String mSelectLocalPath;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_apply_company_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.apply_company);
        this.mAgreeIv.setSelected(true);
        this.mQServiceCfg = QServiceCfg.m3977a(getApplicationContext());
        this.mDialogLoading = DialogUtil.m3871a(this);
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.agree_iv /* 2131296312 */:
                if (this.mAgreeIv.isSelected()) {
                    this.mAgreeIv.setSelected(false);
                    return;
                } else {
                    this.mAgreeIv.setSelected(true);
                    return;
                }
            case R.id.agree_tv /* 2131296313 */:
                Intent intent = new Intent(getApplicationContext(), CommonWebViewActivity.class);
                intent.putExtra("title", getResources().getString(R.string.chat_company_agree));
                intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/company_agree.html");
                startActivity(intent);
                return;
            case R.id.share_now_tv /* 2131297200 */:
                applyCompany();
                return;
            case R.id.upload_head_img_ll /* 2131297418 */:
                ImageHelper.m4402b(this, 2);
                return;
            default:
                return;
        }
    }

    private void applyCompany() {
        if (TextUtils.isEmpty(this.mCompanyNameEt.getText().toString().trim())) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_company_name);
            return;
        }
        this.mRealName = this.mApplyNameEt.getText().toString().trim();
        if (TextUtils.isEmpty(this.mRealName)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_apply_name);
            return;
        }
        this.mIdNumber = this.mIdCardEt.getText().toString().trim();
        if (TextUtils.isEmpty(this.mIdNumber)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_id_card_number);
            return;
        }
        String trim = this.mContactEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_apply_contact);
        } else if (!VerifyUtils.m3812a(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else if (TextUtils.isEmpty(this.mApplyCountEt.getText().toString().trim())) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_apply_count);
        } else if (!this.mAgreeIv.isSelected()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.not_agree);
        } else if (TextUtils.isEmpty(this.mSelectLocalPath)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.picture_not_choose);
        } else if (!new File(this.mSelectLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_not_exist);
        } else {
            uploadFileWithQQ();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            List<Uri> obtainResult = Matisse.obtainResult(intent);
            C6047k.m3849b("==--", "mSelected: " + obtainResult);
            dealFile(obtainResult);
        } else if (i2 == -1 && i == 69) {
            Uri output = UCrop.getOutput(intent);
            if (output != null) {
                ImageLoadHelper.m4397a(this, output, this.mHeadImgIv, DevicesUtil.m3873a(getApplicationContext(), 96.0f), DevicesUtil.m3873a(getApplicationContext(), 64.0f));
                this.mSelectLocalPath = output.getPath();
            }
        } else if (i2 == 96) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.choose_picture_failed);
        }
    }

    private void dealFile(List<Uri> list) {
        if (list != null && list.size() > 0) {
            try {
                Uri uri = list.get(0);
                String a = C6043h.m3870a(this, uri);
                if (!TextUtils.isEmpty(a)) {
                    File file = new File(a);
                    C6047k.m3849b("==--", "file大小: " + (file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
                    cutWithUCrop(uri);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void cutWithUCrop(Uri uri) {
        File file = new File(C6043h.f23064b);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(Constant.f21963b);
        if (!file2.exists()) {
            file2.mkdir();
        } else {
            C6043h.m3865a(file2.getPath());
        }
        UCrop.m398of(uri, Uri.fromFile(new File(file2.getPath() + File.separator + System.currentTimeMillis() + ".jpg"))).withAspectRatio(1280.0f, 960.0f).withMaxResultSize(1280, 960).start(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21963b);
    }

    private void uploadFileWithQQ() {
        if (!new File(this.mSelectLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
            return;
        }
        this.mDialogLoading.show();
        String str = this.mSelectLocalPath;
        String substring = str.substring(str.length() - 17, this.mSelectLocalPath.length());
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/verify/" + substring, this.mSelectLocalPath);
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.activity.ApplyCompanyActivity.1
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ApplyCompanyActivity.2
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success 认证=  " + cosXmlResult.accessUrl);
                String str2 = cosXmlResult.accessUrl;
                if (!str2.contains("http") || !str2.contains(HttpConstants.Scheme.HTTPS)) {
                    str2 = JPushConstants.HTTPS_PRE + str2;
                }
                ApplyCompanyActivity.this.uploadInfo(str2);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                ToastUtil.m3822a(ApplyCompanyActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                if (ApplyCompanyActivity.this.mDialogLoading != null && ApplyCompanyActivity.this.mDialogLoading.isShowing()) {
                    ApplyCompanyActivity.this.mDialogLoading.dismiss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadInfo(String str) {
        String trim = this.mCompanyNameEt.getText().toString().trim();
        String trim2 = this.mContactEt.getText().toString().trim();
        String trim3 = this.mApplyCountEt.getText().toString().trim();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("guildName", trim);
        hashMap.put("adminName", this.mRealName);
        hashMap.put("adminPhone", trim2);
        hashMap.put("anchorNumber", trim3);
        hashMap.put("idCard", this.mIdNumber);
        hashMap.put("handImg", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21780aB).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ApplyCompanyActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (ApplyCompanyActivity.this.mDialogLoading != null && ApplyCompanyActivity.this.mDialogLoading.isShowing()) {
                    ApplyCompanyActivity.this.mDialogLoading.dismiss();
                }
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ApplyCompanyActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                    return;
                }
                ToastUtil.m3822a(ApplyCompanyActivity.this.getApplicationContext(), (int) R.string.apply_success);
                ApplyCompanyActivity.this.finish();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                if (ApplyCompanyActivity.this.mDialogLoading != null && ApplyCompanyActivity.this.mDialogLoading.isShowing()) {
                    ApplyCompanyActivity.this.mDialogLoading.dismiss();
                }
            }
        });
    }
}
