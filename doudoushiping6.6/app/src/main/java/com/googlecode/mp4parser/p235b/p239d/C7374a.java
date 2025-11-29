package com.googlecode.mp4parser.p235b.p239d;

import com.google.android.exoplayer2.C6011c;
import com.googlecode.mp4parser.authoring.AbstractC7257f;
import com.googlecode.mp4parser.authoring.C7258g;
import com.googlecode.mp4parser.p254f.C7466c;
import com.googlecode.mp4parser.p254f.C7479n;
import com.p137d.p142b.p143a.C4342a;
import java.nio.ByteBuffer;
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
import javax.crypto.spec.IvParameterSpec;

/* renamed from: com.googlecode.mp4parser.b.d.a */
/* loaded from: classes4.dex */
public class C7374a extends AbstractList<AbstractC7257f> {

    /* renamed from: a */
    List<C4342a> f24505a;

    /* renamed from: b */
    C7479n<Integer, SecretKey> f24506b;

    /* renamed from: c */
    List<AbstractC7257f> f24507c;

    /* renamed from: d */
    String f24508d;

    public C7374a(SecretKey secretKey, List<AbstractC7257f> list, List<C4342a> list2) {
        this(new C7479n(0, secretKey), list, list2, C6011c.f17752bd);
    }

    public C7374a(C7479n<Integer, SecretKey> nVar, List<AbstractC7257f> list, List<C4342a> list2, String str) {
        this.f24506b = new C7479n<>();
        this.f24505a = list2;
        this.f24506b = nVar;
        this.f24507c = list;
        this.f24508d = str;
    }

    /* renamed from: a */
    Cipher m45521a(SecretKey secretKey, byte[] bArr) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        try {
            if (C6011c.f17752bd.equals(this.f24508d)) {
                Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
                cipher.init(2, secretKey, new IvParameterSpec(bArr2));
                return cipher;
            } else if (C6011c.f17753be.equals(this.f24508d)) {
                Cipher cipher2 = Cipher.getInstance("AES/CBC/NoPadding");
                cipher2.init(2, secretKey, new IvParameterSpec(bArr2));
                return cipher2;
            } else {
                throw new RuntimeException("Only cenc & cbc1 is supported as encryptionAlgo");
            }
        } catch (InvalidAlgorithmParameterException e) {
            throw new RuntimeException(e);
        } catch (InvalidKeyException e2) {
            throw new RuntimeException(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException(e3);
        } catch (NoSuchPaddingException e4) {
            throw new RuntimeException(e4);
        }
    }

    /* renamed from: a */
    public AbstractC7257f get(int i) {
        AbstractC7257f fVar;
        C4342a.AbstractC4353j[] jVarArr;
        if (this.f24506b.get(Integer.valueOf(i)) == null) {
            return this.f24507c.get(i);
        }
        ByteBuffer b = this.f24507c.get(i).mo45515b();
        b.rewind();
        ByteBuffer allocate = ByteBuffer.allocate(b.limit());
        C4342a aVar = this.f24505a.get(i);
        Cipher a = m45521a(this.f24506b.get(Integer.valueOf(i)), aVar.f12744a);
        try {
            if (aVar.f12745b == null || aVar.f12745b.length <= 0) {
                byte[] bArr = new byte[b.limit()];
                b.get(bArr);
                if (C6011c.f17753be.equals(this.f24508d)) {
                    int length = (bArr.length / 16) * 16;
                    allocate.put(a.doFinal(bArr, 0, length));
                    allocate.put(bArr, length, bArr.length - length);
                } else if (C6011c.f17752bd.equals(this.f24508d)) {
                    allocate.put(a.doFinal(bArr));
                }
            } else {
                for (C4342a.AbstractC4353j jVar : aVar.f12745b) {
                    int a2 = jVar.mo56031a();
                    int a3 = C7466c.m45137a(jVar.mo56030b());
                    byte[] bArr2 = new byte[a2];
                    b.get(bArr2);
                    allocate.put(bArr2);
                    if (a3 > 0) {
                        byte[] bArr3 = new byte[a3];
                        b.get(bArr3);
                        allocate.put(a.update(bArr3));
                    }
                }
                if (b.remaining() > 0) {
                    System.err.println("Decrypted sample but still data remaining: " + fVar.mo45517a());
                }
                allocate.put(a.doFinal());
            }
            b.rewind();
            allocate.rewind();
            return new C7258g(allocate);
        } catch (BadPaddingException e) {
            throw new RuntimeException(e);
        } catch (IllegalBlockSizeException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f24507c.size();
    }
}
