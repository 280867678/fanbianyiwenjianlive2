package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.google.android.gms.internal.measurement.AbstractC3187ed.AbstractC3189b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ed */
/* loaded from: classes.dex */
public abstract class AbstractC3187ed<MessageType extends AbstractC3187ed<MessageType, BuilderType>, BuilderType extends AbstractC3189b<MessageType, BuilderType>> extends AbstractC3141cm<MessageType, BuilderType> {
    private static Map<Object, AbstractC3187ed<?, ?>> zzd = new ConcurrentHashMap();
    protected C3265gv zzb = C3265gv.m17670a();
    private int zzc = -1;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$a */
    /* loaded from: classes.dex */
    public static class C3188a<T extends AbstractC3187ed<T, ?>> extends C3145cq<T> {

        /* renamed from: a */
        private final T f20107a;

        public C3188a(T t) {
            this.f20107a = t;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$c */
    /* loaded from: classes.dex */
    static final class C3190c implements AbstractC3180dx<C3190c> {
        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: a */
        public final int mo17971a() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: b */
        public final zzim mo17968b() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: c */
        public final zzip mo17967c() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: d */
        public final boolean mo17966d() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: e */
        public final boolean mo17965e() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: a */
        public final AbstractC3227fk mo17970a(AbstractC3227fk fkVar, AbstractC3228fl flVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3180dx
        /* renamed from: a */
        public final AbstractC3233fq mo17969a(AbstractC3233fq fqVar, AbstractC3233fq fqVar2) {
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
    public static final class C3192e {

        /* renamed from: a */
        public static final int f20111a = 1;

        /* renamed from: b */
        public static final int f20112b = 2;

        /* renamed from: c */
        public static final int f20113c = 3;

        /* renamed from: d */
        public static final int f20114d = 4;

        /* renamed from: e */
        public static final int f20115e = 5;

        /* renamed from: f */
        public static final int f20116f = 6;

        /* renamed from: g */
        public static final int f20117g = 7;

        /* renamed from: l */
        private static final /* synthetic */ int[] f20122l = {f20111a, f20112b, f20113c, f20114d, f20115e, f20116f, f20117g};

        /* renamed from: h */
        public static final int f20118h = 1;

        /* renamed from: i */
        public static final int f20119i = 2;

        /* renamed from: m */
        private static final /* synthetic */ int[] f20123m = {f20118h, f20119i};

        /* renamed from: j */
        public static final int f20120j = 1;

        /* renamed from: k */
        public static final int f20121k = 2;

        /* renamed from: n */
        private static final /* synthetic */ int[] f20124n = {f20120j, f20121k};

        /* renamed from: a */
        public static int[] m17963a() {
            return (int[]) f20122l.clone();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$f */
    /* loaded from: classes.dex */
    public static class C3193f<ContainingType extends AbstractC3228fl, Type> extends C3174dr<ContainingType, Type> {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract Object mo16706a(int i, Object obj, Object obj2);

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3191d<MessageType extends AbstractC3191d<MessageType, BuilderType>, BuilderType> extends AbstractC3187ed<MessageType, BuilderType> implements AbstractC3230fn {
        protected C3179dw<C3190c> zzc = C3179dw.m18022a();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public final C3179dw<C3190c> m17964a() {
            if (this.zzc.m18009c()) {
                this.zzc = (C3179dw) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    public String toString() {
        return C3229fm.m17893a(this, super.toString());
    }

    public int hashCode() {
        if (this.zza != 0) {
            return this.zza;
        }
        this.zza = C3239fw.m17841a().m17839a((C3239fw) this).mo17826a(this);
        return this.zza;
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.ed$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3189b<MessageType extends AbstractC3187ed<MessageType, BuilderType>, BuilderType extends AbstractC3189b<MessageType, BuilderType>> extends AbstractC3143co<MessageType, BuilderType> {

        /* renamed from: a */
        protected MessageType f20108a;

        /* renamed from: b */
        private final MessageType f20109b;

        /* renamed from: c */
        private boolean f20110c = false;

        /* JADX INFO: Access modifiers changed from: protected */
        public AbstractC3189b(MessageType messagetype) {
            this.f20109b = messagetype;
            this.f20108a = (MessageType) ((AbstractC3187ed) messagetype.mo16706a(C3192e.f20114d, null, null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: p */
        public final void m17974p() {
            if (this.f20110c) {
                MessageType messagetype = (MessageType) ((AbstractC3187ed) this.f20108a.mo16706a(C3192e.f20114d, null, null));
                m17980a(messagetype, this.f20108a);
                this.f20108a = messagetype;
                this.f20110c = false;
            }
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3230fn
        /* renamed from: ak */
        public final boolean mo17889ak() {
            return AbstractC3187ed.m17997a(this.f20108a, false);
        }

        /* renamed from: q */
        public MessageType mo17900s() {
            if (this.f20110c) {
                return this.f20108a;
            }
            MessageType messagetype = this.f20108a;
            C3239fw.m17841a().m17839a((C3239fw) messagetype).mo17819c(messagetype);
            this.f20110c = true;
            return this.f20108a;
        }

        /* renamed from: r */
        public final MessageType mo17899t() {
            MessageType messagetype = (MessageType) ((AbstractC3187ed) mo17900s());
            if (messagetype.mo17889ak()) {
                return messagetype;
            }
            throw new zzhw(messagetype);
        }

        /* renamed from: a */
        public final BuilderType m17981a(MessageType messagetype) {
            m17974p();
            m17980a(this.f20108a, messagetype);
            return this;
        }

        /* renamed from: a */
        private static void m17980a(MessageType messagetype, MessageType messagetype2) {
            C3239fw.m17841a().m17839a((C3239fw) messagetype).mo17820b(messagetype, messagetype2);
        }

        /* renamed from: b */
        private final BuilderType m17976b(byte[] bArr, int i, int i2, C3172dq dqVar) throws zzfo {
            m17974p();
            try {
                C3239fw.m17841a().m17839a((C3239fw) this.f20108a).mo17822a(this.f20108a, bArr, 0, i2 + 0, new C3149cu(dqVar));
                return this;
            } catch (zzfo e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzfo.m16606a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final BuilderType mo17982a(AbstractC3163dh dhVar, C3172dq dqVar) throws IOException {
            m17974p();
            try {
                C3239fw.m17841a().m17839a((C3239fw) this.f20108a).mo17825a(this.f20108a, C3168dm.m18051a(dhVar), dqVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.AbstractC3143co
        /* renamed from: a */
        protected final /* synthetic */ AbstractC3143co mo17983a(AbstractC3141cm cmVar) {
            return m17981a((AbstractC3189b<MessageType, BuilderType>) ((AbstractC3187ed) cmVar));
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3143co
        /* renamed from: a */
        public final /* synthetic */ AbstractC3143co mo17978a(byte[] bArr, int i, int i2, C3172dq dqVar) throws zzfo {
            return m17976b(bArr, 0, i2, dqVar);
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3143co
        /* renamed from: a */
        public final /* synthetic */ AbstractC3143co mo17979a(byte[] bArr, int i, int i2) throws zzfo {
            return m17976b(bArr, 0, i2, C3172dq.m18039a());
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3143co
        /* renamed from: o */
        public final /* synthetic */ AbstractC3143co mo17975o() {
            return (AbstractC3189b) clone();
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3230fn
        /* renamed from: as */
        public final /* synthetic */ AbstractC3228fl mo17888as() {
            return this.f20109b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.AbstractC3143co
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            AbstractC3189b bVar = (AbstractC3189b) this.f20109b.mo16706a(C3192e.f20115e, null, null);
            bVar.m17981a((AbstractC3189b) ((AbstractC3187ed) mo17900s()));
            return bVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((AbstractC3187ed) mo16706a(C3192e.f20116f, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return false;
        }
        return C3239fw.m17841a().m17839a((C3239fw) this).mo17823a(this, (AbstractC3187ed) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aj */
    public final <MessageType extends AbstractC3187ed<MessageType, BuilderType>, BuilderType extends AbstractC3189b<MessageType, BuilderType>> BuilderType m17989aj() {
        return (BuilderType) ((AbstractC3189b) mo16706a(C3192e.f20115e, (Object) null, (Object) null));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3230fn
    /* renamed from: ak */
    public final boolean mo17889ak() {
        return m17997a(this, Boolean.TRUE.booleanValue());
    }

    /* renamed from: al */
    public final BuilderType m17988al() {
        BuilderType buildertype = (BuilderType) ((AbstractC3189b) mo16706a(C3192e.f20115e, (Object) null, (Object) null));
        buildertype.m17981a(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3141cm
    /* renamed from: ai */
    final int mo17990ai() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3141cm
    /* renamed from: c */
    final void mo17984c(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3228fl
    /* renamed from: a */
    public final void mo17898a(zzen zzenVar) throws IOException {
        C3239fw.m17841a().m17839a((C3239fw) this).mo17824a((AbstractC3245gb) this, (AbstractC3289ho) C3171dp.m18040a(zzenVar));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3228fl
    /* renamed from: am */
    public final int mo17896am() {
        if (this.zzc == -1) {
            this.zzc = C3239fw.m17841a().m17839a((C3239fw) this).mo17821b(this);
        }
        return this.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends AbstractC3187ed<?, ?>> T m17993a(Class<T> cls) {
        AbstractC3187ed<?, ?> edVar = zzd.get(cls);
        if (edVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                edVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (edVar == null) {
            edVar = (T) ((AbstractC3187ed) ((AbstractC3187ed) C3269gz.m17653a(cls)).mo16706a(C3192e.f20116f, (Object) null, (Object) null));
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
    public static <T extends AbstractC3187ed<?, ?>> void m17992a(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Object m17994a(AbstractC3228fl flVar, String str, Object[] objArr) {
        return new C3242fz(flVar, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m17991a(Method method, Object obj, Object... objArr) {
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
    protected static final <T extends AbstractC3187ed<T, ?>> boolean m17997a(T t, boolean z) {
        byte byteValue = ((Byte) t.mo16706a(C3192e.f20111a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = C3239fw.m17841a().m17839a((C3239fw) t).mo17818d(t);
        if (z) {
            t.mo16706a(C3192e.f20112b, d ? t : null, null);
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: an */
    public static AbstractC3199ej m17987an() {
        return C3196eg.m17950d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ao */
    public static AbstractC3202em m17986ao() {
        return C3217fa.m17921d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static AbstractC3202em m17995a(AbstractC3202em emVar) {
        int size = emVar.size();
        return emVar.mo17922c(size == 0 ? 10 : size << 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ap */
    public static <E> AbstractC3201el<E> m17985ap() {
        return C3244ga.m17828d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <E> AbstractC3201el<E> m17996a(AbstractC3201el<E> elVar) {
        int size = elVar.size();
        return elVar.mo17831a(size == 0 ? 10 : size << 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3228fl
    /* renamed from: aq */
    public final /* synthetic */ AbstractC3227fk mo17895aq() {
        AbstractC3189b bVar = (AbstractC3189b) mo16706a(C3192e.f20115e, (Object) null, (Object) null);
        bVar.m17981a((AbstractC3189b) this);
        return bVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3228fl
    /* renamed from: ar */
    public final /* synthetic */ AbstractC3227fk mo17894ar() {
        return (AbstractC3189b) mo16706a(C3192e.f20115e, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3230fn
    /* renamed from: as */
    public final /* synthetic */ AbstractC3228fl mo17888as() {
        return (AbstractC3187ed) mo16706a(C3192e.f20116f, (Object) null, (Object) null);
    }
}
