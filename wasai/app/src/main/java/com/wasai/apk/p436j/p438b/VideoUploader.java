package com.wasai.apk.p436j.p438b;

import android.text.TextUtils;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p439k.TXUGCPublish;
import com.wasai.apk.p439k.TXUGCPublishTypeDef;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.io.File;
import java.util.HashMap;
import p054c.Call;

/* renamed from: com.wasai.apk.j.b.d */
/* loaded from: classes2.dex */
public class VideoUploader {

    /* renamed from: a */
    private UploadTask f23058a;

    /* renamed from: b */
    private OnCommonListener<UploadTask> f23059b;

    /* renamed from: a */
    public final void m3902a(UploadTask cVar, OnCommonListener<UploadTask> aVar) {
        this.f23058a = cVar;
        this.f23059b = aVar;
        try {
            String str = cVar.f23054g;
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (!file.exists()) {
                    m3898a(AppManager.m4489h().getString(R.string.file_not_exist));
                } else if ((file.length() / 1024.0d) / 1024.0d > 50.0d) {
                    m3898a(AppManager.m4489h().getString(R.string.file_too_big));
                } else {
                    if (file.getName().contains(" ")) {
                        File file2 = new File(file.getParentFile().getPath(), file.getName().replace(" ", ""));
                        if (file.renameTo(file2)) {
                            str = file2.getPath();
                        }
                    }
                    m3895b(str);
                }
            } else {
                m3898a(AppManager.m4489h().getString(R.string.upload_fail));
            }
        } catch (Exception e) {
            e.printStackTrace();
            m3898a(AppManager.m4489h().getString(R.string.upload_fail));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3898a(String str) {
        UploadTask cVar = this.f23058a;
        cVar.f23053f = str;
        OnCommonListener<UploadTask> aVar = this.f23059b;
        if (aVar != null) {
            aVar.mo3663a(cVar);
        }
        if (this.f23058a.f23055h != null) {
            this.f23058a.f23055h.mo3663a(this.f23058a);
        }
    }

    /* renamed from: b */
    private void m3895b(final String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21757F).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new StringCallback() { // from class: com.wasai.apk.j.b.d.1
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                VideoUploader.this.m3898a(AppManager.m4489h().getString(R.string.system_error));
            }

            /* renamed from: a */
            public void onResponse(String str2, int i) {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject b = JSON.m17434b(str2);
                    if (b.m16961f("m_istatus").intValue() == 1) {
                        String h = b.m16959h("m_object");
                        if (!TextUtils.isEmpty(h)) {
                            VideoUploader.this.m3897a(h, str);
                        } else {
                            VideoUploader.this.m3898a(AppManager.m4489h().getString(R.string.upload_fail));
                        }
                    } else {
                        VideoUploader.this.m3898a(AppManager.m4489h().getString(R.string.upload_fail));
                    }
                } else {
                    VideoUploader.this.m3898a(AppManager.m4489h().getString(R.string.upload_fail));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3897a(String str, String str2) {
        TXUGCPublish aVar = new TXUGCPublish(AppManager.m4489h(), "carol_android");
        aVar.m3788a(new TXUGCPublishTypeDef.AbstractC6075a() { // from class: com.wasai.apk.j.b.d.2
            @Override // com.wasai.apk.p439k.TXUGCPublishTypeDef.AbstractC6075a
            /* renamed from: a */
            public void mo3693a(long j, long j2) {
                VideoUploader.this.f23058a.m3905a((int) ((j * 100) / j2));
            }

            @Override // com.wasai.apk.p439k.TXUGCPublishTypeDef.AbstractC6075a
            /* renamed from: a */
            public void mo3692a(TXUGCPublishTypeDef.C6077c cVar) {
                if (cVar.f23222a == 0) {
                    VideoUploader.this.f23058a.f23052e = true;
                    VideoUploader.this.f23058a.f23048a = cVar.f23224c;
                    VideoUploader.this.f23058a.f23050c = cVar.f23226e;
                    VideoUploader.this.f23058a.f23049b = cVar.f23225d;
                    if (VideoUploader.this.f23059b != null) {
                        VideoUploader.this.f23059b.mo3663a(VideoUploader.this.f23058a);
                    }
                    if (VideoUploader.this.f23058a.f23055h != null) {
                        VideoUploader.this.f23058a.f23055h.mo3663a(VideoUploader.this.f23058a);
                        return;
                    }
                    return;
                }
                VideoUploader dVar = VideoUploader.this;
                dVar.m3898a(AppManager.m4489h().getString(R.string.upload_fail) + cVar.f23222a);
            }
        });
        TXUGCPublishTypeDef.C6076b bVar = new TXUGCPublishTypeDef.C6076b();
        bVar.f23216a = str;
        bVar.f23217b = str2;
        int a = aVar.m3787a(bVar);
        if (a != 0) {
            C6047k.m3851a("发布失败，错误码：" + a);
        }
    }
}
