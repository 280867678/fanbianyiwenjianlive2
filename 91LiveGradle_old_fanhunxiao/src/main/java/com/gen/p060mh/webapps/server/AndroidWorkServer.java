package com.gen.p060mh.webapps.server;

import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.pugins.ServerPlugin;
import com.gen.p060mh.webapps.utils.ResourcesLoader;
import com.gen.p060mh.webapps.utils.Utils;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import p113fi.iki.elonen.NanoHTTPD;

/* renamed from: com.gen.mh.webapps.server.AndroidWorkServer */
public class AndroidWorkServer extends NanoHTTPD {
    IWebFragmentController webViewFragment;

    public AndroidWorkServer(int i, IWebFragmentController iWebFragmentController) {
        super(i);
        this.webViewFragment = iWebFragmentController;
    }

    public AndroidWorkServer(String str, int i, IWebFragmentController iWebFragmentController) {
        super(str, i);
        this.webViewFragment = iWebFragmentController;
    }

    @Override // p113fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession iHTTPSession) {
        String str;
        byte[] bArr;
        MimeType byExtension = MimeTypes.getInstance().getByExtension(Utils.getExtension(iHTTPSession.getUri()));
        if (byExtension == null) {
            str = "application/stream";
        } else {
            str = byExtension.getMimeType();
        }
        iHTTPSession.getHeaders();
        ServerPlugin serverPlugin = this.webViewFragment.getServerPlugin();
        StringBuilder sb = new StringBuilder();
        sb.append(getHostname() == null ? "127.0.0.1" : getHostname());
        sb.append(":");
        sb.append(getListeningPort());
        NanoHTTPD.Response handleServer = serverPlugin.handleServer(sb.toString(), iHTTPSession, str);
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
            return NanoHTTPD.newChunkedResponse(NanoHTTPD.Response.Status.OK, str, new ByteArrayInputStream(new byte[0]));
        }
        if (str.contains("text/html") && !this.webViewFragment.isOnline()) {
            bArr = html(bArr);
        }
        return NanoHTTPD.newChunkedResponse(NanoHTTPD.Response.Status.OK, str, new ByteArrayInputStream(bArr));
    }

    public byte[] html(byte[] bArr) {
        String defaultsPath = this.webViewFragment.getDefaultsPath();
        ResourcesLoader.ResourceType resourceType = this.webViewFragment.getResourceType();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        final ArrayList arrayList = new ArrayList();
        C18081 r5 = new ResourcesLoader.ListHandler(this) {
            /* class com.gen.p060mh.webapps.server.AndroidWorkServer.C18081 */

            @Override // com.gen.p060mh.webapps.utils.ResourcesLoader.ListHandler
            public void onList(File file, boolean z) {
                if (z && !arrayList.contains(file)) {
                    arrayList.add(file);
                }
            }
        };
        ResourcesLoader.listAllFile(new File(defaultsPath + "/android"), r5);
        ResourcesLoader.listAllFile(new File(defaultsPath + "/web"), r5);
        ResourcesLoader.listAllFile(new File(defaultsPath), r5);
        if (!this.webViewFragment.isAem()) {
            ResourcesLoader.listAllFile(new File(defaultsPath + "/api"), r5);
        }
        int size = resourceType.getDirs().size();
        for (int i = 0; i < size; i++) {
            ResourcesLoader.listAllFile(new File(defaultsPath + "/" + resourceType.getDirs().get(i)), r5);
        }
        Collections.sort(arrayList, new Comparator<File>(this) {
            /* class com.gen.p060mh.webapps.server.AndroidWorkServer.C18092 */

            public int compare(File file, File file2) {
                return file.getName().compareTo(file2.getName());
            }
        });
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (Utils.hasSuffix(file.getAbsolutePath(), ".pre.js")) {
                sb.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + file.getAbsolutePath().replace(defaultsPath, "") + "\"></script>\n");
            } else {
                sb2.append("<script type=\"application/javascript\" src=\"http://" + ResourcesLoader.DEFAULTS_HOST + file.getAbsolutePath().replace(defaultsPath, "") + "\"></script>\n");
            }
        }
        return Utils.inject(new String(bArr), sb.toString(), sb2.toString()).getBytes();
    }
}
