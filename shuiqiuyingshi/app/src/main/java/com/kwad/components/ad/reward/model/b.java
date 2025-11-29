package com.kwad.components.ad.reward.model;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.utils.as;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b extends com.kwad.sdk.core.response.kwai.a {
    private static SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a  reason: collision with root package name */
    public long f2073a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f2074b = 0;

    public static int a() {
        String d = as.d();
        if (TextUtils.isEmpty(d)) {
            return 0;
        }
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(d));
            if (a(bVar.f2073a, System.currentTimeMillis())) {
                return bVar.f2074b;
            }
            return 0;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
            return 0;
        }
    }

    public static void a(Context context) {
        String d = as.d();
        b bVar = new b();
        if (TextUtils.isEmpty(d)) {
            bVar.f2074b = 1;
            bVar.f2073a = System.currentTimeMillis();
            as.i(context, bVar.toJson().toString());
            return;
        }
        try {
            bVar.parseJson(new JSONObject(d));
            if (a(bVar.f2073a, System.currentTimeMillis())) {
                bVar.f2074b++;
            } else {
                bVar.f2074b = 1;
                bVar.f2073a = System.currentTimeMillis();
            }
            as.i(context, bVar.toJson().toString());
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    private static boolean a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return c.format(new Date(j)).equals(c.format(new Date(j2)));
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.a(e);
            }
        }
        return false;
    }
}
