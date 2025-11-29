package com.kwad.components.ad.interstitial.a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.as;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.core.response.kwai.a {
    private static SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a  reason: collision with root package name */
    public long f1670a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f1671b = 0;

    public static int a() {
        String b2 = as.b();
        if (TextUtils.isEmpty(b2)) {
            return 0;
        }
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(b2));
            if (a(aVar.f1670a, System.currentTimeMillis())) {
                return aVar.f1671b;
            }
            return 0;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            return 0;
        }
    }

    public static void a(Context context) {
        String b2 = as.b();
        a aVar = new a();
        if (TextUtils.isEmpty(b2)) {
            aVar.f1671b = 1;
            aVar.f1670a = System.currentTimeMillis();
            as.g(context, aVar.toJson().toString());
            return;
        }
        try {
            aVar.parseJson(new JSONObject(b2));
            if (a(aVar.f1670a, System.currentTimeMillis())) {
                aVar.f1671b++;
            } else {
                aVar.f1671b = 1;
                aVar.f1670a = System.currentTimeMillis();
            }
            as.g(context, aVar.toJson().toString());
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
