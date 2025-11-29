package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.p025v4.app.ActivityCompat;
import android.support.p025v4.content.FileProvider;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.DialogUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.yalantis.ucrop.UCrop;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import p054c.Call;

/* loaded from: classes2.dex */
public class ApplyVerifyHandActivity extends BaseActivity {
    @BindView
    ImageView mClickShootIv;
    private Dialog mDialogLoading;
    @BindView
    TextView mSubmitTv;
    private Uri mZiPaiuri;
    private final int CAMERA_REQUEST_CODE = 22;
    private final int UCROP_SELF = 1024;
    private String mSelectZiPaiLocalPath = "";

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_apply_verify_hand_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.verify_apply);
        requestPermission();
        this.mDialogLoading = DialogUtil.m3871a(this);
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.agree_tv) {
            Intent intent = new Intent(getApplicationContext(), CommonWebViewActivity.class);
            intent.putExtra("title", getResources().getString(R.string.green_agree));
            intent.putExtra(SocialConstants.PARAM_URL, "file:///android_asset/green.html");
            startActivity(intent);
        } else if (id == R.id.click_shoot_iv) {
            jumpToCamera();
        } else if (id == R.id.submit_now_tv) {
            submitVerify();
        }
    }

    private void submitVerify() {
        if (TextUtils.isEmpty(this.mSelectZiPaiLocalPath)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.id_card_picture_not_choose);
        } else if (!new File(this.mSelectZiPaiLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_not_exist);
        } else {
            uploadZipaiFileWithQQ();
        }
    }

    private void uploadZipaiFileWithQQ() {
        if (!new File(this.mSelectZiPaiLocalPath).exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.verify_fail);
            return;
        }
        this.mDialogLoading.show();
        this.mSubmitTv.setClickable(false);
        this.mSubmitTv.setFocusable(false);
        this.mSubmitTv.setBackgroundResource(R.drawable.corner_gradient_gray);
        String str = this.mSelectZiPaiLocalPath;
        String substring = str.substring(str.length() - 17);
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/verify/" + substring, this.mSelectZiPaiLocalPath);
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.1
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        QServiceCfg.m3977a(getApplicationContext()).m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.2
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("自拍 认证=  " + cosXmlResult.accessUrl);
                String str2 = cosXmlResult.accessUrl;
                if (!str2.contains("http") || !str2.contains(HttpConstants.Scheme.HTTPS)) {
                    str2 = JPushConstants.HTTPS_PRE + str2;
                }
                ApplyVerifyHandActivity.this.uploadVerifyInfo(str2);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                ApplyVerifyHandActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ToastUtil.m3822a(ApplyVerifyHandActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                        try {
                            if (ApplyVerifyHandActivity.this.mDialogLoading != null && ApplyVerifyHandActivity.this.mDialogLoading.isShowing()) {
                                ApplyVerifyHandActivity.this.mDialogLoading.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (ApplyVerifyHandActivity.this.mSubmitTv != null) {
                            ApplyVerifyHandActivity.this.mSubmitTv.setClickable(true);
                            ApplyVerifyHandActivity.this.mSubmitTv.setFocusable(true);
                            ApplyVerifyHandActivity.this.mSubmitTv.setBackgroundResource(R.drawable.corner_gradient_blue_pink);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadVerifyInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.choose_again);
            runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    if (ApplyVerifyHandActivity.this.mDialogLoading != null && ApplyVerifyHandActivity.this.mDialogLoading.isShowing()) {
                        ApplyVerifyHandActivity.this.mDialogLoading.dismiss();
                    }
                    if (ApplyVerifyHandActivity.this.mSubmitTv != null) {
                        ApplyVerifyHandActivity.this.mSubmitTv.setClickable(true);
                        ApplyVerifyHandActivity.this.mSubmitTv.setFocusable(true);
                        ApplyVerifyHandActivity.this.mSubmitTv.setBackgroundResource(R.drawable.corner_gradient_blue_pink);
                    }
                }
            });
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_user_photo", str);
        hashMap.put("t_type", 0);
        OkHttpUtils.m387e().m380a(ChatApi.f21759H).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.4
            /* renamed from: a */
            public void onResponse(final BaseResponse baseResponse, int i) {
                ApplyVerifyHandActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (ApplyVerifyHandActivity.this.mDialogLoading != null && ApplyVerifyHandActivity.this.mDialogLoading.isShowing()) {
                                ApplyVerifyHandActivity.this.mDialogLoading.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (ApplyVerifyHandActivity.this.mSubmitTv != null) {
                            ApplyVerifyHandActivity.this.mSubmitTv.setClickable(true);
                            ApplyVerifyHandActivity.this.mSubmitTv.setFocusable(true);
                            ApplyVerifyHandActivity.this.mSubmitTv.setBackgroundResource(R.drawable.corner_gradient_blue_pink);
                            BaseResponse baseResponse2 = baseResponse;
                            if (baseResponse2 == null) {
                                ToastUtil.m3822a(ApplyVerifyHandActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                            } else if (baseResponse2.m_istatus == 1) {
                                ToastUtil.m3822a(ApplyVerifyHandActivity.this.getApplicationContext(), (int) R.string.verify_success);
                                ApplyVerifyHandActivity.this.startActivity(new Intent(ApplyVerifyHandActivity.this.getApplicationContext(), ActorVerifyingActivity.class));
                                ApplyVerifyHandActivity.this.finish();
                            } else {
                                String str2 = baseResponse.m_strMessage;
                                if (!TextUtils.isEmpty(str2)) {
                                    ToastUtil.m3821a(ApplyVerifyHandActivity.this.getApplicationContext(), str2);
                                } else {
                                    ToastUtil.m3822a(ApplyVerifyHandActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                                }
                            }
                        }
                    }
                });
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ApplyVerifyHandActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ApplyVerifyHandActivity.4.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ToastUtil.m3822a(ApplyVerifyHandActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                        if (ApplyVerifyHandActivity.this.mDialogLoading != null && ApplyVerifyHandActivity.this.mDialogLoading.isShowing()) {
                            ApplyVerifyHandActivity.this.mDialogLoading.dismiss();
                        }
                        if (ApplyVerifyHandActivity.this.mSubmitTv != null) {
                            ApplyVerifyHandActivity.this.mSubmitTv.setClickable(true);
                            ApplyVerifyHandActivity.this.mSubmitTv.setFocusable(true);
                            ApplyVerifyHandActivity.this.mSubmitTv.setBackgroundResource(R.drawable.corner_gradient_blue_pink);
                        }
                    }
                });
            }
        });
    }

    private void jumpToCamera() {
        if (Build.VERSION.SDK_INT < 23) {
            jumpToCameraActivity();
        } else if (ActivityCompat.m24400b(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && ActivityCompat.m24400b(this, "android.permission.CAMERA") == 0) {
            jumpToCameraActivity();
        } else {
            requestPermission();
        }
    }

    private void requestPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            ArrayList arrayList = new ArrayList();
            if (ActivityCompat.m24400b(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (ActivityCompat.m24400b(this, "android.permission.CAMERA") != 0) {
                arrayList.add("android.permission.CAMERA");
            }
            if (arrayList.size() != 0) {
                ActivityCompat.m24857a(this, (String[]) arrayList.toArray(new String[0]), 100);
            }
        }
    }

    public void jumpToCameraActivity() {
        File file = new File(C6043h.f23064b);
        if (file.exists() || file.mkdir()) {
            File file2 = new File(Constant.f21963b, "zipai.jpg");
            if (file2.getParentFile().exists() || file2.getParentFile().mkdirs()) {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                this.mZiPaiuri = null;
                try {
                    if (Build.VERSION.SDK_INT < 24) {
                        this.mZiPaiuri = Uri.fromFile(file2);
                    } else if (intent.resolveActivity(getPackageManager()) != null) {
                        String name = file2.getName();
                        File externalFilesDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                        File file3 = new File(externalFilesDir + "/" + name);
                        intent.addFlags(1);
                        Context applicationContext = getApplicationContext();
                        this.mZiPaiuri = FileProvider.getUriForFile(applicationContext, getPackageName() + ".fileProvider", file3);
                    }
                    intent.addFlags(1);
                    intent.putExtra("output", this.mZiPaiuri);
                    startActivityForResult(intent, 22);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri output;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 22) {
            try {
                if (this.mZiPaiuri != null) {
                    cutWithUCrop(this.mZiPaiuri);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (i == 1024 && (output = UCrop.getOutput(intent)) != null) {
            ImageLoadHelper.m4397a(this, output, this.mClickShootIv, DevicesUtil.m3873a(getApplicationContext(), 168.0f), DevicesUtil.m3873a(getApplicationContext(), 170.0f));
            this.mSelectZiPaiLocalPath = output.getPath();
        }
    }

    private void cutWithUCrop(Uri uri) {
        File file = new File(C6043h.f23064b);
        if (file.exists() || file.mkdir()) {
            File file2 = new File(Constant.f21963b);
            if (file2.exists() || file2.mkdir()) {
                UCrop.m398of(uri, Uri.fromFile(new File(file2.getPath() + File.separator + System.currentTimeMillis() + ".jpg"))).withAspectRatio(720.0f, 720.0f).withMaxResultSize(720, 720).start(this, 1024);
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
