package com.google.android.exoplayer2.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.ib */
/* loaded from: classes6.dex */
public final class C1494ib<T> implements AbstractC1529jb<List<T>> {
    public AbstractC1529jb<T> OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.ib$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends DataOutputStream {
        public OooO00o(C1494ib ibVar, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.ib$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends DataInputStream {
        public OooO0O0(C1494ib ibVar, InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public C1494ib(AbstractC1529jb<T> jbVar) {
        this.OooO00o = jbVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final /* synthetic */ Object OooO00o(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        int readInt = new OooO0O0(this, inputStream).readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            T OooO00o2 = this.OooO00o.OooO00o(inputStream);
            if (OooO00o2 != null) {
                arrayList.add(OooO00o2);
            } else {
                throw new IOException("Missing record.");
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final /* synthetic */ void OooO0O0(OutputStream outputStream, Object obj) throws IOException {
        List list = (List) obj;
        if (outputStream != null) {
            OooO00o oooO00o = new OooO00o(this, outputStream);
            int size = list != null ? list.size() : 0;
            oooO00o.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.OooO00o.OooO0O0(outputStream, list.get(i));
            }
            oooO00o.flush();
        }
    }
}
