package com.wasai.apk.p432g;

import android.util.Log;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import p054c.Call;

/* renamed from: com.wasai.apk.g.d */
/* loaded from: classes2.dex */
public class FileUploader {
    /* renamed from: a */
    public static C5999a m4037a(String str, OnCommonListener<String> aVar) {
        String str2 = ".jpg";
        try {
            str2 = str.substring(str.lastIndexOf("."));
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
        C5999a aVar2 = new C5999a(str, "android" + AppManager.m4489h().m4491f().t_id + "_" + System.currentTimeMillis() + str2, aVar);
        aVar2.m4036a();
        return aVar2;
    }

    /* compiled from: FileUploader.java */
    /* renamed from: com.wasai.apk.g.d$a */
    /* loaded from: classes2.dex */
    public static class C5999a {

        /* renamed from: a */
        private String f22939a;

        /* renamed from: b */
        private String f22940b = ChatApi.f21902cR;

        /* renamed from: c */
        private String f22941c;

        /* renamed from: d */
        private OnCommonListener<String> f22942d;

        C5999a(String str, String str2, OnCommonListener<String> aVar) {
            this.f22939a = str;
            this.f22942d = aVar;
            this.f22941c = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m4036a() {
            File file = new File(this.f22939a);
            if (!file.exists()) {
                this.f22942d.mo3663a(null);
            } else {
                OkHttpUtils.m387e().m380a(this.f22940b).m381a(this).m376a("file", this.f22941c, file).m379b(HttpConstants.Header.CONTENT_TYPE, "multipart/form-data;").m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.g.d.a.1
                    /* renamed from: a */
                    public void onResponse(BaseResponse<String> baseResponse, int i) {
                        if (baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && C5999a.this.f22942d != null) {
                            C5999a.this.f22942d.mo3663a(baseResponse.m_object);
                        }
                    }

                    @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void onError(Call eVar, Exception exc, int i) {
                        if (C5999a.this.f22942d != null) {
                            C5999a.this.f22942d.mo3663a(null);
                        }
                    }

                    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
                    public void inProgress(float f, long j, int i) {
                        Log.d("uploader", "inProgress: " + f);
                    }
                });
            }
        }
    }
}
