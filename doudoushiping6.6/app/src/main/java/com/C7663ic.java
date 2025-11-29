package com;

import android.content.Context;
import android.net.Uri;
import arm.xa;
import java.io.InputStream;

/* compiled from: ۢۢۢۖۖۢۖۖۖۢۖۢۢۢۖۖۖۖۖۖۖۢۢۖۢۖۢۖۢۖ */
/* renamed from: com.ic */
/* loaded from: classes6.dex */
public class C7663ic implements xa<Uri, InputStream> {

    /* renamed from: a */
    public final Context f25495a;

    public C7663ic(Context context) {
        this.f25495a = context.getApplicationContext();
    }

    /* renamed from: a */
    public C11437rQ m44222a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri = (Uri) obj;
        if (!C11458rl.m33512a(i, i2)) {
            return null;
        }
        C8045lO lOVar = new C8045lO(uri);
        Context context = this.f25495a;
        return new C11437rQ(lOVar, C4565eS.m55410a(context, uri, new C4563eQ(context.getContentResolver())));
    }

    /* renamed from: a */
    public boolean m44223a(Object obj) {
        Uri uri = (Uri) obj;
        return C11458rl.m33509a(uri) && !uri.getPathSegments().contains("video");
    }
}
