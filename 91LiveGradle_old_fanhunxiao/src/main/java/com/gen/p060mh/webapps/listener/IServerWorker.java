package com.gen.p060mh.webapps.listener;

import java.io.File;
import java.util.Map;
import p113fi.iki.elonen.NanoHTTPD;

/* renamed from: com.gen.mh.webapps.listener.IServerWorker */
public interface IServerWorker {

    /* renamed from: com.gen.mh.webapps.listener.IServerWorker$-CC  reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$setServerType(IServerWorker iServerWorker, String str) {
        }

        public static void $default$start(IServerWorker iServerWorker, File file) {
        }
    }

    boolean checkHandle(String str, Map map);

    void destroyWorker();

    void setProxyPath(String str);

    void setServerType(String str);

    void start(File file);

    NanoHTTPD.Response startProxy(String str, NanoHTTPD.IHTTPSession iHTTPSession, Map map);
}
