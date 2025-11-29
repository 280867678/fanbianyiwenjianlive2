package com.wasai.apk.p429d;

import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import p054c.Call;

/* renamed from: com.wasai.apk.d.k */
/* loaded from: classes2.dex */
public class MessageHelper {
    /* renamed from: c */
    private static void m4384c(final OnCommonListener aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("page", 1);
        OkHttpUtils.m387e().m380a(ChatApi.f21870bm).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.d.k.1
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                MessageHelper.m4383d(OnCommonListener.this);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                MessageHelper.m4383d(OnCommonListener.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m4383d(final OnCommonListener aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21881bx).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.d.k.2
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                OnCommonListener aVar2 = OnCommonListener.this;
                if (aVar2 != null) {
                    aVar2.mo3663a(null);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                OnCommonListener aVar2 = OnCommonListener.this;
                if (aVar2 != null) {
                    aVar2.mo3663a(null);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m4386a(OnCommonListener aVar) {
        m4384c(aVar);
    }
}
