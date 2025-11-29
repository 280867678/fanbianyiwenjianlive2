package com.tencent.connect.auth;

import com.tencent.tauth.IUiListener;
import java.util.HashMap;

/* compiled from: ProGuard */
/* renamed from: com.tencent.connect.auth.b */
/* loaded from: classes.dex */
public class C3997b {

    /* renamed from: a */
    public static C3997b f18717a;

    /* renamed from: d */
    static final /* synthetic */ boolean f18718d = !C3997b.class.desiredAssertionStatus();

    /* renamed from: e */
    private static int f18719e = 0;

    /* renamed from: b */
    public HashMap<String, C3998a> f18720b = new HashMap<>();

    /* renamed from: c */
    public final String f18721c = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.b$a */
    /* loaded from: classes.dex */
    public static class C3998a {

        /* renamed from: a */
        public IUiListener f18722a;

        /* renamed from: b */
        public DialogC3986a f18723b;

        /* renamed from: c */
        public String f18724c;
    }

    /* renamed from: a */
    public static C3997b m5745a() {
        if (f18717a == null) {
            f18717a = new C3997b();
        }
        return f18717a;
    }

    /* renamed from: b */
    public static int m5743b() {
        int i = f18719e + 1;
        f18719e = i;
        return i;
    }

    /* renamed from: a */
    public String m5744a(C3998a aVar) {
        int b = m5743b();
        try {
            HashMap<String, C3998a> hashMap = this.f18720b;
            hashMap.put("" + b, aVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "" + b;
    }

    /* renamed from: c */
    public String m5742c() {
        int ceil = (int) Math.ceil((Math.random() * 20.0d) + 3.0d);
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        int length = charArray.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < ceil; i++) {
            stringBuffer.append(charArray[(int) (Math.random() * length)]);
        }
        return stringBuffer.toString();
    }
}
