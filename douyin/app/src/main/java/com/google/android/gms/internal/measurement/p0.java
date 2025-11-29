package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.zzbj;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class p0 {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class c extends d4<c, a> implements n5 {
        private static final c zzf;
        private static volatile u5<c> zzg;
        private int zzc;
        private String zzd = "";
        private String zze = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<c, a> implements n5 {
            private a() {
                super(c.zzf);
            }

            /* synthetic */ a(r0 r0Var) {
                this();
            }
        }

        static {
            c cVar = new c();
            zzf = cVar;
            d4.a(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (r0.f6300a[i - 1]) {
                case 1:
                    return new c();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    u5<c> u5Var = zzg;
                    if (u5Var == null) {
                        synchronized (c.class) {
                            u5Var = zzg;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzf);
                                zzg = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final String n() {
            return this.zze;
        }

        public final String zza() {
            return this.zzd;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class a extends d4<a, C0229a> implements n5 {
        private static final a zzh;
        private static volatile u5<a> zzi;
        private int zzc;
        private String zzd = "";
        private boolean zze;
        private boolean zzf;
        private int zzg;

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.p0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0229a extends d4.b<a, C0229a> implements n5 {
            private C0229a() {
                super(a.zzh);
            }

            public final C0229a a(String str) {
                h();
                ((a) this.p0).a(str);
                return this;
            }

            public final boolean k() {
                return ((a) this.p0).n();
            }

            public final boolean l() {
                return ((a) this.p0).o();
            }

            public final boolean m() {
                return ((a) this.p0).p();
            }

            public final int n() {
                return ((a) this.p0).q();
            }

            public final String zza() {
                return ((a) this.p0).zza();
            }

            /* synthetic */ C0229a(r0 r0Var) {
                this();
            }
        }

        static {
            a aVar = new a();
            zzh = aVar;
            d4.a(a.class, aVar);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        public final boolean n() {
            return this.zze;
        }

        public final boolean o() {
            return this.zzf;
        }

        public final boolean p() {
            return (this.zzc & 8) != 0;
        }

        public final int q() {
            return this.zzg;
        }

        public final String zza() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (r0.f6300a[i - 1]) {
                case 1:
                    return new a();
                case 2:
                    return new C0229a(null);
                case 3:
                    return d4.a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\b\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0004\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    u5<a> u5Var = zzi;
                    if (u5Var == null) {
                        synchronized (a.class) {
                            u5Var = zzi;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzh);
                                zzi = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class b extends d4<b, a> implements n5 {
        private static final b zzl;
        private static volatile u5<b> zzm;
        private int zzc;
        private long zzd;
        private int zzf;
        private boolean zzk;
        private String zze = "";
        private l4<c> zzg = d4.m();
        private l4<a> zzh = d4.m();
        private l4<zzbj.a> zzi = d4.m();
        private String zzj = "";

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* loaded from: classes.dex */
        public static final class a extends d4.b<b, a> implements n5 {
            private a() {
                super(b.zzl);
            }

            public final a a(int i) {
                return ((b) this.p0).b(i);
            }

            public final List<zzbj.a> k() {
                return Collections.unmodifiableList(((b) this.p0).s());
            }

            public final a l() {
                h();
                ((b) this.p0).z();
                return this;
            }

            public final int zza() {
                return ((b) this.p0).r();
            }

            /* synthetic */ a(r0 r0Var) {
                this();
            }

            public final a a(int i, a.C0229a aVar) {
                h();
                ((b) this.p0).a(i, aVar);
                return this;
            }
        }

        static {
            b bVar = new b();
            zzl = bVar;
            d4.a(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(int i, a.C0229a aVar) {
            if (!this.zzh.zza()) {
                this.zzh = d4.a(this.zzh);
            }
            this.zzh.set(i, (a) aVar.u());
        }

        public static a w() {
            return zzl.i();
        }

        public static b x() {
            return zzl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void z() {
            this.zzi = d4.m();
        }

        public final a b(int i) {
            return this.zzh.get(i);
        }

        public final long n() {
            return this.zzd;
        }

        public final boolean o() {
            return (this.zzc & 2) != 0;
        }

        public final String p() {
            return this.zze;
        }

        public final List<c> q() {
            return this.zzg;
        }

        public final int r() {
            return this.zzh.size();
        }

        public final List<zzbj.a> s() {
            return this.zzi;
        }

        public final boolean v() {
            return this.zzk;
        }

        public final boolean zza() {
            return (this.zzc & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.d4
        public final Object a(int i, Object obj, Object obj2) {
            switch (r0.f6300a[i - 1]) {
                case 1:
                    return new b();
                case 2:
                    return new a(null);
                case 3:
                    return d4.a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\u0004\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\b\u0003\b\u0007\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", c.class, "zzh", a.class, "zzi", zzbj.a.class, "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    u5<b> u5Var = zzm;
                    if (u5Var == null) {
                        synchronized (b.class) {
                            u5Var = zzm;
                            if (u5Var == null) {
                                u5Var = new d4.a<>(zzl);
                                zzm = u5Var;
                            }
                        }
                    }
                    return u5Var;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
