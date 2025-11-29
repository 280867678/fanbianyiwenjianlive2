package com.gen.mh.webapps.server;

import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.gen.mh.webapps.utils.ResourcesLoader.ListHandler;
import com.gen.mh.webapps.utils.ResourcesLoader.ResourceType;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.Utils.ENCODE_TYPE;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoHTTPD.IHTTPSession;
import fi.iki.elonen.NanoHTTPD.Response;
import fi.iki.elonen.NanoHTTPD.Response.Status;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class AndroidWorkServer extends NanoHTTPD {
    public static String THE_WORK_HOST = "/workhost";
    IWebFragmentController webViewFragment;

    public AndroidWorkServer(int i, IWebFragmentController iWebFragmentController) {
        super(i);
        this.webViewFragment = iWebFragmentController;
    }

    public AndroidWorkServer(String str, int i, IWebFragmentController iWebFragmentController) {
        super(str, i);
        this.webViewFragment = iWebFragmentController;
    }

    public Response serve(IHTTPSession iHTTPSession) {
        String str;
        MimeType byExtension = MimeTypes.getInstance().getByExtension(Utils.getExtension(iHTTPSession.getUri()));
        if (byExtension == null) {
            str = "application/stream";
        } else {
            str = byExtension.getMimeType();
        }
        iHTTPSession.getHeaders();
        ServerPlugin serverPlugin = this.webViewFragment.getServerPlugin();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getHostname() == null ? "127.0.0.1" : getHostname());
        stringBuilder.append(":");
        stringBuilder.append(getListeningPort());
        Response handleServer = serverPlugin.handleServer(stringBuilder.toString(), iHTTPSession, str);
        if (handleServer != null) {
            return handleServer;
        }
        CharSequence charSequence = "/_res_";
        CharSequence charSequence2 = "";
        StringBuilder stringBuilder2;
        if (iHTTPSession.getUri().contains(charSequence)) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.webViewFragment.getAppFilesDir());
            stringBuilder2.append(iHTTPSession.getUri());
            iHTTPSession = Utils.loadData(stringBuilder2.toString().replace(charSequence, charSequence2).replace(this.webViewFragment.getWorkHost(), charSequence2), ENCODE_TYPE.NORMAL, null);
        } else {
            charSequence = "/_tmp_";
            if (iHTTPSession.getUri().contains(charSequence)) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(this.webViewFragment.getTempDir());
                stringBuilder2.append(iHTTPSession.getUri());
                iHTTPSession = Utils.loadData(stringBuilder2.toString().replace(charSequence, charSequence2).replace(this.webViewFragment.getWorkHost(), charSequence2), ENCODE_TYPE.NORMAL, null);
            } else {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(this.webViewFragment.getWorkPath());
                stringBuilder2.append(iHTTPSession.getUri());
                iHTTPSession = Utils.loadData(stringBuilder2.toString().replace(this.webViewFragment.getWorkHost(), charSequence2), ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto());
            }
        }
        if (iHTTPSession == null) {
            return NanoHTTPD.newChunkedResponse(Status.OK, str, new ByteArrayInputStream(new byte[null]));
        }
        if (str.contains("text/html") && !this.webViewFragment.isOnline()) {
            iHTTPSession = html(iHTTPSession);
        }
        return NanoHTTPD.newChunkedResponse(Status.OK, str, new ByteArrayInputStream(iHTTPSession));
    }

    public byte[] html(byte[] bArr) {
        CharSequence defaultsPath = this.webViewFragment.getDefaultsPath();
        ResourceType resourceType = this.webViewFragment.getResourceType();
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 = new StringBuilder();
        final Object arrayList = new ArrayList();
        ListHandler anonymousClass1 = new ListHandler() {
            public void onList(File file, boolean z) {
                if (z && !arrayList.contains(file)) {
                    arrayList.add(file);
                }
            }
        };
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(defaultsPath);
        stringBuilder3.append("/android");
        ResourcesLoader.listAllFile(new File(stringBuilder3.toString()), anonymousClass1);
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(defaultsPath);
        stringBuilder3.append("/web");
        ResourcesLoader.listAllFile(new File(stringBuilder3.toString()), anonymousClass1);
        ResourcesLoader.listAllFile(new File(defaultsPath), anonymousClass1);
        if (!this.webViewFragment.isAem()) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(defaultsPath);
            stringBuilder3.append("/api");
            ResourcesLoader.listAllFile(new File(stringBuilder3.toString()), anonymousClass1);
        }
        int size = resourceType.getDirs().size();
        for (int i = 0; i < size; i++) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(defaultsPath);
            stringBuilder4.append("/");
            stringBuilder4.append(resourceType.getDirs().get(i));
            ResourcesLoader.listAllFile(new File(stringBuilder4.toString()), anonymousClass1);
        }
        Collections.sort(arrayList, new AndroidWorkServer$2(this));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            String str = "\"></script>\n";
            CharSequence charSequence = "";
            String str2 = "<script type=\"application/javascript\" src=\"http://";
            StringBuilder stringBuilder5;
            if (Utils.hasSuffix(file.getAbsolutePath(), ".pre.js")) {
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append(str2);
                stringBuilder5.append(ResourcesLoader.DEFAULTS_HOST);
                stringBuilder5.append(file.getAbsolutePath().replace(defaultsPath, charSequence));
                stringBuilder5.append(str);
                stringBuilder.append(stringBuilder5.toString());
            } else {
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append(str2);
                stringBuilder5.append(ResourcesLoader.DEFAULTS_HOST);
                stringBuilder5.append(file.getAbsolutePath().replace(defaultsPath, charSequence));
                stringBuilder5.append(str);
                stringBuilder2.append(stringBuilder5.toString());
            }
        }
        return Utils.inject(new String(bArr), stringBuilder.toString(), stringBuilder2.toString()).getBytes();
    }
}
