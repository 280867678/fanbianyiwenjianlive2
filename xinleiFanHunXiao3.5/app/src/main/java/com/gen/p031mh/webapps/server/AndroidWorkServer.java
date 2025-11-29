package com.gen.p031mh.webapps.server;

import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.gen.p031mh.webapps.pugins.ServerPlugin;
import com.gen.p031mh.webapps.utils.ResourcesLoader;
import com.gen.p031mh.webapps.utils.Utils;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: com.gen.mh.webapps.server.AndroidWorkServer */
/* loaded from: classes7.dex */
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

    @Override // fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession iHTTPSession) {
        byte[] bArr;
        MimeType byExtension = MimeTypes.getInstance().getByExtension(Utils.getExtension(iHTTPSession.getUri()));
        String mimeType = byExtension == null ? "application/stream" : byExtension.getMimeType();
        iHTTPSession.getHeaders();
        ServerPlugin serverPlugin = this.webViewFragment.getServerPlugin();
        StringBuilder sb = new StringBuilder();
        sb.append(getHostname() == null ? "127.0.0.1" : getHostname());
        sb.append(":");
        sb.append(getListeningPort());
        NanoHTTPD.Response handleServer = serverPlugin.handleServer(sb.toString(), iHTTPSession, mimeType);
        if (handleServer != null) {
            return handleServer;
        }
        if (iHTTPSession.getUri().contains("/_res_")) {
            bArr = Utils.loadData((this.webViewFragment.getAppFilesDir() + iHTTPSession.getUri()).replace("/_res_", "").replace(this.webViewFragment.getWorkHost(), ""), Utils.ENCODE_TYPE.NORMAL, null);
        } else if (iHTTPSession.getUri().contains("/_tmp_")) {
            bArr = Utils.loadData((this.webViewFragment.getTempDir() + iHTTPSession.getUri()).replace("/_tmp_", "").replace(this.webViewFragment.getWorkHost(), ""), Utils.ENCODE_TYPE.NORMAL, null);
        } else {
            bArr = Utils.loadData((this.webViewFragment.getWorkPath() + iHTTPSession.getUri()).replace(this.webViewFragment.getWorkHost(), ""), Utils.ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto());
        }
        if (bArr == null) {
            return NanoHTTPD.newChunkedResponse(NanoHTTPD.Response.Status.OK, mimeType, new ByteArrayInputStream(new byte[0]));
        }
        if (mimeType.contains("text/html") && !this.webViewFragment.isOnline()) {
            bArr = html(bArr);
        }
        return NanoHTTPD.newChunkedResponse(NanoHTTPD.Response.Status.OK, mimeType, new ByteArrayInputStream(bArr));
    }

    public byte[] html(byte[] bArr) {
        String defaultsPath = this.webViewFragment.getDefaultsPath();
        ResourcesLoader.ResourceType resourceType = this.webViewFragment.getResourceType();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        final ArrayList arrayList = new ArrayList();
        ResourcesLoader.ListHandler listHandler = new ResourcesLoader.ListHandler() { // from class: com.gen.mh.webapps.server.AndroidWorkServer.1
            @Override // com.gen.p031mh.webapps.utils.ResourcesLoader.ListHandler
            public void onList(File file, boolean z) {
                if (z && !arrayList.contains(file)) {
                    arrayList.add(file);
                }
            }
        };
        ResourcesLoader.listAllFile(new File(defaultsPath + "/android"), listHandler);
        ResourcesLoader.listAllFile(new File(defaultsPath + "/web"), listHandler);
        ResourcesLoader.listAllFile(new File(defaultsPath), listHandler);
        if (!this.webViewFragment.isAem()) {
            ResourcesLoader.listAllFile(new File(defaultsPath + "/api"), listHandler);
        }
        int size = resourceType.getDirs().size();
        for (int i = 0; i < size; i++) {
            ResourcesLoader.listAllFile(new File(defaultsPath + "/" + resourceType.getDirs().get(i)), listHandler);
        }
        Collections.sort(arrayList, new Comparator<File>() { // from class: com.gen.mh.webapps.server.AndroidWorkServer.2
            public int compare(File file, File file2) {
                return file.getName().compareTo(file2.getName());
            }
        });
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File file = (File) it2.next();
            if (Utils.hasSuffix(file.getAbsolutePath(), ".pre.js")) {
                sb.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + file.getAbsolutePath().replace(defaultsPath, "") + "\"></script>\n");
            } else {
                sb2.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + file.getAbsolutePath().replace(defaultsPath, "") + "\"></script>\n");
            }
        }
        return Utils.inject(new String(bArr), sb.toString(), sb2.toString()).getBytes();
    }
}
