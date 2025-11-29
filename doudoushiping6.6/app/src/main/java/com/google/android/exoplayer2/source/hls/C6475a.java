package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6784i;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.source.hls.a */
/* loaded from: classes4.dex */
final class C6475a implements AbstractC6782h {

    /* renamed from: a */
    private final AbstractC6782h f20409a;

    /* renamed from: b */
    private final byte[] f20410b;

    /* renamed from: c */
    private final byte[] f20411c;

    /* renamed from: d */
    private CipherInputStream f20412d;

    public C6475a(AbstractC6782h hVar, byte[] bArr, byte[] bArr2) {
        this.f20409a = hVar;
        this.f20410b = bArr;
        this.f20411c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f20410b, JceEncryptionConstants.f8529a), new IvParameterSpec(this.f20411c));
                C6784i iVar = new C6784i(this.f20409a, jVar);
                this.f20412d = new CipherInputStream(iVar, cipher);
                iVar.m47907b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        if (this.f20412d != null) {
            this.f20412d = null;
            this.f20409a.mo47850a();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        C6808a.m47822b(this.f20412d != null);
        int read = this.f20412d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f20409a.mo47847b();
    }
}
