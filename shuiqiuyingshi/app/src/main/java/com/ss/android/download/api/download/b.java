package com.ss.android.a;

import com.kuaishou.weapon.p0.C0171;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* compiled from: FileRandomAccess.java */
/* loaded from: classes6.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final RandomAccessFile f4113a;

    public a(File file) throws FileNotFoundException {
        this.f4113a = new RandomAccessFile(file, C0171.f413);
    }

    @Override // com.ss.android.a.b
    public long a() throws IOException {
        return this.f4113a.length();
    }

    @Override // com.ss.android.a.b
    public int a(byte[] bArr, int i, int i2) throws IOException {
        return this.f4113a.read(bArr, i, i2);
    }

    @Override // com.ss.android.a.b
    public void a(long j, long j2) throws IOException {
        this.f4113a.seek(j);
    }

    @Override // com.ss.android.a.b
    public void b() throws IOException {
        this.f4113a.close();
    }
}
