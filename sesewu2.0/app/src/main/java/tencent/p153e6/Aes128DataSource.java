package tencent.p153e6;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.TransferListener;

/* renamed from: tencent.e6.d */
/* loaded from: classes.dex */
public class Aes128DataSource implements AbstractC6127k {

    /* renamed from: a */
    public final AbstractC6127k f8261a;

    /* renamed from: b */
    public final byte[] f8262b;

    /* renamed from: c */
    public final byte[] f8263c;

    /* renamed from: d */
    public CipherInputStream f8264d;

    public Aes128DataSource(AbstractC6127k kVar, byte[] bArr, byte[] bArr2) {
        this.f8261a = kVar;
        this.f8262b = bArr;
        this.f8263c = bArr2;
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    public final long mo226a(DataSpec mVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f8262b, "AES"), new IvParameterSpec(this.f8263c));
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f8261a, mVar);
                this.f8264d = new CipherInputStream(dataSourceInputStream, cipher);
                dataSourceInputStream.open();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public final int mo225c(byte[] bArr, int i, int i2) {
        Objects.requireNonNull(this.f8264d);
        int read = this.f8264d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        if (this.f8264d != null) {
            this.f8264d = null;
            this.f8261a.close();
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: i */
    public final Map<String, List<String>> mo224i() {
        return this.f8261a.mo224i();
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: m */
    public final void mo223m(TransferListener d0Var) {
        Objects.requireNonNull(d0Var);
        this.f8261a.mo223m(d0Var);
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public final Uri mo222n() {
        return this.f8261a.mo222n();
    }
}
