package com.gen.mh.webapps.pugins;

import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.packet.e;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Request;
import com.gen.mh.webapps.utils.Request.Body;
import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.Utils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.ByteArrayInputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONObject;

public class RequestPlugin extends Plugin {
    public static int requestId = 100001;
    public Map<Integer, Request> requestMap = new HashMap();

    public RequestPlugin() {
        super("request");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("url");
        Body body = null;
        if (str2 == null) {
            pluginCallback.response(null);
            return;
        }
        String str3;
        String str4 = (String) map.get(e.q);
        String str5 = HttpMethods.GET;
        if (str4 == null) {
            str3 = str5;
        } else {
            str3 = str4.toUpperCase();
        }
        String str6 = (String) map.get("handler_key");
        str4 = TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER;
        String str7 = (String) ((Map) map.get(str4)).get("Content-Type");
        if (TextUtils.isEmpty(str7)) {
            str7 = "application/x-www-form-urlencoded";
        }
        String str8 = "id";
        int intValue = map.get(str8) != null ? ((Number) map.get(str8)).intValue() : 0;
        String str9 = (String) map.get("type");
        String str10 = (String) map.get("dataType");
        String str11 = "text";
        if (str10 == null) {
            str10 = str11;
        }
        String str12 = (String) map.get(TtmlNode.TAG_BODY);
        if (!(str3.equals(str5) || str12 == null || str12.isEmpty())) {
            byte[] decode;
            if (str10.equals("arraybuffer")) {
                body = new Body();
                body.contentType = str7;
                decode = Base64.decode(str12, 0);
                body.inputStream = new ByteArrayInputStream(decode);
                body.contentLength = (long) decode.length;
            } else if (str10.equals(str11)) {
                body = new Body();
                body.contentType = str7;
                decode = str12.getBytes();
                body.inputStream = new ByteArrayInputStream(decode);
                body.contentLength = (long) decode.length;
            } else if (str10.equals("json")) {
                body = new Body();
                body.contentType = str7;
                decode = str12.getBytes();
                body.inputStream = new ByteArrayInputStream(decode);
                body.contentLength = (long) decode.length;
            } else if (str10.equals("urlencoded")) {
                body = new Body();
                body.contentType = str7;
                decode = str12.getBytes();
                body.inputStream = new ByteArrayInputStream(decode);
                body.contentLength = (long) decode.length;
            } else if (str10.equals("formdata")) {
                body = new Body();
                body.contentType = str7;
                decode = Base64.decode(str12, 0);
                body.inputStream = new ByteArrayInputStream(decode);
                body.contentLength = (long) decode.length;
            }
        }
        Map map2 = (Map) map.get(str4);
        str5 = "timeout";
        int intValue2 = map.get(str5) != null ? ((Number) map.get(str5)).intValue() : 0;
        str = "/";
        if (str2.startsWith(str)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("http://");
            stringBuilder.append(ResourcesLoader.WORK_HOST);
            stringBuilder.append(str);
            stringBuilder.append(str2);
            str2 = stringBuilder.toString();
        }
        if (str9 == null) {
            createRequest(str2, str6, str3, map2, body, pluginCallback, intValue2);
        } else if (!(str9.equals("stop") == null || this.requestMap.get(Integer.valueOf(intValue)) == null)) {
            ((Request) this.requestMap.get(Integer.valueOf(intValue))).cancel();
        }
    }

    private void createRequest(String str, final String str2, String str3, Map<String, Object> map, Body body, PluginCallback pluginCallback, int i) {
        try {
            final Request request = new Request();
            request.setUrl(new URL(str));
            if (i != 0) {
                request.setTimeout(i);
            }
            request.setMethod(str3);
            if (map != null) {
                for (String str32 : map.keySet()) {
                    if ((map.get(str32) instanceof Number) != 0) {
                        request.setRequestHeaders(str32, JSONObject.numberToString((Number) map.get(str32)));
                    } else {
                        request.setRequestHeaders(str32, map.get(str32).toString());
                    }
                }
            }
            if (body != null) {
                request.setBody(body);
            }
            request.setRequestListener(new RequestListener() {
                Map<String, List<String>> responseHeader;
                String url;

                public boolean onReceiveResponse(Response response) {
                    this.responseHeader = response.headers;
                    this.url = response.responseUrl.toString();
                    return true;
                }

                public void onFail(int i, String str) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(TransferTable.COLUMN_STATE, Integer.valueOf(i));
                    hashMap.put("error", str);
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("type", PlayRecord.FLOW_TAG_COMPLETE);
                    hashMap2.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, hashMap2, null);
                    RequestPlugin.this.requestMap.remove(request);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(i);
                    stringBuilder.append("|");
                    stringBuilder.append(str);
                    Logger.e("onFail", stringBuilder.toString());
                }

                public void onComplete(int i, byte[] bArr) {
                    Map hashMap = new HashMap();
                    hashMap.put(TransferTable.COLUMN_STATE, Integer.valueOf(i));
                    i = Base64.encodeToString(bArr, 0);
                    bArr = "data";
                    hashMap.put(bArr, i);
                    i = new HashMap();
                    Map map = this.responseHeader;
                    if (map != null) {
                        for (String str : map.keySet()) {
                            i.put(str, Utils.join((List) this.responseHeader.get(str)));
                        }
                    }
                    hashMap.put("headers", i);
                    hashMap.put("responseURL", this.url);
                    i = new HashMap();
                    i.put("type", PlayRecord.FLOW_TAG_COMPLETE);
                    i.put(bArr, hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, i, null);
                    RequestPlugin.this.requestMap.remove(request);
                }

                public void onProgress(long j, long j2) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("loaded", Long.valueOf(j));
                    hashMap.put("total", Long.valueOf(j2));
                    j = new HashMap();
                    j.put("type", NotificationCompat.CATEGORY_PROGRESS);
                    j.put("data", hashMap);
                    RequestPlugin.this.getExecutor().executeEvent(str2, j, null);
                }
            });
            request.start();
            requestId++;
            str = new HashMap();
            str.put("id", Integer.valueOf(requestId));
            pluginCallback.response(str);
            this.requestMap.put(Integer.valueOf(requestId), request);
        } catch (String str4) {
            str4.printStackTrace();
            pluginCallback.response(null);
        } catch (String str42) {
            str42.printStackTrace();
            pluginCallback.response(null);
        }
    }
}
