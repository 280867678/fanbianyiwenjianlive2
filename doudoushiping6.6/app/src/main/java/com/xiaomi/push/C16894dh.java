package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.amazonaws.services.p092s3.internal.Constants;
import com.xiaomi.push.service.C17197e;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.dh */
/* loaded from: classes2.dex */
public final class C16894dh {

    /* renamed from: a */
    private static volatile C16894dh f53075a;

    /* renamed from: b */
    private Context f53076b;

    /* renamed from: c */
    private HashMap<EnumC16918ec, AbstractC16896dj> f53077c = new HashMap<>();

    /* renamed from: d */
    private String f53078d;

    /* renamed from: e */
    private String f53079e;

    /* renamed from: f */
    private int f53080f;

    /* renamed from: g */
    private AbstractC16897dk f53081g;

    private C16894dh(Context context) {
        this.f53076b = context;
        this.f53077c.put(EnumC16918ec.SERVICE_ACTION, new C16899dm());
        this.f53077c.put(EnumC16918ec.SERVICE_COMPONENT, new C16900dn());
        this.f53077c.put(EnumC16918ec.ACTIVITY, new C16891de());
        this.f53077c.put(EnumC16918ec.PROVIDER, new C16898dl());
    }

    /* renamed from: a */
    public static C16894dh m20838a(Context context) {
        if (f53075a == null) {
            synchronized (C16894dh.class) {
                if (f53075a == null) {
                    f53075a = new C16894dh(context);
                }
            }
        }
        return f53075a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20833a(EnumC16918ec ecVar, Context context, C16892df dfVar) {
        this.f53077c.get(ecVar).mo20819a(context, dfVar);
    }

    /* renamed from: b */
    public static boolean m20829b(Context context) {
        return C17197e.m19231a(context, context.getPackageName());
    }

    /* renamed from: a */
    public AbstractC16897dk m20840a() {
        return this.f53081g;
    }

    /* renamed from: a */
    public void m20839a(int i) {
        this.f53080f = i;
    }

    /* renamed from: a */
    public void m20837a(Context context, String str, int i, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            C16889dc.m20867a(context, "" + str, 1008, "A receive a incorrect message");
            return;
        }
        m20839a(i);
        C17088m.m19613a(this.f53076b).m19607a(new RunnableC16895di(this, str, context, str2, str3));
    }

    /* renamed from: a */
    public void m20835a(AbstractC16897dk dkVar) {
        this.f53081g = dkVar;
    }

    /* renamed from: a */
    public void m20834a(EnumC16918ec ecVar, Context context, Intent intent, String str) {
        if (ecVar != null) {
            this.f53077c.get(ecVar).mo20820a(context, intent, str);
        } else {
            C16889dc.m20867a(context, Constants.f8361n, 1008, "A receive a incorrect message with empty type");
        }
    }

    /* renamed from: a */
    public void m20832a(String str) {
        this.f53078d = str;
    }

    /* renamed from: a */
    public void m20831a(String str, String str2, int i, AbstractC16897dk dkVar) {
        m20832a(str);
        m20828b(str2);
        m20839a(i);
        m20835a(dkVar);
    }

    /* renamed from: b */
    public String m20830b() {
        return this.f53078d;
    }

    /* renamed from: b */
    public void m20828b(String str) {
        this.f53079e = str;
    }

    /* renamed from: c */
    public String m20827c() {
        return this.f53079e;
    }

    /* renamed from: d */
    public int m20826d() {
        return this.f53080f;
    }
}
