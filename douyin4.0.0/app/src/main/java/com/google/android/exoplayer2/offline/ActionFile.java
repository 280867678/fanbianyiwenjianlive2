package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.C2857b;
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
    static final int f17646a = 0;

    /* renamed from: b */
    private final C2857b f17647b;

    /* renamed from: c */
    private final File f17648c;

    public ActionFile(File file) {
        this.f17648c = file;
        this.f17647b = new C2857b(file);
    }

    /* renamed from: a */
    public DownloadAction[] m24916a(DownloadAction.AbstractC2618a... aVarArr) throws IOException {
        if (!this.f17648c.exists()) {
            return new DownloadAction[0];
        }
        InputStream inputStream = null;
        try {
            DataInputStream dataInputStream = new DataInputStream(this.f17647b.m22889c());
            int readInt = dataInputStream.readInt();
            if (readInt <= 0) {
                int readInt2 = dataInputStream.readInt();
                DownloadAction[] bVarArr = new DownloadAction[readInt2];
                for (int i = 0; i < readInt2; i++) {
                    bVarArr[i] = DownloadAction.m24912a(aVarArr, dataInputStream);
                }
                return bVarArr;
            }
            throw new IOException("Unsupported action file version: " + readInt);
        } finally {
            C2855ab.m22958a(inputStream);
        }
    }

    /* renamed from: a */
    public void m24915a(DownloadAction... bVarArr) throws IOException {
        Throwable th;
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(this.f17647b.m22890b());
            try {
                dataOutputStream.writeInt(0);
                dataOutputStream.writeInt(bVarArr.length);
                for (DownloadAction bVar : bVarArr) {
                    DownloadAction.m24913a(bVar, dataOutputStream);
                }
                this.f17647b.m22891a(dataOutputStream);
                C2855ab.m22958a((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
                C2855ab.m22958a(dataOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataOutputStream = null;
        }
    }
}
