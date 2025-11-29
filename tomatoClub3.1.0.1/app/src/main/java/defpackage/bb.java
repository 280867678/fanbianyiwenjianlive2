package defpackage;

import java.lang.Exception;

/* compiled from: Decoder.java */
/* renamed from: bb  reason: default package */
/* loaded from: classes.dex */
public interface bb<I, O, E extends Exception> {
    O a() throws Exception;

    void a(I i) throws Exception;

    I b() throws Exception;

    void flush();

    void release();
}
