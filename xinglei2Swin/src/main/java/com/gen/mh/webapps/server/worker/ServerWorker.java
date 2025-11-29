package com.gen.mh.webapps.server.worker;

import android.util.Base64;
import com.eclipsesource.v8.V8Object;
import com.gen.mh.webapps.listener.IServerWorker;
import com.gen.mh.webapps.listener.IServerWorker.-CC;
import com.gen.mh.webapps.listener.IWebFragmentController;
import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoHTTPD.IHTTPSession;
import fi.iki.elonen.NanoHTTPD.Response;
import fi.iki.elonen.NanoHTTPD.Response.Status;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

public class ServerWorker extends Worker implements IServerWorker {
    public String function = "(function process(res) {\n    function Server(server) {\n        for (var key in server) {\n            this[key] = server[key];\n        }\n        this._request = function(req, rRes) {\n            var res = {\n                setHeader: function (key, value) {\n                    rRes.setHeader(key, value)\n                },\n                send: function (options) {\n                    var data = options.data;\n                    if (data === null || data === undefined) {\n                        options.data = null;\n                    }else if (typeof data === 'object' && data instanceof ArrayBuffer) {\n                        options.data = {\n                            type: 'arraybuffer',\n                            content: wx.buffer.Buffer.from(data).toString('base64')\n                        };\n                    }else {\n                        options.data = {\n                            type: 'text',\n                            content: data.toString()\n                        }\n                    }\n                    rRes.send(options);\n                },\n                error: function(code, msg) {\n                    rRes.error(code, msg);\n                }\n            };\n            try {\n                this.request(req, res);\n            }catch (e) {\n                rRes.error(500, e.message);\n            }\n        }\n    }\n    return new Server(res);\n})";
    V8Object obj;
    String proxyPath = "proxyPath";

    public /* synthetic */ void setServerType(String str) {
        -CC.$default$setServerType(this, str);
    }

    public String getProxyPath() {
        return this.proxyPath;
    }

    public ServerWorker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    public void start(File file) {
        this.handler.post(new ServerWorker$1(this, file));
    }

    public Response startProxy(String str, IHTTPSession iHTTPSession, Map map) {
        byte[] bytes;
        Map hashMap = new HashMap();
        Map hashMap2 = new HashMap();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.handler.post(new ServerWorker$2(this, str, iHTTPSession, map, hashMap2, hashMap, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String str2 = "data";
        if (hashMap.get(str2) != null) {
            String str3 = (String) hashMap.get("type");
            Object obj = -1;
            int hashCode = str3.hashCode();
            if (hashCode != 3556653) {
                if (hashCode == 1154818009) {
                    if (str3.equals("arraybuffer")) {
                        obj = null;
                    }
                }
            } else if (str3.equals("text")) {
                obj = 1;
            }
            bytes = obj != null ? obj != 1 ? new byte[0] : ((String) hashMap.get(str2)).getBytes() : Base64.decode((String) hashMap.get(str2), 0);
        } else {
            bytes = new byte[0];
        }
        Response newFixedLengthResponse = NanoHTTPD.newFixedLengthResponse(Status.OK, (String) hashMap.get("mimeType"), new ByteArrayInputStream(bytes), (long) bytes.length);
        for (String str4 : hashMap2.keySet()) {
            newFixedLengthResponse.addHeader(str4, (String) hashMap2.get(str4));
        }
        hashMap.clear();
        hashMap2.clear();
        return newFixedLengthResponse;
    }

    public void destroyWorker() {
        this.handler.post(new ServerWorker$3(this));
        super.destroyWorker();
    }

    public void setProxyPath(String str) {
        this.proxyPath = str;
    }

    public boolean checkHandle(String str, Map map) {
        String str2 = "/";
        str = str.split(str2);
        String[] split = this.proxyPath.split(str2);
        if (split.length != str.length) {
            return false;
        }
        for (int i = 0; i < split.length; i++) {
            String str3 = split[i];
            Object obj = str[i];
            if (str3.length() > 0 && str3.charAt(0) == ':') {
                map.put(str3.substring(1), obj);
            } else if (!str3.equals(obj)) {
                return false;
            }
        }
        return true;
    }
}
