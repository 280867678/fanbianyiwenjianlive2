package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.ProtocolVersion;
import org.apache.http.StatusLine;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicStatusLine implements StatusLine, Cloneable, Serializable {

    /* renamed from: a */
    public final ProtocolVersion f44110a;

    /* renamed from: b */
    public final int f44111b;

    /* renamed from: c */
    public final String f44112c;

    public BasicStatusLine(ProtocolVersion protocolVersion, int i, String str) {
        Args.m475a(protocolVersion, "Version");
        this.f44110a = protocolVersion;
        Args.m478a(i, "Status code");
        this.f44111b = i;
        this.f44112c = str;
    }

    @Override // org.apache.http.StatusLine
    /* renamed from: c */
    public ProtocolVersion mo680c() {
        return this.f44110a;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.StatusLine
    /* renamed from: d */
    public int mo679d() {
        return this.f44111b;
    }

    @Override // org.apache.http.StatusLine
    /* renamed from: e */
    public String mo678e() {
        return this.f44112c;
    }

    public String toString() {
        return BasicLineFormatter.f44097b.mo650a((CharArrayBuffer) null, this).toString();
    }
}
