package com.gen.p060mh.webapps.server.worker;

import android.support.p002v4.app.NotificationCompat;
import android.util.Base64;
import com.eclipsesource.p057v8.C1274V8;
import com.eclipsesource.p057v8.Releasable;
import com.eclipsesource.p057v8.V8Array;
import com.eclipsesource.p057v8.V8Object;
import com.eclipsesource.p057v8.V8Value;
import com.eclipsesource.p057v8.utils.V8ObjectUtils;
import com.gen.p060mh.webapps.listener.IServerWorker;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.server.runtime.V8BaseRuntime;
import com.gen.p060mh.webapps.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p113fi.iki.elonen.NanoHTTPD;

/* renamed from: com.gen.mh.webapps.server.worker.ServerWorker */
public class ServerWorker extends Worker implements IServerWorker {
    public String function = "(function process(res) {\n    function Server(server) {\n        for (var key in server) {\n            this[key] = server[key];\n        }\n        this._request = function(req, rRes) {\n            var res = {\n                setHeader: function (key, value) {\n                    rRes.setHeader(key, value)\n                },\n                send: function (options) {\n                    var data = options.data;\n                    if (data === null || data === undefined) {\n                        options.data = null;\n                    }else if (typeof data === 'object' && data instanceof ArrayBuffer) {\n                        options.data = {\n                            type: 'arraybuffer',\n                            content: wx.buffer.Buffer.from(data).toString('base64')\n                        };\n                    }else {\n                        options.data = {\n                            type: 'text',\n                            content: data.toString()\n                        }\n                    }\n                    rRes.send(options);\n                },\n                error: function(code, msg) {\n                    rRes.error(code, msg);\n                }\n            };\n            try {\n                this.request(req, res);\n            }catch (e) {\n                rRes.error(500, e.message);\n            }\n        }\n    }\n    return new Server(res);\n})";
    V8Object obj;
    String proxyPath = "proxyPath";

    @Override // com.gen.p060mh.webapps.listener.IServerWorker
    public /* synthetic */ void setServerType(String str) {
        IServerWorker.CC.$default$setServerType(this, str);
    }

    public String getProxyPath() {
        return this.proxyPath;
    }

    public ServerWorker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    @Override // com.gen.p060mh.webapps.server.runtime.V8Lifecycle, com.gen.p060mh.webapps.listener.IServerWorker, com.gen.p060mh.webapps.server.runtime.V8BaseRuntime
    public void start(final File file) {
        this.handler.post(new Runnable() {
            /* class com.gen.p060mh.webapps.server.worker.ServerWorker.RunnableC18321 */

            public void run() {
                ((V8BaseRuntime) ServerWorker.this).runtime.executeScript("var module = {exports: {}}");
                if (file != null) {
                    C1274V8 v8 = ((V8BaseRuntime) ServerWorker.this).runtime;
                    v8.executeScript("var scriptSrc ='" + file.getAbsolutePath() + "'");
                    ServerWorker.this.initDefault();
                    ServerWorker.this.executeFromPath(file.getAbsolutePath());
                }
                V8Object executeObjectScript = ((V8BaseRuntime) ServerWorker.this).runtime.executeObjectScript(ServerWorker.this.function);
                V8Object executeObjectScript2 = ((V8BaseRuntime) ServerWorker.this).runtime.executeObjectScript("module.exports");
                V8Array push = new V8Array(((V8BaseRuntime) ServerWorker.this).runtime).push((V8Value) ((V8BaseRuntime) ServerWorker.this).runtime).push((V8Value) executeObjectScript2);
                ServerWorker.this.obj = executeObjectScript.executeObjectFunction(NotificationCompat.CATEGORY_CALL, push);
                ((V8BaseRuntime) ServerWorker.this).runtime.executeScript("delete module");
                push.close();
                executeObjectScript.close();
                executeObjectScript2.close();
            }
        });
    }

