package e.j.a.a.v0.b0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import e.j.a.a.w0.e;
import e.j.a.a.w0.f;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.z;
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
public class j {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, i> f10706a;

    /* renamed from: b  reason: collision with root package name */
    public final SparseArray<String> f10707b;

    /* renamed from: c  reason: collision with root package name */
    public final SparseBooleanArray f10708c;

    /* renamed from: d  reason: collision with root package name */
    public final f f10709d;

    /* renamed from: e  reason: collision with root package name */
    public final Cipher f10710e;

    /* renamed from: f  reason: collision with root package name */
    public final SecretKeySpec f10711f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f10712g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f10713h;

    /* renamed from: i  reason: collision with root package name */
    public z f10714i;

    public j(File file, byte[] bArr, boolean z) {
        this.f10712g = z;
        boolean z2 = true;
        if (bArr != null) {
            e.a(bArr.length != 16 ? false : z2);
            try {
                this.f10710e = h();
                this.f10711f = new SecretKeySpec(bArr, LitePalSupport.AES);
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
                throw new IllegalStateException(e2);
            }
        } else {
            e.b(!z);
            this.f10710e = null;
            this.f10711f = null;
        }
        this.f10706a = new HashMap<>();
        this.f10707b = new SparseArray<>();
        this.f10708c = new SparseBooleanArray();
        this.f10709d = new f(new File(file, "cached_content_index.exi"));
    }

    public static Cipher h() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (i0.f10860a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public Collection<i> a() {
        return this.f10706a.values();
    }

    public int b(String str) {
        return e(str).f10701a;
    }

    public void c() {
        e.b(!this.f10713h);
        if (!d()) {
            this.f10709d.a();
            this.f10706a.clear();
            this.f10707b.clear();
        }
    }

    public k d(String str) {
        i c2 = c(str);
        return c2 != null ? c2.a() : n.f10717c;
    }

    public i e(String str) {
        i iVar = this.f10706a.get(str);
        return iVar == null ? a(str) : iVar;
    }

    public void f() throws Cache.CacheException {
        if (this.f10713h) {
            g();
            this.f10713h = false;
            int size = this.f10708c.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f10707b.remove(this.f10708c.keyAt(i2));
            }
            this.f10708c.clear();
        }
    }

    public final void g() throws Cache.CacheException {
        Throwable th;
        IOException e2;
        Throwable e3;
        try {
            try {
                OutputStream d2 = this.f10709d.d();
                if (this.f10714i == null) {
                    this.f10714i = new z(d2);
                } else {
                    this.f10714i.a(d2);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.f10714i);
                try {
                    dataOutputStream.writeInt(2);
                    int i2 = 0;
                    dataOutputStream.writeInt(this.f10712g ? 1 : 0);
                    if (this.f10712g) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.f10710e.init(1, this.f10711f, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.f10714i, this.f10710e));
                        } catch (InvalidAlgorithmParameterException e4) {
                            e3 = e4;
                            throw new IllegalStateException(e3);
                        } catch (InvalidKeyException e5) {
                            e3 = e5;
                            throw new IllegalStateException(e3);
                        }
                    }
                    dataOutputStream.writeInt(this.f10706a.size());
                    for (i iVar : this.f10706a.values()) {
                        iVar.a(dataOutputStream);
                        i2 += iVar.a(2);
                    }
                    dataOutputStream.writeInt(i2);
                    this.f10709d.a(dataOutputStream);
                    i0.a((Closeable) null);
                } catch (IOException e6) {
                    e2 = e6;
                    throw new Cache.CacheException(e2);
                }
            } catch (Throwable th2) {
                th = th2;
                i0.a((Closeable) null);
                throw th;
            }
        } catch (IOException e7) {
            e2 = e7;
        } catch (Throwable th3) {
            th = th3;
            i0.a((Closeable) null);
            throw th;
        }
    }

    public String a(int i2) {
        return this.f10707b.get(i2);
    }

    public Set<String> b() {
        return this.f10706a.keySet();
    }

    public void a(String str, m mVar) {
        if (e(str).a(mVar)) {
            this.f10713h = true;
        }
    }

    public final boolean d() {
        DataInputStream dataInputStream;
        Throwable th;
        Throwable e2;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f10709d.b());
            dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f10710e == null) {
                            i0.a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f10710e.init(2, this.f10711f, new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f10710e));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e2 = e3;
                            throw new IllegalStateException(e2);
                        } catch (InvalidKeyException e4) {
                            e2 = e4;
                            throw new IllegalStateException(e2);
                        }
                    } else if (this.f10712g) {
                        this.f10713h = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i2 = 0;
                    for (int i3 = 0; i3 < readInt2; i3++) {
                        i a2 = i.a(readInt, dataInputStream);
                        a(a2);
                        i2 += a2.a(readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i2 || !z) {
                        i0.a((Closeable) dataInputStream);
                        return false;
                    }
                    i0.a((Closeable) dataInputStream);
                    return true;
                }
                i0.a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused) {
                if (dataInputStream != null) {
                    i0.a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream != null) {
                    i0.a((Closeable) dataInputStream);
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

    public void e() {
        String[] strArr = new String[this.f10706a.size()];
        this.f10706a.keySet().toArray(strArr);
        for (String str : strArr) {
            f(str);
        }
    }

    public final i a(String str) {
        i iVar = new i(a(this.f10707b), str);
        a(iVar);
        this.f10713h = true;
        return iVar;
    }

    public i c(String str) {
        return this.f10706a.get(str);
    }

    public void f(String str) {
        i iVar = this.f10706a.get(str);
        if (iVar != null && iVar.c() && !iVar.d()) {
            this.f10706a.remove(str);
            this.f10713h = true;
            this.f10707b.put(iVar.f10701a, null);
            this.f10708c.put(iVar.f10701a, true);
        }
    }

    public final void a(i iVar) {
        this.f10706a.put(iVar.f10702b, iVar);
        this.f10707b.put(iVar.f10701a, iVar.f10702b);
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
