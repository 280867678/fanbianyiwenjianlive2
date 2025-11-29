package p067e.p068a.p089u.p090a.p091d;

import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p067e.p068a.p073n.SdkFilterInputStream;

/* renamed from: e.a.u.a.d.g */
/* loaded from: classes.dex */
public class MD5DigestCalculatingInputStream extends SdkFilterInputStream {

    /* renamed from: b */
    public MessageDigest f12020b = m10596e();

    /* renamed from: c */
    public MessageDigest f12021c;

    public MD5DigestCalculatingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* renamed from: a */
    public final MessageDigest m10598a(MessageDigest messageDigest) {
        try {
            return (MessageDigest) messageDigest.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("unexpected", e);
        }
    }

    /* renamed from: d */
    public byte[] m10597d() {
        return this.f12020b.digest();
    }

    /* renamed from: e */
    public final MessageDigest m10596e() {
        try {
            return MessageDigest.getInstance(LitePalSupport.MD5);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("unexpected", e);
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        if (markSupported()) {
            super.mark(i);
            this.f12021c = m10598a(this.f12020b);
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read != -1) {
            this.f12020b.update((byte) read);
        }
        return read;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        MessageDigest messageDigest;
        if (markSupported()) {
            super.reset();
            MessageDigest messageDigest2 = this.f12021c;
            if (messageDigest2 == null) {
                messageDigest = m10596e();
            } else {
                messageDigest = m10598a(messageDigest2);
            }
            this.f12020b = messageDigest;
            return;
        }
        throw new IOException("mark/reset not supported");
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read != -1) {
            this.f12020b.update(bArr, i, read);
        }
        return read;
    }
}
