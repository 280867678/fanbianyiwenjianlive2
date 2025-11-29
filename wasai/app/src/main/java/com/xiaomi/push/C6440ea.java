package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.push.service.C6644ac;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.ea */
/* loaded from: classes2.dex */
public final class C6440ea {

    /* renamed from: a */
    private static volatile C6440ea f24414a;

    /* renamed from: a */
    private int f24415a;

    /* renamed from: a */
    private Context f24416a;

    /* renamed from: a */
    private AbstractC6444ee f24417a;

    /* renamed from: a */
    private String f24418a;

    /* renamed from: a */
    private HashMap<EnumC6442ec, AbstractC6443ed> f24419a = new HashMap<>();

    /* renamed from: b */
    private String f24420b;

    private C6440ea(Context context) {
        this.f24416a = context;
        this.f24419a.put(EnumC6442ec.SERVICE_ACTION, new C6446eg());
        this.f24419a.put(EnumC6442ec.SERVICE_COMPONENT, new C6447eh());
        this.f24419a.put(EnumC6442ec.ACTIVITY, new C6437dy());
        this.f24419a.put(EnumC6442ec.PROVIDER, new C6445ef());
    }

    /* renamed from: a */
    public static C6440ea m2075a(Context context) {
        if (f24414a == null) {
            synchronized (C6440ea.class) {
                if (f24414a == null) {
                    f24414a = new C6440ea(context);
                }
            }
        }
        return f24414a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2070a(EnumC6442ec ecVar, Context context, C6438dz dzVar) {
        this.f24419a.get(ecVar).mo2058a(context, dzVar);
    }

    /* renamed from: a */
    public static boolean m2074a(Context context) {
        return C6644ac.m801a(context, context.getPackageName());
    }

    /* renamed from: a */
    public int m2079a() {
        return this.f24415a;
    }

    /* renamed from: a */
    public AbstractC6444ee m2078a() {
        return this.f24417a;
    }

    /* renamed from: a */
    public String m2077a() {
        return this.f24418a;
    }

    /* renamed from: a */
    public void m2076a(int i) {
        this.f24415a = i;
    }

    /* renamed from: a */
    public void m2073a(Context context, String str, int i, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            C6435dw.m2106a(context, "" + str, 1008, "A receive a incorrect message");
            return;
        }
        m2076a(i);
        C6302ai.m2687a(this.f24416a).m2678a(new RunnableC6441eb(this, str, context, str2, str3));
    }

    /* renamed from: a */
    public void m2071a(EnumC6442ec ecVar, Context context, Intent intent, String str) {
        if (ecVar != null) {
            this.f24419a.get(ecVar).mo2059a(context, intent, str);
        } else {
            C6435dw.m2106a(context, "null", 1008, "A receive a incorrect message with empty type");
        }
    }

    /* renamed from: a */
    public void m2069a(AbstractC6444ee eeVar) {
        this.f24417a = eeVar;
    }

    /* renamed from: a */
    public void m2068a(String str) {
        this.f24418a = str;
    }

    /* renamed from: a */
    public void m2067a(String str, String str2, int i, AbstractC6444ee eeVar) {
        m2068a(str);
        m2065b(str2);
        m2076a(i);
        m2069a(eeVar);
    }

    /* renamed from: b */
    public String m2066b() {
        return this.f24420b;
    }

    /* renamed from: b */
    public void m2065b(String str) {
        this.f24420b = str;
    }
}
