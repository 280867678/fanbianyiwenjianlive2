package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.C2495b;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.offline.a */
/* loaded from: classes.dex */
public final class ActionFile {

    /* renamed from: a */
    static final int f15620a = 0;

    /* renamed from: b */
    private final C2495b f15621b;

    /* renamed from: c */
    private final File f15622c;

    public ActionFile(File file) {
        this.f15622c = file;
        this.f15621b = new C2495b(file);
    }

    /* renamed from: a */
    public DownloadAction[] m22331a(DownloadAction.AbstractC2256a... aVarArr) throws IOException {
        if (!this.f15622c.exists()) {
            return new DownloadAction[0];
        }
        InputStream inputStream = null;
        try {
            DataInputStream dataInputStream = new DataInputStream(this.f15621b.m20304c());
            int readInt = dataInputStream.readInt();
            if (readInt <= 0) {
                int readInt2 = dataInputStream.readInt();
                DownloadAction[] bVarArr = new DownloadAction[readInt2];
                for (int i = 0; i < readInt2; i++) {
                    bVarArr[i] = DownloadAction.m22327a(aVarArr, dataInputStream);
                }
                return bVarArr;
            }
            throw new IOException("Unsupported action file version: " + readInt);
        } finally {
            C2493ab.m20373a(inputStream);
        }
    }

    /* renamed from: a */
    public void m22330a(DownloadAction... bVarArr) throws IOException {
        Throwable th;
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(this.f15621b.m20305b());
            try {
                dataOutputStream.writeInt(0);
                dataOutputStream.writeInt(bVarArr.length);
                for (DownloadAction bVar : bVarArr) {
                    DownloadAction.m22328a(bVar, dataOutputStream);
                }
                this.f15621b.m20306a(dataOutputStream);
                C2493ab.m20373a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
                C2493ab.m20373a(dataOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }
}
