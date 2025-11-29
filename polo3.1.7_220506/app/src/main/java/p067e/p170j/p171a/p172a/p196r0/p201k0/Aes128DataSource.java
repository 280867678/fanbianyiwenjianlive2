package p067e.p170j.p171a.p172a.p196r0.p201k0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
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
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSourceInputStream;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.k0.c */
/* loaded from: classes.dex */
public class Aes128DataSource implements AbstractC4625j {

    /* renamed from: a */
    public final AbstractC4625j f15274a;

    /* renamed from: b */
    public final byte[] f15275b;

    /* renamed from: c */
    public final byte[] f15276c;
    @Nullable

    /* renamed from: d */
    public CipherInputStream f15277d;

    public Aes128DataSource(AbstractC4625j jVar, byte[] bArr, byte[] bArr2) {
        this.f15274a = jVar;
        this.f15275b = bArr;
        this.f15276c = bArr2;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public final void mo6399a(AbstractC4617a0 a0Var) {
        this.f15274a.mo6399a(a0Var);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    @Nullable
    /* renamed from: b */
    public final Uri mo6397b() {
        return this.f15274a.mo6397b();
    }

    /* renamed from: c */
    public Cipher m7327c() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance(AESCrypt.AES_MODE);
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public void close() throws IOException {
        if (this.f15277d != null) {
            this.f15277d = null;
            this.f15274a.close();
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        Assertions.m6345a(this.f15277d);
        int read = this.f15277d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public final long mo6398a(DataSpec lVar) throws IOException {
        try {
            Cipher c = m7327c();
            try {
                c.init(2, new SecretKeySpec(this.f15275b, LitePalSupport.AES), new IvParameterSpec(this.f15276c));
                DataSourceInputStream kVar = new DataSourceInputStream(this.f15274a, lVar);
                this.f15277d = new CipherInputStream(kVar, c);
                kVar.m6463b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p217v0.AbstractC4625j
    /* renamed from: a */
    public final Map<String, List<String>> mo6400a() {
        return this.f15274a.mo6400a();
    }
}
