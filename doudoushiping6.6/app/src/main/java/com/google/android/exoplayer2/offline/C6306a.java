package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.AbstractC6307b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6815b;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.offline.a */
/* loaded from: classes4.dex */
public final class C6306a {

    /* renamed from: a */
    static final int f19707a = 0;

    /* renamed from: b */
    private final C6815b f19708b;

    /* renamed from: c */
    private final File f19709c;

    public C6306a(File file) {
        this.f19709c = file;
        this.f19708b = new C6815b(file);
    }

    /* renamed from: a */
    public AbstractC6307b[] m49817a(AbstractC6307b.AbstractC6308a... aVarArr) throws IOException {
        if (!this.f19709c.exists()) {
            return new AbstractC6307b[0];
        }
        InputStream inputStream = null;
        try {
            DataInputStream dataInputStream = new DataInputStream(this.f19708b.m47712c());
            int readInt = dataInputStream.readInt();
            if (readInt <= 0) {
                int readInt2 = dataInputStream.readInt();
                AbstractC6307b[] bVarArr = new AbstractC6307b[readInt2];
                for (int i = 0; i < readInt2; i++) {
                    bVarArr[i] = AbstractC6307b.m49813a(aVarArr, dataInputStream);
                }
                return bVarArr;
            }
            throw new IOException("Unsupported action file version: " + readInt);
        } finally {
            C6812ad.m47781a(inputStream);
        }
    }

    /* renamed from: a */
    public void m49816a(AbstractC6307b... bVarArr) throws IOException {
        Throwable th;
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(this.f19708b.m47713b());
            try {
                dataOutputStream.writeInt(0);
                dataOutputStream.writeInt(bVarArr.length);
                for (AbstractC6307b bVar : bVarArr) {
                    AbstractC6307b.m49814a(bVar, dataOutputStream);
                }
                this.f19708b.m47714a(dataOutputStream);
                C6812ad.m47781a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
                C6812ad.m47781a(dataOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }
}
