package com.android.volley;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.android.volley.b */
/* loaded from: classes2.dex */
public interface AbstractC3098b {
    /* renamed from: a */
    C3099a mo61598a(String str);

    /* renamed from: a */
    void mo61599a();

    /* renamed from: a */
    void mo61597a(String str, C3099a aVar);

    /* renamed from: a */
    void mo61596a(String str, boolean z);

    /* renamed from: b */
    void mo61595b();

    /* renamed from: b */
    void mo61594b(String str);

    /* renamed from: com.android.volley.b$a */
    /* loaded from: classes2.dex */
    public static class C3099a {

        /* renamed from: a */
        public byte[] f9288a;

        /* renamed from: b */
        public String f9289b;

        /* renamed from: c */
        public long f9290c;

        /* renamed from: d */
        public long f9291d;

        /* renamed from: e */
        public long f9292e;

        /* renamed from: f */
        public Map<String, String> f9293f = Collections.emptyMap();

        /* renamed from: a */
        public boolean m61729a() {
            return this.f9291d < System.currentTimeMillis();
        }

        /* renamed from: b */
        public boolean m61728b() {
            return this.f9292e < System.currentTimeMillis();
        }
    }
}
