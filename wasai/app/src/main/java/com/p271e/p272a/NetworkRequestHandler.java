package com.p271e.p272a;

import android.graphics.Bitmap;
import android.net.NetworkInfo;
import com.p271e.p272a.Downloader;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.r */
/* loaded from: classes.dex */
public class NetworkRequestHandler extends RequestHandler {

    /* renamed from: a */
    private final Downloader f14711a;

    /* renamed from: b */
    private final Stats f14712b;

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    int mo10053a() {
        return 2;
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: b */
    boolean mo10048b() {
        return true;
    }

    public NetworkRequestHandler(Downloader jVar, Stats aaVar) {
        this.f14711a = jVar;
        this.f14712b = aaVar;
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        String scheme = wVar.f14768d.getScheme();
        return "http".equals(scheme) || HttpConstants.Scheme.HTTPS.equals(scheme);
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        Downloader.C2984a a = this.f14711a.mo10102a(wVar.f14768d, wVar.f14767c);
        if (a == null) {
            return null;
        }
        Picasso.EnumC2994d dVar = a.f14677c ? Picasso.EnumC2994d.DISK : Picasso.EnumC2994d.NETWORK;
        Bitmap b = a.m10125b();
        if (b != null) {
            return new RequestHandler.C3002a(b, dVar);
        }
        InputStream a2 = a.m10126a();
        if (a2 == null) {
            return null;
        }
        if (dVar == Picasso.EnumC2994d.DISK && a.m10124c() == 0) {
            C2962ae.m10197a(a2);
            throw new C2988a("Received response with 0 content-length header.");
        }
        if (dVar == Picasso.EnumC2994d.NETWORK && a.m10124c() > 0) {
            this.f14712b.m10227a(a.m10124c());
        }
        return new RequestHandler.C3002a(a2, dVar);
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    boolean mo10049a(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NetworkRequestHandler.java */
    /* renamed from: com.e.a.r$a */
    /* loaded from: classes.dex */
    public static class C2988a extends IOException {
        public C2988a(String str) {
            super(str);
        }
    }
}
