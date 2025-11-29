package com.gen.p172mh.webapps.pugins;

import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Base64;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Request;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.gen.p172mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.gson.Gson;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.gen.mh.webapps.pugins.e */
/* loaded from: classes4.dex */
public class C5765e extends Plugin {

    /* renamed from: b */
    public static int f16787b = 100001;

    /* renamed from: a */
    public Map<Integer, Request> f16788a = new HashMap();

    public C5765e() {
        super("request");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        byte[] decode;
        byte[] bytes;
        byte[] bytes2;
        byte[] bytes3;
        byte[] decode2;
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("url");
        Request.Body body = null;
        if (str2 == null) {
            bVar.response(null);
            return;
        }
        String str3 = (String) map.get("method");
        String upperCase = str3 == null ? "GET" : str3.toUpperCase();
        String str4 = (String) map.get("handler_key");
        String str5 = (String) ((Map) map.get("header")).get("Content-Type");
        if (TextUtils.isEmpty(str5)) {
            str5 = "application/x-www-form-urlencoded";
        }
        int intValue = map.get("id") != null ? ((Number) map.get("id")).intValue() : 0;
        String str6 = (String) map.get("type");
        String str7 = (String) map.get("dataType");
        if (str7 == null) {
            str7 = "text";
        }
        String str8 = (String) map.get(C6639b.f21507c);
        if (!upperCase.equals("GET") && str8 != null && !str8.isEmpty()) {
            if (str7.equals("arraybuffer")) {
                body = new Request.Body();
                body.contentType = str5;
                body.inputStream = new ByteArrayInputStream(Base64.decode(str8, 0));
                body.contentLength = decode2.length;
            } else if (str7.equals("text")) {
                body = new Request.Body();
                body.contentType = str5;
                body.inputStream = new ByteArrayInputStream(str8.getBytes());
                body.contentLength = bytes3.length;
            } else if (str7.equals("json")) {
                body = new Request.Body();
                body.contentType = str5;
                body.inputStream = new ByteArrayInputStream(str8.getBytes());
                body.contentLength = bytes2.length;
            } else if (str7.equals("urlencoded")) {
                body = new Request.Body();
                body.contentType = str5;
                body.inputStream = new ByteArrayInputStream(str8.getBytes());
                body.contentLength = bytes.length;
            } else if (str7.equals("formdata")) {
                body = new Request.Body();
                body.contentType = str5;
                body.inputStream = new ByteArrayInputStream(Base64.decode(str8, 0));
                body.contentLength = decode.length;
            }
        }
        Map<String, Object> map2 = (Map) map.get("header");
        int intValue2 = map.get("timeout") != null ? ((Number) map.get("timeout")).intValue() : 0;
        if (str2.startsWith("/")) {
            str2 = "http://" + ResourcesLoader.WORK_HOST + "/" + str2;
        }
        if (str6 == null) {
            m51485a(str2, str4, upperCase, map2, body, bVar, intValue2);
        } else if (str6.equals("stop") && this.f16788a.get(Integer.valueOf(intValue)) != null) {
            this.f16788a.get(Integer.valueOf(intValue)).cancel();
        }
    }

    /* renamed from: a */
    private void m51485a(String str, final String str2, String str3, Map<String, Object> map, Request.Body body, Plugin.AbstractC5681b bVar, int i) {
        try {
            final Request request = new Request();
            request.setUrl(new URL(str));
            if (i != 0) {
                request.setTimeout(i);
            }
            request.setMethod(str3);
            if (map != null) {
                for (String str4 : map.keySet()) {
                    if (map.get(str4) instanceof Number) {
                        request.setRequestHeaders(str4, JSONObject.numberToString((Number) map.get(str4)));
                    } else {
                        request.setRequestHeaders(str4, map.get(str4).toString());
                    }
                }
            }
            if (body != null) {
                request.setBody(body);
            }
            request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapps.pugins.e.1

                /* renamed from: a */
                Map<String, List<String>> f16789a;

                /* renamed from: b */
                String f16790b;

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public boolean onReceiveResponse(Request.Response response) {
                    this.f16789a = response.headers;
                    this.f16790b = response.responseUrl.toString();
                    return true;
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onFail(int i2, String str5) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(TransferTable.f7661e, Integer.valueOf(i2));
                    hashMap.put("error", str5);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", "complete");
                    hashMap2.put("data", hashMap);
                    C5765e.this.getExecutor().executeEvent(str2, hashMap2, null);
                    C5765e.this.f16788a.remove(request);
                    Logger.m51442e("onFail", i2 + "|" + str5);
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onComplete(int i2, byte[] bArr) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(TransferTable.f7661e, Integer.valueOf(i2));
                    hashMap.put("data", Base64.encodeToString(bArr, 0));
                    HashMap hashMap2 = new HashMap();
                    Map<String, List<String>> map2 = this.f16789a;
                    if (map2 != null) {
                        for (String str5 : map2.keySet()) {
                            hashMap2.put(str5, Utils.join(this.f16789a.get(str5)));
                        }
                    }
                    hashMap.put("headers", hashMap2);
                    hashMap.put("responseURL", this.f16790b);
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("type", "complete");
                    hashMap3.put("data", hashMap);
                    C5765e.this.getExecutor().executeEvent(str2, hashMap3, null);
                    C5765e.this.f16788a.remove(request);
                }

                @Override // com.gen.p172mh.webapps.utils.Request.RequestListener
                public void onProgress(long j, long j2) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("loaded", Long.valueOf(j));
                    hashMap.put("total", Long.valueOf(j2));
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", NotificationCompat.CATEGORY_PROGRESS);
                    hashMap2.put("data", hashMap);
                    C5765e.this.getExecutor().executeEvent(str2, hashMap2, null);
                }
            });
            request.start();
            f16787b++;
            HashMap hashMap = new HashMap();
            hashMap.put("id", Integer.valueOf(f16787b));
            bVar.response(hashMap);
            this.f16788a.put(Integer.valueOf(f16787b), request);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            bVar.response(null);
        } catch (JSONException e2) {
            e2.printStackTrace();
            bVar.response(null);
        }
    }
}
