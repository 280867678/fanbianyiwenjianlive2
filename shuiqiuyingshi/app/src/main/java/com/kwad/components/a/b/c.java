package com.kwad.components.a.b;

import java.util.ArrayList;
import java.util.List;
import org.eclipse.jetty.http.MimeTypes;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f1368a;

    static {
        ArrayList arrayList = new ArrayList();
        f1368a = arrayList;
        arrayList.add("application/x-javascript");
        arrayList.add("image/jpeg");
        arrayList.add("image/tiff");
        arrayList.add("text/css");
        arrayList.add(MimeTypes.TEXT_HTML);
        arrayList.add("image/gif");
        arrayList.add(DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG);
        arrayList.add("application/javascript");
        arrayList.add("video/mp4");
        arrayList.add("audio/mpeg");
        arrayList.add("application/json");
        arrayList.add("image/webp");
        arrayList.add("image/apng");
        arrayList.add("image/svg+xml");
        arrayList.add("application/octet-stream");
    }

    public static boolean a(String str) {
        return f1368a.contains(str);
    }
}
