package com.google.android.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.t;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: CachedContentIndex.java */
/* loaded from: classes.dex */
class g {
    public static final String i = "cached_content_index.exi";
    private static final int j = 2;
    private static final int k = 1;

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, f> f5545a;

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<String> f5546b;

    /* renamed from: c  reason: collision with root package name */
    private final b f5547c;

    /* renamed from: d  reason: collision with root package name */
    private final Cipher f5548d;
    private final SecretKeySpec e;
    private final boolean f;
    private boolean g;
    private t h;

    public g(File file) {
        this(file, null);
    }

    private f f(String str) {
        f fVar = new f(a(this.f5546b), str);
        a(fVar);
        this.g = true;
        return fVar;
    }

    private boolean g() {
        DataInputStream dataInputStream;
        Throwable th;
        Throwable e;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f5547c.b());
            dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f5548d == null) {
                            b0.a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f5548d.init(2, this.e, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f5548d));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f) {
                        this.g = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i2 = 0;
                    for (int i3 = 0; i3 < readInt2; i3++) {
                        f a2 = f.a(readInt, dataInputStream);
                        a(a2);
                        i2 += a2.a(readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i2 || !z) {
                        b0.a((Closeable) dataInputStream);
                        return false;
                    }
                    b0.a((Closeable) dataInputStream);
                    return true;
                }
                b0.a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused) {
                if (dataInputStream != null) {
                    b0.a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                    b0.a((Closeable) dataInputStream);
                }
                throw th;
            }
        } catch (IOException unused2) {
            dataInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
        }
    }

    private void h() throws Cache.CacheException {
        Throwable th;
        IOException e;
        Throwable e2;
        try {
            try {
                OutputStream c2 = this.f5547c.c();
                if (this.h == null) {
                    this.h = new t(c2);
                } else {
                    this.h.a(c2);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.h);
                try {
                    dataOutputStream.writeInt(2);
                    int i2 = 0;
                    dataOutputStream.writeInt(this.f ? 1 : 0);
                    if (this.f) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.f5548d.init(1, this.e, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.h, this.f5548d));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new IllegalStateException(e2);
                        } catch (InvalidKeyException e4) {
                            e2 = e4;
                            throw new IllegalStateException(e2);
                        }
                    }
                    dataOutputStream.writeInt(this.f5545a.size());
                    for (f fVar : this.f5545a.values()) {
                        fVar.a(dataOutputStream);
                        i2 += fVar.a(2);
                    }
                    dataOutputStream.writeInt(i2);
                    this.f5547c.a(dataOutputStream);
                    b0.a((Closeable) null);
                } catch (IOException e5) {
                    e = e5;
                    throw new Cache.CacheException(e);
                }
            } catch (Throwable th2) {
                th = th2;
                b0.a((Closeable) null);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            b0.a((Closeable) null);
            throw th;
        }
    }

    public Collection<f> a() {
        return this.f5545a.values();
    }

    public f b(String str) {
        return this.f5545a.get(str);
    }

    public void c() {
        a.b(!this.g);
        if (!g()) {
            this.f5547c.a();
            this.f5545a.clear();
            this.f5546b.clear();
        }
    }

    public f d(String str) {
        f fVar = this.f5545a.get(str);
        return fVar == null ? f(str) : fVar;
    }

    public void e() throws Cache.CacheException {
        if (this.g) {
            h();
            this.g = false;
        }
    }

    public g(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    public int a(String str) {
        return d(str).f5541a;
    }

    public Set<String> b() {
        return this.f5545a.keySet();
    }

    public g(File file, byte[] bArr, boolean z) {
        this.f = z;
        boolean z2 = true;
        if (bArr != null) {
            a.a(bArr.length != 16 ? false : z2);
            try {
                this.f5548d = f();
                this.e = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            a.b(!z);
            this.f5548d = null;
            this.e = null;
        }
        this.f5545a = new HashMap<>();
        this.f5546b = new SparseArray<>();
        this.f5547c = new b(new File(file, i));
    }

    public String a(int i2) {
        return this.f5546b.get(i2);
    }

    public void d() {
        String[] strArr = new String[this.f5545a.size()];
        this.f5545a.keySet().toArray(strArr);
        for (String str : strArr) {
            e(str);
        }
    }

    public void a(String str, k kVar) {
        if (d(str).a(kVar)) {
            this.g = true;
        }
    }

    public void e(String str) {
        f fVar = this.f5545a.get(str);
        if (fVar != null && fVar.c() && !fVar.d()) {
            this.f5545a.remove(str);
            this.f5546b.remove(fVar.f5541a);
            this.g = true;
        }
    }

    private static Cipher f() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (b0.f5637a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public i c(String str) {
        f b2 = b(str);
        return b2 != null ? b2.a() : l.f5555d;
    }

    private void a(f fVar) {
        this.f5545a.put(fVar.f5542b, fVar);
        this.f5546b.put(fVar.f5541a, fVar.f5542b);
    }

    public static int a(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            keyAt = 0;
            while (keyAt < size && keyAt == sparseArray.keyAt(keyAt)) {
                keyAt++;
            }
        }
        return keyAt;
    }
}
