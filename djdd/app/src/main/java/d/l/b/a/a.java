package d.l.b.a;

import android.content.Context;
import android.text.TextUtils;
import d.l.c.g0;

/* loaded from: classes.dex */
public class a {
    public static final boolean DEFAULT_EVENT_ENCRYPTED = true;
    public static final long DEFAULT_EVENT_UPLOAD_FREQUENCY = 86400;
    public static final boolean DEFAULT_EVENT_UPLOAD_SWITCH_OPEN = false;
    public static final long DEFAULT_MAX_FILE_LENGTH = 1048576;
    public static final long DEFAULT_PERF_UPLOAD_FREQUENCY = 86400;
    public static final boolean DEFAULT_PERF_UPLOAD_SWITCH_OPEN = false;

    /* renamed from: a  reason: collision with root package name */
    private String f9988a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f9989b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9990c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9991d;

    /* renamed from: e  reason: collision with root package name */
    private long f9992e;

    /* renamed from: f  reason: collision with root package name */
    private long f9993f;

    /* renamed from: g  reason: collision with root package name */
    private long f9994g;

    /* renamed from: d.l.b.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0309a {

        /* renamed from: a  reason: collision with root package name */
        private int f9995a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f9996b = -1;

        /* renamed from: c  reason: collision with root package name */
        private int f9997c = -1;

        /* renamed from: d  reason: collision with root package name */
        private String f9998d = null;

        /* renamed from: e  reason: collision with root package name */
        private long f9999e = -1;

        /* renamed from: f  reason: collision with root package name */
        private long f10000f = -1;

        /* renamed from: g  reason: collision with root package name */
        private long f10001g = -1;

        public C0309a a(long j2) {
            this.f10000f = j2;
            return this;
        }

        public C0309a a(String str) {
            this.f9998d = str;
            return this;
        }

        public C0309a a(boolean z) {
            this.f9995a = z ? 1 : 0;
            return this;
        }

        public a a(Context context) {
            return new a(context, this);
        }

        public C0309a b(long j2) {
            this.f9999e = j2;
            return this;
        }

        public C0309a b(boolean z) {
            this.f9996b = z ? 1 : 0;
            return this;
        }

        public C0309a c(long j2) {
            this.f10001g = j2;
            return this;
        }

        public C0309a c(boolean z) {
            this.f9997c = z ? 1 : 0;
            return this;
        }
    }

    private a() {
        this.f9989b = true;
        this.f9990c = false;
        this.f9991d = false;
        this.f9992e = DEFAULT_MAX_FILE_LENGTH;
        this.f9993f = 86400L;
        this.f9994g = 86400L;
    }

    private a(Context context, C0309a aVar) {
        this.f9989b = true;
        this.f9990c = false;
        this.f9991d = false;
        long j2 = DEFAULT_MAX_FILE_LENGTH;
        this.f9992e = DEFAULT_MAX_FILE_LENGTH;
        this.f9993f = 86400L;
        this.f9994g = 86400L;
        if (aVar.f9995a == 0) {
            this.f9989b = false;
        } else {
            int unused = aVar.f9995a;
            this.f9989b = true;
        }
        this.f9988a = !TextUtils.isEmpty(aVar.f9998d) ? aVar.f9998d : g0.a(context);
        this.f9992e = aVar.f9999e > -1 ? aVar.f9999e : j2;
        if (aVar.f10000f > -1) {
            this.f9993f = aVar.f10000f;
        } else {
            this.f9993f = 86400L;
        }
        if (aVar.f10001g > -1) {
            this.f9994g = aVar.f10001g;
        } else {
            this.f9994g = 86400L;
        }
        if (aVar.f9996b != 0 && aVar.f9996b == 1) {
            this.f9990c = true;
        } else {
            this.f9990c = false;
        }
        if (aVar.f9997c != 0 && aVar.f9997c == 1) {
            this.f9991d = true;
        } else {
            this.f9991d = false;
        }
    }

    public static a a(Context context) {
        return g().a(true).a(g0.a(context)).b(DEFAULT_MAX_FILE_LENGTH).b(false).a(86400L).c(false).c(86400L).a(context);
    }

    public static C0309a g() {
        return new C0309a();
    }

    public long a() {
        return this.f9993f;
    }

    public long b() {
        return this.f9992e;
    }

    public long c() {
        return this.f9994g;
    }

    public boolean d() {
        return this.f9989b;
    }

    public boolean e() {
        return this.f9990c;
    }

    public boolean f() {
        return this.f9991d;
    }

    public String toString() {
        return "Config{mEventEncrypted=" + this.f9989b + ", mAESKey='" + this.f9988a + "', mMaxFileLength=" + this.f9992e + ", mEventUploadSwitchOpen=" + this.f9990c + ", mPerfUploadSwitchOpen=" + this.f9991d + ", mEventUploadFrequency=" + this.f9993f + ", mPerfUploadFrequency=" + this.f9994g + '}';
    }
}
