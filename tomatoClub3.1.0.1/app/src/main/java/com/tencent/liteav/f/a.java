package com.tencent.liteav.f;

import android.text.TextUtils;
import com.tencent.liteav.c.a;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AnimatedPasterFilterChain.java */
/* loaded from: classes2.dex */
public class a extends c {
    private static a d;
    private List<a.b> e;
    private CopyOnWriteArrayList<com.tencent.liteav.d.a> f = new CopyOnWriteArrayList<>();

    private a() {
    }

    public static a a() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    public List<com.tencent.liteav.d.a> b() {
        return this.f;
    }

    public void c() {
        this.f.clear();
        List<a.b> list = this.e;
        if (list != null) {
            list.clear();
        }
        this.e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String b(String str) {
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        String str2 = "";
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((String) str)));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            str2 = str2 + readLine;
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return str2;
                        }
                    }
                    bufferedReader.close();
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th = th2;
                    if (str != 0) {
                        try {
                            str.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                str = 0;
                if (str != 0) {
                }
                throw th;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
        return str2;
    }

    public void a(List<a.b> list) {
        this.e = list;
        this.f.clear();
        e eVar = this.c;
        if (eVar != null) {
            a(eVar);
        }
    }

    public void a(e eVar) {
        List<a.b> list;
        int i;
        long j;
        if (!(eVar == null || this.a == 0 || this.b == 0 || (list = this.e) == null || list.size() == 0)) {
            g b = b(eVar);
            for (a.b bVar : this.e) {
                if (bVar != null) {
                    a.b a = a(bVar, a(bVar.b, b));
                    com.tencent.liteav.c.a a2 = a(a.a);
                    if (a2 != null && (i = a2.c) > 0) {
                        long j2 = a.c;
                        long j3 = a.d - j2;
                        int i2 = a2.b;
                        int i3 = i2 / i;
                        int i4 = (int) (j3 / i2);
                        if (j3 % i2 > 0) {
                            i4++;
                        }
                        long j4 = j2;
                        int i5 = 0;
                        while (i5 < i4) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= a2.c) {
                                    j = j4;
                                    break;
                                }
                                long j5 = i3 + j4;
                                long j6 = j4;
                                if (j5 > a.d) {
                                    j = j6;
                                    break;
                                }
                                com.tencent.liteav.d.a aVar = new com.tencent.liteav.d.a();
                                aVar.a = a.a + a2.g.get(i6).a + ".png";
                                aVar.b = a.b;
                                aVar.c = j6;
                                aVar.d = j5;
                                aVar.e = a.e;
                                this.f.add(aVar);
                                j4 = aVar.d;
                                i6++;
                            }
                            i5++;
                            j4 = j;
                        }
                    }
                }
            }
        }
    }

    private com.tencent.liteav.c.a a(String str) {
        String b = b(str + "config.json");
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(b);
            com.tencent.liteav.c.a aVar = new com.tencent.liteav.c.a();
            try {
                aVar.a = jSONObject.getString("name");
                aVar.c = jSONObject.getInt("count");
                aVar.b = jSONObject.getInt("period");
                aVar.d = jSONObject.getInt("width");
                aVar.e = jSONObject.getInt("height");
                aVar.f = jSONObject.getInt("keyframe");
                JSONArray jSONArray = jSONObject.getJSONArray("frameArray");
                for (int i = 0; i < aVar.c; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    a.C0120a aVar2 = new a.C0120a();
                    aVar2.a = jSONObject2.getString("picture");
                    aVar.g.add(aVar2);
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

    private a.b a(a.b bVar, a.g gVar) {
        a.b bVar2 = new a.b();
        bVar2.b = gVar;
        bVar2.a = bVar.a;
        bVar2.c = bVar.c;
        bVar2.d = bVar.d;
        bVar2.e = bVar.e;
        return bVar2;
    }
}