    @Override // com.gen.p060mh.webapps.listener.IServerWorker
    public NanoHTTPD.Response startProxy(final String str, final NanoHTTPD.IHTTPSession iHTTPSession, final Map map) {
        byte[] bArr;
        final HashMap hashMap = new HashMap();
        final HashMap hashMap2 = new HashMap();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.handler.post(new Runnable() {
            /* class com.gen.p060mh.webapps.server.worker.ServerWorker.RunnableC18332 */

            public void run() {
                try {
                    URL url = new URL("http://" + str + iHTTPSession.getUri() + "?" + iHTTPSession.getQueryParameterString());
                    V8Array v8Array = new V8Array(((V8BaseRuntime) ServerWorker.this).runtime);
                    V8Object v8Object = new V8Object(((V8BaseRuntime) ServerWorker.this).runtime);
                    V8Object v8Object2 = new V8Object(((V8BaseRuntime) ServerWorker.this).runtime);
                    v8Object2.add("path", url.getPath());
                    v8Object2.add("url", url.toString());
                    v8Object2.add("method", iHTTPSession.getMethod().toString());
                    V8Object v8Object3 = V8ObjectUtils.toV8Object(((V8BaseRuntime) ServerWorker.this).runtime, map);
                    v8Object2.add("params", v8Object3);
                    v8Object3.close();
                    V8Object v8Object4 = V8ObjectUtils.toV8Object(((V8BaseRuntime) ServerWorker.this).runtime, iHTTPSession.getParms());
                    v8Object2.add("query", v8Object4);
                    v8Object4.close();
                    V8Object v8Object5 = V8ObjectUtils.toV8Object(((V8BaseRuntime) ServerWorker.this).runtime, iHTTPSession.getHeaders());
                    v8Object2.add("headers", v8Object5);
                    v8Object5.close();
                    C18341 r3 = new Object() {
                        /* class com.gen.p060mh.webapps.server.worker.ServerWorker.RunnableC18332.C18341 */

                        public void setHeader(String str, String str2) {
                            hashMap2.put(str, str2);
                        }

                        public void send(Object obj) {
                            V8Object v8Object = (V8Object) obj;
                            V8Object v8Object2 = (V8Object) v8Object.get("data");
                            Object obj2 = v8Object2.get("type");
                            Object obj3 = v8Object2.get("content");
                            Object obj4 = v8Object.get("mimeType");
                            hashMap.put("type", obj2);
                            hashMap.put("data", obj3);
                            hashMap.put("mimeType", obj4.toString());
                            if (obj4 instanceof Releasable) {
                                ((Releasable) obj4).close();
                            }
                            if (obj3 instanceof Releasable) {
                                ((Releasable) obj3).close();
                            }
                            if (obj2 instanceof Releasable) {
                                ((Releasable) obj2).close();
                            }
                            v8Object2.close();
                            v8Object.close();
                            countDownLatch.countDown();
                        }

                        public void error(Integer num, String str) {
                            Logger.m1712i("error", num + "_" + str);
                        }
                    };
                    v8Object.registerJavaMethod(r3, "setHeader", "setHeader", new Class[]{String.class, String.class});
                    v8Object.registerJavaMethod(r3, "send", "send", new Class[]{Object.class});
                    v8Object.registerJavaMethod(r3, "error", "error", new Class[]{Integer.class, String.class});
                    v8Array.push((V8Value) v8Object2).push((V8Value) v8Object);
                    ServerWorker.this.obj.executeObjectFunction("_request", v8Array);
                    if (r3 instanceof Releasable) {
                        ((Releasable) r3).close();
                    }
                    v8Object.release();
                    v8Object2.release();
                    v8Array.release();
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Error e2) {
                    e2.printStackTrace();
                }
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (hashMap.get("data") != null) {
            String str2 = (String) hashMap.get("type");
            char c = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != 3556653) {
                if (hashCode == 1154818009 && str2.equals("arraybuffer")) {
                    c = 0;
                }
            } else if (str2.equals("text")) {
                c = 1;
            }
            bArr = c != 0 ? c != 1 ? new byte[0] : ((String) hashMap.get("data")).getBytes() : Base64.decode((String) hashMap.get("data"), 0);
        } else {
            bArr = new byte[0];
        }
        NanoHTTPD.Response newFixedLengthResponse = NanoHTTPD.newFixedLengthResponse(NanoHTTPD.Response.Status.OK, (String) hashMap.get("mimeType"), new ByteArrayInputStream(bArr), (long) bArr.length);
        for (String str3 : hashMap2.keySet()) {
            newFixedLengthResponse.addHeader(str3, (String) hashMap2.get(str3));
        }
        hashMap.clear();
        hashMap2.clear();
        return newFixedLengthResponse;
    }

    @Override // com.gen.p060mh.webapps.server.runtime.V8Lifecycle, com.gen.p060mh.webapps.listener.IServerWorker, com.gen.p060mh.webapps.server.runtime.V8BaseRuntime
    public void destroyWorker() {
        this.handler.post(new Runnable() {
            /* class com.gen.p060mh.webapps.server.worker.ServerWorker.RunnableC18353 */

            public void run() {
                V8Object v8Object = ServerWorker.this.obj;
                if (v8Object != null) {
                    try {
                        if (!v8Object.isReleased()) {
                            ServerWorker.this.obj.close();
                        }
                    } catch (RuntimeException e) {
                        e.printStackTrace();
                    } catch (Error e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
        super.destroyWorker();
    }

    @Override // com.gen.p060mh.webapps.listener.IServerWorker
    public void setProxyPath(String str) {
        this.proxyPath = str;
    }

    @Override // com.gen.p060mh.webapps.listener.IServerWorker
    public boolean checkHandle(String str, Map map) {
        String[] split = str.split("/");
        String[] split2 = this.proxyPath.split("/");
        if (split2.length != split.length) {
            return false;
        }
        for (int i = 0; i < split2.length; i++) {
            String str2 = split2[i];
            String str3 = split[i];
            if (str2.length() > 0 && str2.charAt(0) == ':') {
                map.put(str2.substring(1), str3);
            } else if (!str2.equals(str3)) {
                return false;
            }
        }
        return true;
    }
}
