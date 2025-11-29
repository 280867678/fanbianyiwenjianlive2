package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4652q;
import com.google.android.exoplayer2.upstream.C4653r;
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
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.source.hls.d */
/* loaded from: classes.dex */
class C4382d implements AbstractC4649o {

    /* renamed from: b */
    private final AbstractC4649o f16344b;

    /* renamed from: c */
    private final byte[] f16345c;

    /* renamed from: d */
    private final byte[] f16346d;

    /* renamed from: e */
    private CipherInputStream f16347e;

    public C4382d(AbstractC4649o abstractC4649o, byte[] bArr, byte[] bArr2) {
        this.f16344b = abstractC4649o;
        this.f16345c = bArr;
        this.f16346d = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public final long mo7986a(C4653r c4653r) {
        try {
            Cipher m12925p = m12925p();
            try {
                m12925p.init(2, new SecretKeySpec(this.f16345c, "AES"), new IvParameterSpec(this.f16346d));
                C4652q c4652q = new C4652q(this.f16344b, c4653r);
                this.f16347e = new CipherInputStream(c4652q, m12925p);
                c4652q.m11935d();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        if (this.f16347e != null) {
            this.f16347e = null;
            this.f16344b.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public final void mo11857d(AbstractC4612l0 abstractC4612l0) {
        C2469f.m18567e(abstractC4612l0);
        this.f16344b.mo11857d(abstractC4612l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public final Map<String, List<String>> mo7985j() {
        return this.f16344b.mo7985j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public final Uri mo7984n() {
        return this.f16344b.mo7984n();
    }

    /* renamed from: p */
    protected Cipher m12925p() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public final int read(byte[] bArr, int i, int i2) {
        C2469f.m18567e(this.f16347e);
        int read = this.f16347e.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
