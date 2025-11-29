package e.j.a.a.r0.k0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.j;
import e.j.a.a.v0.k;
import e.j.a.a.v0.l;
import e.j.a.a.w0.e;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Aes128DataSource.java */
/* loaded from: classes.dex */
public class c implements j {

    /* renamed from: a  reason: collision with root package name */
    public final j f10133a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f10134b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f10135c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public CipherInputStream f10136d;

    public c(j jVar, byte[] bArr, byte[] bArr2) {
        this.f10133a = jVar;
        this.f10134b = bArr;
        this.f10135c = bArr2;
    }

    @Override // e.j.a.a.v0.j
    public final void a(a0 a0Var) {
        this.f10133a.a(a0Var);
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public final Uri b() {
        return this.f10133a.b();
    }

    public Cipher c() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance(AESCrypt.AES_MODE);
    }

    @Override // e.j.a.a.v0.j
    public void close() throws IOException {
        if (this.f10136d != null) {
            this.f10136d = null;
            this.f10133a.close();
        }
    }

    @Override // e.j.a.a.v0.j
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        e.a(this.f10136d);
        int read = this.f10136d.read(bArr, i2, i3);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // e.j.a.a.v0.j
    public final long a(l lVar) throws IOException {
        try {
            Cipher c2 = c();
            try {
                c2.init(2, new SecretKeySpec(this.f10134b, LitePalSupport.AES), new IvParameterSpec(this.f10135c));
                k kVar = new k(this.f10133a, lVar);
                this.f10136d = new CipherInputStream(kVar, c2);
                kVar.b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                throw new RuntimeException(e2);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // e.j.a.a.v0.j
    public final Map<String, List<String>> a() {
        return this.f10133a.a();
    }
}
