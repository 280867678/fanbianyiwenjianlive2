package com.google.android.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.C2495b;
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
    public static final String f18144a = "cached_content_index.exi";

    /* renamed from: b */
    private static final int f18145b = 2;

    /* renamed from: c */
    private static final int f18146c = 1;

    /* renamed from: d */
    private final HashMap<String, CachedContent> f18147d;

    /* renamed from: e */
    private final SparseArray<String> f18148e;

    /* renamed from: f */
    private final C2495b f18149f;

    /* renamed from: g */
    private final Cipher f18150g;

    /* renamed from: h */
    private final SecretKeySpec f18151h;

    /* renamed from: i */
    private final boolean f18152i;

    /* renamed from: j */
    private boolean f18153j;

    /* renamed from: k */
    private ReusableBufferedOutputStream f18154k;

    public CachedContentIndex(File file) {
        this(file, null);
    }

    public CachedContentIndex(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    public CachedContentIndex(File file, byte[] bArr, boolean z) {
        this.f18152i = z;
        boolean z2 = true;
        if (bArr != null) {
            Assertions.m20402a(bArr.length != 16 ? false : z2);
            try {
                this.f18150g = m20561h();
                this.f18151h = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            Assertions.m20400b(!z);
            this.f18150g = null;
            this.f18151h = null;
        }
        this.f18147d = new HashMap<>();
        this.f18148e = new SparseArray<>();
        this.f18149f = new C2495b(new File(file, f18144a));
    }

    /* renamed from: a */
    public void m20578a() {
        Assertions.m20400b(!this.f18153j);
        if (!m20564f()) {
            this.f18149f.m20307a();
            this.f18147d.clear();
            this.f18148e.clear();
        }
    }

    /* renamed from: b */
    public void m20572b() throws Cache.CacheException {
        if (this.f18153j) {
            m20562g();
            this.f18153j = false;
        }
    }

    /* renamed from: a */
    public CachedContent m20574a(String str) {
        CachedContent fVar = this.f18147d.get(str);
        return fVar == null ? m20563f(str) : fVar;
    }

    /* renamed from: b */
    public CachedContent m20571b(String str) {
        return this.f18147d.get(str);
    }

    /* renamed from: c */
    public Collection<CachedContent> m20570c() {
        return this.f18147d.values();
    }

    /* renamed from: c */
    public int m20569c(String str) {
        return m20574a(str).f18139a;
    }

    /* renamed from: a */
    public String m20577a(int i) {
        return this.f18148e.get(i);
    }

    /* renamed from: d */
    public void m20567d(String str) {
        CachedContent fVar = this.f18147d.get(str);
        if (fVar != null && fVar.m20579d() && !fVar.m20582b()) {
            this.f18147d.remove(str);
            this.f18148e.remove(fVar.f18139a);
            this.f18153j = true;
        }
    }

    /* renamed from: d */
    public void m20568d() {
        String[] strArr = new String[this.f18147d.size()];
        this.f18147d.keySet().toArray(strArr);
        for (String str : strArr) {
            m20567d(str);
        }
    }

    /* renamed from: e */
    public Set<String> m20566e() {
        return this.f18147d.keySet();
    }

    /* renamed from: a */
    public void m20573a(String str, ContentMetadataMutations kVar) {
        if (m20574a(str).m20586a(kVar)) {
            this.f18153j = true;
        }
    }

    /* renamed from: e */
    public ContentMetadata m20565e(String str) {
        CachedContent b = m20571b(str);
        return b != null ? b.m20592a() : DefaultContentMetadata.f18172b;
    }

    /* renamed from: f */
    private boolean m20564f() {
        DataInputStream dataInputStream;
        Throwable th;
        Throwable e;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f18149f.m20304c());
            dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f18150g == null) {
                            C2493ab.m20373a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f18150g.init(2, this.f18151h, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f18150g));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f18152i) {
                        this.f18153j = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        CachedContent a = CachedContent.m20590a(readInt, dataInputStream);
                        m20575a(a);
                        i += a.m20591a(readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C2493ab.m20373a((Closeable) dataInputStream);
                        return false;
                    }
                    C2493ab.m20373a((Closeable) dataInputStream);
                    return true;
                }
                C2493ab.m20373a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused) {
                if (dataInputStream != null) {
                    C2493ab.m20373a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                    C2493ab.m20373a((Closeable) dataInputStream);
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
    private void m20562g() throws Cache.CacheException {
        Throwable th;
        IOException e;
        Throwable e2;
        try {
            try {
                OutputStream b = this.f18149f.m20305b();
                if (this.f18154k == null) {
                    this.f18154k = new ReusableBufferedOutputStream(b);
                } else {
                    this.f18154k.m20150a(b);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.f18154k);
                try {
                    dataOutputStream.writeInt(2);
                    int i = 0;
                    dataOutputStream.writeInt(this.f18152i ? 1 : 0);
                    if (this.f18152i) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.f18150g.init(1, this.f18151h, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.f18154k, this.f18150g));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new IllegalStateException(e2);
                        } catch (InvalidKeyException e4) {
                            e2 = e4;
                            throw new IllegalStateException(e2);
                        }
                    }
                    dataOutputStream.writeInt(this.f18147d.size());
                    for (CachedContent fVar : this.f18147d.values()) {
                        fVar.m20584a(dataOutputStream);
                        i += fVar.m20591a(2);
                    }
                    dataOutputStream.writeInt(i);
                    this.f18149f.m20306a(dataOutputStream);
                    C2493ab.m20373a((Closeable) null);
                } catch (IOException e5) {
                    e = e5;
                    throw new Cache.CacheException(e);
                }
            } catch (Throwable th2) {
                th = th2;
                C2493ab.m20373a((Closeable) null);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            C2493ab.m20373a((Closeable) null);
            throw th;
        }
    }

    /* renamed from: f */
    private CachedContent m20563f(String str) {
        CachedContent fVar = new CachedContent(m20576a(this.f18148e), str);
        m20575a(fVar);
        this.f18153j = true;
        return fVar;
    }

    /* renamed from: a */
    private void m20575a(CachedContent fVar) {
        this.f18147d.put(fVar.f18140b, fVar);
        this.f18148e.put(fVar.f18139a, fVar.f18140b);
    }

    /* renamed from: h */
    private static Cipher m20561h() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (C2493ab.f18334a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: a */
    public static int m20576a(SparseArray<String> sparseArray) {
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
