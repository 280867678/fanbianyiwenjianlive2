package org.apache.http;

import com.lody.virtual.p369os.VUserHandle;
import java.io.Serializable;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ProtocolVersion implements Serializable, Cloneable {

    /* renamed from: a */
    public final String f42568a;

    /* renamed from: b */
    public final int f42569b;

    /* renamed from: c */
    public final int f42570c;

    public ProtocolVersion(String str, int i, int i2) {
        Args.m475a(str, "Protocol name");
        this.f42568a = str;
        Args.m478a(i, "Protocol minor version");
        this.f42569b = i;
        Args.m478a(i2, "Protocol minor version");
        this.f42570c = i2;
    }

    /* renamed from: a */
    public ProtocolVersion mo2108a(int i, int i2) {
        return (i == this.f42569b && i2 == this.f42570c) ? this : new ProtocolVersion(this.f42568a, i, i2);
    }

    /* renamed from: b */
    public boolean m2106b(ProtocolVersion protocolVersion) {
        return protocolVersion != null && this.f42568a.equals(protocolVersion.f42568a);
    }

    /* renamed from: c */
    public final int m2105c() {
        return this.f42569b;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /* renamed from: d */
    public final int m2103d() {
        return this.f42570c;
    }

    /* renamed from: e */
    public final String m2102e() {
        return this.f42568a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProtocolVersion)) {
            return false;
        }
        ProtocolVersion protocolVersion = (ProtocolVersion) obj;
        return this.f42568a.equals(protocolVersion.f42568a) && this.f42569b == protocolVersion.f42569b && this.f42570c == protocolVersion.f42570c;
    }

    public final int hashCode() {
        return (this.f42568a.hashCode() ^ (this.f42569b * VUserHandle.PER_USER_RANGE)) ^ this.f42570c;
    }

    public String toString() {
        return this.f42568a + '/' + Integer.toString(this.f42569b) + '.' + Integer.toString(this.f42570c);
    }

    /* renamed from: c */
    public final boolean m2104c(ProtocolVersion protocolVersion) {
        return m2106b(protocolVersion) && m2107a(protocolVersion) <= 0;
    }

    /* renamed from: a */
    public int m2107a(ProtocolVersion protocolVersion) {
        Args.m475a(protocolVersion, "Protocol version");
        Args.m472a(this.f42568a.equals(protocolVersion.f42568a), "Versions for different protocols cannot be compared: %s %s", this, protocolVersion);
        int c = m2105c() - protocolVersion.m2105c();
        return c == 0 ? m2103d() - protocolVersion.m2103d() : c;
    }
}
