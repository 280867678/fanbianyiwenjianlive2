package com.tencent.beacon.p029b.p030a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import java.nio.charset.Charset;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

@Deprecated
/* renamed from: com.tencent.beacon.b.a.b */
/* loaded from: classes2.dex */
public class BeaconSharedPrefs {

    /* renamed from: a */
    public static BeaconSharedPrefs f9893a;

    /* renamed from: b */
    public static byte[] f9894b = {PublicSuffixDatabase.EXCEPTION_MARKER, 94, 120, 74, 111, 43, 35};

    /* renamed from: c */
    public SharedPreferences f9895c;

    /* renamed from: d */
    public SharedPreferences.Editor f9896d;

    /* renamed from: e */
    public Lock f9897e = new ReentrantLock();

    /* renamed from: f */
    public Runnable f9898f = new RunnableC3273a();

    /* compiled from: BeaconSharedPrefs.java */
    /* renamed from: com.tencent.beacon.b.a.b$a */
    /* loaded from: classes2.dex */
    public class RunnableC3273a implements Runnable {
        public RunnableC3273a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BeaconSharedPrefs.this.m12878b();
        }
    }

    public BeaconSharedPrefs() {
        Context c = BeaconInfo.m13006d().m13008c();
        if (c != null) {
            this.f9895c = c.getSharedPreferences("DENGTA_META", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m12878b() {
        if (this.f9897e.tryLock()) {
            this.f9896d.commit();
            this.f9897e.unlock();
        }
    }

    /* renamed from: a */
    public static synchronized BeaconSharedPrefs m12883a() {
        BeaconSharedPrefs bVar;
        synchronized (BeaconSharedPrefs.class) {
            if (f9893a == null) {
                f9893a = new BeaconSharedPrefs();
            }
            bVar = f9893a;
        }
        return bVar;
    }

    /* renamed from: b */
    public static String m12877b(String str) {
        byte[] bytes = str.getBytes(Charset.defaultCharset());
        int i = 0;
        for (int i2 = 0; i2 < bytes.length; i2++) {
            byte b = bytes[i2];
            byte[] bArr = f9894b;
            bytes[i2] = (byte) (b ^ bArr[i]);
            i = (i + 1) % bArr.length;
        }
        return Base64.encodeToString(bytes, 2);
    }

    /* renamed from: a */
    public synchronized String m12880a(String str, String str2) {
        return this.f9895c.getString(str, str2);
    }

    /* renamed from: a */
    public synchronized String m12879a(String str, String str2, String str3) {
        SharedPreferences sharedPreferences = this.f9895c;
        String string = sharedPreferences.getString(str, "");
        if (string == null || string.trim().equals("")) {
            String string2 = sharedPreferences.getString(str2, "");
            if (string2 == null || string2.trim().equals("")) {
                return str3;
            }
            return m12881a(string2);
        }
        sharedPreferences.edit().remove(str).putString(str2, m12877b(string)).commit();
        return string;
    }

    /* renamed from: a */
    public static String m12881a(String str) {
        byte[] decode = Base64.decode(str, 2);
        int i = 0;
        for (int i2 = 0; i2 < decode.length; i2++) {
            byte b = decode[i2];
            byte[] bArr = f9894b;
            decode[i2] = (byte) (b ^ bArr[i]);
            i = (i + 1) % bArr.length;
        }
        return new String(decode, Charset.defaultCharset());
    }
}
