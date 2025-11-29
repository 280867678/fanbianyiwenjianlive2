package com.wasai.apk.p429d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.p168a.p169a.JSON;
import com.tencent.qcloud.tim.uikit.modules.message.ImFilter;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfoUtil;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import org.slf4j.Marker;

/* renamed from: com.wasai.apk.d.g */
/* loaded from: classes2.dex */
public class IMFilterHelper implements ImFilter {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static IMFilterHelper f22091a;

    /* renamed from: b */
    private String f22092b;

    /* renamed from: a */
    public static IMFilterHelper m4432a() {
        if (f22091a == null) {
            synchronized (IMFilterHelper.class) {
                if (f22091a == null) {
                    f22091a = new IMFilterHelper();
                }
            }
        }
        return f22091a;
    }

    private IMFilterHelper() {
        MessageInfoUtil.setImFilter(this);
    }

    /* renamed from: a */
    public void m4430a(Context context, String str) {
        this.f22092b = str;
        SharedPreferenceHelper.m4318k(context, str);
    }

    /* renamed from: a */
    public String m4431a(Context context) {
        if (!TextUtils.isEmpty(this.f22092b)) {
            return this.f22092b;
        }
        String o = SharedPreferenceHelper.m4312o(context);
        if (!TextUtils.isEmpty(o)) {
            this.f22092b = o;
        }
        return o;
    }

    /* renamed from: b */
    public String m4428b(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        String a = m4431a(context);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(a)) {
            String[] split = a.split("\\|");
            if (split.length > 0) {
                String str2 = str;
                for (String str3 : split) {
                    if (str2.contains(str3)) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < str3.length(); i++) {
                            sb.append(Marker.ANY_MARKER);
                        }
                        str2 = str2.replace(str3, sb.toString());
                    }
                }
                str = str2;
            }
        }
        C6047k.m3851a("耗时: " + (System.currentTimeMillis() - currentTimeMillis));
        return str;
    }

    /* renamed from: b */
    public final void m4429b() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21886cB).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.d.g.1
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                C6047k.m3851a("IM过滤词: " + JSON.m17447a(baseResponse));
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    String str = baseResponse.m_object;
                    if (!TextUtils.isEmpty(str) && str.contains("|")) {
                        IMFilterHelper.m4432a().m4430a(AppManager.m4489h(), str);
                    }
                }
            }
        });
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.message.ImFilter
    public String switchFilterWord(String str) {
        return m4428b(AppManager.m4489h(), str);
    }
}
