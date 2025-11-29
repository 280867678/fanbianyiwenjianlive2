package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public interface ExoMediaDrm {

    /* loaded from: classes.dex */
    public static final class AppManagedProvider implements Provider {

        /* renamed from: a */
        public final ExoMediaDrm f14974a;

        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.Provider
        /* renamed from: a */
        public ExoMediaDrm mo29454a(UUID uuid) {
            this.f14974a.mo29451a();
            return this.f14974a;
        }
    }

    /* loaded from: classes.dex */
    public static final class KeyRequest {

        /* renamed from: a */
        public final byte[] f14975a;

        /* renamed from: b */
        public final String f14976b;

        /* renamed from: c */
        public final int f14977c;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface RequestType {
        }

        public KeyRequest(byte[] bArr, String str, int i) {
            this.f14975a = bArr;
            this.f14976b = str;
            this.f14977c = i;
        }

        /* renamed from: a */
        public byte[] m29457a() {
            return this.f14975a;
        }

        /* renamed from: b */
        public String m29456b() {
            return this.f14976b;
        }
    }

    /* loaded from: classes.dex */
    public static final class KeyStatus {
    }

    /* loaded from: classes.dex */
    public interface OnEventListener {
        /* renamed from: a */
        void mo29455a(ExoMediaDrm exoMediaDrm, @Nullable byte[] bArr, int i, int i2, @Nullable byte[] bArr2);
    }

    /* loaded from: classes.dex */
    public interface OnExpirationUpdateListener {
    }

    /* loaded from: classes.dex */
    public interface OnKeyStatusChangeListener {
    }

    /* loaded from: classes.dex */
    public interface Provider {
        /* renamed from: a */
        ExoMediaDrm mo29454a(UUID uuid);
    }

    /* loaded from: classes.dex */
    public static final class ProvisionRequest {

        /* renamed from: a */
        public final byte[] f14978a;

        /* renamed from: b */
        public final String f14979b;

        public ProvisionRequest(byte[] bArr, String str) {
            this.f14978a = bArr;
            this.f14979b = str;
        }

        /* renamed from: a */
        public byte[] m29453a() {
            return this.f14978a;
        }

        /* renamed from: b */
        public String m29452b() {
            return this.f14979b;
        }
    }

    /* renamed from: a */
    KeyRequest mo29441a(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i, @Nullable HashMap<String, String> hashMap) throws NotProvisionedException;

    /* renamed from: a */
    Map<String, String> mo29442a(byte[] bArr);

    /* renamed from: a */
    void mo29451a();

    /* renamed from: a */
    void mo29449a(@Nullable OnEventListener onEventListener);

    /* renamed from: a */
    void mo29440a(byte[] bArr, byte[] bArr2);

    /* renamed from: b */
    ExoMediaCrypto mo29436b(byte[] bArr) throws MediaCryptoException;

    /* renamed from: b */
    Class<? extends ExoMediaCrypto> mo29439b();

    @Nullable
    /* renamed from: b */
    byte[] mo29435b(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    /* renamed from: c */
    ProvisionRequest mo29434c();

    /* renamed from: c */
    void mo29432c(byte[] bArr) throws DeniedByServerException;

    /* renamed from: d */
    void mo29430d(byte[] bArr);

    /* renamed from: d */
    byte[] mo29431d() throws MediaDrmException;

    void release();
}
