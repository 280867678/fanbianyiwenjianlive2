package com.p271e.p272a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.z */
/* loaded from: classes.dex */
public class ResourceRequestHandler extends RequestHandler {

    /* renamed from: a */
    private final Context f14815a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceRequestHandler(Context context) {
        this.f14815a = context;
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        if (wVar.f14769e != 0) {
            return true;
        }
        return "android.resource".equals(wVar.f14768d.getScheme());
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        Resources a = C2962ae.m10207a(this.f14815a, wVar);
        return new RequestHandler.C3002a(m10042a(a, C2962ae.m10205a(a, wVar), wVar), Picasso.EnumC2994d.DISK);
    }

    /* renamed from: a */
    private static Bitmap m10042a(Resources resources, int i, C2999w wVar) {
        BitmapFactory.Options c = m10047c(wVar);
        if (m10050a(c)) {
            BitmapFactory.decodeResource(resources, i, c);
            m10051a(wVar.f14772h, wVar.f14773i, c, wVar);
        }
        return BitmapFactory.decodeResource(resources, i, c);
    }
}
