package com.gen.mh.webapps.server;

import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.Utils.ENCODE_TYPE;
import com.github.amr.mimetypes.MimeType;
import com.github.amr.mimetypes.MimeTypes;
import fi.iki.elonen.NanoHTTPD;
import fi.iki.elonen.NanoHTTPD.IHTTPSession;
import fi.iki.elonen.NanoHTTPD.Response;
import fi.iki.elonen.NanoHTTPD.Response.Status;
import java.io.ByteArrayInputStream;

public class AndroidDefaultServer extends NanoHTTPD {
    public static String THE_DEFAULTS_HOST = "/defaultshost";
    public static String THE_WORK_HOST = "workhost";
    IWebFragmentController webViewFragment;

    public AndroidDefaultServer(String str, int i, IWebFragmentController iWebFragmentController) {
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.webViewFragment.getDefaultsPath());
        stringBuilder.append(iHTTPSession.getUri());
        iHTTPSession = Utils.loadData(stringBuilder.toString().replace(THE_DEFAULTS_HOST, ""), ENCODE_TYPE.DEFAULT, this.webViewFragment.getWACrypto());
        if (iHTTPSession == null) {
            iHTTPSession = new byte[null];
        }
        return NanoHTTPD.newChunkedResponse(Status.OK, str, new ByteArrayInputStream(iHTTPSession));
    }
}
