package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.drm.AbstractC6067f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.drm.g */
/* loaded from: classes4.dex */
public interface AbstractC6068g<T extends AbstractC6067f> {

    /* renamed from: a */
    public static final int f17933a = 2;

    /* renamed from: b */
    public static final int f17934b = 3;

    /* renamed from: c */
    public static final int f17935c = 1;

    /* renamed from: d */
    public static final int f17936d = 1;

    /* renamed from: e */
    public static final int f17937e = 2;

    /* renamed from: f */
    public static final int f17938f = 3;

    /* renamed from: com.google.android.exoplayer2.drm.g$d */
    /* loaded from: classes4.dex */
    public interface AbstractC6072d {
        /* renamed from: a */
        byte[] mo50670a();

        /* renamed from: b */
        String mo50669b();
    }

    /* renamed from: com.google.android.exoplayer2.drm.g$e */
    /* loaded from: classes4.dex */
    public interface AbstractC6073e {
        /* renamed from: a */
        int mo50668a();

        /* renamed from: b */
        byte[] mo50667b();
    }

    /* renamed from: com.google.android.exoplayer2.drm.g$f */
    /* loaded from: classes4.dex */
    public interface AbstractC6074f<T extends AbstractC6067f> {
        /* renamed from: a */
        void mo50666a(AbstractC6068g<? extends T> gVar, byte[] bArr, int i, int i2, @AbstractC0209ag byte[] bArr2);
    }

    /* renamed from: com.google.android.exoplayer2.drm.g$g */
    /* loaded from: classes4.dex */
    public interface AbstractC6075g<T extends AbstractC6067f> {
        /* renamed from: a */
        void m50665a(AbstractC6068g<? extends T> gVar, byte[] bArr, List<AbstractC6073e> list, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.drm.g$h */
    /* loaded from: classes4.dex */
    public interface AbstractC6076h {
        /* renamed from: a */
        byte[] mo50664a();

        /* renamed from: b */
        String mo50663b();
    }

    /* renamed from: a */
    AbstractC6072d mo50653a(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> hashMap) throws NotProvisionedException;

    /* renamed from: a */
    String mo50659a(String str);

    /* renamed from: a */
    void mo50658a(String str, String str2);

    /* renamed from: a */
    void mo50657a(String str, byte[] bArr);

    /* renamed from: a */
    void mo50655a(byte[] bArr);

    /* renamed from: a */
    byte[] mo50660a() throws MediaDrmException;

    /* renamed from: a */
    byte[] mo50654a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    /* renamed from: b */
    AbstractC6076h mo50652b();

    /* renamed from: b */
    void mo50650b(byte[] bArr) throws DeniedByServerException;

    /* renamed from: b */
    void mo50649b(byte[] bArr, byte[] bArr2);

    /* renamed from: b */
    byte[] mo50651b(String str);

    /* renamed from: c */
    Map<String, String> mo50647c(byte[] bArr);

    /* renamed from: c */
    void mo50648c();

    /* renamed from: d */
    T mo50645d(byte[] bArr) throws MediaCryptoException;

    void setOnEventListener(AbstractC6074f<? super T> fVar);

    void setOnKeyStatusChangeListener(AbstractC6075g<? super T> gVar);

    /* renamed from: com.google.android.exoplayer2.drm.g$b */
    /* loaded from: classes4.dex */
    public static final class C6070b implements AbstractC6073e {

        /* renamed from: a */
        private final int f17941a;

        /* renamed from: b */
        private final byte[] f17942b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C6070b(int i, byte[] bArr) {
            this.f17941a = i;
            this.f17942b = bArr;
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6073e
        /* renamed from: a */
        public int mo50668a() {
            return this.f17941a;
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6073e
        /* renamed from: b */
        public byte[] mo50667b() {
            return this.f17942b;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.g$a */
    /* loaded from: classes4.dex */
    public static final class C6069a implements AbstractC6072d {

        /* renamed from: a */
        private final byte[] f17939a;

        /* renamed from: b */
        private final String f17940b;

        public C6069a(byte[] bArr, String str) {
            this.f17939a = bArr;
            this.f17940b = str;
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6072d
        /* renamed from: a */
        public byte[] mo50670a() {
            return this.f17939a;
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6072d
        /* renamed from: b */
        public String mo50669b() {
            return this.f17940b;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.g$c */
    /* loaded from: classes4.dex */
    public static final class C6071c implements AbstractC6076h {

        /* renamed from: a */
        private final byte[] f17943a;

        /* renamed from: b */
        private final String f17944b;

        public C6071c(byte[] bArr, String str) {
            this.f17943a = bArr;
            this.f17944b = str;
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6076h
        /* renamed from: a */
        public byte[] mo50664a() {
            return this.f17943a;
        }

        @Override // com.google.android.exoplayer2.drm.AbstractC6068g.AbstractC6076h
        /* renamed from: b */
        public String mo50663b() {
            return this.f17944b;
        }
    }
}
