package org.eclipse.jetty.client;

import com.xiaomi.mipush.sdk.C16737c;
import java.net.InetSocketAddress;

/* renamed from: org.eclipse.jetty.client.b */
/* loaded from: classes.dex */
public class C20487b {

    /* renamed from: a */
    private final String f63075a;

    /* renamed from: b */
    private final int f63076b;

    /* renamed from: a */
    public static C20487b m5977a(String str) {
        int indexOf = str.indexOf(58);
        int i = 0;
        if (indexOf >= 0) {
            String substring = str.substring(0, indexOf);
            i = Integer.parseInt(str.substring(indexOf + 1));
            str = substring;
        }
        return new C20487b(str, i);
    }

    public C20487b(String str, int i) {
        if (str != null) {
            this.f63075a = str.trim();
            this.f63076b = i;
            return;
        }
        throw new IllegalArgumentException("Host is null");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C20487b bVar = (C20487b) obj;
        return this.f63075a.equals(bVar.f63075a) && this.f63076b == bVar.f63076b;
    }

    public int hashCode() {
        return (this.f63075a.hashCode() * 31) + this.f63076b;
    }

    /* renamed from: a */
    public String m5978a() {
        return this.f63075a;
    }

    /* renamed from: b */
    public int m5976b() {
        return this.f63076b;
    }

    /* renamed from: c */
    public InetSocketAddress m5975c() {
        return new InetSocketAddress(m5978a(), m5976b());
    }

    public String toString() {
        return this.f63075a + C16737c.f52579I + this.f63076b;
    }
}
