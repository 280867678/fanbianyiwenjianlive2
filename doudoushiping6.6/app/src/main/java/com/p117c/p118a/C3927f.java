package com.p117c.p118a;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.C7441d;
import com.googlecode.mp4parser.C7482g;
import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.googlecode.mp4parser.p254f.AbstractC7475j;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.C3820ah;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.channels.WritableByteChannel;
import org.eclipse.jetty.util.C20975u;

@AbstractC7232a
/* renamed from: com.c.a.f */
/* loaded from: classes2.dex */
public class C3927f extends C7441d implements Closeable {

    /* renamed from: a */
    private static AbstractC7475j f11584a = AbstractC7475j.m45117a(C3927f.class);

    public C3927f(String str) throws IOException {
        this(new C7482g(new File(str)));
    }

    public C3927f(AbstractC7461e eVar) throws IOException {
        this(eVar, new C3932k(new String[0]));
    }

    public C3927f(AbstractC7461e eVar, AbstractC3924c cVar) throws IOException {
        mo45224a(eVar, eVar.mo45082a(), cVar);
    }

    /* renamed from: a */
    public static byte[] m57287a(String str) {
        byte[] bArr = new byte[4];
        if (str != null) {
            for (int i = 0; i < Math.min(4, str.length()); i++) {
                bArr[i] = (byte) str.charAt(i);
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m57285a(byte[] bArr) {
        byte[] bArr2 = {0, 0, 0, 0};
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, 4));
        }
        try {
            return new String(bArr2, C20975u.f65395d);
        } catch (UnsupportedEncodingException e) {
            throw new Error("Required character encoding is missing", e);
        }
    }

    /* renamed from: a */
    public long m57288a() {
        return m45219u();
    }

    /* renamed from: b */
    public C3820ah m57284b() {
        for (AbstractC3879d dVar : mo45220c()) {
            if (dVar instanceof C3820ah) {
                return (C3820ah) dVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m57286a(WritableByteChannel writableByteChannel) throws IOException {
        mo45221b(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.C7441d, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f24785s.close();
    }

    @Override // com.googlecode.mp4parser.C7441d
    public String toString() {
        return "model(" + this.f24785s.toString() + ")";
    }
}
