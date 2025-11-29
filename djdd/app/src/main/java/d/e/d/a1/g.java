package d.e.d.a1;

import com.duoduo.data.model.r;

/* compiled from: RequstResult.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8251a = "RequestResult";

    /* compiled from: RequstResult.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8252a;

        /* renamed from: b  reason: collision with root package name */
        public String f8253b;

        public a() {
            this.f8252a = "";
            this.f8253b = "";
        }

        public String a() {
            return this.f8252a;
        }

        public String b() {
            return this.f8253b;
        }

        public boolean c() {
            return this.f8252a.equals("0000") || this.f8252a.equals("000000") || this.f8252a.equals("0");
        }

        public String toString() {
            return "code:" + this.f8252a + ", msg:" + this.f8253b;
        }

        public void a(String str) {
            this.f8252a = str;
        }

        public void b(String str) {
            this.f8253b = str;
        }

        public a(String str, String str2) {
            this.f8252a = str;
            this.f8253b = str2;
        }
    }

    /* compiled from: RequstResult.java */
    /* loaded from: classes.dex */
    public static class b extends a {

        /* renamed from: c  reason: collision with root package name */
        public a f8254c;

        /* renamed from: d  reason: collision with root package name */
        public a f8255d;

        public boolean d() {
            a aVar = this.f8254c;
            return aVar != null && aVar.c();
        }

        public boolean e() {
            a aVar = this.f8255d;
            return aVar != null && aVar.c();
        }
    }

    /* compiled from: RequstResult.java */
    /* loaded from: classes.dex */
    public static class c extends a {

        /* renamed from: c  reason: collision with root package name */
        public r f8256c;

        public r d() {
            return this.f8256c;
        }
    }
}
