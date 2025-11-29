package com.wasai.apk.p436j.p437a;

import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.log.C6080Ls;
import com.wasai.apk.p429d.NasiBugly;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6047k;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: com.wasai.apk.j.a.a */
/* loaded from: classes2.dex */
public class NLog {
    /* renamed from: a */
    public static void m3924a(final String str) {
        C6080Ls.upLoadLog(str, new C6080Ls.UploadReportFileWithQQ() { // from class: com.wasai.apk.j.a.a.1
            @Override // com.wasai.apk.log.C6080Ls.UploadReportFileWithQQ
            public void onUload(final String str2) {
                String str3 = new SimpleDateFormat("yyyy/MM/dd/HHmmss").format(Calendar.getInstance().getTime()) + "-" + AppManager.m4489h().m4491f().t_id;
                Throwable th = new Throwable(str3 + " " + str);
                StringBuilder sb = new StringBuilder();
                sb.append(AppManager.m4489h().m4491f().t_id);
                sb.append("");
                NasiBugly.m4379a("userid", sb.toString());
                NasiBugly.m4378a(th);
                PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/androidLog/" + str3, str2);
                putObjectRequest.setSign(600L, null, null);
                QServiceCfg.m3977a(AppManager.m4489h()).m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.j.a.a.1.1
                    @Override // com.tencent.cos.xml.listener.CosXmlResultListener
                    public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                        try {
                            new File(str2).delete();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.tencent.cos.xml.listener.CosXmlResultListener
                    public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                        String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                        C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                    }
                });
            }
        });
    }
}
