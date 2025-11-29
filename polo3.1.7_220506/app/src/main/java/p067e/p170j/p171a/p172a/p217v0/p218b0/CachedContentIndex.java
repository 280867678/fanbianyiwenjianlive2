package p067e.p170j.p171a.p172a.p217v0.p218b0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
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
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.AtomicFile;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ReusableBufferedOutputStream;

/* renamed from: e.j.a.a.v0.b0.j */
/* loaded from: classes.dex */
public class CachedContentIndex {

    /* renamed from: a */
    public final HashMap<String, CachedContent> f16250a;

    /* renamed from: b */
    public final SparseArray<String> f16251b;

    /* renamed from: c */
    public final SparseBooleanArray f16252c;

    /* renamed from: d */
    public final AtomicFile f16253d;

    /* renamed from: e */
    public final Cipher f16254e;

    /* renamed from: f */
    public final SecretKeySpec f16255f;

    /* renamed from: g */
    public final boolean f16256g;

    /* renamed from: h */
    public boolean f16257h;

    /* renamed from: i */
    public ReusableBufferedOutputStream f16258i;

    public CachedContentIndex(File file, byte[] bArr, boolean z) {
        this.f16256g = z;
        boolean z2 = true;
        if (bArr != null) {
            Assertions.m6343a(bArr.length != 16 ? false : z2);
            try {
                this.f16254e = m6534h();
                this.f16255f = new SecretKeySpec(bArr, LitePalSupport.AES);
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            Assertions.m6341b(!z);
            this.f16254e = null;
            this.f16255f = null;
        }
        this.f16250a = new HashMap<>();
        this.f16251b = new SparseArray<>();
        this.f16252c = new SparseBooleanArray();
        this.f16253d = new AtomicFile(new File(file, "cached_content_index.exi"));
    }

    /* renamed from: h */
    public static Cipher m6534h() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (C4643i0.f16423a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: a */
    public Collection<CachedContent> m6551a() {
        return this.f16250a.values();
    }

    /* renamed from: b */
    public int m6544b(String str) {
        return m6538e(str).f16245a;
    }

    /* renamed from: c */
    public void m6543c() {
        Assertions.m6341b(!this.f16257h);
        if (!m6541d()) {
            this.f16253d.m6330a();
            this.f16250a.clear();
            this.f16251b.clear();
        }
    }

    /* renamed from: d */
    public ContentMetadata m6540d(String str) {
        CachedContent c = m6542c(str);
        return c != null ? c.m6565a() : DefaultContentMetadata.f16261c;
    }

    /* renamed from: e */
    public CachedContent m6538e(String str) {
        CachedContent iVar = this.f16250a.get(str);
        return iVar == null ? m6547a(str) : iVar;
    }

    /* renamed from: f */
    public void m6537f() throws Cache.CacheException {
        if (this.f16257h) {
            m6535g();
            this.f16257h = false;
            int size = this.f16252c.size();
            for (int i = 0; i < size; i++) {
                this.f16251b.remove(this.f16252c.keyAt(i));
            }
            this.f16252c.clear();
        }
    }

    /* renamed from: g */
    public final void m6535g() throws Cache.CacheException {
        Throwable th;
        IOException e;
        Throwable e2;
        try {
            try {
                OutputStream d = this.f16253d.m6326d();
                if (this.f16258i == null) {
                    this.f16258i = new ReusableBufferedOutputStream(d);
                } else {
                    this.f16258i.m6077a(d);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.f16258i);
                try {
                    dataOutputStream.writeInt(2);
                    int i = 0;
                    dataOutputStream.writeInt(this.f16256g ? 1 : 0);
                    if (this.f16256g) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.f16254e.init(1, this.f16255f, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.f16258i, this.f16254e));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new IllegalStateException(e2);
                        } catch (InvalidKeyException e4) {
                            e2 = e4;
                            throw new IllegalStateException(e2);
                        }
                    }
                    dataOutputStream.writeInt(this.f16250a.size());
                    for (CachedContent iVar : this.f16250a.values()) {
                        iVar.m6557a(dataOutputStream);
                        i += iVar.m6564a(2);
                    }
                    dataOutputStream.writeInt(i);
                    this.f16253d.m6329a(dataOutputStream);
                    C4643i0.m6266a((Closeable) null);
                } catch (IOException e5) {
                    e = e5;
                    throw new Cache.CacheException(e);
                }
            } catch (Throwable th2) {
                th = th2;
                C4643i0.m6266a((Closeable) null);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            C4643i0.m6266a((Closeable) null);
            throw th;
        }
    }

    /* renamed from: a */
    public String m6550a(int i) {
        return this.f16251b.get(i);
    }

    /* renamed from: b */
    public Set<String> m6545b() {
        return this.f16250a.keySet();
    }

    /* renamed from: a */
    public void m6546a(String str, ContentMetadataMutations mVar) {
        if (m6538e(str).m6559a(mVar)) {
            this.f16257h = true;
        }
    }

    /* renamed from: d */
    public final boolean m6541d() {
        DataInputStream dataInputStream;
        Throwable th;
        Throwable e;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f16253d.m6328b());
            dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f16254e == null) {
                            C4643i0.m6266a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f16254e.init(2, this.f16255f, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f16254e));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f16256g) {
                        this.f16257h = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        CachedContent a = CachedContent.m6563a(readInt, dataInputStream);
                        m6548a(a);
                        i += a.m6564a(readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C4643i0.m6266a((Closeable) dataInputStream);
                        return false;
                    }
                    C4643i0.m6266a((Closeable) dataInputStream);
                    return true;
                }
                C4643i0.m6266a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused) {
                if (dataInputStream != null) {
                    C4643i0.m6266a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                    C4643i0.m6266a((Closeable) dataInputStream);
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

    /* renamed from: e */
    public void m6539e() {
        String[] strArr = new String[this.f16250a.size()];
        this.f16250a.keySet().toArray(strArr);
        for (String str : strArr) {
            m6536f(str);
        }
    }

    /* renamed from: a */
    public final CachedContent m6547a(String str) {
        CachedContent iVar = new CachedContent(m6549a(this.f16251b), str);
        m6548a(iVar);
        this.f16257h = true;
        return iVar;
    }

    /* renamed from: c */
    public CachedContent m6542c(String str) {
        return this.f16250a.get(str);
    }

    /* renamed from: f */
    public void m6536f(String str) {
        CachedContent iVar = this.f16250a.get(str);
        if (iVar != null && iVar.m6553c() && !iVar.m6552d()) {
            this.f16250a.remove(str);
            this.f16257h = true;
            this.f16251b.put(iVar.f16245a, null);
            this.f16252c.put(iVar.f16245a, true);
        }
    }

    /* renamed from: a */
    public final void m6548a(CachedContent iVar) {
        this.f16250a.put(iVar.f16246b, iVar);
        this.f16251b.put(iVar.f16245a, iVar.f16246b);
    }

    /* renamed from: a */
    public static int m6549a(SparseArray<String> sparseArray) {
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
