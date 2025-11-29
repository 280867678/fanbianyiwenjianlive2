package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import com.google.android.gms.internal.measurement.AbstractC3550ed.AbstractC3552b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ed */
/* loaded from: classes.dex */
public abstract class AbstractC3550ed<MessageType extends AbstractC3550ed<MessageType, BuilderType>, BuilderType extends AbstractC3552b<MessageType, BuilderType>> extends AbstractC3504cm<MessageType, BuilderType> {
    private static Map<Object, AbstractC3550ed<?, ?>> zzd = new ConcurrentHashMap();
    protected C3628gv zzb = C3628gv.m20255a();
    private int zzc = -1;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$a */
    /* loaded from: classes.dex */
    public static class C3551a<T extends AbstractC3550ed<T, ?>> extends C3508cq<T> {

        /* renamed from: a */
        private final T f22133a;

        public C3551a(T t) {
            this.f22133a = t;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$c */
    /* loaded from: classes.dex */
    static final class C3553c implements AbstractC3543dx<C3553c> {
        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: a */
        public final int mo20556a() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: b */
        public final zzim mo20553b() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: c */
        public final zzip mo20552c() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: d */
        public final boolean mo20551d() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: e */
        public final boolean mo20550e() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: a */
        public final AbstractC3590fk mo20555a(AbstractC3590fk fkVar, AbstractC3591fl flVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3543dx
        /* renamed from: a */
        public final AbstractC3596fq mo20554a(AbstractC3596fq fqVar, AbstractC3596fq fqVar2) {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$e */
    /* loaded from: classes.dex */
    public static final class C3555e {

        /* renamed from: a */
        public static final int f22137a = 1;

        /* renamed from: b */
        public static final int f22138b = 2;

        /* renamed from: c */
        public static final int f22139c = 3;

        /* renamed from: d */
        public static final int f22140d = 4;

        /* renamed from: e */
        public static final int f22141e = 5;

        /* renamed from: f */
        public static final int f22142f = 6;

        /* renamed from: g */
        public static final int f22143g = 7;

        /* renamed from: l */
        private static final /* synthetic */ int[] f22148l = {f22137a, f22138b, f22139c, f22140d, f22141e, f22142f, f22143g};

        /* renamed from: h */
        public static final int f22144h = 1;

        /* renamed from: i */
        public static final int f22145i = 2;

        /* renamed from: m */
        private static final /* synthetic */ int[] f22149m = {f22144h, f22145i};

        /* renamed from: j */
        public static final int f22146j = 1;

        /* renamed from: k */
        public static final int f22147k = 2;

        /* renamed from: n */
        private static final /* synthetic */ int[] f22150n = {f22146j, f22147k};

        /* renamed from: a */
        public static int[] m20548a() {
            return (int[]) f22148l.clone();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$f */
    /* loaded from: classes.dex */
    public static class C3556f<ContainingType extends AbstractC3591fl, Type> extends C3537dr<ContainingType, Type> {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract Object mo19291a(int i, Object obj, Object obj2);

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3554d<MessageType extends AbstractC3554d<MessageType, BuilderType>, BuilderType> extends AbstractC3550ed<MessageType, BuilderType> implements AbstractC3593fn {
        protected C3542dw<C3553c> zzc = C3542dw.m20607a();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final C3542dw<C3553c> m20549a() {
            if (this.zzc.m20594c()) {
                this.zzc = (C3542dw) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    public String toString() {
        return C3592fm.m20478a(this, super.toString());
    }

    public int hashCode() {
        if (this.zza != 0) {
            return this.zza;
        }
        this.zza = C3602fw.m20426a().m20424a((C3602fw) this).mo20411a(this);
        return this.zza;
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3552b<MessageType extends AbstractC3550ed<MessageType, BuilderType>, BuilderType extends AbstractC3552b<MessageType, BuilderType>> extends AbstractC3506co<MessageType, BuilderType> {

        /* renamed from: a */
        protected MessageType f22134a;

        /* renamed from: b */
        private final MessageType f22135b;

        /* renamed from: c */
        private boolean f22136c = false;

        /* JADX INFO: Access modifiers changed from: protected */
        public AbstractC3552b(MessageType messagetype) {
            this.f22135b = messagetype;
            this.f22134a = (MessageType) ((AbstractC3550ed) messagetype.mo19291a(C3555e.f22140d, null, null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: p */
        public final void m20559p() {
            if (this.f22136c) {
                MessageType messagetype = (MessageType) ((AbstractC3550ed) this.f22134a.mo19291a(C3555e.f22140d, null, null));
                m20565a(messagetype, this.f22134a);
                this.f22134a = messagetype;
                this.f22136c = false;
            }
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3593fn
        /* renamed from: ak */
        public final boolean mo20474ak() {
            return AbstractC3550ed.m20582a(this.f22134a, false);
        }

        /* renamed from: q */
        public MessageType mo20485s() {
            if (this.f22136c) {
                return this.f22134a;
            }
            MessageType messagetype = this.f22134a;
            C3602fw.m20426a().m20424a((C3602fw) messagetype).mo20404c(messagetype);
            this.f22136c = true;
            return this.f22134a;
        }

        /* renamed from: r */
        public final MessageType mo20484t() {
            MessageType messagetype = (MessageType) ((AbstractC3550ed) mo20485s());
            if (messagetype.mo20474ak()) {
                return messagetype;
            }
            throw new zzhw(messagetype);
        }

        /* renamed from: a */
        public final BuilderType m20566a(MessageType messagetype) {
            m20559p();
            m20565a(this.f22134a, messagetype);
            return this;
        }

        /* renamed from: a */
        private static void m20565a(MessageType messagetype, MessageType messagetype2) {
            C3602fw.m20426a().m20424a((C3602fw) messagetype).mo20405b(messagetype, messagetype2);
        }

        /* renamed from: b */
        private final BuilderType m20561b(byte[] bArr, int i, int i2, C3535dq dqVar) throws zzfo {
            m20559p();
            try {
                C3602fw.m20426a().m20424a((C3602fw) this.f22134a).mo20407a(this.f22134a, bArr, 0, i2 + 0, new C3512cu(dqVar));
                return this;
            } catch (zzfo e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzfo.m19191a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final BuilderType mo20567a(AbstractC3526dh dhVar, C3535dq dqVar) throws IOException {
            m20559p();
            try {
                C3602fw.m20426a().m20424a((C3602fw) this.f22134a).mo20410a(this.f22134a, C3531dm.m20636a(dhVar), dqVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.AbstractC3506co
        /* renamed from: a */
        protected final /* synthetic */ AbstractC3506co mo20568a(AbstractC3504cm cmVar) {
            return m20566a((AbstractC3552b<MessageType, BuilderType>) ((AbstractC3550ed) cmVar));
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3506co
        /* renamed from: a */
        public final /* synthetic */ AbstractC3506co mo20563a(byte[] bArr, int i, int i2, C3535dq dqVar) throws zzfo {
            return m20561b(bArr, 0, i2, dqVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3506co
        /* renamed from: a */
        public final /* synthetic */ AbstractC3506co mo20564a(byte[] bArr, int i, int i2) throws zzfo {
            return m20561b(bArr, 0, i2, C3535dq.m20624a());
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3506co
        /* renamed from: o */
        public final /* synthetic */ AbstractC3506co mo20560o() {
            return (AbstractC3552b) clone();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3593fn
        /* renamed from: as */
        public final /* synthetic */ AbstractC3591fl mo20473as() {
            return this.f22135b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.AbstractC3506co
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            AbstractC3552b bVar = (AbstractC3552b) this.f22135b.mo19291a(C3555e.f22141e, null, null);
            bVar.m20566a((AbstractC3552b) ((AbstractC3550ed) mo20485s()));
            return bVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((AbstractC3550ed) mo19291a(C3555e.f22142f, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return false;
        }
        return C3602fw.m20426a().m20424a((C3602fw) this).mo20408a(this, (AbstractC3550ed) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aj */
    public final <MessageType extends AbstractC3550ed<MessageType, BuilderType>, BuilderType extends AbstractC3552b<MessageType, BuilderType>> BuilderType m20574aj() {
        return (BuilderType) ((AbstractC3552b) mo19291a(C3555e.f22141e, (Object) null, (Object) null));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3593fn
    /* renamed from: ak */
    public final boolean mo20474ak() {
        return m20582a(this, Boolean.TRUE.booleanValue());
    }

    /* renamed from: al */
    public final BuilderType m20573al() {
        BuilderType buildertype = (BuilderType) ((AbstractC3552b) mo19291a(C3555e.f22141e, (Object) null, (Object) null));
        buildertype.m20566a(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3504cm
    /* renamed from: ai */
    final int mo20575ai() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3504cm
    /* renamed from: c */
    final void mo20569c(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3591fl
    /* renamed from: a */
    public final void mo20483a(zzen zzenVar) throws IOException {
        C3602fw.m20426a().m20424a((C3602fw) this).mo20409a((AbstractC3608gb) this, (AbstractC3652ho) C3534dp.m20625a(zzenVar));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3591fl
    /* renamed from: am */
    public final int mo20481am() {
        if (this.zzc == -1) {
            this.zzc = C3602fw.m20426a().m20424a((C3602fw) this).mo20406b(this);
        }
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends AbstractC3550ed<?, ?>> T m20578a(Class<T> cls) {
        AbstractC3550ed<?, ?> edVar = zzd.get(cls);
        if (edVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                edVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (edVar == null) {
            edVar = (T) ((AbstractC3550ed) ((AbstractC3550ed) C3632gz.m20238a(cls)).mo19291a(C3555e.f22142f, (Object) null, (Object) null));
            if (edVar != null) {
                zzd.put(cls, edVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) edVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <T extends AbstractC3550ed<?, ?>> void m20577a(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Object m20579a(AbstractC3591fl flVar, String str, Object[] objArr) {
        return new C3605fz(flVar, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m20576a(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    /* renamed from: a */
    protected static final <T extends AbstractC3550ed<T, ?>> boolean m20582a(T t, boolean z) {
        byte byteValue = ((Byte) t.mo19291a(C3555e.f22137a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = C3602fw.m20426a().m20424a((C3602fw) t).mo20403d(t);
        if (z) {
            t.mo19291a(C3555e.f22138b, d ? t : null, null);
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: an */
    public static AbstractC3562ej m20572an() {
        return C3559eg.m20535d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ao */
    public static AbstractC3565em m20571ao() {
        return C3580fa.m20506d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static AbstractC3565em m20580a(AbstractC3565em emVar) {
        int size = emVar.size();
        return emVar.mo20507c(size == 0 ? 10 : size << 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ap */
    public static <E> AbstractC3564el<E> m20570ap() {
        return C3607ga.m20413d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <E> AbstractC3564el<E> m20581a(AbstractC3564el<E> elVar) {
        int size = elVar.size();
        return elVar.mo20416a(size == 0 ? 10 : size << 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3591fl
    /* renamed from: aq */
    public final /* synthetic */ AbstractC3590fk mo20480aq() {
        AbstractC3552b bVar = (AbstractC3552b) mo19291a(C3555e.f22141e, (Object) null, (Object) null);
        bVar.m20566a((AbstractC3552b) this);
        return bVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3591fl
    /* renamed from: ar */
    public final /* synthetic */ AbstractC3590fk mo20479ar() {
        return (AbstractC3552b) mo19291a(C3555e.f22141e, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3593fn
    /* renamed from: as */
    public final /* synthetic */ AbstractC3591fl mo20473as() {
        return (AbstractC3550ed) mo19291a(C3555e.f22142f, (Object) null, (Object) null);
    }
}
