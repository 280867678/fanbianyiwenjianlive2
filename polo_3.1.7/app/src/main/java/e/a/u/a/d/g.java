package e.a.u.a.d;

import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import e.a.n.c;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5DigestCalculatingInputStream.java */
/* loaded from: classes.dex */
public class g extends c {

    /* renamed from: b  reason: collision with root package name */
    public MessageDigest f7778b = e();

    /* renamed from: c  reason: collision with root package name */
    public MessageDigest f7779c;

    public g(InputStream inputStream) {
        super(inputStream);
    }

    public final MessageDigest a(MessageDigest messageDigest) {
        try {
            return (MessageDigest) messageDigest.clone();
        } catch (CloneNotSupportedException e2) {
            throw new IllegalStateException("unexpected", e2);
        }
    }

    public byte[] d() {
        return this.f7778b.digest();
    }

    public final MessageDigest e() {
        try {
            return MessageDigest.getInstance(LitePalSupport.MD5);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("unexpected", e2);
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i2) {
        if (markSupported()) {
            super.mark(i2);
            this.f7779c = a(this.f7778b);
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read != -1) {
            this.f7778b.update((byte) read);
        }
        return read;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        MessageDigest messageDigest;
        if (markSupported()) {
            super.reset();
            MessageDigest messageDigest2 = this.f7779c;
            if (messageDigest2 == null) {
                messageDigest = e();
            } else {
                messageDigest = a(messageDigest2);
            }
            this.f7778b = messageDigest;
            return;
        }
        throw new IOException("mark/reset not supported");
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = super.read(bArr, i2, i3);
        if (read != -1) {
            this.f7778b.update(bArr, i2, read);
        }
        return read;
    }
}
