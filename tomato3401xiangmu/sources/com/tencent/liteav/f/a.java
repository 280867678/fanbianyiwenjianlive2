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
/* loaded from: classes3.dex */
public class a extends c {
    private static a d;
    private List<a.b> e;
    private CopyOnWriteArrayList<com.tencent.liteav.d.a> f = new CopyOnWriteArrayList<>();

    public static a a() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    private a() {
    }

    public void a(List<a.b> list) {
        this.e = list;
        this.f.clear();
        e eVar = this.c;
        if (eVar != null) {
            a(eVar);
        }
    }

    public List<com.tencent.liteav.d.a> b() {
        return this.f;
    }

    public void a(e eVar) {
        List<a.b> list;
        int i;
        long j;
        if (!(eVar == null || this.f1098a == 0 || this.f1099b == 0 || (list = this.e) == null || list.size() == 0)) {
            g b2 = b(eVar);
            for (a.b bVar : this.e) {
                if (bVar != null) {
                    a.b a2 = a(bVar, a(bVar.f1204b, b2));
                    com.tencent.liteav.c.a a3 = a(a2.f1203a);
                    if (a3 != null && (i = a3.c) > 0) {
                        long j2 = a2.c;
                        long j3 = a2.d - j2;
                        int i2 = a3.f958b;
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
                                if (i6 >= a3.c) {
                                    j = j4;
                                    break;
                                }
                                long j5 = i3 + j4;
                                long j6 = j4;
                                if (j5 > a2.d) {
                                    j = j6;
                                    break;
                                }
                                com.tencent.liteav.d.a aVar = new com.tencent.liteav.d.a();
                                aVar.f991a = a2.f1203a + a3.g.get(i6).f959a + ".png";
                                aVar.f992b = a2.f1204b;
                                aVar.c = j6;
                                aVar.d = j5;
                                aVar.e = a2.e;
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
        String b2 = b(str + "config.json");
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(b2);
            com.tencent.liteav.c.a aVar = new com.tencent.liteav.c.a();
            try {
                aVar.f957a = jSONObject.getString("name");
                aVar.c = jSONObject.getInt("count");
                aVar.f958b = jSONObject.getInt("period");
                aVar.d = jSONObject.getInt("width");
                aVar.e = jSONObject.getInt("height");
                aVar.f = jSONObject.getInt("keyframe");
                JSONArray jSONArray = jSONObject.getJSONArray("frameArray");
                for (int i = 0; i < aVar.c; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    a.C0078a aVar2 = new a.C0078a();
                    aVar2.f959a = jSONObject2.getString("picture");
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String b(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        String str2 = "";
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
                while (true) {
                    try {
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
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                bufferedReader.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        } catch (IOException e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (bufferedReader != null) {
            }
            throw th;
        }
        return str2;
    }

    private a.b a(a.b bVar, a.g gVar) {
        a.b bVar2 = new a.b();
        bVar2.f1204b = gVar;
        bVar2.f1203a = bVar.f1203a;
        bVar2.c = bVar.c;
        bVar2.d = bVar.d;
        bVar2.e = bVar.e;
        return bVar2;
    }

    public void c() {
        this.f.clear();
        List<a.b> list = this.e;
        if (list != null) {
            list.clear();
        }
        this.e = null;
    }
}
