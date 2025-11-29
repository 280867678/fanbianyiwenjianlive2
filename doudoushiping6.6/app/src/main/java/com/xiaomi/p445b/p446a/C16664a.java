package com.xiaomi.p445b.p446a;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.C16804aw;

/* renamed from: com.xiaomi.b.a.a */
/* loaded from: classes3.dex */
public class C16664a {

    /* renamed from: a */
    public static final boolean f52383a = true;

    /* renamed from: b */
    public static final boolean f52384b = false;

    /* renamed from: c */
    public static final boolean f52385c = false;

    /* renamed from: d */
    public static final long f52386d = 1048576;

    /* renamed from: e */
    public static final long f52387e = 86400;

    /* renamed from: f */
    public static final long f52388f = 86400;

    /* renamed from: g */
    private String f52389g;

    /* renamed from: h */
    private boolean f52390h;

    /* renamed from: i */
    private boolean f52391i;

    /* renamed from: j */
    private boolean f52392j;

    /* renamed from: k */
    private long f52393k;

    /* renamed from: l */
    private long f52394l;

    /* renamed from: m */
    private long f52395m;

    /* renamed from: com.xiaomi.b.a.a$a */
    /* loaded from: classes3.dex */
    public static class C16665a {

        /* renamed from: a */
        private int f52396a = -1;

        /* renamed from: b */
        private int f52397b = -1;

        /* renamed from: c */
        private int f52398c = -1;

        /* renamed from: d */
        private String f52399d = null;

        /* renamed from: e */
        private long f52400e = -1;

        /* renamed from: f */
        private long f52401f = -1;

        /* renamed from: g */
        private long f52402g = -1;

        /* renamed from: a */
        public C16665a m22001a(long j) {
            this.f52400e = j;
            return this;
        }

        /* renamed from: a */
        public C16665a m21998a(String str) {
            this.f52399d = str;
            return this;
        }

        /* renamed from: a */
        public C16665a m21997a(boolean z) {
            this.f52396a = z ? 1 : 0;
            return this;
        }

        /* renamed from: a */
        public C16664a m22000a(Context context) {
            return new C16664a(context, this);
        }

        /* renamed from: b */
        public C16665a m21996b(long j) {
            this.f52401f = j;
            return this;
        }

        /* renamed from: b */
        public C16665a m21994b(boolean z) {
            this.f52397b = z ? 1 : 0;
            return this;
        }

        /* renamed from: c */
        public C16665a m21993c(long j) {
            this.f52402g = j;
            return this;
        }

        /* renamed from: c */
        public C16665a m21991c(boolean z) {
            this.f52398c = z ? 1 : 0;
            return this;
        }
    }

    private C16664a() {
        this.f52390h = true;
        this.f52391i = false;
        this.f52392j = false;
        this.f52393k = 1048576L;
        this.f52394l = 86400L;
        this.f52395m = 86400L;
    }

    private C16664a(Context context, C16665a aVar) {
        this.f52390h = true;
        this.f52391i = false;
        this.f52392j = false;
        long j = 1048576;
        this.f52393k = 1048576L;
        this.f52394l = 86400L;
        this.f52395m = 86400L;
        if (aVar.f52396a == 0) {
            this.f52390h = false;
        } else {
            int unused = aVar.f52396a;
            this.f52390h = true;
        }
        this.f52389g = !TextUtils.isEmpty(aVar.f52399d) ? aVar.f52399d : C16804aw.m21337a(context);
        this.f52393k = aVar.f52400e > -1 ? aVar.f52400e : j;
        if (aVar.f52401f > -1) {
            this.f52394l = aVar.f52401f;
        } else {
            this.f52394l = 86400L;
        }
        if (aVar.f52402g > -1) {
            this.f52395m = aVar.f52402g;
        } else {
            this.f52395m = 86400L;
        }
        if (aVar.f52397b != 0 && aVar.f52397b == 1) {
            this.f52391i = true;
        } else {
            this.f52391i = false;
        }
        if (aVar.f52398c != 0 && aVar.f52398c == 1) {
            this.f52392j = true;
        } else {
            this.f52392j = false;
        }
    }

    /* renamed from: a */
    public static C16665a m22009a() {
        return new C16665a();
    }

    /* renamed from: a */
    public static C16664a m22008a(Context context) {
        return m22009a().m21997a(true).m21998a(C16804aw.m21337a(context)).m22001a(1048576L).m21994b(false).m21996b(86400L).m21991c(false).m21993c(86400L).m22000a(context);
    }

    /* renamed from: b */
    public boolean m22007b() {
        return this.f52390h;
    }

    /* renamed from: c */
    public boolean m22006c() {
        return this.f52391i;
    }

    /* renamed from: d */
    public boolean m22005d() {
        return this.f52392j;
    }

    /* renamed from: e */
    public long m22004e() {
        return this.f52393k;
    }

    /* renamed from: f */
    public long m22003f() {
        return this.f52394l;
    }

    /* renamed from: g */
    public long m22002g() {
        return this.f52395m;
    }

    public String toString() {
        return "Config{mEventEncrypted=" + this.f52390h + ", mAESKey='" + this.f52389g + "', mMaxFileLength=" + this.f52393k + ", mEventUploadSwitchOpen=" + this.f52391i + ", mPerfUploadSwitchOpen=" + this.f52392j + ", mEventUploadFrequency=" + this.f52394l + ", mPerfUploadFrequency=" + this.f52395m + '}';
    }
}
