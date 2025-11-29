package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4579q;
import com.google.android.exoplayer2.upstream.C4580r;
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
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.source.hls.d */
/* loaded from: classes.dex */
class C4309d implements AbstractC4576o {

    /* renamed from: b */
    private final AbstractC4576o f16171b;

    /* renamed from: c */
    private final byte[] f16172c;

    /* renamed from: d */
    private final byte[] f16173d;

    /* renamed from: e */
    private CipherInputStream f16174e;

    public C4309d(AbstractC4576o abstractC4576o, byte[] bArr, byte[] bArr2) {
        this.f16171b = abstractC4576o;
        this.f16172c = bArr;
        this.f16173d = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public final long mo7225a(C4580r c4580r) {
        try {
            Cipher m12015p = m12015p();
            try {
                m12015p.init(2, new SecretKeySpec(this.f16172c, "AES"), new IvParameterSpec(this.f16173d));
                C4579q c4579q = new C4579q(this.f16171b, c4580r);
                this.f16174e = new CipherInputStream(c4579q, m12015p);
                c4579q.m11025d();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        if (this.f16174e != null) {
            this.f16174e = null;
            this.f16171b.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public final void mo10947d(AbstractC4539l0 abstractC4539l0) {
        C2445f.m17560e(abstractC4539l0);
        this.f16171b.mo10947d(abstractC4539l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public final Map<String, List<String>> mo7224j() {
        return this.f16171b.mo7224j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public final Uri mo7223n() {
        return this.f16171b.mo7223n();
    }

    /* renamed from: p */
    protected Cipher m12015p() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public final int read(byte[] bArr, int i, int i2) {
        C2445f.m17560e(this.f16174e);
        int read = this.f16174e.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
