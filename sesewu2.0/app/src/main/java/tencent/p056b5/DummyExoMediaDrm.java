package tencent.p056b5;

import android.media.MediaDrmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p056b5.DrmInitData;
import tencent.p056b5.ExoMediaDrm;

/* renamed from: tencent.b5.z */
/* loaded from: classes.dex */
public final class DummyExoMediaDrm implements ExoMediaDrm {
    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: a */
    public Class<UnsupportedMediaCrypto> mo9747a() {
        return UnsupportedMediaCrypto.class;
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: b */
    public void mo9746b(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: c */
    public Map<String, String> mo9745c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: d */
    public void mo9744d(byte[] bArr) {
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: e */
    public void mo9743e(ExoMediaDrm.AbstractC0996b bVar) {
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: f */
    public byte[] mo9742f(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: g */
    public ExoMediaCrypto mo9741g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: h */
    public ExoMediaDrm.C0998d mo9740h() {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: i */
    public void mo9739i(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: j */
    public ExoMediaDrm.C0995a mo9738j(byte[] bArr, List<DrmInitData.C1027b> list, int i, HashMap<String, String> hashMap) {
        throw new IllegalStateException();
    }

    @Override // tencent.p056b5.ExoMediaDrm
    /* renamed from: k */
    public byte[] mo9737k() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // tencent.p056b5.ExoMediaDrm
    public void release() {
    }
}
