package d.c.b.a.g;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: ICache.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: ICache.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f7480a;

        /* renamed from: b  reason: collision with root package name */
        public byte[] f7481b;

        /* renamed from: c  reason: collision with root package name */
        public String f7482c;

        /* renamed from: d  reason: collision with root package name */
        public long f7483d;

        /* renamed from: e  reason: collision with root package name */
        public long f7484e;

        /* renamed from: f  reason: collision with root package name */
        public long f7485f;

        /* renamed from: g  reason: collision with root package name */
        public long f7486g;

        /* renamed from: h  reason: collision with root package name */
        public Map<String, String> f7487h = Collections.emptyMap();

        /* renamed from: i  reason: collision with root package name */
        public List<d.c.b.a.e.a> f7488i;

        public boolean a() {
            return this.f7485f < System.currentTimeMillis();
        }

        public boolean b() {
            return this.f7486g < System.currentTimeMillis();
        }
    }

    a a(String str);

    void a();

    void a(String str, a aVar);
}
