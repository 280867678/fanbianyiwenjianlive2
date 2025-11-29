package com.tencent.liteav.p375f;

import android.text.TextUtils;
import com.tencent.liteav.p372c.C12564a;
import com.tencent.liteav.p373d.C12582a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p378i.C12757a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.liteav.f.a */
/* loaded from: classes5.dex */
public class C12679a extends C12682c {

    /* renamed from: d */
    private static C12679a f43800d;

    /* renamed from: e */
    private List<C12757a.C12759b> f43801e;

    /* renamed from: f */
    private CopyOnWriteArrayList<C12582a> f43802f = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static C12679a m28937a() {
        if (f43800d == null) {
            f43800d = new C12679a();
        }
        return f43800d;
    }

    private C12679a() {
    }

    /* renamed from: a */
    public void m28933a(List<C12757a.C12759b> list) {
        this.f43801e = list;
        this.f43802f.clear();
        if (this.f43832c != null) {
            m28936a(this.f43832c);
        }
    }

    /* renamed from: b */
    public List<C12582a> m28932b() {
        return this.f43802f;
    }

    /* renamed from: a */
    public void m28936a(C12586e eVar) {
        List<C12757a.C12759b> list;
        if (!(eVar == null || this.f43830a == 0 || this.f43831b == 0 || (list = this.f43801e) == null || list.size() == 0)) {
            C12588g b = m28884b(eVar);
            for (C12757a.C12759b bVar : this.f43801e) {
                if (bVar != null) {
                    C12757a.C12759b a = m28935a(bVar, m28885a(bVar.f44354b, b));
                    C12564a a2 = m28934a(a.f44353a);
                    if (a2 != null && a2.f43308c > 0) {
                        long j = a.f44355c;
                        long j2 = a.f44356d - j;
                        int i = a2.f43307b / a2.f43308c;
                        int i2 = (int) (j2 / a2.f43307b);
                        if (j2 % a2.f43307b > 0) {
                            i2++;
                        }
                        long j3 = j;
                        for (int i3 = 0; i3 < i2; i3++) {
                            for (int i4 = 0; i4 < a2.f43308c; i4++) {
                                long j4 = i + j3;
                                if (j4 > a.f44356d) {
                                    break;
                                }
                                C12582a aVar = new C12582a();
                                StringBuilder sb = new StringBuilder();
                                b = b;
                                sb.append(a.f44353a);
                                sb.append(a2.f43312g.get(i4).f43313a);
                                sb.append(".png");
                                aVar.f43437a = sb.toString();
                                aVar.f43438b = a.f44354b;
                                aVar.f43439c = j3;
                                aVar.f43440d = j4;
                                aVar.f43441e = a.f44357e;
                                this.f43802f.add(aVar);
                                j3 = aVar.f43440d;
                            }
                            b = b;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private C12564a m28934a(String str) {
        String b = m28931b(str + "config.json");
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(b);
            C12564a aVar = new C12564a();
            try {
                aVar.f43306a = jSONObject.getString("name");
                aVar.f43308c = jSONObject.getInt("count");
                aVar.f43307b = jSONObject.getInt("period");
                aVar.f43309d = jSONObject.getInt("width");
                aVar.f43310e = jSONObject.getInt("height");
                aVar.f43311f = jSONObject.getInt("keyframe");
                JSONArray jSONArray = jSONObject.getJSONArray("frameArray");
                for (int i = 0; i < aVar.f43308c; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    C12564a.C12565a aVar2 = new C12564a.C12565a();
                    aVar2.f43313a = jSONObject2.getString("picture");
                    aVar.f43312g.add(aVar2);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return aVar;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m28931b(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L36 java.io.IOException -> L39
        L12:
            java.lang.String r1 = r6.readLine()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            if (r1 == 0) goto L28
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            r2.<init>()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            r2.append(r0)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            r2.append(r1)     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            java.lang.String r0 = r2.toString()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            goto L12
        L28:
            r6.close()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L46
            r6.close()     // Catch: java.io.IOException -> L2f
            goto L45
        L2f:
            r6 = move-exception
            r6.printStackTrace()
            goto L45
        L34:
            r1 = move-exception
            goto L3d
        L36:
            r0 = move-exception
            r6 = r1
            goto L47
        L39:
            r6 = move-exception
            r4 = r1
            r1 = r6
            r6 = r4
        L3d:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L46
            if (r6 == 0) goto L45
            r6.close()     // Catch: java.io.IOException -> L2f
        L45:
            return r0
        L46:
            r0 = move-exception
        L47:
            if (r6 == 0) goto L51
            r6.close()     // Catch: java.io.IOException -> L4d
            goto L51
        L4d:
            r6 = move-exception
            r6.printStackTrace()
        L51:
            goto L53
        L52:
            throw r0
        L53:
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.p375f.C12679a.m28931b(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private C12757a.C12759b m28935a(C12757a.C12759b bVar, C12757a.C12764g gVar) {
        C12757a.C12759b bVar2 = new C12757a.C12759b();
        bVar2.f44354b = gVar;
        bVar2.f44353a = bVar.f44353a;
        bVar2.f44355c = bVar.f44355c;
        bVar2.f44356d = bVar.f44356d;
        bVar2.f44357e = bVar.f44357e;
        return bVar2;
    }

    /* renamed from: c */
    public void m28930c() {
        this.f43802f.clear();
        List<C12757a.C12759b> list = this.f43801e;
        if (list != null) {
            list.clear();
        }
        this.f43801e = null;
    }
}
