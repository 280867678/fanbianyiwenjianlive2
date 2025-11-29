package d.e.b.j.f;

import android.text.TextUtils;

/* compiled from: Config.java */
/* loaded from: classes.dex */
public class a {
    public static final String HTTP_BODY_END = "\r\n\r\n";
    public static final int HTTP_PORT = 80;
    public static final String HTTP_REQUEST_BEGIN = "GET ";
    public static final String HTTP_REQUEST_BEGIN2 = "HEAD ";
    public static final String HTTP_REQUEST_LINE1_END = " HTTP/";
    public static final String HTTP_RESPONSE_BEGIN = "HTTP/";
    public static final String LOCAL_IP_ADDRESS = "127.0.0.1";

    /* compiled from: Config.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f8148a;

        /* renamed from: b  reason: collision with root package name */
        public byte[] f8149b;

        /* renamed from: c  reason: collision with root package name */
        public long f8150c;

        /* renamed from: d  reason: collision with root package name */
        public long f8151d;

        /* renamed from: e  reason: collision with root package name */
        public long f8152e;

        /* renamed from: f  reason: collision with root package name */
        public int f8153f = 200;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            try {
                sb.append(new String(this.f8148a) + "\n");
                if (this.f8149b != null) {
                    sb.append("other is " + this.f8149b.length + "\n");
                } else {
                    sb.append("other is null\n");
                }
                sb.append("position:" + this.f8150c + "\n");
                sb.append("duration:" + this.f8151d + "\n");
                return sb.toString();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* compiled from: Config.java */
    /* renamed from: d.e.b.j.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0208a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f8144a;

        /* renamed from: b  reason: collision with root package name */
        public String f8145b;

        /* renamed from: c  reason: collision with root package name */
        public long f8146c;

        /* renamed from: d  reason: collision with root package name */
        public long f8147d;

        public void a() {
            if (!TextUtils.isEmpty(this.f8145b)) {
                this.f8144a = this.f8145b.startsWith(a.HTTP_REQUEST_BEGIN2);
            }
        }

        public void a(long j2) {
            if (!TextUtils.isEmpty(this.f8145b) && this.f8147d > 0) {
                this.f8145b = this.f8145b.replace("" + this.f8147d, "" + j2);
                this.f8147d = j2;
            }
        }
    }
}
