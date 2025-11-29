package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4557q;
import com.google.android.exoplayer2.upstream.C4558r;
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
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.source.hls.d */
/* loaded from: classes.dex */
class C4287d implements AbstractC4554o {

    /* renamed from: b */
    private final AbstractC4554o f16158b;

    /* renamed from: c */
    private final byte[] f16159c;

    /* renamed from: d */
    private final byte[] f16160d;

    /* renamed from: e */
    private CipherInputStream f16161e;

    public C4287d(AbstractC4554o abstractC4554o, byte[] bArr, byte[] bArr2) {
        this.f16158b = abstractC4554o;
        this.f16159c = bArr;
        this.f16160d = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public final long mo7588a(C4558r c4558r) {
        try {
            Cipher mo15180p = mo15180p();
            try {
                mo15180p.init(2, new SecretKeySpec(this.f16159c, "AES"), new IvParameterSpec(this.f16160d));
                C4557q c4557q = new C4557q(this.f16158b, c4558r);
                this.f16161e = new CipherInputStream(c4557q, mo15180p);
                c4557q.mo15856d();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        if (this.f16161e != null) {
            this.f16161e = null;
            this.f16158b.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public final void mo8484d(AbstractC4517l0 abstractC4517l0) {
        C2427f.m11766e(abstractC4517l0);
        this.f16158b.mo8484d(abstractC4517l0);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public final Map<String, List<String>> mo8485j() {
        return this.f16158b.mo8485j();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public final Uri mo7590n() {
        return this.f16158b.mo7590n();
    }

    /* renamed from: p */
    protected Cipher mo15180p() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public final int read(byte[] bArr, int i, int i2) {
        C2427f.m11766e(this.f16161e);
        int read = this.f16161e.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
