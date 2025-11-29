package com.gen.mh.webapp_extensions.plugins;

import android.util.Log;
import com.gen.mh.webapp_extensions.utils.EncryptUtils;
import com.gen.mh.webapp_extensions.websocket.WsManager;
import com.gen.mh.webapp_extensions.websocket.WsManager.Builder;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import java.util.ArrayList;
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
    public List<Integer> currentSocketList = new ArrayList();

    public OkWebSocketPlugin() {
        super("websocket");
    }

    public void process(String str, PluginCallback pluginCallback) {
        int i;
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String valueOf = String.valueOf(map.get("action"));
        int hashCode = valueOf.hashCode();
        if (hashCode != -1352294148) {
            if (hashCode != 3526536) {
                if (hashCode == 94756344) {
                    if (valueOf.equals("close")) {
                        i = 2;
                        if (i == 0) {
                            try {
                                createWebSocket(map, pluginCallback);
                            } catch (String str2) {
                                str2.printStackTrace();
                                new HashMap().put("success", Boolean.valueOf(false));
                                pluginCallback.response(null);
                                return;
                            }
                        } else if (i == 1) {
                            sendMessage(map, pluginCallback);
                        } else if (i == 2) {
                            closeWebSocket(map, pluginCallback);
                        }
                    }
                }
            } else if (valueOf.equals("send")) {
                i = 1;
                if (i == 0) {
                    createWebSocket(map, pluginCallback);
                } else if (i == 1) {
                    sendMessage(map, pluginCallback);
                } else if (i == 2) {
                    closeWebSocket(map, pluginCallback);
                }
            }
        } else if (valueOf.equals("create")) {
            i = 0;
            if (i == 0) {
                createWebSocket(map, pluginCallback);
            } else if (i == 1) {
                sendMessage(map, pluginCallback);
            } else if (i == 2) {
                closeWebSocket(map, pluginCallback);
            }
        }
        i = -1;
        if (i == 0) {
            createWebSocket(map, pluginCallback);
        } else if (i == 1) {
            sendMessage(map, pluginCallback);
        } else if (i == 2) {
            closeWebSocket(map, pluginCallback);
        }
    }

    private void closeWebSocket(Map map, PluginCallback pluginCallback) {
        String str = "id";
        if (map.get(str) != null) {
            if (!"".equals(map.get(str))) {
                int intValue = ((Number) map.get(str)).intValue();
                if (socketMap.containsKey(Integer.valueOf(intValue))) {
                    String str2 = "reason";
                    ((WsManager) socketMap.get(Integer.valueOf(intValue))).stopConnect(((Number) map.get("code")).intValue(), map.get(str2) != null ? String.valueOf(map.get(str2)) : null);
                    socketMap.remove(Integer.valueOf(intValue));
                    if (this.currentSocketList.contains(Integer.valueOf(intValue)) != null) {
                        this.currentSocketList.remove(intValue);
                    }
                }
            }
        }
        map = new HashMap();
        map.put("success", Boolean.valueOf(true));
        pluginCallback.response(map);
    }

    private void sendMessage(Map map, PluginCallback pluginCallback) {
        String str = "id";
        if (map.get(str) != null) {
            if (!"".equals(map.get(str))) {
                int intValue = ((Number) map.get(str)).intValue();
                if (socketMap.containsKey(Integer.valueOf(intValue))) {
                    WsManager wsManager = (WsManager) socketMap.get(Integer.valueOf(intValue));
                    String str2 = "data";
                    if (map.get("dataType").equals("buffer")) {
                        wsManager.sendMessage(ByteString.of(EncryptUtils.base64Decode(String.valueOf(map.get(str2)).getBytes())));
                    } else {
                        wsManager.sendMessage(String.valueOf(map.get(str2)));
                    }
                }
            }
        }
        map = new HashMap();
        map.put("success", Boolean.valueOf(true));
        pluginCallback.response(map);
    }

    public void unload() {
        super.unload();
        List list = this.currentSocketList;
        if (list != null && list.size() > 0) {
            for (Integer num : this.currentSocketList) {
                if (socketMap.containsKey(num)) {
                    ((WsManager) socketMap.get(num)).stopConnect(1000, null);
                    socketMap.remove(num);
                }
            }
        }
        this.currentSocketList.clear();
    }

    private void createWebSocket(final Map map, PluginCallback pluginCallback) {
        int i = webSocketId;
        webSocketId = i + 1;
        this.currentSocketList.add(Integer.valueOf(i));
        final WsManager build = new Builder(getWebViewFragment().getContext()).setmOkHttpClient(new OkHttpClient().newBuilder().pingInterval(15, TimeUnit.SECONDS).retryOnConnectionFailure(true).build()).setNeedReconnect(true).setWsUrl(String.valueOf(map.get("url"))).build();
        build.setmWebSocketListener(new WebSocketListener() {
            public void onOpen(WebSocket webSocket, Response response) {
                super.onOpen(webSocket, response);
                build.setmWebSocket(webSocket);
                build.setCurrentStatus(1);
                build.connected();
                webSocket = new HashMap();
                webSocket.put("type", "open");
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), webSocket, null);
            }

            public void onMessage(WebSocket webSocket, String str) {
                super.onMessage(webSocket, str);
                webSocket = new HashMap();
                webSocket.put("type", RED.MESSAGE);
                webSocket.put("dataType", "string");
                webSocket.put("data", str);
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), webSocket, null);
            }

            public void onMessage(WebSocket webSocket, ByteString byteString) {
                super.onMessage(webSocket, byteString);
                webSocket = new HashMap();
                webSocket.put("type", RED.MESSAGE);
                webSocket.put("dataType", "buffer");
                webSocket.put("data", new String(EncryptUtils.base64Encode(byteString.toByteArray())));
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), webSocket, null);
            }

            public void onClosing(WebSocket webSocket, int i, String str) {
                super.onClosing(webSocket, i, str);
                webSocket = new StringBuilder();
                webSocket.append("onClosing: --");
                webSocket.append(i);
                webSocket.append(" 数据json--");
                webSocket.append(str);
                Log.i("socketClient", webSocket.toString());
            }

            public void onClosed(WebSocket webSocket, int i, String str) {
                super.onClosed(webSocket, i, str);
                webSocket = new HashMap();
                webSocket.put("type", "close");
                webSocket.put("code", Integer.valueOf(i));
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), webSocket, null);
            }

            public void onFailure(WebSocket webSocket, Throwable th, Response response) {
                super.onFailure(webSocket, th, response);
                webSocket = new HashMap();
                webSocket.put("type", "error");
                webSocket.put("msg", th.getLocalizedMessage());
                OkWebSocketPlugin.this.executor.executeEvent(String.valueOf(map.get("handler_key")), webSocket, null);
            }
        });
        build.startConnect();
        socketMap.put(Integer.valueOf(i), build);
        String str = "protocols";
        if (map.get(str) != null) {
            List list = (List) map.get(str);
        }
        str = "headers";
        if (map.get(str) != null) {
            List list2 = (List) map.get(str);
        }
        map = new HashMap();
        map.put("success", Boolean.valueOf(true));
        map.put("id", Integer.valueOf(i));
        pluginCallback.response(map);
    }
}
