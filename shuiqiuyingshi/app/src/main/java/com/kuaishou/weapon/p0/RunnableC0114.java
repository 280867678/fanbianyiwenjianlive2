package com.kuaishou.weapon.p0;

import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼⁱ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC0114<T> implements Runnable {

    /* renamed from: ʻ  reason: contains not printable characters */
    public String f134;

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject f135;

    /* renamed from: ʽ  reason: contains not printable characters */
    public AbstractC0124 f136;

    /* renamed from: com.kuaishou.weapon.p0.ʼⁱ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public class C0115 implements AbstractC0124 {
        public C0115() {
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʻ */
        public void mo1553(String str) {
            if (RunnableC0114.this.f136 != null) {
                RunnableC0114.this.f136.mo1553(str);
            }
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʼ */
        public void mo1554(String str) {
            if (RunnableC0114.this.f136 != null) {
                RunnableC0114.this.f136.mo1554(str);
            }
        }
    }

    public RunnableC0114(String str, JSONObject jSONObject, AbstractC0124 abstractC0124) {
        this.f134 = str;
        this.f135 = jSONObject;
        this.f136 = abstractC0124;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C0117.m1616().mo1626(new C0119(this.f134, this.f135), new C0115());
        } catch (Throwable unused) {
        }
    }
}
