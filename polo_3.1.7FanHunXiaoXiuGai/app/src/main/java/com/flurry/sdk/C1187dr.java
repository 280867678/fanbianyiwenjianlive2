package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.flurry.sdk.dr */
/* loaded from: classes.dex */
public final class C1187dr<T> implements AbstractC1190ds<List<T>> {

    /* renamed from: a */
    public AbstractC1190ds<T> f2742a;

    public C1187dr(AbstractC1190ds<T> dsVar) {
        this.f2742a = dsVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final /* synthetic */ void mo19524a(OutputStream outputStream, Object obj) throws IOException {
        List list = (List) obj;
        if (outputStream != null) {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.dr.1
                @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            int size = list != null ? list.size() : 0;
            dataOutputStream.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f2742a.mo19524a(outputStream, list.get(i));
            }
            dataOutputStream.flush();
        }
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final /* synthetic */ Object mo19525a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        int readInt = new DataInputStream(inputStream) { // from class: com.flurry.sdk.dr.2
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            T a = this.f2742a.mo19525a(inputStream);
            if (a != null) {
                arrayList.add(a);
            } else {
                throw new IOException("Missing record.");
            }
        }
        return arrayList;
    }
}
