package com.tencent.qmsp.sdk.p042c;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.p045f.C3573k;
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.c.a */
/* loaded from: classes2.dex */
public class C3508a {

    /* renamed from: d */
    public static final byte[] f10468d = {6, 98, -78, 83, 38, JceStruct.STRUCT_END, 101, -14, 22, 96};

    /* renamed from: a */
    public String f10469a;

    /* renamed from: b */
    public long f10470b;

    /* renamed from: c */
    public boolean f10471c;

    /* renamed from: com.tencent.qmsp.sdk.c.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3509a {
        /* renamed from: a */
        void mo12212a();

        void run();
    }

    public C3508a(String str, long j) {
        this.f10469a = str;
        this.f10470b = j;
    }

    /* renamed from: a */
    private boolean m12325a() {
        Context context;
        Exception e;
        context = AbstractC6080a.getContext();
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m12323a(f10468d), 0);
        this.f10471c = true;
        try {
            long j = sharedPreferences.getLong(this.f10469a, 0L);
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = currentTimeMillis - j;
            if (j == 0 || j2 >= this.f10470b || j2 <= 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong(this.f10469a, currentTimeMillis);
                edit.commit();
                return false;
            }
            try {
                this.f10471c = false;
                return true;
            } catch (Exception e2) {
                e = e2;
                z = true;
                e.printStackTrace();
                return z;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* renamed from: b */
    private void m12322b() {
        Context context;
        if (this.f10471c) {
            context = AbstractC6080a.getContext();
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences(m12323a(f10468d), 0).edit();
                edit.remove(this.f10469a);
                edit.commit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public String m12323a(byte[] bArr) {
        return C3573k.m12111a(bArr);
    }

    /* renamed from: a */
    public void m12324a(AbstractC3509a aVar) {
        if (aVar != null) {
            if (!m12325a()) {
                aVar.run();
            } else {
                aVar.mo12212a();
            }
            m12322b();
        }
    }
}
