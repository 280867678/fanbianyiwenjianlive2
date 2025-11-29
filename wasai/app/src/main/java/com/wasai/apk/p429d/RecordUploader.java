package com.wasai.apk.p429d;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;

/* renamed from: com.wasai.apk.d.n */
/* loaded from: classes2.dex */
public class RecordUploader {

    /* renamed from: a */
    private static RecordUploader f22118a;

    /* renamed from: b */
    private boolean f22119b;

    private RecordUploader() {
        f22118a = this;
    }

    /* renamed from: a */
    public static RecordUploader m4365a() {
        if (f22118a == null) {
            new RecordUploader();
        }
        return f22118a;
    }

    /* renamed from: b */
    public final void m4362b() {
        final SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(AppManager.m4489h());
        this.f22119b = defaultSharedPreferences.getBoolean("save_record_data", false);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21887cC).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.d.n.1
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                if (baseResponse != null) {
                    boolean z = true;
                    if (baseResponse.m_istatus == 1) {
                        try {
                            JSONObject b = JSON.m17434b(baseResponse.m_object);
                            RecordUploader nVar = RecordUploader.this;
                            if (b.m16960g("t_sound_recording_switch") != 1) {
                                z = false;
                            }
                            nVar.f22119b = z;
                            defaultSharedPreferences.edit().putBoolean("save_record_data", RecordUploader.this.f22119b).apply();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });
    }
}
