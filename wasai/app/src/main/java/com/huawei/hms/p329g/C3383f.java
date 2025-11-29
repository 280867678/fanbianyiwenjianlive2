package com.huawei.hms.p329g;

import android.text.TextUtils;
import com.huawei.hms.p329g.C3355az;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.huawei.hms.g.f */
/* loaded from: classes.dex */
public class C3383f {

    /* renamed from: a */
    private static C3383f f15939a = new C3383f();

    /* renamed from: b */
    private C3384a f15940b = new C3384a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huawei.hms.g.f$a */
    /* loaded from: classes.dex */
    public class C3384a {

        /* renamed from: a */
        String f15941a;

        /* renamed from: b */
        String f15942b;

        /* renamed from: c */
        String f15943c;

        /* renamed from: d */
        long f15944d = 0;

        C3384a() {
        }

        /* renamed from: a */
        void m8423a(long j) {
            C3383f.this.f15940b.f15944d = j;
        }

        /* renamed from: a */
        void m8422a(String str) {
            C3383f.this.f15940b.f15941a = str;
        }

        /* renamed from: b */
        void m8421b(String str) {
            C3383f.this.f15940b.f15942b = str;
        }

        /* renamed from: c */
        void m8420c(String str) {
            C3383f.this.f15940b.f15943c = str;
        }
    }

    /* renamed from: a */
    public static C3383f m8430a() {
        return f15939a;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x002a: MOVE  (r4 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:13:0x002a */
    /* renamed from: f */
    private String m8424f() {
        Throwable th;
        InputStream inputStream;
        Closeable closeable = null;
        try {
            try {
                inputStream = AbstractC3328ab.m8724j().getResources().getAssets().open("hianalytics_njjn");
                try {
                    String a = C3329ac.m8720a(inputStream);
                    C3329ac.m8723a((Closeable) inputStream);
                    return a;
                } catch (IOException unused) {
                    C3385g.m8413c("hmsSdk", "read pubKey error,the file is corrupted");
                    C3329ac.m8723a((Closeable) inputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                C3329ac.m8723a(closeable);
                throw th;
            }
        } catch (IOException unused2) {
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            C3329ac.m8723a(closeable);
            throw th;
        }
    }

    /* renamed from: b */
    public void m8428b() {
        long e = m8425e();
        if (e == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            String f = m8424f();
            if (TextUtils.isEmpty(f)) {
                C3385g.m8413c("hmsSdk", "get rsa pubkey config error");
                return;
            }
            String b = C3355az.m8605a().m8600b(C3355az.EnumC3357a.AES);
            String b2 = C3355az.m8605a().m8604a(C3355az.EnumC3357a.RSA).mo8584b(f, b);
            this.f15940b.m8422a(f);
            this.f15940b.m8423a(currentTimeMillis);
            this.f15940b.m8421b(b);
            this.f15940b.m8420c(b2);
            return;
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        if (currentTimeMillis2 - e > 43200000) {
            String str = this.f15940b.f15941a;
            String b3 = C3355az.m8605a().m8600b(C3355az.EnumC3357a.AES);
            String b4 = C3355az.m8605a().m8604a(C3355az.EnumC3357a.RSA).mo8584b(str, b3);
            this.f15940b.m8423a(currentTimeMillis2);
            this.f15940b.m8421b(b3);
            this.f15940b.m8420c(b4);
        }
    }

    /* renamed from: c */
    public String m8427c() {
        return this.f15940b.f15942b;
    }

    /* renamed from: d */
    public String m8426d() {
        return this.f15940b.f15943c;
    }

    /* renamed from: e */
    public long m8425e() {
        return this.f15940b.f15944d;
    }
}
