package com.huawei.hms.update.p347a;

import com.huawei.hms.p331i.C3416f;
import com.huawei.hms.support.p344d.HMSLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* renamed from: com.huawei.hms.update.a.b */
/* loaded from: classes.dex */
public class RandomFileOutputStream extends OutputStream {

    /* renamed from: a */
    private RandomAccessFile f16308a;

    public RandomFileOutputStream(File file, int i) {
        try {
            this.f16308a = new RandomAccessFile(file, "rwd");
            this.f16308a.setLength(i);
        } catch (FileNotFoundException unused) {
            HMSLog.m7975d("RandomFileOutputStream", "create  file stream failed");
        } catch (IOException unused2) {
            C3416f.m8271a(this.f16308a);
            HMSLog.m7975d("RandomFileOutputStream", "create  file stream failed");
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f16308a.close();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f16308a.write(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    /* renamed from: a */
    public void m7948a(long j) throws IOException {
        this.f16308a.seek(j);
    }
}
