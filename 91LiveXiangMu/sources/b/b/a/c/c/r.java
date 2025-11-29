package b.b.a.c.c;

import b.b.a.n;
import b.b.a.p;
import b.b.a.u;
import com.koushikdutta.async.http.server.MimeEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class r extends u {
    public static final /* synthetic */ boolean h = !r.class.desiredAssertionStatus();
    public byte[] i;
    public int j = 2;

    @Override // b.b.a.u, b.b.a.a.c
    public void a(p pVar, n nVar) {
        MimeEncodingException mimeEncodingException;
        MimeEncodingException mimeEncodingException2;
        if (this.j > 0) {
            ByteBuffer b2 = n.b(this.i.length);
            b2.put(this.i, 0, this.j);
            b2.flip();
            nVar.b(b2);
            this.j = 0;
        }
        byte[] bArr = new byte[nVar.m()];
        nVar.a(bArr);
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            int i3 = this.j;
            int i4 = -1;
            if (i3 >= 0) {
                byte b3 = bArr[i];
                byte[] bArr2 = this.i;
                if (b3 == bArr2[i3]) {
                    this.j = i3 + 1;
                    if (this.j != bArr2.length) {
                    }
                    this.j = i4;
                } else if (i3 > 0) {
                    i -= i3;
                    this.j = 0;
                }
                i++;
            } else if (i3 == -1) {
                if (bArr[i] == 13) {
                    this.j = -4;
                    int length = (i - i2) - this.i.length;
                    if (!(i2 == 0 && length == 0)) {
                        ByteBuffer put = n.b(length).put(bArr, i2, length);
                        put.flip();
                        n nVar2 = new n();
                        nVar2.a(put);
                        super.a(this, nVar2);
                    }
                    l();
                } else if (bArr[i] == 45) {
                    this.j = -2;
                } else {
                    mimeEncodingException2 = new MimeEncodingException("Invalid multipart/form-data. Expected \r or -");
                    b(mimeEncodingException2);
                    return;
                }
                i++;
            } else {
                i4 = -3;
                if (i3 == -2) {
                    if (bArr[i] != 45) {
                        mimeEncodingException2 = new MimeEncodingException("Invalid multipart/form-data. Expected -");
                    }
                    this.j = i4;
                    i++;
                } else {
                    if (i3 != -3) {
                        if (i3 == -4) {
                            if (bArr[i] == 10) {
                                i2 = i + 1;
                                this.j = 0;
                            } else {
                                mimeEncodingException = new MimeEncodingException("Invalid multipart/form-data. Expected \n");
                            }
                        } else if (h) {
                            mimeEncodingException = new MimeEncodingException("Invalid multipart/form-data. Unknown state?");
                        } else {
                            throw new AssertionError();
                        }
                        b(mimeEncodingException);
                    } else if (bArr[i] == 13) {
                        this.j = -4;
                        int i5 = i - i2;
                        ByteBuffer put2 = n.b((i5 - this.i.length) - 2).put(bArr, i2, (i5 - this.i.length) - 2);
                        put2.flip();
                        n nVar3 = new n();
                        nVar3.a(put2);
                        super.a(this, nVar3);
                        k();
                    } else {
                        mimeEncodingException2 = new MimeEncodingException("Invalid multipart/form-data. Expected \r");
                    }
                    i++;
                }
                b(mimeEncodingException2);
                return;
            }
        }
        if (i2 < bArr.length) {
            int max = Math.max(this.j, 0);
            ByteBuffer put3 = n.b((bArr.length - i2) - max).put(bArr, i2, (bArr.length - i2) - max);
            put3.flip();
            n nVar4 = new n();
            nVar4.a(put3);
            super.a(this, nVar4);
        }
    }

    public void a(String str) {
        this.i = ("\r\n--" + str).getBytes();
    }

    public void k() {
    }

    public void l() {
    }
}
