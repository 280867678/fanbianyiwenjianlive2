package com.kwad.components.ad.splashscreen.local;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.as;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c extends com.kwad.sdk.core.response.kwai.a {
    private static SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a  reason: collision with root package name */
    public long f2440a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f2441b = 0;

    public static void a(Context context) {
        String c2 = as.c();
        c cVar = new c();
        if (TextUtils.isEmpty(c2)) {
            cVar.f2441b = 1;
            cVar.f2440a = System.currentTimeMillis();
            as.h(context, cVar.toJson().toString());
            return;
        }
        try {
            cVar.parseJson(new JSONObject(c2));
            if (a(cVar.f2440a, System.currentTimeMillis())) {
                cVar.f2441b++;
            } else {
                cVar.f2441b = 1;
            }
            cVar.f2440a = System.currentTimeMillis();
            as.h(context, cVar.toJson().toString());
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    private static boolean a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return c.format(new Date(j)).equals(c.format(new Date(j2)));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.b(e);
            }
        }
        return false;
    }
}
