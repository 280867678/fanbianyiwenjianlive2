package com.amap.api.p213a.p214a;

import android.content.Context;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import org.json.JSONException;
import org.json.JSONObject;

@EntityClass(m14729a = "update_item", m14728b = true)
/* renamed from: com.amap.api.a.a.ar */
/* loaded from: classes.dex */
public class UpdateItem extends DTInfo {

    /* renamed from: n */
    private String f8678n = "";

    /* renamed from: o */
    private Context f8679o;

    public UpdateItem() {
    }

    public UpdateItem(OfflineMapCity offlineMapCity, Context context) {
        this.f8679o = context;
        this.f8687a = offlineMapCity.getCity();
        this.f8689c = offlineMapCity.getAdcode();
        this.f8688b = offlineMapCity.getUrl();
        this.f8693g = offlineMapCity.getSize();
        this.f8691e = offlineMapCity.getVersion();
        this.f8697k = offlineMapCity.getCode();
        this.f8695i = 0;
        this.f8698l = offlineMapCity.getState();
        this.f8696j = offlineMapCity.getcompleteCode();
        this.f8699m = offlineMapCity.getPinyin();
        m16064a();
    }

    public UpdateItem(OfflineMapProvince offlineMapProvince, Context context) {
        this.f8679o = context;
        this.f8687a = offlineMapProvince.getProvinceName();
        this.f8689c = offlineMapProvince.getProvinceCode();
        this.f8688b = offlineMapProvince.getUrl();
        this.f8693g = offlineMapProvince.getSize();
        this.f8691e = offlineMapProvince.getVersion();
        this.f8695i = 1;
        this.f8698l = offlineMapProvince.getState();
        this.f8696j = offlineMapProvince.getcompleteCode();
        this.f8699m = offlineMapProvince.getPinyin();
        m16064a();
    }

    /* renamed from: a */
    protected void m16064a() {
        String c = C2044en.m15379c(this.f8679o);
        this.f8690d = c + this.f8699m + ".zip.tmp";
    }

    /* renamed from: b */
    public String m16061b() {
        return this.f8678n;
    }

    /* renamed from: a */
    public void m16063a(String str) {
        this.f8678n = str;
    }

    /* renamed from: b */
    public void m16060b(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                if (!"".equals(str) && (jSONObject = new JSONObject(str).getJSONObject("file")) != null) {
                    this.f8687a = jSONObject.optString("title");
                    this.f8689c = jSONObject.optString(JThirdPlatFormInterface.KEY_CODE);
                    this.f8688b = jSONObject.optString(SocialConstants.PARAM_URL);
                    this.f8690d = jSONObject.optString("fileName");
                    this.f8692f = jSONObject.optLong("lLocalLength");
                    this.f8693g = jSONObject.optLong("lRemoteLength");
                    this.f8698l = jSONObject.optInt("mState");
                    this.f8691e = jSONObject.optString("version");
                    this.f8694h = jSONObject.optString("localPath");
                    this.f8678n = jSONObject.optString("vMapFileNames");
                    this.f8695i = jSONObject.optInt("isSheng");
                    this.f8696j = jSONObject.optInt("mCompleteCode");
                    this.f8697k = jSONObject.optString("mCityCode");
                    this.f8699m = m16062a(jSONObject, "pinyin");
                    if ("".equals(this.f8699m)) {
                        String substring = this.f8688b.substring(this.f8688b.lastIndexOf("/") + 1);
                        this.f8699m = substring.substring(0, substring.lastIndexOf("."));
                    }
                }
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "UpdateItem", "readFileToJSONObject");
                th.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public void m16059c() {
        Throwable th;
        IOException e;
        OutputStreamWriter outputStreamWriter;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("title", this.f8687a);
            jSONObject2.put(JThirdPlatFormInterface.KEY_CODE, this.f8689c);
            jSONObject2.put(SocialConstants.PARAM_URL, this.f8688b);
            jSONObject2.put("fileName", this.f8690d);
            jSONObject2.put("lLocalLength", this.f8692f);
            jSONObject2.put("lRemoteLength", this.f8693g);
            jSONObject2.put("mState", this.f8698l);
            jSONObject2.put("version", this.f8691e);
            jSONObject2.put("localPath", this.f8694h);
            if (this.f8678n != null) {
                jSONObject2.put("vMapFileNames", this.f8678n);
            }
            jSONObject2.put("isSheng", this.f8695i);
            jSONObject2.put("mCompleteCode", this.f8696j);
            jSONObject2.put("mCityCode", this.f8697k);
            jSONObject2.put("pinyin", this.f8699m);
            jSONObject.put("file", jSONObject2);
            File file = new File(this.f8690d + ".dt");
            file.delete();
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                try {
                    outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file, true), "utf-8");
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
            try {
                outputStreamWriter.write(jSONObject.toString());
                try {
                    outputStreamWriter.close();
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                }
            } catch (IOException e4) {
                e = e4;
                outputStreamWriter2 = outputStreamWriter;
                SDKLogHandler.m14807c(e, "UpdateItem", "saveJSONObjectToFile");
                e.printStackTrace();
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e5) {
                        e = e5;
                        e.printStackTrace();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            SDKLogHandler.m14807c(th4, "UpdateItem", "saveJSONObjectToFile parseJson");
            th4.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m16062a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject != null && jSONObject.has(str) && !"[]".equals(jSONObject.getString(str))) ? jSONObject.optString(str).trim() : "";
    }
}
