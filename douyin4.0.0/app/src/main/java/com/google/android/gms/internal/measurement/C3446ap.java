package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import com.google.android.gms.internal.measurement.zzbj;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ap */
/* loaded from: classes.dex */
public final class C3446ap {

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ap$a */
    /* loaded from: classes.dex */
    public static final class C3447a extends AbstractC3550ed<C3447a, C3448a> implements AbstractC3593fn {
        private static final C3447a zzh;
        private static volatile AbstractC3600fu<C3447a> zzi;
        private int zzc;
        private String zzd = "";
        private boolean zze;
        private boolean zzf;
        private int zzg;

        private C3447a() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.ap$a$a */
        /* loaded from: classes.dex */
        public static final class C3448a extends AbstractC3550ed.AbstractC3552b<C3447a, C3448a> implements AbstractC3593fn {
            private C3448a() {
                super(C3447a.zzh);
            }

            /* renamed from: a */
            public final String m20797a() {
                return ((C3447a) this.f22134a).m20805a();
            }

            /* renamed from: a */
            public final C3448a m20796a(String str) {
                m20559p();
                ((C3447a) this.f22134a).m20803a(str);
                return this;
            }

            /* renamed from: b */
            public final boolean m20795b() {
                return ((C3447a) this.f22134a).m20802b();
            }

            /* renamed from: c */
            public final boolean m20794c() {
                return ((C3447a) this.f22134a).m20801c();
            }

            /* renamed from: d */
            public final boolean m20793d() {
                return ((C3447a) this.f22134a).m20800d();
            }

            /* renamed from: e */
            public final int m20792e() {
                return ((C3447a) this.f22134a).m20799e();
            }

            /* synthetic */ C3448a(C3454ar arVar) {
                this();
            }
        }

