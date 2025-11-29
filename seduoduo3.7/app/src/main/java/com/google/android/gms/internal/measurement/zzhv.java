package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import com.google.android.gms.internal.measurement.zzhv.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzhv<MessageType extends zzhv<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzgd<MessageType, BuilderType> {
    public static Map<Object, zzhv<?, ?>> zzd = new ConcurrentHashMap();
    public zzkq zzb = zzkq.m23241a();
    public int zzc = -1;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static class zza<T extends zzhv<T, ?>> extends zzgh<T> {

        /* renamed from: b */
        public final T f20645b;

        public zza(T t) {
            this.f20645b = t;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    static final class zzc implements zzhq<zzc> {
        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: a */
        public final zzjf mo23556a(zzjf zzjfVar, zzjg zzjgVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: b */
        public final int mo23554b() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: l */
        public final zzle mo23553l() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: m */
        public final zzlh mo23552m() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: n */
        public final boolean mo23551n() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: o */
        public final boolean mo23550o() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzhq
        /* renamed from: a */
        public final zzjl mo23555a(zzjl zzjlVar, zzjl zzjlVar2) {
            throw new NoSuchMethodError();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static abstract class zzd<MessageType extends zzd<MessageType, BuilderType>, BuilderType> extends zzhv<MessageType, BuilderType> implements zzji {
        public zzho<zzc> zzc = zzho.m23608a();

        /* renamed from: b */
        public final zzho<zzc> m23549b() {
            if (this.zzc.m23595c()) {
                this.zzc = (zzho) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static final class zze {

        /* renamed from: a */
        public static final int f20649a = 1;

        /* renamed from: b */
        public static final int f20650b = 2;

        /* renamed from: c */
        public static final int f20651c = 3;

        /* renamed from: d */
        public static final int f20652d = 4;

        /* renamed from: e */
        public static final int f20653e = 5;

        /* renamed from: f */
        public static final int f20654f = 6;

        /* renamed from: g */
        public static final int f20655g = 7;

        /* renamed from: h */
        public static final /* synthetic */ int[] f20656h = {f20649a, f20650b, f20651c, f20652d, f20653e, f20654f, f20655g};

        /* renamed from: i */
        public static final int f20657i = 1;

        /* renamed from: j */
        public static final int f20658j = 2;

        /* renamed from: k */
        public static final /* synthetic */ int[] f20659k = {f20657i, f20658j};

        /* renamed from: l */
        public static final int f20660l = 1;

        /* renamed from: m */
        public static final int f20661m = 2;

        /* renamed from: n */
        public static final /* synthetic */ int[] f20662n = {f20660l, f20661m};

        /* renamed from: a */
        public static int[] m23548a() {
            return (int[]) f20656h.clone();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static class zzf<ContainingType extends zzjg, Type> extends zzhj<ContainingType, Type> {
    }

    /* renamed from: l */
    public static zzib m23571l() {
        return zzhy.m23534e();
    }

    /* renamed from: m */
    public static zzie m23570m() {
        return zziu.m23495e();
    }

    /* renamed from: n */
    public static <E> zzid<E> m23569n() {
        return zzju.m23401e();
    }

    /* renamed from: a */
    public abstract Object mo23582a(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.zzji
    /* renamed from: a */
    public final boolean mo23457a() {
        return m23581a(this, Boolean.TRUE.booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzji
    /* renamed from: c */
    public final /* synthetic */ zzjg mo23456c() {
        return (zzhv) mo23582a(zze.f20654f, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    /* renamed from: e */
    public final int mo23464e() {
        if (this.zzc == -1) {
            this.zzc = zzjr.m23409a().m23407a((zzjr) this).mo23391d(this);
        }
        return this.zzc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzjr.m23409a().m23407a((zzjr) this).mo23397a(this, (zzhv) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    /* renamed from: f */
    public final /* synthetic */ zzjf mo23463f() {
        zzb zzbVar = (zzb) mo23582a(zze.f20653e, (Object) null, (Object) null);
        zzbVar.m23566a((zzb) this);
        return zzbVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    /* renamed from: g */
    public final /* synthetic */ zzjf mo23462g() {
        return (zzb) mo23582a(zze.f20653e, (Object) null, (Object) null);
    }

    public int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        this.zza = zzjr.m23409a().m23407a((zzjr) this).mo23400a(this);
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzgd
    /* renamed from: i */
    public final int mo23574i() {
        return this.zzc;
    }

    /* renamed from: j */
    public final <MessageType extends zzhv<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType m23573j() {
        return (BuilderType) mo23582a(zze.f20653e, (Object) null, (Object) null);
    }

    /* renamed from: k */
    public final BuilderType m23572k() {
        BuilderType buildertype = (BuilderType) mo23582a(zze.f20653e, (Object) null, (Object) null);
        buildertype.m23566a(this);
        return buildertype;
    }

    public String toString() {
        return zzjh.m23461a(this, super.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zzgd
    /* renamed from: a */
    public final void mo23583a(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzjg
    /* renamed from: a */
    public final void mo23466a(zzhf zzhfVar) throws IOException {
        zzjr.m23409a().m23407a((zzjr) this).mo23398a((zzjv) this, (zzlk) zzhh.m23625a(zzhfVar));
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static abstract class zzb<MessageType extends zzhv<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzgf<MessageType, BuilderType> {

        /* renamed from: a */
        public final MessageType f20646a;

        /* renamed from: b */
        public MessageType f20647b;

        /* renamed from: c */
        public boolean f20648c = false;

        public zzb(MessageType messagetype) {
            this.f20646a = messagetype;
            this.f20647b = (MessageType) messagetype.mo23582a(zze.f20652d, null, null);
        }

        /* renamed from: a */
        public final BuilderType m23566a(MessageType messagetype) {
            if (this.f20648c) {
                m23559i();
                this.f20648c = false;
            }
            m23565a(this.f20647b, messagetype);
            return this;
        }

        /* renamed from: b */
        public final BuilderType m23561b(byte[] bArr, int i, int i2, zzhi zzhiVar) throws zzig {
            if (this.f20648c) {
                m23559i();
                this.f20648c = false;
            }
            try {
                zzjr.m23409a().m23407a((zzjr) this.f20647b).mo23396a(this.f20647b, bArr, 0, i2, new zzgl(zzhiVar));
                return this;
            } catch (zzig e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzig.m23525b();
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzji
        /* renamed from: c */
        public final /* synthetic */ zzjg mo23456c() {
            return this.f20646a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.zzgf
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.f20646a.mo23582a(zze.f20653e, null, null);
            zzbVar.m23566a((zzb) ((zzhv) mo23471B()));
            return zzbVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzgf
        /* renamed from: h */
        public final /* synthetic */ zzgf mo23560h() {
            return (zzb) clone();
        }

        /* renamed from: i */
        public void m23559i() {
            MessageType messagetype = (MessageType) this.f20647b.mo23582a(zze.f20652d, null, null);
            m23565a(messagetype, this.f20647b);
            this.f20647b = messagetype;
        }

        /* renamed from: j */
        public MessageType mo23471B() {
            if (this.f20648c) {
                return this.f20647b;
            }
            MessageType messagetype = this.f20647b;
            zzjr.m23409a().m23407a((zzjr) messagetype).mo23392c(messagetype);
            this.f20648c = true;
            return this.f20647b;
        }

        /* renamed from: k */
        public final MessageType mo23467z() {
            MessageType messagetype = (MessageType) mo23471B();
            if (messagetype.mo23457a()) {
                return messagetype;
            }
            throw new zzko(messagetype);
        }

        /* renamed from: a */
        public static void m23565a(MessageType messagetype, MessageType messagetype2) {
            zzjr.m23409a().m23407a((zzjr) messagetype).mo23393b(messagetype, messagetype2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.zzgf
        /* renamed from: a */
        public final /* synthetic */ zzgf mo23568a(zzgd zzgdVar) {
            return m23566a((zzb<MessageType, BuilderType>) ((zzhv) zzgdVar));
        }

        @Override // com.google.android.gms.internal.measurement.zzgf
        /* renamed from: a */
        public final /* synthetic */ zzgf mo23563a(byte[] bArr, int i, int i2, zzhi zzhiVar) throws zzig {
            m23561b(bArr, 0, i2, zzhiVar);
            return this;
        }

        /* renamed from: b */
        public final BuilderType m23562b(zzgy zzgyVar, zzhi zzhiVar) throws IOException {
            if (this.f20648c) {
                m23559i();
                this.f20648c = false;
            }
            try {
                zzjr.m23409a().m23407a((zzjr) this.f20647b).mo23399a(this.f20647b, zzhd.m23721a(zzgyVar), zzhiVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzgf
        /* renamed from: a */
        public final /* synthetic */ zzgf mo23564a(byte[] bArr, int i, int i2) throws zzig {
            m23561b(bArr, 0, i2, zzhi.m23624a());
            return this;
        }

        @Override // com.google.android.gms.internal.measurement.zzgf
        /* renamed from: a */
        public final /* synthetic */ zzgf mo23567a(zzgy zzgyVar, zzhi zzhiVar) throws IOException {
            m23562b(zzgyVar, zzhiVar);
            return this;
        }
    }

    /* renamed from: a */
    public static <T extends zzhv<?, ?>> T m23577a(Class<T> cls) {
        T t = zzd.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t == null) {
            t = (T) ((zzhv) zzkt.m23224a(cls)).mo23582a(zze.f20654f, (Object) null, (Object) null);
            if (t != null) {
                zzd.put(cls, t);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) t;
    }

    /* renamed from: a */
    public static <T extends zzhv<?, ?>> void m23576a(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    /* renamed from: a */
    public static Object m23578a(zzjg zzjgVar, String str, Object[] objArr) {
        return new zzjt(zzjgVar, str, objArr);
    }

    /* renamed from: a */
    public static Object m23575a(Method method, Object obj, Object... objArr) {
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
    public static final <T extends zzhv<T, ?>> boolean m23581a(T t, boolean z) {
        byte byteValue = ((Byte) t.mo23582a(zze.f20649a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean b = zzjr.m23409a().m23407a((zzjr) t).mo23394b(t);
        if (z) {
            t.mo23582a(zze.f20650b, b ? t : null, null);
        }
        return b;
    }

    /* renamed from: a */
    public static zzie m23579a(zzie zzieVar) {
        int size = zzieVar.size();
        return zzieVar.mo23497c(size == 0 ? 10 : size << 1);
    }

    /* renamed from: a */
    public static <E> zzid<E> m23580a(zzid<E> zzidVar) {
        int size = zzidVar.size();
        return zzidVar.mo23404a(size == 0 ? 10 : size << 1);
    }
}
