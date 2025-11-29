package com.p271e.p272a;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.b */
/* loaded from: classes.dex */
public class AssetRequestHandler extends RequestHandler {

    /* renamed from: a */
    private static final int f14618a = 22;

    /* renamed from: b */
    private final AssetManager f14619b;

    public AssetRequestHandler(Context context) {
        this.f14619b = context.getAssets();
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        Uri uri = wVar.f14768d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        return new RequestHandler.C3002a(this.f14619b.open(m10182b(wVar)), Picasso.EnumC2994d.DISK);
    }

    /* renamed from: b */
    static String m10182b(C2999w wVar) {
        return wVar.f14768d.toString().substring(f14618a);
    }
}
