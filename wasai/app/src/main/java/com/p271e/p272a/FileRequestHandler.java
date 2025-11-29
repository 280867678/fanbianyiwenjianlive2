package com.p271e.p272a;

import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import com.tencent.openqq.protocol.imsdk.im_common;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.k */
/* loaded from: classes.dex */
public class FileRequestHandler extends ContentStreamRequestHandler {
    /* JADX INFO: Access modifiers changed from: package-private */
    public FileRequestHandler(Context context) {
        super(context);
    }

    @Override // com.p271e.p272a.ContentStreamRequestHandler, com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        return "file".equals(wVar.f14768d.getScheme());
    }

    @Override // com.p271e.p272a.ContentStreamRequestHandler, com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        return new RequestHandler.C3002a(null, m10152b(wVar), Picasso.EnumC2994d.DISK, m10123a(wVar.f14768d));
    }

    /* renamed from: a */
    static int m10123a(Uri uri) throws IOException {
        int attributeInt = new ExifInterface(uri.getPath()).getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt == 6) {
            return 90;
        }
        if (attributeInt != 8) {
            return 0;
        }
        return im_common.WPA_QZONE;
    }
}
