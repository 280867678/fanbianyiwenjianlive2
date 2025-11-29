package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TCompactProtocol;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.r */
/* loaded from: classes.dex */
public class TSerializer {

    /* renamed from: a */
    private final ByteArrayOutputStream f4455a;

    /* renamed from: b */
    private final TIOStreamTransport f4456b;

    /* renamed from: c */
    private TProtocol f4457c;

    public TSerializer() {
        this(new TCompactProtocol.C0690a());
    }

    /* renamed from: a */
    public byte[] m10532a(TBase iVar) {
        this.f4455a.reset();
        iVar.write(this.f4457c);
        return this.f4455a.toByteArray();
    }

    /* renamed from: b */
    public String m10530b(TBase iVar) {
        return new String(m10532a(iVar));
    }

    public TSerializer(TProtocolFactory ajVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f4455a = byteArrayOutputStream;
        TIOStreamTransport atVar = new TIOStreamTransport(byteArrayOutputStream);
        this.f4456b = atVar;
        this.f4457c = ajVar.mo10697a(atVar);
    }

    /* renamed from: a */
    public String m10531a(TBase iVar, String str) {
        try {
            return new String(m10532a(iVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new TException(outline.m3662D("JVM DOES NOT SUPPORT ENCODING: ", str));
        }
    }
}
