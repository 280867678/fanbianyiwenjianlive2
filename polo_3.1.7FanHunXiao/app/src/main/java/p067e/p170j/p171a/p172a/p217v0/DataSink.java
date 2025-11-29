package p067e.p170j.p171a.p172a.p217v0;

import java.io.IOException;

/* renamed from: e.j.a.a.v0.h */
/* loaded from: classes.dex */
public interface DataSink {

    /* compiled from: DataSink.java */
    /* renamed from: e.j.a.a.v0.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC4624a {
        /* renamed from: a */
        DataSink mo6466a();
    }

    /* renamed from: a */
    void mo6467a(DataSpec lVar) throws IOException;

    void close() throws IOException;

    void write(byte[] bArr, int i, int i2) throws IOException;
}
