package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jpush.android.local.JPushConstants;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p431f.OnFileUploadListener;
import com.wasai.apk.p431f.OnLuCompressListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VerifyUtils;
import com.wasai.apk.p436j.p437a.NLog;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class OpinionActivity extends BaseActivity {
    @BindView
    LinearLayout mEvidenceLl;
    @BindView
    EditText mInputEt;
    @BindView
    EditText mMobileEt;
    private QServiceCfg mQServiceCfg;
    private List<String> mSelectFilePath = new ArrayList();
    private String mCoverImageHttpUrl = "";

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_opinion_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.opinion_feed_back);
        this.mQServiceCfg = QServiceCfg.m3977a(getApplicationContext());
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.submit_tv) {
            submitOpinion();
        } else if (id == R.id.upload_iv) {
            if (this.mEvidenceLl.getChildCount() >= 4) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.five_most);
            } else {
                ImageHelper.m4402b(this, 2);
            }
        }
    }

    private void submitOpinion() {
        final String trim = this.mInputEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_your_opinion);
            return;
        }
        final String trim2 = this.mMobileEt.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_phone);
        } else if (!VerifyUtils.m3812a(trim2)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.wrong_phone_number);
        } else {
            showLoadingDialog();
            List<String> list = this.mSelectFilePath;
            if (list == null || list.size() <= 0) {
                submit(trim2, trim);
            } else {
                uploadReportFileWithQQ(0, new OnFileUploadListener() { // from class: com.wasai.apk.activity.OpinionActivity.1
                    @Override // com.wasai.apk.p431f.OnFileUploadListener
                    /* renamed from: a */
                    public void mo4182a() {
                        OpinionActivity.this.submit(trim2, trim);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submit(String str, String str2) {
        NLog.m3924a(str2);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        hashMap.put("t_phone", str);
        hashMap.put("t_img_url", this.mCoverImageHttpUrl);
        hashMap.put("content", str2);
        OkHttpUtils.m387e().m380a(ChatApi.f21764M).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.OpinionActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                OpinionActivity.this.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(OpinionActivity.this.getApplicationContext(), (int) R.string.submit_fail);
                    return;
                }
                String str3 = baseResponse.m_strMessage;
                if (TextUtils.isEmpty(str3) || !str3.contains(OpinionActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3822a(OpinionActivity.this.getApplicationContext(), (int) R.string.submit_fail);
                } else {
                    OpinionActivity.this.showSeeWeChatRemindDialog();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(OpinionActivity.this.getApplicationContext(), (int) R.string.submit_fail);
                OpinionActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSeeWeChatRemindDialog() {
        final Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_thanks_layout, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.ok_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.OpinionActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
                OpinionActivity.this.finish();
            }
        });
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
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
        }
    }

    private void dealFile(List<Uri> list) {
        if (list != null && list.size() > 0) {
            try {
                String a = C6043h.m3870a(this, list.get(0));
                if (!TextUtils.isEmpty(a)) {
                    File file = new File(a);
                    C6047k.m3849b("==--", "file大小: " + (file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
                    compressImageWithLuBan(a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void compressImageWithLuBan(String str) {
        ImageHelper.m4403a(getApplicationContext(), str, Constant.f21962a, new OnLuCompressListener() { // from class: com.wasai.apk.activity.OpinionActivity.4
            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3909a() {
                OpinionActivity.this.showLoadingDialog();
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3908a(File file) {
                OpinionActivity.this.mSelectFilePath.add(file.getAbsolutePath());
                OpinionActivity.this.addImageToLinearLayout(C6041c.m3887a(file.getPath(), DevicesUtil.m3873a(OpinionActivity.this.getApplicationContext(), 50.0f), DevicesUtil.m3873a(OpinionActivity.this.getApplicationContext(), 50.0f)));
                OpinionActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3907a(Throwable th) {
                ToastUtil.m3822a(OpinionActivity.this.getApplicationContext(), (int) R.string.choose_picture_failed);
                OpinionActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImageToLinearLayout(Bitmap bitmap) {
        C6047k.m3849b("==--", "分配的大小: " + (bitmap.getAllocationByteCount() / 1024));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DevicesUtil.m3873a(getApplicationContext(), 50.0f), DevicesUtil.m3873a(getApplicationContext(), 50.0f));
        layoutParams.leftMargin = 15;
        layoutParams.rightMargin = 15;
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageBitmap(bitmap);
        this.mEvidenceLl.addView(imageView);
        this.mEvidenceLl.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadReportFileWithQQ(final int i, final OnFileUploadListener bVar) {
        String str;
        String str2 = this.mSelectFilePath.get(i);
        if (str2.length() < 50) {
            str = str2.substring(str2.length() - 17, str2.length());
        } else if (str2.substring(str2.length() - 4, str2.length()).contains("png")) {
            str = System.currentTimeMillis() + ".png";
        } else {
            str = System.currentTimeMillis() + ".jpg";
        }
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/report/" + str, str2);
        putObjectRequest.setSign(600L, null, null);
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.OpinionActivity.5
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success =  " + cosXmlResult.accessUrl);
                String str3 = cosXmlResult.accessUrl;
                if (!str3.contains("http") || !str3.contains(HttpConstants.Scheme.HTTPS)) {
                    str3 = JPushConstants.HTTPS_PRE + str3;
                }
                OpinionActivity.this.mCoverImageHttpUrl = OpinionActivity.this.mCoverImageHttpUrl + str3 + ",";
                if (OpinionActivity.this.mSelectFilePath != null) {
                    int size = OpinionActivity.this.mSelectFilePath.size();
                    int i2 = i;
                    if (size > i2 + 1) {
                        OpinionActivity.this.uploadReportFileWithQQ(i2 + 1, bVar);
                    } else {
                        bVar.mo4182a();
                    }
                }
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                ToastUtil.m3822a(OpinionActivity.this.getApplicationContext(), (int) R.string.choose_picture_failed);
                OpinionActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21962a);
    }
}
