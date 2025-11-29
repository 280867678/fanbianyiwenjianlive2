package com.gg.ssp.video.a.a;

import android.util.Log;
import com.gg.ssp.video.a.a;
import com.gg.ssp.video.a.w;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileCache */
public class b implements a {
    public File a;
    private final a b;
    private RandomAccessFile c;

    public b(String str) {
        try {
            this.b = new l();
            this.a = new File(str);
            if (!this.a.exists() && str.endsWith(".dltmp")) {
                String substring = str.substring(0, str.length() - 6);
                Log.i("FileCache", "downloadFilePath: " + substring);
                this.a = new File(substring);
            }
            this.c = new RandomAccessFile(this.a, "rw");
        } catch (IOException e) {
            throw new w("Error using file " + this.a + " as disc cache", e);
        }
    }

    public b(File file, a aVar) {
        File file2;
        if (aVar != null) {
            try {
                this.b = aVar;
                d.a(file.getParentFile());
                boolean exists = file.exists();
                if (exists) {
                    file2 = file;
                } else {
                    File parentFile = file.getParentFile();
                    file2 = new File(parentFile, file.getName() + ".download");
                }
                this.a = file2;
                this.c = new RandomAccessFile(this.a, exists ? "r" : "rw");
            } catch (IOException e) {
                throw new w("Error using file " + file + " as disc cache", e);
            }
        } else {
            throw new NullPointerException();
        }
    }

    @Override // com.gg.ssp.video.a.a
    public synchronized long a() {
        try {
        } catch (IOException e) {
            throw new w("Error reading length of file " + this.a, e);
        }
        return (long) ((int) this.c.length());
    }

    @Override // com.gg.ssp.video.a.a
    public synchronized int a(byte[] bArr, long j, int i) {
        try {
            this.c.seek(j);
        } catch (IOException e) {
            throw new w(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(a()), Integer.valueOf(bArr.length)), e);
        }
        return this.c.read(bArr, 0, i);
    }

    @Override // com.gg.ssp.video.a.a
    public synchronized void a(byte[] bArr, int i) {
        try {
            if (!d()) {
                this.c.seek(a());
                this.c.write(bArr, 0, i);
            } else {
                throw new w("Error append cache: cache file " + this.a + " is completed!");
            }
        } catch (IOException e) {
            throw new w(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i), this.c, Integer.valueOf(bArr.length)), e);
        }
    }

    @Override // com.gg.ssp.video.a.a
    public synchronized void b() {
        try {
            this.c.close();
            this.b.a(this.a);
        } catch (IOException e) {
            throw new w("Error closing file " + this.a, e);
        }
    }

    @Override // com.gg.ssp.video.a.a
    public synchronized void c() {
        String str;
        if (!d()) {
            b();
            if (this.a.getName().endsWith(".dltmp")) {
                str = this.a.getName().substring(0, this.a.getName().length() - 6);
            } else {
                str = this.a.getName().substring(0, this.a.getName().length() - 9);
            }
            File file = new File(this.a.getParentFile(), str);
            if (this.a.renameTo(file)) {
                this.a = file;
                try {
                    this.c = new RandomAccessFile(this.a, "r");
                    this.b.a(this.a);
                } catch (IOException e) {
                    throw new w("Error opening " + this.a + " as disc cache", e);
                }
            } else {
                throw new w("Error renaming file " + this.a + " to " + file + " for completion!");
            }
        }
    }

    @Override // com.gg.ssp.video.a.a
    public synchronized boolean d() {
        return !a(this.a);
    }

    private boolean a(File file) {
        return file.getName().endsWith(".download") || file.getName().endsWith(".dltmp");
    }
}
