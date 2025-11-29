package com.kwad.components.core.i;

import android.content.Context;
import com.kwad.components.core.h.kwai.b;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.collector.f;
import com.kwad.sdk.core.config.d;
import com.kwad.sdk.core.report.e;
import com.kwad.sdk.core.report.m;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.utils.InstalledAppInfoManager;
import com.kwad.sdk.utils.k;
import com.kwad.sdk.utils.r;
import com.ss.android.download.api.constant.BaseConstants;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private static boolean f2574a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.components.core.i.a$a */
    /* loaded from: classes6.dex */
    public static final class C0282a {

        /* renamed from: a */
        private static final a f2575a = new a();
    }

    protected a() {
    }

    public static a a() {
        return C0282a.f2575a;
    }

    private static m a(long j) {
        return new m(j);
    }

    private static m a(long j, AdTemplate adTemplate) {
        return new m(j, adTemplate);
    }

    private static m a(long j, AdTemplate adTemplate, String str) {
        return new m(j, adTemplate, str);
    }

    public final void a(int i) {
        m a2 = a(10104L);
        a2.U = i;
        e.a2(a2);
    }

    public final void a(int i, AdTemplate adTemplate, String str) {
        e.a2(a(i, adTemplate, str));
    }

    public final void a(long j, long j2) {
        m a2 = a(j);
        if (j2 > 0) {
            a2.Z = j2;
        }
        e.a2(a2);
    }

    public final void a(Context context) {
        if (f2574a) {
            return;
        }
        f2574a = true;
        m a2 = a(8L);
        a2.aA = f.a(context);
        e.a2(a2);
    }

    public final void a(b bVar) {
        m a2 = a(10215L);
        a2.at = bVar.f2572a;
        a2.ax = bVar.f2573b;
        a2.au = bVar.c;
        a2.av = bVar.d;
        e.a2(a2);
    }

    public final void a(KsScene ksScene, boolean z, String str) {
        m a2 = a(10216L);
        a2.ag = z;
        a2.ah = str;
        if (ksScene instanceof SceneImpl) {
            a2.f3390b = (SceneImpl) ksScene;
        }
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate) {
        e.a2(a(10007L, adTemplate));
    }

    public final void a(AdTemplate adTemplate, int i) {
        m a2 = a(10108L, adTemplate);
        a2.V = i;
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate, int i, int i2) {
        m a2 = a(12006L, adTemplate);
        a2.O = i;
        a2.C = i2;
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate, int i, String str) {
        m a2 = a(adTemplate.isPlayAgainData ? 12300 : 10109, adTemplate);
        a2.V = 1;
        a2.W = str;
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate, long j) {
        m a2 = a(10202L, adTemplate);
        a2.ae = j;
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate, long j, int i) {
        m a2 = a(104L, adTemplate);
        a2.ak = k.d(adTemplate);
        a2.al = j;
        a2.am = i;
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate, long j, long j2, int i) {
        m a2 = a(10203L, adTemplate);
        a2.v = j;
        a2.w = j2;
        a2.A = i;
        e.a2(a2);
    }

    public final void a(AdTemplate adTemplate, String str, String str2) {
        m a2 = a(10001L, adTemplate);
        a2.Q = str;
        a2.R = str2;
        e.a2(a2);
    }

    public final void a(String str, String str2, boolean z) {
        m a2 = a(12200L);
        a2.aH = str;
        a2.aI = str2;
        e.a(a2, z);
    }

    public final void a(JSONArray jSONArray) {
        m a2 = a(10200L);
        a2.Y = jSONArray;
        e.a2(a2);
    }

    public final void a(JSONObject jSONObject, int i) {
        m a2 = a(10201L);
        r.a(jSONObject, "appChangeType", i);
        a2.X = jSONObject;
        e.a2(a2);
    }

    public final void a(boolean z, List<Integer> list) {
        m a2 = a(10204L);
        a2.ag = z;
        if (list.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            for (Integer num : list) {
                jSONArray.put(num);
            }
            a2.af = jSONArray;
        }
        e.a2(a2);
    }

    public final void b() {
        e.a2(a(10101L));
    }

    public final void b(int i) {
        m a2 = a(10107L);
        a2.V = i;
        e.a2(a2);
    }

    public final void b(Context context) {
        m a2 = a(11L);
        JSONArray[] a3 = InstalledAppInfoManager.a(context, d.c());
        a2.I = a3[0];
        a2.J = a3[1];
        e.a2(a2);
    }

    public final void b(AdTemplate adTemplate) {
        e.a2(a(10208L, adTemplate));
    }

    public final void b(AdTemplate adTemplate, int i, int i2) {
        m a2 = a(10002L, adTemplate);
        a2.c();
        a2.Q = com.kwad.sdk.core.response.a.d.a(adTemplate) ? com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)) : com.kwad.sdk.core.response.a.d.k(adTemplate);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("what", i);
            jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, i2);
            a2.R = jSONObject.toString();
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.b(e);
        }
        e.a2(a2);
    }

    public final void b(AdTemplate adTemplate, int i, String str) {
        m a2 = a(107L, adTemplate);
        a2.S = i;
        a2.R = str;
        e.a2(a2);
    }

    public final void b(AdTemplate adTemplate, long j) {
        m a2 = a(10206L, adTemplate);
        a2.ay = j;
        e.a2(a2);
    }

    public final void b(AdTemplate adTemplate, String str, String str2) {
        m a2 = a(10003L, adTemplate);
        a2.Q = str;
        a2.R = str2;
        e.a2(a2);
    }

    public final void c() {
        e.a2(a(10106L));
    }

    public final void c(AdTemplate adTemplate) {
        e.a2(a(10209L, adTemplate));
    }

    public final void c(AdTemplate adTemplate, long j) {
        m a2 = a(10207L, adTemplate);
        a2.az = j;
        e.a2(a2);
    }

    public final void c(AdTemplate adTemplate, String str, String str2) {
        m a2 = a(10005L, adTemplate);
        a2.Q = com.kwad.sdk.core.response.a.d.a(adTemplate) ? com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(adTemplate)) : com.kwad.sdk.core.response.a.d.k(adTemplate);
        a2.Q = str;
        a2.R = str2;
        e.a2(a2);
    }
}
