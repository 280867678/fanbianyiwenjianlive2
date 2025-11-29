package tencent.p056b5;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import tencent.p056b5.DrmInitData;

/* renamed from: tencent.b5.c0 */
/* loaded from: classes.dex */
public interface ExoMediaDrm {

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: tencent.b5.c0$a */
    /* loaded from: classes.dex */
    public static final class C0995a {

        /* renamed from: a */
        public final byte[] f5741a;

        /* renamed from: b */
        public final String f5742b;

        public C0995a(byte[] bArr, String str, int i) {
            this.f5741a = bArr;
            this.f5742b = str;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: tencent.b5.c0$b */
    /* loaded from: classes.dex */
    public interface AbstractC0996b {
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: tencent.b5.c0$c */
    /* loaded from: classes.dex */
    public interface AbstractC0997c {
        /* renamed from: a */
        ExoMediaDrm mo9790a(UUID uuid);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: tencent.b5.c0$d */
    /* loaded from: classes.dex */
    public static final class C0998d {

        /* renamed from: a */
        public final byte[] f5743a;

        /* renamed from: b */
        public final String f5744b;

        public C0998d(byte[] bArr, String str) {
            this.f5743a = bArr;
            this.f5744b = str;
        }
    }

    /* renamed from: a */
    Class<? extends ExoMediaCrypto> mo9747a();

    /* renamed from: b */
    void mo9746b(byte[] bArr, byte[] bArr2);

    /* renamed from: c */
    Map<String, String> mo9745c(byte[] bArr);

    /* renamed from: d */
    void mo9744d(byte[] bArr);

    /* renamed from: e */
    void mo9743e(AbstractC0996b bVar);

    /* renamed from: f */
    byte[] mo9742f(byte[] bArr, byte[] bArr2);

    /* renamed from: g */
    ExoMediaCrypto mo9741g(byte[] bArr);

    /* renamed from: h */
    C0998d mo9740h();

    /* renamed from: i */
    void mo9739i(byte[] bArr);

    /* renamed from: j */
    C0995a mo9738j(byte[] bArr, List<DrmInitData.C1027b> list, int i, HashMap<String, String> hashMap);

    /* renamed from: k */
    byte[] mo9737k();

    void release();
}
