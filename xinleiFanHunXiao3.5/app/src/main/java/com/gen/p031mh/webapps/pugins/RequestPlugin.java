package com.gen.p031mh.webapps.pugins;

import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.packet.AbstractC1022e;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.utils.Logger;
import com.gen.p031mh.webapps.utils.Request;
import com.gen.p031mh.webapps.utils.ResourcesLoader;
import com.gen.p031mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.gen.mh.webapps.pugins.RequestPlugin */
/* loaded from: classes7.dex */
public class RequestPlugin extends Plugin {
    public static int requestId = 100001;
    public Map<Integer, Request> requestMap = new HashMap();

    public RequestPlugin() {
        super("request");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        byte[] decode;
        byte[] bytes;
        byte[] bytes2;
        byte[] bytes3;
        byte[] decode2;
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("url");
        Request.Body body = null;
        if (str2 == null) {
            pluginCallback.response(null);
            return;
        }
        String str3 = (String) map.get(AbstractC1022e.f549q);
        String upperCase = str3 == null ? HttpMethods.GET : str3.toUpperCase();
        String str4 = (String) map.get("handler_key");
        String str5 = (String) ((Map) map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER)).get("Content-Type");
        if (TextUtils.isEmpty(str5)) {
            str5 = "application/x-www-form-urlencoded";
        }
        int intValue = map.get("id") != null ? ((Number) map.get("id")).intValue() : 0;
        String str6 = (String) map.get("type");
        String str7 = (String) map.get("dataType");
        if (str7 == null) {
            str7 = "text";
        }
        String str8 = (String) map.get(TtmlNode.TAG_BODY);
        if (!upperCase.equals(HttpMethods.GET) && str8 != null && !str8.isEmpty()) {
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
        Map<String, Object> map2 = (Map) map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
        int intValue2 = map.get("timeout") != null ? ((Number) map.get("timeout")).intValue() : 0;
        if (str2.startsWith("/")) {
            str2 = "http://" + ResourcesLoader.WORK_HOST + "/" + str2;
        }
        if (str6 == null) {
            createRequest(str2, str4, upperCase, map2, body, pluginCallback, intValue2);
        } else if (str6.equals("stop") && this.requestMap.get(Integer.valueOf(intValue)) != null) {
            this.requestMap.get(Integer.valueOf(intValue)).cancel();
        }
    }

    private void createRequest(String str, final String str2, String str3, Map<String, Object> map, Request.Body body, Plugin.PluginCallback pluginCallback, int i) {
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
            request.setRequestListener(new Request.RequestListener() { // from class: com.gen.mh.webapps.pugins.RequestPlugin.1
                Map<String, List<String>> responseHeader;
                String url;

                @Override // com.gen.p031mh.webapps.utils.Request.RequestListener
                public boolean onReceiveResponse(Request.Response response) {
                    this.responseHeader = response.headers;
                    this.url = response.responseUrl.toString();
                    return true;
                }

                @Override // com.gen.p031mh.webapps.utils.Request.RequestListener
                public void onFail(int i2, String str5) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(TransferTable.COLUMN_STATE, Integer.valueOf(i2));
                    hashMap.put("error", str5);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", PlayRecord.FLOW_TAG_COMPLETE);
                    hashMap2.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, hashMap2, null);
                    RequestPlugin.this.requestMap.remove(request);
                    Logger.m1535e("onFail", i2 + "|" + str5);
                }

                @Override // com.gen.p031mh.webapps.utils.Request.RequestListener
                public void onComplete(int i2, byte[] bArr) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(TransferTable.COLUMN_STATE, Integer.valueOf(i2));
                    hashMap.put("data", Base64.encodeToString(bArr, 0));
                    HashMap hashMap2 = new HashMap();
                    Map<String, List<String>> map2 = this.responseHeader;
                    if (map2 != null) {
                        for (String str5 : map2.keySet()) {
                            hashMap2.put(str5, Utils.join(this.responseHeader.get(str5)));
                        }
                    }
                    hashMap.put("headers", hashMap2);
                    hashMap.put("responseURL", this.url);
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("type", PlayRecord.FLOW_TAG_COMPLETE);
                    hashMap3.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, hashMap3, null);
                    RequestPlugin.this.requestMap.remove(request);
                }

                @Override // com.gen.p031mh.webapps.utils.Request.RequestListener
                public void onProgress(long j, long j2) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("loaded", Long.valueOf(j));
                    hashMap.put("total", Long.valueOf(j2));
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", NotificationCompat.CATEGORY_PROGRESS);
                    hashMap2.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, hashMap2, null);
                }
            });
            request.start();
            requestId++;
            HashMap hashMap = new HashMap();
            hashMap.put("id", Integer.valueOf(requestId));
            pluginCallback.response(hashMap);
            this.requestMap.put(Integer.valueOf(requestId), request);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            pluginCallback.response(null);
        } catch (JSONException e2) {
            e2.printStackTrace();
            pluginCallback.response(null);
        }
    }
}
