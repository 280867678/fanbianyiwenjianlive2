package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ExoMediaDrm.java */
/* loaded from: classes.dex */
public interface g<T extends com.google.android.exoplayer2.drm.f> {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4585a = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4586b = 3;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4587c = 1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4588d = 1;
    public static final int e = 2;
    public static final int f = 3;

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public static final class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f4589a;

        /* renamed from: b  reason: collision with root package name */
        private final String f4590b;

        public a(byte[] bArr, String str) {
            this.f4589a = bArr;
            this.f4590b = str;
        }

        @Override // com.google.android.exoplayer2.drm.g.d
        public byte[] V() {
            return this.f4589a;
        }

        @Override // com.google.android.exoplayer2.drm.g.d
        public String a() {
            return this.f4590b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public static final class b implements e {

        /* renamed from: a  reason: collision with root package name */
        private final int f4591a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f4592b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(int i, byte[] bArr) {
            this.f4591a = i;
            this.f4592b = bArr;
        }

        @Override // com.google.android.exoplayer2.drm.g.e
        public int a() {
            return this.f4591a;
        }

        @Override // com.google.android.exoplayer2.drm.g.e
        public byte[] b() {
            return this.f4592b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public static final class c implements h {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f4593a;

        /* renamed from: b  reason: collision with root package name */
        private final String f4594b;

        public c(byte[] bArr, String str) {
            this.f4593a = bArr;
            this.f4594b = str;
        }

        @Override // com.google.android.exoplayer2.drm.g.h
        public byte[] V() {
            return this.f4593a;
        }

        @Override // com.google.android.exoplayer2.drm.g.h
        public String a() {
            return this.f4594b;
        }
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public interface d {
        byte[] V();

        String a();
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public interface e {
        int a();

        byte[] b();
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public interface f<T extends com.google.android.exoplayer2.drm.f> {
        void a(g<? extends T> gVar, byte[] bArr, int i, int i2, @Nullable byte[] bArr2);
    }

    /* compiled from: ExoMediaDrm.java */
    /* renamed from: com.google.android.exoplayer2.drm.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0184g<T extends com.google.android.exoplayer2.drm.f> {
        void a(g<? extends T> gVar, byte[] bArr, List<e> list, boolean z);
    }

    /* compiled from: ExoMediaDrm.java */
    /* loaded from: classes.dex */
    public interface h {
        byte[] V();

        String a();
    }

    d a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException;

    h a();

    String a(String str);

    Map<String, String> a(byte[] bArr);

    void a(f<? super T> fVar);

    void a(AbstractC0184g<? super T> gVar);

    void a(String str, String str2);

    void a(String str, byte[] bArr);

    void a(byte[] bArr, byte[] bArr2);

    T b(byte[] bArr) throws MediaCryptoException;

    byte[] b() throws MediaDrmException;

    byte[] b(String str);

    byte[] b(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    void c(byte[] bArr);

    void d(byte[] bArr) throws DeniedByServerException;

    void release();
}
