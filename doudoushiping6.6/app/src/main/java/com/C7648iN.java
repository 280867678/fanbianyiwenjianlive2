package com;

import android.content.Context;
import android.net.Uri;
import arm.xa;
import java.io.InputStream;

/* compiled from: ۖۖۖۢۢۖۢۢۢۢۖۖۖۖۢۢۖۖۢۖۖۢۢۖۢۖۢۢۢۢ */
/* renamed from: com.iN */
/* loaded from: classes6.dex */
public class C7648iN implements xa<Uri, InputStream> {

    /* renamed from: a */
    public final Context f25472a;

    public C7648iN(Context context) {
        this.f25472a = context.getApplicationContext();
    }

    /* renamed from: a */
    public C11437rQ m44239a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri = (Uri) obj;
        if (C11458rl.m33512a(i, i2)) {
            Long l = (Long) iCVar.m44261a(C8553nn.f27592d);
            if (l != null && l.longValue() == -1) {
                C8045lO lOVar = new C8045lO(uri);
                Context context = this.f25472a;
                return new C11437rQ(lOVar, C4565eS.m55410a(context, uri, new C4564eR(context.getContentResolver())));
            }
        }
        return null;
    }

    /* renamed from: a */
    public boolean m44240a(Object obj) {
        Uri uri = (Uri) obj;
        return C11458rl.m33509a(uri) && uri.getPathSegments().contains("video");
    }
}
