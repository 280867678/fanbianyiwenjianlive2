package com.gg.ssp.net.x.d;

import android.text.TextUtils;
import com.amazonaws.services.s3.util.Mimetypes;
import com.gg.ssp.net.x.a.b.e;

/* compiled from: BaseParams */
public final class c extends e {
    public final String c;
    public final String d;
    final /* synthetic */ a e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(a aVar, String str, Object obj, String str2, String str3) {
        super(str, obj);
        this.e = aVar;
        if (TextUtils.isEmpty(str2)) {
            this.d = Mimetypes.MIMETYPE_OCTET_STREAM;
        } else {
            this.d = str2;
        }
        this.c = str3;
    }
}
