package com.googlecode.mp4parser.p235b.p239d;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7479n;
import com.p137d.p142b.p143a.C4342a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.googlecode.mp4parser.b.d.b */
/* loaded from: classes4.dex */
public class C7375b extends AbstractList<AbstractC7257f> {

    /* renamed from: a */
    Cipher f24509a;

    /* renamed from: b */
    List<C4342a> f24510b;

    /* renamed from: c */
    C7479n<Integer, SecretKey> f24511c;

    /* renamed from: d */
    List<AbstractC7257f> f24512d;

    /* renamed from: e */
    private final String f24513e;

    public C7375b(SecretKey secretKey, List<AbstractC7257f> list, List<C4342a> list2) {
        this(new C7479n(0, secretKey), list, list2, C6011c.f17752bd);
    }

    public C7375b(C7479n<Integer, SecretKey> nVar, List<AbstractC7257f> list, List<C4342a> list2, String str) {
        this.f24511c = new C7479n<>();
        this.f24510b = list2;
        this.f24511c = nVar;
        this.f24513e = str;
        this.f24512d = list;
        try {
            if (C6011c.f17752bd.equals(str)) {
                this.f24509a = Cipher.getInstance("AES/CTR/NoPadding");
            } else if (C6011c.f17753be.equals(str)) {
                this.f24509a = Cipher.getInstance("AES/CBC/NoPadding");
            } else {
                throw new RuntimeException("Only cenc & cbc1 is supported as encryptionAlgo");
            }
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: a */
    public AbstractC7257f get(int i) {
        AbstractC7257f fVar = this.f24512d.get(i);
        return this.f24511c.get(Integer.valueOf(i)) != null ? new C7377a(fVar, this.f24510b.get(i), this.f24509a, this.f24511c.get(Integer.valueOf(i))) : fVar;
    }

    /* renamed from: a */
    protected void m45518a(byte[] bArr, SecretKey secretKey) {
        try {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f24509a.init(1, secretKey, new IvParameterSpec(bArr2));
        } catch (InvalidAlgorithmParameterException e) {
            throw new RuntimeException(e);
        } catch (InvalidKeyException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f24512d.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.googlecode.mp4parser.b.d.b$a */
    /* loaded from: classes4.dex */
    public class C7377a implements AbstractC7257f {

        /* renamed from: a */
        static final /* synthetic */ boolean f24514a = !C7375b.class.desiredAssertionStatus();

        /* renamed from: c */
        private final AbstractC7257f f24516c;

        /* renamed from: d */
        private final C4342a f24517d;

        /* renamed from: e */
        private final Cipher f24518e;

        /* renamed from: f */
        private final SecretKey f24519f;

        private C7377a(AbstractC7257f fVar, C4342a aVar, Cipher cipher, SecretKey secretKey) {
            this.f24516c = fVar;
            this.f24517d = aVar;
            this.f24518e = cipher;
            this.f24519f = secretKey;
        }

        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
        /* renamed from: a */
        public void mo45516a(WritableByteChannel writableByteChannel) throws IOException {
            C4342a.AbstractC4353j[] jVarArr;
            ByteBuffer byteBuffer = (ByteBuffer) this.f24516c.mo45515b().rewind();
            C7375b.this.m45518a(this.f24517d.f12744a, this.f24519f);
            try {
                if (this.f24517d.f12745b == null || this.f24517d.f12745b.length <= 0) {
                    byte[] bArr = new byte[byteBuffer.limit()];
                    byteBuffer.get(bArr);
                    if (C6011c.f17753be.equals(C7375b.this.f24513e)) {
                        int length = (bArr.length / 16) * 16;
                        writableByteChannel.write(ByteBuffer.wrap(this.f24518e.doFinal(bArr, 0, length)));
                        writableByteChannel.write(ByteBuffer.wrap(bArr, length, bArr.length - length));
                    } else if (C6011c.f17752bd.equals(C7375b.this.f24513e)) {
                        writableByteChannel.write(ByteBuffer.wrap(this.f24518e.doFinal(bArr)));
                    }
                } else {
                    byte[] bArr2 = new byte[byteBuffer.limit()];
                    byteBuffer.get(bArr2);
                    int i = 0;
                    for (C4342a.AbstractC4353j jVar : this.f24517d.f12745b) {
                        int a = i + jVar.mo56031a();
                        if (jVar.mo56030b() > 0) {
                            this.f24518e.update(bArr2, a, C7466c.m45137a(jVar.mo56030b()), bArr2, a);
                            i = (int) (a + jVar.mo56030b());
                        } else {
                            i = a;
                        }
                    }
                    writableByteChannel.write(ByteBuffer.wrap(bArr2));
                }
                byteBuffer.rewind();
            } catch (BadPaddingException e) {
                throw new RuntimeException(e);
            } catch (IllegalBlockSizeException e2) {
                throw new RuntimeException(e2);
            } catch (ShortBufferException e3) {
                throw new RuntimeException(e3);
            }
        }

        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
        /* renamed from: a */
        public long mo45517a() {
            return this.f24516c.mo45517a();
        }

        @Override // com.googlecode.mp4parser.authoring.AbstractC7257f
        /* renamed from: b */
        public ByteBuffer mo45515b() {
            C4342a.AbstractC4353j[] jVarArr;
            ByteBuffer byteBuffer = (ByteBuffer) this.f24516c.mo45515b().rewind();
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.limit());
            C4342a aVar = this.f24517d;
            C7375b.this.m45518a(aVar.f12744a, this.f24519f);
            try {
                if (aVar.f12745b != null) {
                    for (C4342a.AbstractC4353j jVar : aVar.f12745b) {
                        byte[] bArr = new byte[jVar.mo56031a()];
                        byteBuffer.get(bArr);
                        allocate.put(bArr);
                        if (jVar.mo56030b() > 0) {
                            byte[] bArr2 = new byte[C7466c.m45137a(jVar.mo56030b())];
                            byteBuffer.get(bArr2);
                            if (!f24514a && bArr2.length % 16 != 0) {
                                throw new AssertionError();
                            }
                            byte[] update = this.f24518e.update(bArr2);
                            if (!f24514a && update.length != bArr2.length) {
                                throw new AssertionError();
                            }
                            allocate.put(update);
                        }
                    }
                } else {
                    byte[] bArr3 = new byte[byteBuffer.limit()];
                    byteBuffer.get(bArr3);
                    if (C6011c.f17753be.equals(C7375b.this.f24513e)) {
                        int length = (bArr3.length / 16) * 16;
                        allocate.put(this.f24518e.doFinal(bArr3, 0, length));
                        allocate.put(bArr3, length, bArr3.length - length);
                    } else if (C6011c.f17752bd.equals(C7375b.this.f24513e)) {
                        allocate.put(this.f24518e.doFinal(bArr3));
                    }
                }
                byteBuffer.rewind();
                allocate.rewind();
                return allocate;
            } catch (BadPaddingException e) {
                throw new RuntimeException(e);
            } catch (IllegalBlockSizeException e2) {
                throw new RuntimeException(e2);
            }
        }
    }
}
