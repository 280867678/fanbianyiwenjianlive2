package com.gen.p060mh.webapps.server;

import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.utils.Utils;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import java.io.ByteArrayInputStream;
import p113fi.iki.elonen.NanoHTTPD;

/* renamed from: com.gen.mh.webapps.server.AndroidDefaultServer */
public class AndroidDefaultServer extends NanoHTTPD {
    public static String THE_DEFAULTS_HOST = "/defaultshost";
    IWebFragmentController webViewFragment;

    public AndroidDefaultServer(String str, int i, IWebFragmentController iWebFragmentController) {
        super(str, i);
        this.webViewFragment = iWebFragmentController;
    }

    @Override // p113fi.iki.elonen.NanoHTTPD
    public NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession iHTTPSession) {
        String str;
        MimeType byExtension = MimeTypes.getInstance().getByExtension(Utils.getExtension(iHTTPSession.getUri()));
        if (byExtension == null) {
            str = "application/stream";
        } else {
            str = byExtension.getMimeType();
        }
        byte[] loadData = Utils.loadData((this.webViewFragment.getDefaultsPath() + iHTTPSession.getUri()).replace(THE_DEFAULTS_HOST, ""), Utils.ENCODE_TYPE.DEFAULT, this.webViewFragment.getWACrypto());
        if (loadData == null) {
            loadData = new byte[0];
        }
        return NanoHTTPD.newChunkedResponse(NanoHTTPD.Response.Status.OK, str, new ByteArrayInputStream(loadData));
    }
}
