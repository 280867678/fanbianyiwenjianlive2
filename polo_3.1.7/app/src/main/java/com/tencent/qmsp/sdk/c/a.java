package com.tencent.qmsp.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.f.k;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f6476d = {6, 98, -78, 83, 38, JceStruct.STRUCT_END, 101, -14, 22, 96};

    /* renamed from: a  reason: collision with root package name */
    public String f6477a;

    /* renamed from: b  reason: collision with root package name */
    public long f6478b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6479c;

    /* renamed from: com.tencent.qmsp.sdk.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0046a {
        void a();

        void run();
    }

    public a(String str, long j) {
        this.f6477a = str;
        this.f6478b = j;
    }

    private boolean a() {
        Context context;
        Exception e2;
        context = e.u.d.a.a.a.getContext();
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences(a(f6476d), 0);
        this.f6479c = true;
        try {
            long j = sharedPreferences.getLong(this.f6477a, 0L);
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = currentTimeMillis - j;
            if (j == 0 || j2 >= this.f6478b || j2 <= 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong(this.f6477a, currentTimeMillis);
                edit.commit();
                return false;
            }
            try {
                this.f6479c = false;
                return true;
            } catch (Exception e3) {
                e2 = e3;
                z = true;
                e2.printStackTrace();
                return z;
            }
        } catch (Exception e4) {
            e2 = e4;
        }
    }

    private void b() {
        Context context;
        if (this.f6479c) {
            context = e.u.d.a.a.a.getContext();
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences(a(f6476d), 0).edit();
                edit.remove(this.f6477a);
                edit.commit();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public String a(byte[] bArr) {
        return k.a(bArr);
    }

    public void a(AbstractC0046a aVar) {
        if (aVar != null) {
            if (!a()) {
                aVar.run();
            } else {
                aVar.a();
            }
            b();
        }
    }
}
