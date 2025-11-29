package com.gg.ssp.net;

import android.content.Context;
import android.text.TextUtils;
import com.gg.ssp.a.d;
import com.gg.ssp.config.a;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.net.x.d.m;
import org.json.JSONObject;

/* compiled from: SspNetUtils */
public class e {
    public static SspEntity a(String str) {
        return a(str, false);
    }

    public static SspEntity a(String str, boolean z) {
        SspEntity sspEntity;
        JSONObject a = a(a.c(), a.a(str, z));
        if (a == null) {
            return null;
        }
        int optInt = a.optInt("code");
        if (optInt == 0) {
            sspEntity = com.gg.ssp.a.a.a(a);
            if (sspEntity != null) {
                sspEntity.setCode(optInt);
                sspEntity.setMessage("success");
            }
        } else {
            sspEntity = new SspEntity();
            sspEntity.setCode(optInt);
            sspEntity.setMessage(a.a(optInt));
        }
        try {
            d.a("response：" + str + "$" + a.toString());
            return sspEntity;
        } catch (Exception e) {
            e.printStackTrace();
            return sspEntity;
        }
    }

    public static JSONObject a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            m mVar = new m(str);
            mVar.a(8000);
            mVar.b(8000);
            mVar.a(jSONObject.toString());
            return (JSONObject) com.gg.ssp.net.x.a.d().b(mVar, JSONObject.class);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static JSONObject b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            m mVar = new m(str);
            mVar.a(8000);
            mVar.b(8000);
            return (JSONObject) com.gg.ssp.net.x.a.d().a(mVar, JSONObject.class);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static void a(Context context, String str, String str2, SspEntity.BidsBean bidsBean) {
        com.gg.ssp.net.x.a.c().a(new f(str, bidsBean, str2, context));
    }
}
