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
    public static final int f15815a = 2;

    /* renamed from: b */
    public static final int f15816b = 3;

    /* renamed from: c */
    public static final int f15817c = 1;

    /* renamed from: d */
    public static final int f15818d = 1;

    /* renamed from: e */
    public static final int f15819e = 2;

    /* renamed from: f */
    public static final int f15820f = 3;

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$d */
    /* loaded from: classes.dex */
    public interface AbstractC2495d {
        /* renamed from: a */
        byte[] mo25892a();

        /* renamed from: b */
        String mo25891b();
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$e */
    /* loaded from: classes.dex */
    public interface AbstractC2496e {
        /* renamed from: a */
        int mo25890a();

        /* renamed from: b */
        byte[] mo25889b();
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$f */
    /* loaded from: classes.dex */
    public interface AbstractC2497f<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void mo25888a(ExoMediaDrm<? extends T> gVar, byte[] bArr, int i, int i2, @Nullable byte[] bArr2);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$g */
    /* loaded from: classes.dex */
    public interface AbstractC2498g<T extends ExoMediaCrypto> {
        /* renamed from: a */
        void m25887a(ExoMediaDrm<? extends T> gVar, byte[] bArr, List<AbstractC2496e> list, boolean z);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$h */
    /* loaded from: classes.dex */
    public interface AbstractC2499h {
        /* renamed from: a */
        byte[] mo25886a();

        /* renamed from: b */
        String mo25885b();
    }

    /* renamed from: a */
    AbstractC2495d mo25873a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException;

    /* renamed from: a */
    String mo25879a(String str);

    /* renamed from: a */
    void mo25881a(AbstractC2497f<? super T> fVar);

    /* renamed from: a */
    void mo25880a(AbstractC2498g<? super T> gVar);

    /* renamed from: a */
    void mo25878a(String str, String str2);

    /* renamed from: a */
    void mo25877a(String str, byte[] bArr);

    /* renamed from: a */
    void mo25875a(byte[] bArr);

    /* renamed from: a */
    byte[] mo25882a() throws MediaDrmException;

    /* renamed from: a */
    byte[] mo25874a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    /* renamed from: b */
    AbstractC2499h mo25872b();

    /* renamed from: b */
    void mo25870b(byte[] bArr) throws DeniedByServerException;

    /* renamed from: b */
    void mo25869b(byte[] bArr, byte[] bArr2);

    /* renamed from: b */
    byte[] mo25871b(String str);

    /* renamed from: c */
    Map<String, String> mo25867c(byte[] bArr);

    /* renamed from: c */
    void mo25868c();

    /* renamed from: d */
    T mo25865d(byte[] bArr) throws MediaCryptoException;

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$b */
    /* loaded from: classes.dex */
    public static final class C2493b implements AbstractC2496e {

        /* renamed from: a */
        private final int f15823a;

        /* renamed from: b */
        private final byte[] f15824b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2493b(int i, byte[] bArr) {
            this.f15823a = i;
            this.f15824b = bArr;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2496e
        /* renamed from: a */
        public int mo25890a() {
            return this.f15823a;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2496e
        /* renamed from: b */
        public byte[] mo25889b() {
            return this.f15824b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$a */
    /* loaded from: classes.dex */
    public static final class C2492a implements AbstractC2495d {

        /* renamed from: a */
        private final byte[] f15821a;

        /* renamed from: b */
        private final String f15822b;

        public C2492a(byte[] bArr, String str) {
            this.f15821a = bArr;
            this.f15822b = str;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2495d
        /* renamed from: a */
        public byte[] mo25892a() {
            return this.f15821a;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2495d
        /* renamed from: b */
        public String mo25891b() {
            return this.f15822b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$c */
    /* loaded from: classes.dex */
    public static final class C2494c implements AbstractC2499h {

        /* renamed from: a */
        private final byte[] f15825a;

        /* renamed from: b */
        private final String f15826b;

        public C2494c(byte[] bArr, String str) {
            this.f15825a = bArr;
            this.f15826b = str;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2499h
        /* renamed from: a */
        public byte[] mo25886a() {
            return this.f15825a;
        }

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.AbstractC2499h
        /* renamed from: b */
        public String mo25885b() {
            return this.f15826b;
        }
    }
}
