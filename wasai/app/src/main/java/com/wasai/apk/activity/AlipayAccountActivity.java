package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jpush.android.local.JPushConstants;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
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
import com.wasai.apk.bean.AccountBean;
import com.wasai.apk.bean.WithDrawBean;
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
import com.yalantis.ucrop.UCrop;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class AlipayAccountActivity extends BaseActivity {
    private final int REQUEST_MONEY_CODE = 1;
    private final int UCROP_CODE = 2;
    @BindView
    EditText mAlipayAccountEt;
    private Dialog mDialogLoading;
    @BindView
    ImageView mMoneyCodeIv;
    @BindView
    TextView mMoneyDesTv;
    private QServiceCfg mQServiceCfg;
    @BindView
    EditText mRealNameEt;
    private String mSelectLocalPath;
    @BindView
    TextView mSubmitTv;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_alipay_account_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.alipay_account);
        this.mQServiceCfg = QServiceCfg.m3977a(getApplicationContext());
        getMyAccountInfo();
        this.mDialogLoading = DialogUtil.m3871a(this);
    }

    private void getMyAccountInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21817am).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<WithDrawBean<AccountBean>>>() { // from class: com.wasai.apk.activity.AlipayAccountActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<WithDrawBean<AccountBean>> baseResponse, int i) {
                if (!AlipayAccountActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1) {
                    WithDrawBean<AccountBean> withDrawBean = baseResponse.m_object;
                    if (withDrawBean != null) {
                        List<AccountBean> list = withDrawBean.data;
                        if (list == null || list.size() <= 0) {
                            AlipayAccountActivity.this.mRealNameEt.setEnabled(true);
                            AlipayAccountActivity.this.mAlipayAccountEt.setEnabled(true);
                            AlipayAccountActivity.this.mSubmitTv.setText(AlipayAccountActivity.this.getResources().getString(R.string.finish));
                            return;
                        }
                        for (AccountBean accountBean : list) {
                            if (accountBean.t_type == 0) {
                                String str = accountBean.t_real_name;
                                String str2 = accountBean.t_account_number;
                                if (!TextUtils.isEmpty(str)) {
                                    AlipayAccountActivity.this.mRealNameEt.setText(str);
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    AlipayAccountActivity.this.mAlipayAccountEt.setText(str2);
                                }
                                if (!TextUtils.isEmpty(accountBean.qrCode)) {
                                    AlipayAccountActivity.this.mMoneyDesTv.setVisibility(8);
                                    ImageLoadHelper.m4396a(AlipayAccountActivity.this, accountBean.qrCode, AlipayAccountActivity.this.mMoneyCodeIv);
                                }
                                AlipayAccountActivity.this.mRealNameEt.setEnabled(false);
                                AlipayAccountActivity.this.mAlipayAccountEt.setEnabled(false);
                            }
                        }
                        return;
                    }
                    AlipayAccountActivity.this.mRealNameEt.setEnabled(true);
                    AlipayAccountActivity.this.mAlipayAccountEt.setEnabled(true);
                    AlipayAccountActivity.this.mSubmitTv.setText(AlipayAccountActivity.this.getResources().getString(R.string.finish));
                }
            }
        });
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.code_fl) {
            this.mMoneyDesTv.setVisibility(8);
            ImageHelper.m4402b(this, 1);
        } else if (id == R.id.submit_tv) {
            if (this.mSubmitTv.getText().toString().trim().equals(getResources().getString(R.string.save_safely))) {
                this.mRealNameEt.setEnabled(true);
                this.mAlipayAccountEt.setEnabled(true);
                this.mSubmitTv.setText(getResources().getString(R.string.finish));
            } else if (TextUtils.isEmpty(this.mRealNameEt.getText().toString().trim())) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_alipay_name);
            } else if (TextUtils.isEmpty(this.mAlipayAccountEt.getText().toString().trim())) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_input_alipay_account);
            } else if (TextUtils.isEmpty(this.mSelectLocalPath)) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.money_code_picture_not_choose);
            } else if (!new File(this.mSelectLocalPath).exists()) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.money_code_picture_not_choose);
            } else {
                uploadCodeWithQQ();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveInfo(String str) {
        String trim = this.mRealNameEt.getText().toString().trim();
        String trim2 = this.mAlipayAccountEt.getText().toString().trim();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_real_name", trim);
        hashMap.put("t_nick_name", "");
        hashMap.put("t_account_number", trim2);
        hashMap.put("t_type", "0");
        hashMap.put("qrCodeUrl", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21818an).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.AlipayAccountActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(AlipayAccountActivity.this.getApplicationContext(), (int) R.string.save_fail);
                } else {
                    ToastUtil.m3822a(AlipayAccountActivity.this.getApplicationContext(), (int) R.string.save_success);
                    AlipayAccountActivity.this.finish();
                }
                if (AlipayAccountActivity.this.mDialogLoading != null && AlipayAccountActivity.this.mDialogLoading.isShowing()) {
                    AlipayAccountActivity.this.mDialogLoading.dismiss();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(AlipayAccountActivity.this.getApplicationContext(), (int) R.string.save_fail);
                if (AlipayAccountActivity.this.mDialogLoading != null && AlipayAccountActivity.this.mDialogLoading.isShowing()) {
                    AlipayAccountActivity.this.mDialogLoading.dismiss();
                }
            }
        });
    }

    private void uploadCodeWithQQ() {
        this.mDialogLoading.show();
        String str = this.mSelectLocalPath;
        String substring = str.substring(str.length() - 17);
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/verify/" + substring, this.mSelectLocalPath);
        putObjectRequest.setSign(600L, null, null);
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.AlipayAccountActivity.3
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("收款码 =  " + cosXmlResult.accessUrl);
                String str2 = cosXmlResult.accessUrl;
                if (!str2.contains("http") || !str2.contains(HttpConstants.Scheme.HTTPS)) {
                    str2 = JPushConstants.HTTPS_PRE + str2;
                }
                AlipayAccountActivity.this.saveInfo(str2);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                AlipayAccountActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.AlipayAccountActivity.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AlipayAccountActivity.this.mDialogLoading != null && AlipayAccountActivity.this.mDialogLoading.isShowing()) {
                            AlipayAccountActivity.this.mDialogLoading.dismiss();
                        }
                        ToastUtil.m3822a(AlipayAccountActivity.this.getApplicationContext(), (int) R.string.verify_fail);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri output;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            return;
        }
        if (i == 1) {
            List<Uri> obtainResult = Matisse.obtainResult(intent);
            C6047k.m3849b("==--", "选择收款码: " + obtainResult);
            dealFile(obtainResult);
        } else if (i == 2 && (output = UCrop.getOutput(intent)) != null) {
            ImageLoadHelper.m4397a(this, output, this.mMoneyCodeIv, DevicesUtil.m3873a(getApplicationContext(), 120.0f), DevicesUtil.m3873a(getApplicationContext(), 120.0f));
            this.mSelectLocalPath = output.getPath();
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
            boolean mkdir = file.mkdir();
            C6047k.m3851a("res: " + mkdir);
        }
        File file2 = new File(Constant.f21963b);
        if (!file2.exists()) {
            boolean mkdir2 = file2.mkdir();
            C6047k.m3851a("res: " + mkdir2);
        }
        UCrop.m398of(uri, Uri.fromFile(new File(file2.getPath() + File.separator + System.currentTimeMillis() + ".jpg"))).withAspectRatio(480.0f, 480.0f).withMaxResultSize(GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH, GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH).start(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21963b);
    }
}
