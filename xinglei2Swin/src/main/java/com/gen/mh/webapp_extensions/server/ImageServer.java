package com.gen.mh.webapp_extensions.server;

import com.gen.mh.webapps.listener.IServerWorker;
import com.gen.mh.webapps.listener.IServerWorker.-CC;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Utils;
import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoHTTPD.IHTTPSession;
import fi.iki.elonen.NanoHTTPD.Response;
import fi.iki.elonen.NanoHTTPD.Response.Status;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.List;
import java.util.Map;

public class ImageServer implements IServerWorker {
    String proxyPath;
    String serverType = "";
    IWebFragmentController webViewFragment;

    public void destroyWorker() {
    }

    public /* synthetic */ void start(File file) {
        -CC.$default$start(this, file);
    }

    public ImageServer(IWebFragmentController iWebFragmentController) {
        this.webViewFragment = iWebFragmentController;
    }

    public void setProxyPath(String str) {
        this.proxyPath = str;
    }

    public void setServerType(String str) {
        this.serverType = str;
    }

    public Response startProxy(String str, IHTTPSession iHTTPSession, Map map) {
        str = Utils.downloadImage(this.webViewFragment.getContext(), (String) ((List) iHTTPSession.getParameters().get("url")).get(null), this.serverType.equals("IMAGE_DECODER"));
        iHTTPSession = "mimeType";
        return NanoHTTPD.newFixedLengthResponse(Status.OK, map.get(iHTTPSession) == null ? "image/png" : map.get(iHTTPSession).toString(), new ByteArrayInputStream(str), (long) str.length);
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
