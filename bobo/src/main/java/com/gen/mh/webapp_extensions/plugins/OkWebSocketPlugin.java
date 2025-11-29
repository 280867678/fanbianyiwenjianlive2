package com.gen.mh.webapp_extensions.plugins;

import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.gen.mh.webapp_extensions.utils.EncryptUtils;
import com.gen.mh.webapp_extensions.websocket.WsManager;
import com.gen.mh.webapps.Plugin;
import com.google.gson.Gson;
import com.microsoft.appcenter.ingestion.models.properties.StringTypedProperty;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

public class OkWebSocketPlugin extends Plugin {
    public static Map<Integer, WsManager> socketMap = new HashMap();
    public static int webSocketId = 100001;

    public OkWebSocketPlugin() {
        super("websocket");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC, Splitter:B:21:0x005c] */
    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        char c;
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String valueOf = String.valueOf(map.get("action"));
        int hashCode = valueOf.hashCode();
        if (hashCode != -1352294148) {
            if (hashCode != 3526536) {
                if (hashCode == 94756344 && valueOf.equals(MainFragment.CLOSE_EVENT)) {
                    c = 2;
                    if (c != 0) {
                        try {
                            createWebSocket(map, pluginCallback);
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            new HashMap().put("success", false);
                            pluginCallback.response(null);
                            return;
                        }
                    } else if (c == 1) {
                        sendMessage(map, pluginCallback);
                        return;
                    } else if (c == 2) {
                        closeWebSocket(map, pluginCallback);
                        return;
                    } else {
                        return;
                    }
                }
            } else if (valueOf.equals("send")) {
                c = 1;
                if (c != 0) {
                }
            }
        } else if (valueOf.equals("create")) {
            c = 0;
            if (c != 0) {
            }
        }
        c = 65535;
        if (c != 0) {
        }
    }

    private void closeWebSocket(Map map, Plugin.PluginCallback pluginCallback) {
        if (map.get("id") != null && !"".equals(map.get("id"))) {
            int intValue = ((Number) map.get("id")).intValue();
            if (socketMap.containsKey(Integer.valueOf(intValue))) {
                socketMap.get(Integer.valueOf(intValue)).stopConnect(((Number) map.get("code")).intValue(), map.get("reason") != null ? String.valueOf(map.get("reason")) : null);
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        pluginCallback.response(hashMap);
    }

    private void sendMessage(Map map, Plugin.PluginCallback pluginCallback) {
        if (map.get("id") != null && !"".equals(map.get("id"))) {
            int intValue = ((Number) map.get("id")).intValue();
            if (socketMap.containsKey(Integer.valueOf(intValue))) {
                WsManager wsManager = socketMap.get(Integer.valueOf(intValue));
                if (map.get("dataType").equals("buffer")) {
                    wsManager.sendMessage(ByteString.of(EncryptUtils.base64Decode(String.valueOf(map.get("data")).getBytes())));
                } else {
                    wsManager.sendMessage(String.valueOf(map.get("data")));
                }
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        pluginCallback.response(hashMap);
    }

    private void createWebSocket(final Map map, Plugin.PluginCallback pluginCallback) {
        int i = webSocketId;
        webSocketId = i + 1;
        final WsManager build = new WsManager.Builder(getWebViewFragment().getContext()).setmOkHttpClient(new OkHttpClient().newBuilder().pingInterval(15, TimeUnit.SECONDS).retryOnConnectionFailure(true).build()).setNeedReconnect(true).setWsUrl(String.valueOf(map.get("url"))).build();
        build.setmWebSocketListener(new WebSocketListener() {
            /* class com.gen.mh.webapp_extensions.plugins.OkWebSocketPlugin.AnonymousClass1 */

            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                super.onOpen(webSocket, response);
                build.setmWebSocket(webSocket);
                build.setCurrentStatus(1);
                build.connected();
                HashMap hashMap = new HashMap();
                hashMap.put("type", "open");
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String str) {
                super.onMessage(webSocket, str);
                HashMap hashMap = new HashMap();
                hashMap.put("type", "message");
                hashMap.put("dataType", StringTypedProperty.TYPE);
                hashMap.put("data", str);
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString byteString) {
                super.onMessage(webSocket, byteString);
                HashMap hashMap = new HashMap();
                hashMap.put("type", "message");
                hashMap.put("dataType", "buffer");
                hashMap.put("data", new String(EncryptUtils.base64Encode(byteString.toByteArray())));
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int i, String str) {
                super.onClosing(webSocket, i, str);
                Log.i("socketClient", "onClosing: --" + i + " 数据json--" + str);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int i, String str) {
                super.onClosed(webSocket, i, str);
                HashMap hashMap = new HashMap();
                hashMap.put("type", MainFragment.CLOSE_EVENT);
                hashMap.put("code", Integer.valueOf(i));
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable th, Response response) {
                super.onFailure(webSocket, th, response);
                HashMap hashMap = new HashMap();
                hashMap.put("type", "error");
                hashMap.put(NotificationCompat.CATEGORY_MESSAGE, th.getLocalizedMessage());
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }
        });
        build.startConnect();
        socketMap.put(Integer.valueOf(i), build);
        if (map.get("protocols") != null) {
            List list = (List) map.get("protocols");
        }
        if (map.get("headers") != null) {
            List list2 = (List) map.get("headers");
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put("id", Integer.valueOf(i));
        pluginCallback.response(hashMap);
    }
}
