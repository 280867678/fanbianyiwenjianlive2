package com.xiaomi.p449b.p450a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.xiaomi.push.C6351bq;

/* renamed from: com.xiaomi.b.a.a */
/* loaded from: classes2.dex */
public class C6190a {

    /* renamed from: a */
    private String f23744a;

    /* renamed from: b */
    private boolean f23745b;

    /* renamed from: c */
    private boolean f23746c;

    /* renamed from: d */
    private boolean f23747d;

    /* renamed from: e */
    private long f23748e;

    /* renamed from: f */
    private long f23749f;

    /* renamed from: g */
    private long f23750g;

    /* renamed from: com.xiaomi.b.a.a$a */
    /* loaded from: classes2.dex */
    public static class C6191a {

        /* renamed from: a */
        private int f23751a = -1;

        /* renamed from: b */
        private int f23752b = -1;

        /* renamed from: c */
        private int f23753c = -1;

        /* renamed from: d */
        private String f23754d = null;

        /* renamed from: e */
        private long f23755e = -1;

        /* renamed from: f */
        private long f23756f = -1;

        /* renamed from: g */
        private long f23757g = -1;

        /* renamed from: a */
        public C6191a m3151a(long j) {
            this.f23755e = j;
            return this;
        }

        /* renamed from: a */
        public C6191a m3148a(String str) {
            this.f23754d = str;
            return this;
        }

        /* renamed from: a */
        public C6191a m3147a(boolean z) {
            this.f23751a = z ? 1 : 0;
            return this;
        }

        /* renamed from: a */
        public C6190a m3150a(Context context) {
            return new C6190a(context, this);
        }

        /* renamed from: b */
        public C6191a m3146b(long j) {
            this.f23756f = j;
            return this;
        }

        /* renamed from: b */
        public C6191a m3144b(boolean z) {
            this.f23752b = z ? 1 : 0;
            return this;
        }

        /* renamed from: c */
        public C6191a m3143c(long j) {
            this.f23757g = j;
            return this;
        }

        /* renamed from: c */
        public C6191a m3141c(boolean z) {
            this.f23753c = z ? 1 : 0;
            return this;
        }
    }

    private C6190a() {
        this.f23745b = true;
        this.f23746c = false;
        this.f23747d = false;
        this.f23748e = BaseConstants.MEGA;
        this.f23749f = 86400L;
        this.f23750g = 86400L;
    }

    private C6190a(Context context, C6191a aVar) {
        this.f23745b = true;
        this.f23746c = false;
        this.f23747d = false;
        long j = BaseConstants.MEGA;
        this.f23748e = BaseConstants.MEGA;
        this.f23749f = 86400L;
        this.f23750g = 86400L;
        if (aVar.f23751a == 0) {
            this.f23745b = false;
        } else {
            int unused = aVar.f23751a;
            this.f23745b = true;
        }
        this.f23744a = !TextUtils.isEmpty(aVar.f23754d) ? aVar.f23754d : C6351bq.m2504a(context);
        this.f23748e = aVar.f23755e > -1 ? aVar.f23755e : j;
        if (aVar.f23756f > -1) {
            this.f23749f = aVar.f23756f;
        } else {
            this.f23749f = 86400L;
        }
        if (aVar.f23757g > -1) {
            this.f23750g = aVar.f23757g;
        } else {
            this.f23750g = 86400L;
        }
        if (aVar.f23752b != 0 && aVar.f23752b == 1) {
            this.f23746c = true;
        } else {
            this.f23746c = false;
        }
        if (aVar.f23753c != 0 && aVar.f23753c == 1) {
            this.f23747d = true;
        } else {
            this.f23747d = false;
        }
    }

    /* renamed from: a */
    public static C6191a m3159a() {
        return new C6191a();
    }

    /* renamed from: a */
    public static C6190a m3158a(Context context) {
        return m3159a().m3147a(true).m3148a(C6351bq.m2504a(context)).m3151a(BaseConstants.MEGA).m3144b(false).m3146b(86400L).m3141c(false).m3143c(86400L).m3150a(context);
    }

    /* renamed from: b */
    public boolean m3157b() {
        return this.f23745b;
    }

    /* renamed from: c */
    public boolean m3156c() {
        return this.f23746c;
    }

    /* renamed from: d */
    public boolean m3155d() {
        return this.f23747d;
    }

    /* renamed from: e */
    public long m3154e() {
        return this.f23748e;
    }

    /* renamed from: f */
    public long m3153f() {
        return this.f23749f;
    }

    /* renamed from: g */
    public long m3152g() {
        return this.f23750g;
    }

    public String toString() {
        return "Config{mEventEncrypted=" + this.f23745b + ", mAESKey='" + this.f23744a + "', mMaxFileLength=" + this.f23748e + ", mEventUploadSwitchOpen=" + this.f23746c + ", mPerfUploadSwitchOpen=" + this.f23747d + ", mEventUploadFrequency=" + this.f23749f + ", mPerfUploadFrequency=" + this.f23750g + '}';
    }
}
