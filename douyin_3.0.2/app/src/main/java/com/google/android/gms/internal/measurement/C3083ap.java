package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.google.android.gms.internal.measurement.zzbj;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ap */
/* loaded from: classes.dex */
public final class C3083ap {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ap$a */
    /* loaded from: classes.dex */
    public static final class C3084a extends AbstractC3187ed<C3084a, C3085a> implements AbstractC3230fn {
        private static final C3084a zzh;
        private static volatile AbstractC3237fu<C3084a> zzi;
        private int zzc;
        private String zzd = "";
        private boolean zze;
        private boolean zzf;
        private int zzg;

        private C3084a() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.ap$a$a */
        /* loaded from: classes.dex */
        public static final class C3085a extends AbstractC3187ed.AbstractC3189b<C3084a, C3085a> implements AbstractC3230fn {
            private C3085a() {
                super(C3084a.zzh);
            }

            /* renamed from: a */
            public final String m18212a() {
                return ((C3084a) this.f20108a).m18220a();
            }

            /* renamed from: a */
            public final C3085a m18211a(String str) {
                m17974p();
                ((C3084a) this.f20108a).m18218a(str);
                return this;
            }

            /* renamed from: b */
            public final boolean m18210b() {
                return ((C3084a) this.f20108a).m18217b();
            }

            /* renamed from: c */
            public final boolean m18209c() {
                return ((C3084a) this.f20108a).m18216c();
            }

            /* renamed from: d */
            public final boolean m18208d() {
                return ((C3084a) this.f20108a).m18215d();
            }

            /* renamed from: e */
            public final int m18207e() {
                return ((C3084a) this.f20108a).m18214e();
            }

            /* synthetic */ C3085a(C3091ar arVar) {
                this();
            }
        }

        /* renamed from: a */
        public final String m18220a() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m18218a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: b */
        public final boolean m18217b() {
            return this.zze;
        }

        /* renamed from: c */
        public final boolean m18216c() {
            return this.zzf;
        }

        /* renamed from: d */
        public final boolean m18215d() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: e */
        public final int m18214e() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3091ar.f19946a[i - 1]) {
                case 1:
                    return new C3084a();
                case 2:
                    return new C3085a(null);
                case 3:
                    return m17994a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\b\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0004\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3237fu<C3084a> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (C3084a.class) {
                            fuVar = zzi;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzh);
                                zzi = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            C3084a aVar = new C3084a();
            zzh = aVar;
            AbstractC3187ed.m17992a(C3084a.class, aVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ap$b */
    /* loaded from: classes.dex */
    public static final class C3086b extends AbstractC3187ed<C3086b, C3087a> implements AbstractC3230fn {
        private static final C3086b zzl;
        private static volatile AbstractC3237fu<C3086b> zzm;
        private int zzc;
        private long zzd;
        private int zzf;
        private boolean zzk;
        private String zze = "";
        private AbstractC3201el<C3088c> zzg = m17985ap();
        private AbstractC3201el<C3084a> zzh = m17985ap();
        private AbstractC3201el<zzbj.C3438a> zzi = m17985ap();
        private String zzj = "";

        private C3086b() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.ap$b$a */
        /* loaded from: classes.dex */
        public static final class C3087a extends AbstractC3187ed.AbstractC3189b<C3086b, C3087a> implements AbstractC3230fn {
            private C3087a() {
                super(C3086b.zzl);
            }

            /* renamed from: a */
            public final int m18190a() {
                return ((C3086b) this.f20108a).m18197f();
            }

            /* renamed from: a */
            public final C3084a m18189a(int i) {
                return ((C3086b) this.f20108a).m18205a(i);
            }

            /* renamed from: a */
            public final C3087a m18188a(int i, C3084a.C3085a aVar) {
                m17974p();
                ((C3086b) this.f20108a).m18204a(i, aVar);
                return this;
            }

            /* renamed from: b */
            public final List<zzbj.C3438a> m18187b() {
                return Collections.unmodifiableList(((C3086b) this.f20108a).m18196g());
            }

            /* renamed from: c */
            public final C3087a m18186c() {
                m17974p();
                ((C3086b) this.f20108a).m18191l();
                return this;
            }

            /* synthetic */ C3087a(C3091ar arVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m18206a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final long m18201b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final boolean m18200c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final String m18199d() {
            return this.zze;
        }

        /* renamed from: e */
        public final List<C3088c> m18198e() {
            return this.zzg;
        }

        /* renamed from: f */
        public final int m18197f() {
            return this.zzh.size();
        }

        /* renamed from: a */
        public final C3084a m18205a(int i) {
            return this.zzh.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m18204a(int i, C3084a.C3085a aVar) {
            if (!this.zzh.mo17937a()) {
                this.zzh = AbstractC3187ed.m17996a(this.zzh);
            }
            this.zzh.set(i, (C3084a) ((AbstractC3187ed) aVar.mo17899t()));
        }

        /* renamed from: g */
        public final List<zzbj.C3438a> m18196g() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m18191l() {
            this.zzi = m17985ap();
        }

        /* renamed from: h */
        public final boolean m18195h() {
            return this.zzk;
        }

        /* renamed from: i */
        public static C3087a m18194i() {
            return zzl.m17989aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3091ar.f19946a[i - 1]) {
                case 1:
                    return new C3086b();
                case 2:
                    return new C3087a(null);
                case 3:
                    return m17994a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\u0004\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\b\u0003\b\u0007\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", C3088c.class, "zzh", C3084a.class, "zzi", zzbj.C3438a.class, "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    AbstractC3237fu<C3086b> fuVar = zzm;
                    if (fuVar == null) {
                        synchronized (C3086b.class) {
                            fuVar = zzm;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzl);
                                zzm = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* renamed from: j */
        public static C3086b m18193j() {
            return zzl;
        }

        static {
            C3086b bVar = new C3086b();
            zzl = bVar;
            AbstractC3187ed.m17992a(C3086b.class, bVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ap$c */
    /* loaded from: classes.dex */
    public static final class C3088c extends AbstractC3187ed<C3088c, C3089a> implements AbstractC3230fn {
        private static final C3088c zzf;
        private static volatile AbstractC3237fu<C3088c> zzg;
        private int zzc;
        private String zzd = "";
        private String zze = "";

        private C3088c() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.ap$c$a */
        /* loaded from: classes.dex */
        public static final class C3089a extends AbstractC3187ed.AbstractC3189b<C3088c, C3089a> implements AbstractC3230fn {
            private C3089a() {
                super(C3088c.zzf);
            }

            /* synthetic */ C3089a(C3091ar arVar) {
                this();
            }
        }

        /* renamed from: a */
        public final String m18185a() {
            return this.zzd;
        }

        /* renamed from: b */
        public final String m18184b() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3187ed
        /* renamed from: a */
        public final Object mo16706a(int i, Object obj, Object obj2) {
            switch (C3091ar.f19946a[i - 1]) {
                case 1:
                    return new C3088c();
                case 2:
                    return new C3089a(null);
                case 3:
                    return m17994a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3237fu<C3088c> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3088c.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3187ed.C3188a<>(zzf);
                                zzg = fuVar;
                            }
                        }
                    }
                    return fuVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            C3088c cVar = new C3088c();
            zzf = cVar;
            AbstractC3187ed.m17992a(C3088c.class, cVar);
        }
    }
}
