package com.p271e.p272a;

import android.content.Context;
import com.p271e.p272a.Picasso;
import com.p271e.p272a.RequestHandler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.g */
/* loaded from: classes.dex */
public class ContentStreamRequestHandler extends RequestHandler {

    /* renamed from: a */
    final Context f14651a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ContentStreamRequestHandler(Context context) {
        this.f14651a = context;
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public boolean mo10041a(C2999w wVar) {
        return "content".equals(wVar.f14768d.getScheme());
    }

    @Override // com.p271e.p272a.RequestHandler
    /* renamed from: a */
    public RequestHandler.C3002a mo10040a(C2999w wVar, int i) throws IOException {
        return new RequestHandler.C3002a(m10152b(wVar), Picasso.EnumC2994d.DISK);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public InputStream m10152b(C2999w wVar) throws FileNotFoundException {
        return this.f14651a.getContentResolver().openInputStream(wVar.f14768d);
    }
}
