package p007b.p012b.p013a.p016c.p019c;

import com.koushikdutta.async.http.server.MimeEncodingException;
import java.nio.ByteBuffer;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.C0716u;

/* renamed from: b.b.a.c.c.r */
public class C0675r extends C0716u {

    /* renamed from: h */
    public static final /* synthetic */ boolean f286h = (!C0675r.class.desiredAssertionStatus());

    /* renamed from: i */
    public byte[] f287i;

    /* renamed from: j */
    public int f288j = 2;

    @Override // p007b.p012b.p013a.p014a.AbstractC0606c, p007b.p012b.p013a.C0716u
    /* renamed from: a */
    public void mo11251a(AbstractC0710p pVar, C0707n nVar) {
        MimeEncodingException mimeEncodingException;
        MimeEncodingException mimeEncodingException2;
        if (this.f288j > 0) {
            ByteBuffer b = C0707n.m343b(this.f287i.length);
            b.put(this.f287i, 0, this.f288j);
            b.flip();
            nVar.mo11451b(b);
            this.f288j = 0;
        }
        byte[] bArr = new byte[nVar.mo11463m()];
        nVar.mo11448a(bArr);
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            int i3 = this.f288j;
            int i4 = -1;
            if (i3 >= 0) {
                byte b2 = bArr[i];
                byte[] bArr2 = this.f287i;
                if (b2 == bArr2[i3]) {
                    this.f288j = i3 + 1;
                    if (this.f288j != bArr2.length) {
                    }
                } else if (i3 > 0) {
                    i -= i3;
                    this.f288j = 0;
                }
                i++;
            } else {
                if (i3 == -1) {
                    if (bArr[i] == 13) {
                        this.f288j = -4;
                        int length = (i - i2) - this.f287i.length;
                        if (!(i2 == 0 && length == 0)) {
                            ByteBuffer put = C0707n.m343b(length).put(bArr, i2, length);
                            put.flip();
                            C0707n nVar2 = new C0707n();
                            nVar2.mo11441a(put);
                            super.mo11251a(this, nVar2);
                        }
                        mo11319l();
                    } else if (bArr[i] == 45) {
                        this.f288j = -2;
                    } else {
                        mimeEncodingException2 = new MimeEncodingException("Invalid multipart/form-data. Expected \r or -");
                    }
                    i++;
                } else {
                    i4 = -3;
                    if (i3 != -2) {
                        if (i3 != -3) {
                            if (i3 == -4) {
                                if (bArr[i] == 10) {
                                    i2 = i + 1;
                                    this.f288j = 0;
                                } else {
                                    mimeEncodingException = new MimeEncodingException("Invalid multipart/form-data. Expected \n");
                                }
                            } else if (f286h) {
                                mimeEncodingException = new MimeEncodingException("Invalid multipart/form-data. Unknown state?");
                            } else {
                                throw new AssertionError();
                            }
                            mo11341b(mimeEncodingException);
                        } else if (bArr[i] == 13) {
                            this.f288j = -4;
                            int i5 = i - i2;
                            ByteBuffer put2 = C0707n.m343b((i5 - this.f287i.length) - 2).put(bArr, i2, (i5 - this.f287i.length) - 2);
                            put2.flip();
                            C0707n nVar3 = new C0707n();
                            nVar3.mo11441a(put2);
                            super.mo11251a(this, nVar3);
                            mo11318k();
                        } else {
                            mimeEncodingException2 = new MimeEncodingException("Invalid multipart/form-data. Expected \r");
                        }
                        i++;
                    } else if (bArr[i] != 45) {
                        mimeEncodingException2 = new MimeEncodingException("Invalid multipart/form-data. Expected -");
                    }
                }
                mo11341b(mimeEncodingException2);
                return;
            }
            this.f288j = i4;
            i++;
        }
        if (i2 < bArr.length) {
            int max = Math.max(this.f288j, 0);
            ByteBuffer put3 = C0707n.m343b((bArr.length - i2) - max).put(bArr, i2, (bArr.length - i2) - max);
            put3.flip();
            C0707n nVar4 = new C0707n();
            nVar4.mo11441a(put3);
            super.mo11251a(this, nVar4);
        }
    }

    /* renamed from: a */
    public void mo11404a(String str) {
        this.f287i = ("\r\n--" + str).getBytes();
    }

    /* renamed from: k */
    public void mo11318k() {
    }

    /* renamed from: l */
    public void mo11319l() {
    }
}
