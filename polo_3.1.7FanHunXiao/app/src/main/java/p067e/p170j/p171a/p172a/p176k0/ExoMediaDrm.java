package p067e.p170j.p171a.p172a.p176k0;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p176k0.ExoMediaCrypto;

/* renamed from: e.j.a.a.k0.m */
/* loaded from: classes.dex */
public interface ExoMediaDrm<T extends ExoMediaCrypto> {

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: e.j.a.a.k0.m$a */
    /* loaded from: classes.dex */
    public static final class C4391a {
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: e.j.a.a.k0.m$b */
    /* loaded from: classes.dex */
    public interface AbstractC4392b<T extends ExoMediaCrypto> {
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: e.j.a.a.k0.m$c */
    /* loaded from: classes.dex */
    public interface AbstractC4393c<T extends ExoMediaCrypto> {
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: e.j.a.a.k0.m$d */
    /* loaded from: classes.dex */
    public static final class C4394d {
    }

    /* renamed from: a */
    C4391a m8451a(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> hashMap) throws NotProvisionedException;

    /* renamed from: a */
    C4394d m8453a();

    /* renamed from: a */
    Map<String, String> m8452a(byte[] bArr);

    /* renamed from: a */
    void m8450a(byte[] bArr, byte[] bArr2);

    /* renamed from: b */
    T m8448b(byte[] bArr) throws MediaCryptoException;

    /* renamed from: b */
    byte[] m8449b() throws MediaDrmException;

    /* renamed from: b */
    byte[] m8447b(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    /* renamed from: c */
    void m8446c(byte[] bArr);

    /* renamed from: d */
    void m8445d(byte[] bArr) throws DeniedByServerException;

    void setOnEventListener(AbstractC4392b<? super T> bVar);

    void setOnKeyStatusChangeListener(AbstractC4393c<? super T> cVar);
}
