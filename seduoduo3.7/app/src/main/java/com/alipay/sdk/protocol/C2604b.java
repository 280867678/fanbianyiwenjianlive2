package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.sys.C2607b;
import com.alipay.sdk.tid.C2608a;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.protocol.b */
/* loaded from: classes.dex */
public class C2604b {

    /* renamed from: a */
    public EnumC2603a f8911a;

    /* renamed from: b */
    public String f8912b;

    /* renamed from: c */
    public String[] f8913c;

    public C2604b(String str, EnumC2603a aVar) {
        this.f8912b = str;
        this.f8911a = aVar;
    }

    /* renamed from: a */
    public static void m35527a(C2604b bVar) {
        String[] b = bVar.m35524b();
        if (b.length == 3 && TextUtils.equals("tid", b[0])) {
            C2608a a = C2608a.m35496a(C2607b.m35503a().m35501b());
            if (!TextUtils.isEmpty(b[1]) && !TextUtils.isEmpty(b[2])) {
                a.m35495a(b[1], b[2]);
            }
        }
    }

    /* renamed from: b */
    public static String[] m35523b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(";");
        }
        return null;
    }

    /* renamed from: b */
    public String[] m35524b() {
        return this.f8913c;
    }

    /* renamed from: a */
    public static List<C2604b> m35525a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] b = m35523b(jSONObject.optString(VUserManagerService.TAG_NAME, ""));
        for (int i = 0; i < b.length; i++) {
            EnumC2603a a = EnumC2603a.m35529a(b[i]);
            if (a != EnumC2603a.None) {
                C2604b bVar = new C2604b(b[i], a);
                bVar.f8913c = m35526a(b[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String[] m35526a(String str) {
        ArrayList arrayList = new ArrayList();
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (indexOf == -1 || lastIndexOf == -1 || lastIndexOf <= indexOf) {
            return null;
        }
        for (String str2 : str.substring(indexOf + 1, lastIndexOf).split("' *, *'", -1)) {
            arrayList.add(str2.trim().replaceAll("'", "").replaceAll("\"", ""));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: a */
    public EnumC2603a m35528a() {
        return this.f8911a;
    }
}
