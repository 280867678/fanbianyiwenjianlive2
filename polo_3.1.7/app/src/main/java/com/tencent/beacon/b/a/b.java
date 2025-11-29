package com.tencent.beacon.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.tencent.beacon.a.c.c;
import java.nio.charset.Charset;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* compiled from: BeaconSharedPrefs.java */
@Deprecated
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static b f5985a;

    /* renamed from: b  reason: collision with root package name */
    public static byte[] f5986b = {PublicSuffixDatabase.EXCEPTION_MARKER, 94, 120, 74, 111, 43, 35};

    /* renamed from: c  reason: collision with root package name */
    public SharedPreferences f5987c;

    /* renamed from: d  reason: collision with root package name */
    public SharedPreferences.Editor f5988d;

    /* renamed from: e  reason: collision with root package name */
    public Lock f5989e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public Runnable f5990f = new a();

    /* compiled from: BeaconSharedPrefs.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.b();
        }
    }

    public b() {
        Context c2 = c.d().c();
        if (c2 != null) {
            this.f5987c = c2.getSharedPreferences("DENGTA_META", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        if (this.f5989e.tryLock()) {
            this.f5988d.commit();
            this.f5989e.unlock();
        }
    }

    public static synchronized b a() {
        b bVar;
        synchronized (b.class) {
            if (f5985a == null) {
                f5985a = new b();
            }
            bVar = f5985a;
        }
        return bVar;
    }

    public static String b(String str) {
        byte[] bytes = str.getBytes(Charset.defaultCharset());
        int i2 = 0;
        for (int i3 = 0; i3 < bytes.length; i3++) {
            byte b2 = bytes[i3];
            byte[] bArr = f5986b;
            bytes[i3] = (byte) (b2 ^ bArr[i2]);
            i2 = (i2 + 1) % bArr.length;
        }
        return Base64.encodeToString(bytes, 2);
    }

    public synchronized String a(String str, String str2) {
        return this.f5987c.getString(str, str2);
    }

    public synchronized String a(String str, String str2, String str3) {
        SharedPreferences sharedPreferences = this.f5987c;
        String string = sharedPreferences.getString(str, "");
        if (string == null || string.trim().equals("")) {
            String string2 = sharedPreferences.getString(str2, "");
            if (string2 == null || string2.trim().equals("")) {
                return str3;
            }
            return a(string2);
        }
        sharedPreferences.edit().remove(str).putString(str2, b(string)).commit();
        return string;
    }

    public static String a(String str) {
        byte[] decode = Base64.decode(str, 2);
        int i2 = 0;
        for (int i3 = 0; i3 < decode.length; i3++) {
            byte b2 = decode[i3];
            byte[] bArr = f5986b;
            decode[i3] = (byte) (b2 ^ bArr[i2]);
            i2 = (i2 + 1) % bArr.length;
        }
        return new String(decode, Charset.defaultCharset());
    }
}
