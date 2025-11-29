package com.google.android.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6815b;
import com.google.android.exoplayer2.util.C6841v;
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

/* renamed from: com.google.android.exoplayer2.upstream.cache.h */
/* loaded from: classes4.dex */
class C6765h {

    /* renamed from: a */
    public static final String f22284a = "cached_content_index.exi";

    /* renamed from: b */
    private static final int f22285b = 2;

    /* renamed from: c */
    private static final int f22286c = 1;

    /* renamed from: d */
    private final HashMap<String, C6764g> f22287d;

    /* renamed from: e */
    private final SparseArray<String> f22288e;

    /* renamed from: f */
    private final C6815b f22289f;

    /* renamed from: g */
    private final Cipher f22290g;

    /* renamed from: h */
    private final SecretKeySpec f22291h;

    /* renamed from: i */
    private final boolean f22292i;

    /* renamed from: j */
    private boolean f22293j;

    /* renamed from: k */
    private C6841v f22294k;

    public C6765h(File file) {
        this(file, null);
    }

    public C6765h(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    public C6765h(File file, byte[] bArr, boolean z) {
        this.f22292i = z;
        boolean z2 = true;
        if (bArr != null) {
            C6808a.m47824a(bArr.length != 16 ? false : z2);
            try {
                this.f22290g = m47992h();
                this.f22291h = new SecretKeySpec(bArr, JceEncryptionConstants.f8529a);
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            C6808a.m47822b(!z);
            this.f22290g = null;
            this.f22291h = null;
        }
        this.f22287d = new HashMap<>();
        this.f22288e = new SparseArray<>();
        this.f22289f = new C6815b(new File(file, f22284a));
    }

    /* renamed from: a */
    public void m48009a() {
        C6808a.m47822b(!this.f22293j);
        if (!m47995f()) {
            this.f22289f.m47715a();
            this.f22287d.clear();
            this.f22288e.clear();
        }
    }

    /* renamed from: b */
    public void m48003b() throws Cache.CacheException {
        if (this.f22293j) {
            m47993g();
            this.f22293j = false;
        }
    }

    /* renamed from: a */
    public C6764g m48005a(String str) {
        C6764g gVar = this.f22287d.get(str);
        return gVar == null ? m47994f(str) : gVar;
    }

    /* renamed from: b */
    public C6764g m48002b(String str) {
        return this.f22287d.get(str);
    }

    /* renamed from: c */
    public Collection<C6764g> m48001c() {
        return this.f22287d.values();
    }

    /* renamed from: c */
    public int m48000c(String str) {
        return m48005a(str).f22279a;
    }

    /* renamed from: a */
    public String m48008a(int i) {
        return this.f22288e.get(i);
    }

    /* renamed from: d */
    public void m47998d(String str) {
        C6764g gVar = this.f22287d.get(str);
        if (gVar != null && gVar.m48010d() && !gVar.m48013b()) {
            this.f22287d.remove(str);
            this.f22288e.remove(gVar.f22279a);
            this.f22293j = true;
        }
    }

    /* renamed from: d */
    public void m47999d() {
        String[] strArr = new String[this.f22287d.size()];
        this.f22287d.keySet().toArray(strArr);
        for (String str : strArr) {
            m47998d(str);
        }
    }

    /* renamed from: e */
    public Set<String> m47997e() {
        return this.f22287d.keySet();
    }

    /* renamed from: a */
    public void m48004a(String str, C6770l lVar) {
        if (m48005a(str).m48017a(lVar)) {
            this.f22293j = true;
        }
    }

    /* renamed from: e */
    public AbstractC6768j m47996e(String str) {
        C6764g b = m48002b(str);
        return b != null ? b.m48023a() : C6771m.f22312b;
    }

    /* renamed from: f */
    private boolean m47995f() {
        DataInputStream dataInputStream;
        Throwable th;
        Throwable e;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f22289f.m47712c());
            dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f22290g == null) {
                            C6812ad.m47781a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f22290g.init(2, this.f22291h, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f22290g));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f22292i) {
                        this.f22293j = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        C6764g a = C6764g.m48021a(readInt, dataInputStream);
                        m48006a(a);
                        i += a.m48022a(readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C6812ad.m47781a((Closeable) dataInputStream);
                        return false;
                    }
                    C6812ad.m47781a((Closeable) dataInputStream);
                    return true;
                }
                C6812ad.m47781a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused) {
                if (dataInputStream != null) {
                    C6812ad.m47781a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                    C6812ad.m47781a((Closeable) dataInputStream);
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
    private void m47993g() throws Cache.CacheException {
        Throwable th;
        IOException e;
        Throwable e2;
        try {
            try {
                OutputStream b = this.f22289f.m47713b();
                if (this.f22294k == null) {
                    this.f22294k = new C6841v(b);
                } else {
                    this.f22294k.m47554a(b);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.f22294k);
                try {
                    dataOutputStream.writeInt(2);
                    int i = 0;
                    dataOutputStream.writeInt(this.f22292i ? 1 : 0);
                    if (this.f22292i) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.f22290g.init(1, this.f22291h, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.f22294k, this.f22290g));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new IllegalStateException(e2);
                        } catch (InvalidKeyException e4) {
                            e2 = e4;
                            throw new IllegalStateException(e2);
                        }
                    }
                    dataOutputStream.writeInt(this.f22287d.size());
                    for (C6764g gVar : this.f22287d.values()) {
                        gVar.m48015a(dataOutputStream);
                        i += gVar.m48022a(2);
                    }
                    dataOutputStream.writeInt(i);
                    this.f22289f.m47714a(dataOutputStream);
                    C6812ad.m47781a((Closeable) null);
                } catch (IOException e5) {
                    e = e5;
                    throw new Cache.CacheException(e);
                }
            } catch (Throwable th2) {
                th = th2;
                C6812ad.m47781a((Closeable) null);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            C6812ad.m47781a((Closeable) null);
            throw th;
        }
    }

    /* renamed from: f */
    private C6764g m47994f(String str) {
        C6764g gVar = new C6764g(m48007a(this.f22288e), str);
        m48006a(gVar);
        this.f22293j = true;
        return gVar;
    }

    /* renamed from: a */
    private void m48006a(C6764g gVar) {
        this.f22287d.put(gVar.f22280b, gVar);
        this.f22288e.put(gVar.f22279a, gVar.f22280b);
    }

    /* renamed from: h */
    private static Cipher m47992h() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (C6812ad.f22479a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: a */
    public static int m48007a(SparseArray<String> sparseArray) {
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
