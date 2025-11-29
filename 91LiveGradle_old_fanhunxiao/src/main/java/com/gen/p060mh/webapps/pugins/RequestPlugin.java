package com.gen.p060mh.webapps.pugins;

import android.support.p002v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Base64;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.Request;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.gen.p060mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.gen.mh.webapps.pugins.RequestPlugin */
public class RequestPlugin extends Plugin {
    public static int requestId = 100001;
    public Map<Integer, Request> requestMap = new HashMap();

    public RequestPlugin() {
        super("request");
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        String str2;
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str3 = (String) map.get("url");
        Request.Body body = null;
        if (str3 == null) {
            pluginCallback.response(null);
            return;
        }
        String str4 = (String) map.get("method");
        if (str4 == null) {
            str2 = "GET";
        } else {
            str2 = str4.toUpperCase();
        }
        String str5 = (String) map.get("handler_key");
        String str6 = (String) ((Map) map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER)).get("Content-Type");
        if (TextUtils.isEmpty(str6)) {
            str6 = "application/x-www-form-urlencoded";
        }
        int intValue = map.get(DatabaseFieldConfigLoader.FIELD_NAME_ID) != null ? ((Number) map.get(DatabaseFieldConfigLoader.FIELD_NAME_ID)).intValue() : 0;
        String str7 = (String) map.get("type");
        String str8 = (String) map.get("dataType");
        if (str8 == null) {
            str8 = "text";
        }
        String str9 = (String) map.get("body");
        if (!str2.equals("GET") && str9 != null && !str9.isEmpty()) {
            if (str8.equals("arraybuffer")) {
                body = new Request.Body();
                body.contentType = str6;
                byte[] decode = Base64.decode(str9, 0);
                body.inputStream = new ByteArrayInputStream(decode);
                body.contentLength = (long) decode.length;
            } else if (str8.equals("text")) {
                body = new Request.Body();
                body.contentType = str6;
                byte[] bytes = str9.getBytes();
                body.inputStream = new ByteArrayInputStream(bytes);
                body.contentLength = (long) bytes.length;
            } else if (str8.equals("json")) {
                body = new Request.Body();
                body.contentType = str6;
                byte[] bytes2 = str9.getBytes();
                body.inputStream = new ByteArrayInputStream(bytes2);
                body.contentLength = (long) bytes2.length;
            } else if (str8.equals("urlencoded")) {
                body = new Request.Body();
                body.contentType = str6;
                byte[] bytes3 = str9.getBytes();
                body.inputStream = new ByteArrayInputStream(bytes3);
                body.contentLength = (long) bytes3.length;
            } else if (str8.equals("formdata")) {
                body = new Request.Body();
                body.contentType = str6;
                byte[] decode2 = Base64.decode(str9, 0);
                body.inputStream = new ByteArrayInputStream(decode2);
                body.contentLength = (long) decode2.length;
            }
        }
        Map<String, Object> map2 = (Map) map.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER);
        int intValue2 = map.get("timeout") != null ? ((Number) map.get("timeout")).intValue() : 0;
        if (str3.startsWith("/")) {
            str3 = "http://" + ResourcesLoader.WORK_HOST + "/" + str3;
        }
        if (str7 == null) {
            createRequest(str3, str5, str2, map2, body, pluginCallback, intValue2);
        } else if (str7.equals("stop") && this.requestMap.get(Integer.valueOf(intValue)) != null) {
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
            request.setRequestListener(new Request.RequestListener() {
                /* class com.gen.p060mh.webapps.pugins.RequestPlugin.C18071 */
                Map<String, List<String>> responseHeader;
                String url;

                @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                public boolean onReceiveResponse(Request.Response response) {
                    this.responseHeader = response.headers;
                    this.url = response.responseUrl.toString();
                    return true;
                }

                @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                public void onFail(int i, String str) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("state", Integer.valueOf(i));
                    hashMap.put("error", str);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", "complete");
                    hashMap2.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, hashMap2, null);
                    RequestPlugin.this.requestMap.remove(request);
                    Logger.m1710e("onFail", i + "|" + str);
                }

                @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                public void onComplete(int i, byte[] bArr) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("state", Integer.valueOf(i));
                    hashMap.put("data", Base64.encodeToString(bArr, 0));
                    HashMap hashMap2 = new HashMap();
                    Map<String, List<String>> map = this.responseHeader;
                    if (map != null) {
                        for (String str : map.keySet()) {
                            hashMap2.put(str, Utils.join(this.responseHeader.get(str)));
                        }
                    }
                    hashMap.put("headers", hashMap2);
                    hashMap.put("responseURL", this.url);
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("type", "complete");
                    hashMap3.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, hashMap3, null);
                    RequestPlugin.this.requestMap.remove(request);
                }

                @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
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
            hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, Integer.valueOf(requestId));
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
