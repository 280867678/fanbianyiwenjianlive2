package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.b;
import com.google.android.exoplayer2.util.b;
import com.google.android.exoplayer2.util.b0;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ActionFile.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: c  reason: collision with root package name */
    static final int f5005c = 0;

    /* renamed from: a  reason: collision with root package name */
    private final b f5006a;

    /* renamed from: b  reason: collision with root package name */
    private final File f5007b;

    public a(File file) {
        this.f5007b = file;
        this.f5006a = new b(file);
    }

    public b[] a(b.a... aVarArr) throws IOException {
        if (!this.f5007b.exists()) {
            return new b[0];
        }
        InputStream inputStream = null;
        try {
            DataInputStream dataInputStream = new DataInputStream(this.f5006a.b());
            int readInt = dataInputStream.readInt();
            if (readInt <= 0) {
                int readInt2 = dataInputStream.readInt();
                b[] bVarArr = new b[readInt2];
                for (int i = 0; i < readInt2; i++) {
                    bVarArr[i] = b.a(aVarArr, dataInputStream);
                }
                return bVarArr;
            }
            throw new IOException("Unsupported action file version: " + readInt);
        } finally {
            b0.a(inputStream);
        }
    }

    public void a(b... bVarArr) throws IOException {
        Throwable th;
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(this.f5006a.c());
            try {
                dataOutputStream.writeInt(0);
                dataOutputStream.writeInt(bVarArr.length);
                for (b bVar : bVarArr) {
                    b.a(bVar, dataOutputStream);
                }
                this.f5006a.a(dataOutputStream);
                b0.a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
                b0.a(dataOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }
}
