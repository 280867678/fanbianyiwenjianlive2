package com.one.cucumber;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.alipay.sdk.p086g.C2773a;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.entity.KeyValue;
import com.one.cucumber.utils.C10624ag;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import okhttp3.AbstractC19973ac;
import okhttp3.C19971ab;
import okhttp3.C20151s;
import okhttp3.C20160x;
import okhttp3.C20164z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.d */
/* loaded from: classes4.dex */
public class C8924d {

    /* renamed from: a */
    Context f29420a;

    /* renamed from: b */
    private final long f29421b = 120000;

    /* renamed from: c */
    private String f29422c;

    public C8924d(Context context, String str) {
        this.f29422c = "";
        this.f29420a = context;
        this.f29422c = str;
        new Timer().schedule(new TimerTask() { // from class: com.one.cucumber.d.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                ((Activity) C8924d.this.f29420a).runOnUiThread(new Runnable() { // from class: com.one.cucumber.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C8924d.this.m41409a();
                    }
                });
            }
        }, 0L, 120000L);
    }

    /* renamed from: a */
    public void m41408a(String str) {
        int i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getString("name").equals("pork.appCC")) {
                String string = jSONObject.getString("AtkTh");
                JSONArray jSONArray = jSONObject.getJSONArray("AtkUrls");
                int length = jSONArray.length();
                int i2 = length > 2 ? 2 : length;
                ArrayList<KeyValue> arrayList = null;
                ArrayList<KeyValue> arrayList2 = null;
                int i3 = 0;
                while (i3 < i2) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    if (jSONObject2 != null) {
                        final String a = m41405a(jSONObject2, "url");
                        final String a2 = m41405a(jSONObject2, "method");
                        final String a3 = m41405a(jSONObject2, "type");
                        JSONObject jSONObject3 = !jSONObject2.isNull("headers") ? jSONObject2.getJSONObject("headers") : null;
                        JSONObject jSONObject4 = !jSONObject2.isNull(C6639b.f21507c) ? jSONObject2.getJSONObject(C6639b.f21507c) : null;
                        if (jSONObject3 != null) {
                            arrayList = m41406a(jSONObject3);
                        }
                        final ArrayList<KeyValue> arrayList3 = arrayList;
                        ArrayList<KeyValue> a4 = jSONObject4 != null ? m41406a(jSONObject4) : arrayList2;
                        final JSONObject jSONObject5 = jSONObject4;
                        final ArrayList<KeyValue> arrayList4 = a4;
                        i = i3;
                        TimerTask timerTask = new TimerTask() { // from class: com.one.cucumber.d.2
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                C8924d.this.m41404b(a, a2, a3, arrayList3, arrayList4, jSONObject5);
                            }
                        };
                        int parseInt = Integer.parseInt(string);
                        if (parseInt > 3) {
                            parseInt = 3;
                        }
                        for (int i4 = 0; i4 < parseInt; i4++) {
                            new Timer().schedule(timerTask, 0L);
                        }
                        arrayList = arrayList3;
                        arrayList2 = a4;
                    } else {
                        i = i3;
                    }
                    i3 = i + 1;
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public String m41405a(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    /* renamed from: a */
    public ArrayList<KeyValue> m41406a(JSONObject jSONObject) throws JSONException {
        Iterator<String> keys = jSONObject.keys();
        ArrayList<KeyValue> arrayList = new ArrayList<>();
        while (keys.hasNext()) {
            String next = keys.next();
            arrayList.add(new KeyValue(next, jSONObject.getString(next)));
        }
        return arrayList;
    }

    @SuppressLint({"JavascriptInterface"})
    /* renamed from: a */
    public void m41409a() {
        WebView webView = new WebView(this.f29420a);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.loadUrl(this.f29422c);
        webView.addJavascriptInterface(this, "android");
    }

    @JavascriptInterface
    public void startFunction(String str) {
        C10624ag.m36652e(str);
        m41408a(str);
    }

    /* renamed from: a */
    public void m41407a(String str, String str2, String str3, ArrayList<KeyValue> arrayList, ArrayList<KeyValue> arrayList2, JSONObject jSONObject) {
        AbstractC19973ac acVar;
        C19971ab abVar;
        C20164z zVar = new C20164z();
        C19971ab.C19972a a = new C19971ab.C19972a().m8558a(str);
        for (int i = 0; i < arrayList.size(); i++) {
            a = a.m8548b(arrayList.get(i).getKey(), arrayList.get(i).getValue());
        }
        if (str3 == null || !str3.equals("json")) {
            C20151s.C20152a aVar = new C20151s.C20152a();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                aVar.m7760a(arrayList2.get(i2).getKey(), arrayList2.get(i2).getValue());
            }
            acVar = aVar.m7761a();
        } else {
            acVar = AbstractC19973ac.create(C20160x.m7622b("application/json; charset=utf-8"), jSONObject.toString());
        }
        if (str2 == null || !str2.toUpperCase().equals("POST")) {
            abVar = a.m8544d();
        } else {
            abVar = a.m8554a(acVar).m8544d();
        }
        try {
            C10624ag.m36652e("");
            zVar.mo7596a(abVar).mo8429b().m8531h();
        } catch (IOException e) {
            C10624ag.m36652e(e.toString());
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m41404b(String str, String str2, String str3, ArrayList<KeyValue> arrayList, ArrayList<KeyValue> arrayList2, JSONObject jSONObject) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        MalformedURLException e;
        IOException e2;
        C10624ag.m36652e(Thread.currentThread());
        HttpURLConnection httpURLConnection2 = null;
        String str4 = null;
        httpURLConnection2 = null;
        httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
            }
            try {
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod(str2.toUpperCase());
                if (str3 == null || !str3.equals("json")) {
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                } else {
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                }
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        KeyValue keyValue = arrayList.get(i);
                        httpURLConnection.setRequestProperty(keyValue.getKey(), keyValue.getValue());
                    }
                }
                if (arrayList2 != null) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        KeyValue keyValue2 = arrayList2.get(i2);
                        str4 = i2 == 0 ? keyValue2.getKey() + "=" + keyValue2.getValue() : str4 + C2773a.f5664b + keyValue2.getKey() + "=" + keyValue2.getValue();
                    }
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    if (str3 == null || !str3.equals("json")) {
                        dataOutputStream.writeBytes(str4);
                    } else {
                        dataOutputStream.writeBytes(jSONObject.toString());
                    }
                    dataOutputStream.flush();
                    dataOutputStream.close();
                }
                httpURLConnection.setConnectTimeout(30);
                httpURLConnection.getInputStream();
                httpURLConnection.getResponseCode();
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } catch (MalformedURLException e3) {
                e = e3;
                httpURLConnection2 = httpURLConnection;
                e.printStackTrace();
                if (httpURLConnection2 == null) {
                    return;
                }
                httpURLConnection2.disconnect();
            } catch (IOException e4) {
                e2 = e4;
                httpURLConnection2 = httpURLConnection;
                e2.printStackTrace();
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Throwable th3) {
                th = th3;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (MalformedURLException e5) {
            e = e5;
        } catch (IOException e6) {
            e2 = e6;
        }
    }
}
