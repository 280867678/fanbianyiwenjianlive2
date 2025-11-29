package com.flurry.sdk;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class dr<T> implements ds<List<T>> {

    /* renamed from: a  reason: collision with root package name */
    public ds<T> f1941a;

    public dr(ds<T> dsVar) {
        this.f1941a = dsVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flurry.sdk.ds
    public final /* synthetic */ void a(OutputStream outputStream, Object obj) throws IOException {
        List list = (List) obj;
        if (outputStream != null) {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream) { // from class: com.flurry.sdk.dr.1
                @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                }
            };
            int size = list != null ? list.size() : 0;
            dataOutputStream.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                this.f1941a.a(outputStream, list.get(i2));
            }
            dataOutputStream.flush();
        }
    }

    @Override // com.flurry.sdk.ds
    public final /* synthetic */ Object a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        int readInt = new DataInputStream(inputStream) { // from class: com.flurry.sdk.dr.2
            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            T a2 = this.f1941a.a(inputStream);
            if (a2 != null) {
                arrayList.add(a2);
            } else {
                throw new IOException("Missing record.");
            }
        }
        return arrayList;
    }
}