        /* renamed from: a */
        public final String m20805a() {
            return this.zzd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m20803a(String str) {
            if (str != null) {
                this.zzc |= 1;
                this.zzd = str;
                return;
            }
            throw new NullPointerException();
        }

        /* renamed from: b */
        public final boolean m20802b() {
            return this.zze;
        }

        /* renamed from: c */
        public final boolean m20801c() {
            return this.zzf;
        }

        /* renamed from: d */
        public final boolean m20800d() {
            return (this.zzc & 8) != 0;
        }

        /* renamed from: e */
        public final int m20799e() {
            return this.zzg;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3454ar.f21972a[i - 1]) {
                case 1:
                    return new C3447a();
                case 2:
                    return new C3448a(null);
                case 3:
                    return m20579a(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\b\u0000\u0002\u0007\u0001\u0003\u0007\u0002\u0004\u0004\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                case 4:
                    return zzh;
                case 5:
                    AbstractC3600fu<C3447a> fuVar = zzi;
                    if (fuVar == null) {
                        synchronized (C3447a.class) {
                            fuVar = zzi;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzh);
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
            C3447a aVar = new C3447a();
            zzh = aVar;
            AbstractC3550ed.m20577a(C3447a.class, aVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ap$b */
    /* loaded from: classes.dex */
    public static final class C3449b extends AbstractC3550ed<C3449b, C3450a> implements AbstractC3593fn {
        private static final C3449b zzl;
        private static volatile AbstractC3600fu<C3449b> zzm;
        private int zzc;
        private long zzd;
        private int zzf;
        private boolean zzk;
        private String zze = "";
        private AbstractC3564el<C3451c> zzg = m20570ap();
        private AbstractC3564el<C3447a> zzh = m20570ap();
        private AbstractC3564el<zzbj.C3801a> zzi = m20570ap();
        private String zzj = "";

        private C3449b() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.ap$b$a */
        /* loaded from: classes.dex */
        public static final class C3450a extends AbstractC3550ed.AbstractC3552b<C3449b, C3450a> implements AbstractC3593fn {
            private C3450a() {
                super(C3449b.zzl);
            }

            /* renamed from: a */
            public final int m20775a() {
                return ((C3449b) this.f22134a).m20782f();
            }

            /* renamed from: a */
            public final C3447a m20774a(int i) {
                return ((C3449b) this.f22134a).m20790a(i);
            }

            /* renamed from: a */
            public final C3450a m20773a(int i, C3447a.C3448a aVar) {
                m20559p();
                ((C3449b) this.f22134a).m20789a(i, aVar);
                return this;
            }

            /* renamed from: b */
            public final List<zzbj.C3801a> m20772b() {
                return Collections.unmodifiableList(((C3449b) this.f22134a).m20781g());
            }

            /* renamed from: c */
            public final C3450a m20771c() {
                m20559p();
                ((C3449b) this.f22134a).m20776l();
                return this;
            }

            /* synthetic */ C3450a(C3454ar arVar) {
                this();
            }
        }

        /* renamed from: a */
        public final boolean m20791a() {
            return (this.zzc & 1) != 0;
        }

        /* renamed from: b */
        public final long m20786b() {
            return this.zzd;
        }

        /* renamed from: c */
        public final boolean m20785c() {
            return (this.zzc & 2) != 0;
        }

        /* renamed from: d */
        public final String m20784d() {
            return this.zze;
        }

        /* renamed from: e */
        public final List<C3451c> m20783e() {
            return this.zzg;
        }

        /* renamed from: f */
        public final int m20782f() {
            return this.zzh.size();
        }

        /* renamed from: a */
        public final C3447a m20790a(int i) {
            return this.zzh.get(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public final void m20789a(int i, C3447a.C3448a aVar) {
            if (!this.zzh.mo20522a()) {
                this.zzh = AbstractC3550ed.m20581a(this.zzh);
            }
            this.zzh.set(i, (C3447a) ((AbstractC3550ed) aVar.mo20484t()));
        }

        /* renamed from: g */
        public final List<zzbj.C3801a> m20781g() {
            return this.zzi;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: l */
        public final void m20776l() {
            this.zzi = m20570ap();
        }

        /* renamed from: h */
        public final boolean m20780h() {
            return this.zzk;
        }

        /* renamed from: i */
        public static C3450a m20779i() {
            return zzl.m20574aj();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3454ar.f21972a[i - 1]) {
                case 1:
                    return new C3449b();
                case 2:
                    return new C3450a(null);
                case 3:
                    return m20579a(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\u0004\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\b\u0003\b\u0007\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", C3451c.class, "zzh", C3447a.class, "zzi", zzbj.C3801a.class, "zzj", "zzk"});
                case 4:
                    return zzl;
                case 5:
                    AbstractC3600fu<C3449b> fuVar = zzm;
                    if (fuVar == null) {
                        synchronized (C3449b.class) {
                            fuVar = zzm;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzl);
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
        public static C3449b m20778j() {
            return zzl;
        }

        static {
            C3449b bVar = new C3449b();
            zzl = bVar;
            AbstractC3550ed.m20577a(C3449b.class, bVar);
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ap$c */
    /* loaded from: classes.dex */
    public static final class C3451c extends AbstractC3550ed<C3451c, C3452a> implements AbstractC3593fn {
        private static final C3451c zzf;
        private static volatile AbstractC3600fu<C3451c> zzg;
        private int zzc;
        private String zzd = "";
        private String zze = "";

        private C3451c() {
        }

        /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
        /* renamed from: com.google.android.gms.internal.measurement.ap$c$a */
        /* loaded from: classes.dex */
        public static final class C3452a extends AbstractC3550ed.AbstractC3552b<C3451c, C3452a> implements AbstractC3593fn {
            private C3452a() {
                super(C3451c.zzf);
            }

            /* synthetic */ C3452a(C3454ar arVar) {
                this();
            }
        }

        /* renamed from: a */
        public final String m20770a() {
            return this.zzd;
        }

        /* renamed from: b */
        public final String m20769b() {
            return this.zze;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.measurement.AbstractC3550ed
        /* renamed from: a */
        public final Object mo19291a(int i, Object obj, Object obj2) {
            switch (C3454ar.f21972a[i - 1]) {
                case 1:
                    return new C3451c();
                case 2:
                    return new C3452a(null);
                case 3:
                    return m20579a(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\b\u0000\u0002\b\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    AbstractC3600fu<C3451c> fuVar = zzg;
                    if (fuVar == null) {
                        synchronized (C3451c.class) {
                            fuVar = zzg;
                            if (fuVar == null) {
                                fuVar = new AbstractC3550ed.C3551a<>(zzf);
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
            C3451c cVar = new C3451c();
            zzf = cVar;
            AbstractC3550ed.m20577a(C3451c.class, cVar);
        }
    }
}
