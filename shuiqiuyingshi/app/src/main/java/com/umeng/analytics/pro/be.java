package com.umeng.analytics.pro;

import com.umeng.analytics.pro.bo;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* compiled from: TSerializer.java */
/* loaded from: classes6.dex */
public class be {

    /* renamed from: a */
    private final ByteArrayOutputStream f4991a;

    /* renamed from: b */
    private final cg f4992b;
    private bu c;

    public be() {
        this(new bo.a());
    }

    public be(bw bwVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f4991a = byteArrayOutputStream;
        cg cgVar = new cg(byteArrayOutputStream);
        this.f4992b = cgVar;
        this.c = bwVar.a(cgVar);
    }

    public byte[] a(av avVar) throws bb {
        this.f4991a.reset();
        avVar.write(this.c);
        return this.f4991a.toByteArray();
    }

    public String a(av avVar, String str) throws bb {
        try {
            return new String(a(avVar), str);
        } catch (UnsupportedEncodingException unused) {
            throw new bb("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    public String b(av avVar) throws bb {
        return new String(a(avVar));
    }
}
