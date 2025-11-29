package com.wasai.apk.p436j.p438b;

import cn.jpush.android.local.JPushConstants;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p431f.OnLuCompressListener;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6047k;
import java.io.File;

/* renamed from: com.wasai.apk.j.b.b */
/* loaded from: classes2.dex */
public class PictureUploader {

    /* renamed from: a */
    private UploadTask f23043a;

    /* renamed from: b */
    private OnCommonListener<UploadTask> f23044b;

    /* renamed from: a */
    public final void m3914a(UploadTask cVar, OnCommonListener<UploadTask> aVar) {
        this.f23043a = cVar;
        this.f23044b = aVar;
        File file = new File(cVar.f23054g);
        if (!file.exists()) {
            m3910b("文件获取失败，请重新选取");
        } else if (file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS > 200) {
            m3912a(cVar.f23054g);
        } else {
            m3913a(file);
        }
    }

    /* renamed from: a */
    private void m3912a(String str) {
        ImageHelper.m4403a(AppManager.m4489h(), str, Constant.f21962a, new OnLuCompressListener() { // from class: com.wasai.apk.j.b.b.1
            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3909a() {
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3908a(File file) {
                PictureUploader.this.m3913a(file);
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3907a(Throwable th) {
                PictureUploader.this.m3910b(AppManager.m4489h().getString(R.string.choose_picture_failed));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3910b(String str) {
        UploadTask cVar = this.f23043a;
        cVar.f23053f = str;
        OnCommonListener<UploadTask> aVar = this.f23044b;
        if (aVar != null) {
            aVar.mo3663a(cVar);
        }
        if (this.f23043a.f23055h != null) {
            this.f23043a.f23055h.mo3663a(this.f23043a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3913a(File file) {
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/album/" + AppManager.m4489h().m4491f().t_id + "_" + file.getName(), file.getPath());
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.j.b.b.2
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        QServiceCfg.m3977a(AppManager.m4489h()).m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.j.b.b.3
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success =  " + cosXmlResult.accessUrl);
                String str = cosXmlResult.accessUrl;
                if (!str.contains("http") || !str.contains(HttpConstants.Scheme.HTTPS)) {
                    str = JPushConstants.HTTPS_PRE + str;
                }
                PictureUploader.this.f23043a.f23052e = true;
                PictureUploader.this.f23043a.f23049b = str;
                if (PictureUploader.this.f23044b != null) {
                    PictureUploader.this.f23044b.mo3663a(PictureUploader.this.f23043a);
                }
                if (PictureUploader.this.f23043a.f23055h != null) {
                    PictureUploader.this.f23043a.f23055h.mo3663a(PictureUploader.this.f23043a);
                }
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                PictureUploader.this.m3910b(AppManager.m4489h().getString(R.string.upload_fail));
            }
        });
    }
}
