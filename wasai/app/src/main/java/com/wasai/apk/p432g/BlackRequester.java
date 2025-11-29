package com.wasai.apk.p432g;

import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* renamed from: com.wasai.apk.g.c */
/* loaded from: classes2.dex */
public class BlackRequester {
    /* renamed from: a */
    public void m4040a(int i, final boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", AppManager.m4489h().m4491f().t_id + "");
        if (z) {
            hashMap.put("cover_userId", i + "");
        } else {
            hashMap.put("t_id", i + "");
        }
        OkHttpUtils.m387e().m380a(z ? ChatApi.f21935cy : ChatApi.f21885cA).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.g.c.1
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3820a(baseResponse.m_strMessage);
                } else {
                    BlackRequester.this.mo4039a(baseResponse, z);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(AppManager.m4489h(), (int) R.string.system_error);
            }
        });
    }

    /* renamed from: a */
    public void mo4039a(BaseResponse baseResponse, boolean z) {
        ToastUtil.m3821a(AppManager.m4489h(), baseResponse.m_strMessage);
    }
}
