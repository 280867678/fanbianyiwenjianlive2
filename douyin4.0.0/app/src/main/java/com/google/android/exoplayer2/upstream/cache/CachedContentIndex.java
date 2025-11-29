package com.google.android.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.C2857b;
import com.google.android.exoplayer2.util.ReusableBufferedOutputStream;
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

/* renamed from: com.google.android.exoplayer2.upstream.cache.g */
/* loaded from: classes.dex */
class CachedContentIndex {

    /* renamed from: a */
    public static final String f20170a = "cached_content_index.exi";

    /* renamed from: b */
    private static final int f20171b = 2;

    /* renamed from: c */
    private static final int f20172c = 1;

    /* renamed from: d */
    private final HashMap<String, CachedContent> f20173d;

    /* renamed from: e */
    private final SparseArray<String> f20174e;

    /* renamed from: f */
    private final C2857b f20175f;

    /* renamed from: g */
    private final Cipher f20176g;

    /* renamed from: h */
    private final SecretKeySpec f20177h;

    /* renamed from: i */
    private final boolean f20178i;

    /* renamed from: j */
    private boolean f20179j;

    /* renamed from: k */
    private ReusableBufferedOutputStream f20180k;

    public CachedContentIndex(File file) {
        this(file, null);
    }

    public CachedContentIndex(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    public CachedContentIndex(File file, byte[] bArr, boolean z) {
        this.f20178i = z;
        boolean z2 = true;
        if (bArr != null) {
            Assertions.m22987a(bArr.length != 16 ? false : z2);
            try {
                this.f20176g = m23146h();
                this.f20177h = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            Assertions.m22985b(!z);
            this.f20176g = null;
            this.f20177h = null;
        }
        this.f20173d = new HashMap<>();
        this.f20174e = new SparseArray<>();
        this.f20175f = new C2857b(new File(file, f20170a));
    }

    /* renamed from: a */
    public void m23163a() {
        Assertions.m22985b(!this.f20179j);
        if (!m23149f()) {
            this.f20175f.m22892a();
            this.f20173d.clear();
            this.f20174e.clear();
        }
    }

    /* renamed from: b */
    public void m23157b() throws Cache.CacheException {
        if (this.f20179j) {
            m23147g();
            this.f20179j = false;
        }
    }

    /* renamed from: a */
    public CachedContent m23159a(String str) {
        CachedContent fVar = this.f20173d.get(str);
        return fVar == null ? m23148f(str) : fVar;
    }

    /* renamed from: b */
    public CachedContent m23156b(String str) {
        return this.f20173d.get(str);
    }

    /* renamed from: c */
    public Collection<CachedContent> m23155c() {
        return this.f20173d.values();
    }

    /* renamed from: c */
    public int m23154c(String str) {
        return m23159a(str).f20165a;
    }

    /* renamed from: a */
    public String m23162a(int i) {
        return this.f20174e.get(i);
    }

    /* renamed from: d */
    public void m23152d(String str) {
        CachedContent fVar = this.f20173d.get(str);
        if (fVar != null && fVar.m23164d() && !fVar.m23167b()) {
            this.f20173d.remove(str);
            this.f20174e.remove(fVar.f20165a);
            this.f20179j = true;
        }
    }

    /* renamed from: d */
    public void m23153d() {
        String[] strArr = new String[this.f20173d.size()];
        this.f20173d.keySet().toArray(strArr);
        for (String str : strArr) {
            m23152d(str);
        }
    }

    /* renamed from: e */
    public Set<String> m23151e() {
        return this.f20173d.keySet();
    }

    /* renamed from: a */
    public void m23158a(String str, ContentMetadataMutations kVar) {
        if (m23159a(str).m23171a(kVar)) {
            this.f20179j = true;
        }
    }

    /* renamed from: e */
    public ContentMetadata m23150e(String str) {
        CachedContent b = m23156b(str);
        return b != null ? b.m23177a() : DefaultContentMetadata.f20198b;
    }

    /* renamed from: f */
    private boolean m23149f() {
        DataInputStream dataInputStream;
        Throwable th;
        Throwable e;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f20175f.m22889c());
            dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f20176g == null) {
                            C2855ab.m22958a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f20176g.init(2, this.f20177h, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f20176g));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f20178i) {
                        this.f20179j = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        CachedContent a = CachedContent.m23175a(readInt, dataInputStream);
                        m23160a(a);
                        i += a.m23176a(readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C2855ab.m22958a((Closeable) dataInputStream);
                        return false;
                    }
                    C2855ab.m22958a((Closeable) dataInputStream);
                    return true;
                }
                C2855ab.m22958a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused) {
                if (dataInputStream != null) {
                    C2855ab.m22958a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                    C2855ab.m22958a((Closeable) dataInputStream);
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

    /* renamed from: g */
    private void m23147g() throws Cache.CacheException {
        Throwable th;
        IOException e;
        Throwable e2;
        try {
            try {
                OutputStream b = this.f20175f.m22890b();
                if (this.f20180k == null) {
                    this.f20180k = new ReusableBufferedOutputStream(b);
                } else {
                    this.f20180k.m22735a(b);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.f20180k);
                try {
                    dataOutputStream.writeInt(2);
                    int i = 0;
                    dataOutputStream.writeInt(this.f20178i ? 1 : 0);
                    if (this.f20178i) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.f20176g.init(1, this.f20177h, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.f20180k, this.f20176g));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new IllegalStateException(e2);
                        } catch (InvalidKeyException e4) {
                            e2 = e4;
                            throw new IllegalStateException(e2);
                        }
                    }
                    dataOutputStream.writeInt(this.f20173d.size());
                    for (CachedContent fVar : this.f20173d.values()) {
                        fVar.m23169a(dataOutputStream);
                        i += fVar.m23176a(2);
                    }
                    dataOutputStream.writeInt(i);
                    this.f20175f.m22891a(dataOutputStream);
                    C2855ab.m22958a((Closeable) null);
                } catch (IOException e5) {
                    e = e5;
                    throw new Cache.CacheException(e);
                }
            } catch (Throwable th2) {
                th = th2;
                C2855ab.m22958a((Closeable) null);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            C2855ab.m22958a((Closeable) null);
            throw th;
        }
    }

    /* renamed from: f */
    private CachedContent m23148f(String str) {
        CachedContent fVar = new CachedContent(m23161a(this.f20174e), str);
        m23160a(fVar);
        this.f20179j = true;
        return fVar;
    }

    /* renamed from: a */
    private void m23160a(CachedContent fVar) {
        this.f20173d.put(fVar.f20166b, fVar);
        this.f20174e.put(fVar.f20165a, fVar.f20166b);
    }

    /* renamed from: h */
    private static Cipher m23146h() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (C2855ab.f20360a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: a */
    public static int m23161a(SparseArray<String> sparseArray) {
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
