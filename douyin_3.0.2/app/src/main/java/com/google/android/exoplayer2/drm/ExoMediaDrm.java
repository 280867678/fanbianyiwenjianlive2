package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.g */
/* loaded from: classes.dex */
public interface ExoMediaDrm<T extends ExoMediaCrypto> {

    /* renamed from: a */
    public static final int f13789a = 2;

    /* renamed from: b */
    public static final int f13790b = 3;

    /* renamed from: c */
    public static final int f13791c = 1;

    /* renamed from: d */
    public static final int f13792d = 1;

    /* renamed from: e */
    public static final int f13793e = 2;

    /* renamed from: f */
    public static final int f13794f = 3;

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC2133d {
        /* renamed from: a */
        byte[] mo23307a();

        /* renamed from: b */
        String mo23306b();
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$e */
    /* loaded from: classes.dex */
    public interface AbstractC2134e {
        /* renamed from: a */
        int mo23305a();

        /* renamed from: b */
        byte[] mo23304b();
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$f */
    /* loaded from: classes.dex */
    public interface AbstractC2135f<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void mo23303a(ExoMediaDrm<? extends T> gVar, byte[] bArr, int i, int i2, @Nullable byte[] bArr2);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$g */
    /* loaded from: classes.dex */
    public interface AbstractC2136g<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void m23302a(ExoMediaDrm<? extends T> gVar, byte[] bArr, List<AbstractC2134e> list, boolean z);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$h */
    /* loaded from: classes.dex */
    public interface AbstractC2137h {
        /* renamed from: a */
        byte[] mo23301a();

        /* renamed from: b */
        String mo23300b();
    }

    /* renamed from: a */
    AbstractC2133d mo23288a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException;

    /* renamed from: a */
    String mo23294a(String str);

    /* renamed from: a */
    void mo23296a(AbstractC2135f<? super T> fVar);

    /* renamed from: a */
    void mo23295a(AbstractC2136g<? super T> gVar);

    /* renamed from: a */
    void mo23293a(String str, String str2);

    /* renamed from: a */
    void mo23292a(String str, byte[] bArr);

    /* renamed from: a */
    void mo23290a(byte[] bArr);

    /* renamed from: a */
    byte[] mo23297a() throws MediaDrmException;

    /* renamed from: a */
    byte[] mo23289a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    /* renamed from: b */
    AbstractC2137h mo23287b();

    /* renamed from: b */
    void mo23285b(byte[] bArr) throws DeniedByServerException;

    /* renamed from: b */
    void mo23284b(byte[] bArr, byte[] bArr2);

    /* renamed from: b */
    byte[] mo23286b(String str);

    /* renamed from: c */
    Map<String, String> mo23282c(byte[] bArr);

    /* renamed from: c */
    void mo23283c();

    /* renamed from: d */
    T mo23280d(byte[] bArr) throws MediaCryptoException;

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$b */
    /* loaded from: classes.dex */
    public static final class C2131b implements AbstractC2134e {

        /* renamed from: a */
        private final int f13797a;

        /* renamed from: b */
        private final byte[] f13798b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2131b(int i, byte[] bArr) {
            this.f13797a = i;
            this.f13798b = bArr;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2134e
        /* renamed from: a */
        public int mo23305a() {
            return this.f13797a;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2134e
        /* renamed from: b */
        public byte[] mo23304b() {
            return this.f13798b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$a */
    /* loaded from: classes.dex */
    public static final class C2130a implements AbstractC2133d {

        /* renamed from: a */
        private final byte[] f13795a;

        /* renamed from: b */
        private final String f13796b;

        public C2130a(byte[] bArr, String str) {
            this.f13795a = bArr;
            this.f13796b = str;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2133d
        /* renamed from: a */
        public byte[] mo23307a() {
            return this.f13795a;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2133d
        /* renamed from: b */
        public String mo23306b() {
            return this.f13796b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$c */
    /* loaded from: classes.dex */
    public static final class C2132c implements AbstractC2137h {

        /* renamed from: a */
        private final byte[] f13799a;

        /* renamed from: b */
        private final String f13800b;

        public C2132c(byte[] bArr, String str) {
            this.f13799a = bArr;
            this.f13800b = str;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2137h
        /* renamed from: a */
        public byte[] mo23301a() {
            return this.f13799a;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2137h
        /* renamed from: b */
        public String mo23300b() {
            return this.f13800b;
        }
    }
}
