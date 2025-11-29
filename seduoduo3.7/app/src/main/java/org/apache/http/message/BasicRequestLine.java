package org.apache.http.message;

import java.io.Serializable;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public class BasicRequestLine implements RequestLine, Cloneable, Serializable {

    /* renamed from: a */
    public final ProtocolVersion f44107a;

    /* renamed from: b */
    public final String f44108b;

    /* renamed from: c */
    public final String f44109c;

    public BasicRequestLine(String str, String str2, ProtocolVersion protocolVersion) {
        Args.m475a(str, "Method");
        this.f44108b = str;
        Args.m475a(str2, "URI");
        this.f44109c = str2;
        Args.m475a(protocolVersion, "Version");
        this.f44107a = protocolVersion;
    }

    @Override // org.apache.http.RequestLine
    /* renamed from: c */
    public ProtocolVersion mo681c() {
        return this.f44107a;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.RequestLine
    public String getMethod() {
        return this.f44108b;
    }

    @Override // org.apache.http.RequestLine
    public String getUri() {
        return this.f44109c;
    }

    public String toString() {
        return BasicLineFormatter.f44097b.mo651a((CharArrayBuffer) null, this).toString();
    }
}
