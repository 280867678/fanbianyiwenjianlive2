package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.d4.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class d4<MessageType extends d4<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends m2<MessageType, BuilderType> {
    private static Map<Object, d4<?, ?>> zzd = new ConcurrentHashMap();
    protected v6 zzb = v6.d();
    private int zzc = -1;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    public static class a<T extends d4<T, ?>> extends q2<T> {

        /* renamed from: b  reason: collision with root package name */
        private final T f6184b;

        public a(T t) {
            this.f6184b = t;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    public static abstract class b<MessageType extends d4<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> extends o2<MessageType, BuilderType> {
        private final MessageType o0;
        protected MessageType p0;
        private boolean q0 = false;

        /* JADX INFO: Access modifiers changed from: protected */
        public b(MessageType messagetype) {
            this.o0 = messagetype;
            this.p0 = (MessageType) ((d4) messagetype.a(e.f6188d, null, null));
        }

        private final BuilderType b(byte[] bArr, int i, int i2, q3 q3Var) throws zzfo {
            h();
            try {
                w5.a().a((w5) this.p0).a(this.p0, bArr, 0, i2 + 0, new u2(q3Var));
                return this;
            } catch (zzfo e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzfo.a();
            }
        }

        @Override // com.google.android.gms.internal.measurement.n5
        public final boolean a() {
            return d4.a(this.p0, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.o2
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            b bVar = (b) this.o0.a(e.e, null, null);
            bVar.a((b) ((d4) t()));
            return bVar;
        }

        @Override // com.google.android.gms.internal.measurement.o2
        public final /* synthetic */ o2 g() {
            return (b) clone();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void h() {
            if (this.q0) {
                MessageType messagetype = (MessageType) ((d4) this.p0.a(e.f6188d, null, null));
                a(messagetype, this.p0);
                this.p0 = messagetype;
                this.q0 = false;
            }
        }

        /* renamed from: i */
        public MessageType t() {
            if (this.q0) {
                return this.p0;
            }
            MessageType messagetype = this.p0;
            w5.a().a((w5) messagetype).c(messagetype);
            this.q0 = true;
            return this.p0;
        }

        /* renamed from: j */
        public final MessageType u() {
            MessageType messagetype = (MessageType) ((d4) t());
            if (messagetype.a()) {
                return messagetype;
            }
            throw new zzhw(messagetype);
        }

        public final BuilderType a(MessageType messagetype) {
            h();
            a(this.p0, messagetype);
            return this;
        }

        private static void a(MessageType messagetype, MessageType messagetype2) {
            w5.a().a((w5) messagetype).b(messagetype, messagetype2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.measurement.o2
        protected final /* synthetic */ o2 a(m2 m2Var) {
            return a((b<MessageType, BuilderType>) ((d4) m2Var));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public final BuilderType a(h3 h3Var, q3 q3Var) throws IOException {
            h();
            try {
                w5.a().a((w5) this.p0).a(this.p0, m3.a(h3Var), q3Var);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        @Override // com.google.android.gms.internal.measurement.o2
        public final /* synthetic */ o2 a(byte[] bArr, int i, int i2, q3 q3Var) throws zzfo {
            return b(bArr, 0, i2, q3Var);
        }

        @Override // com.google.android.gms.internal.measurement.o2
        public final /* synthetic */ o2 a(byte[] bArr, int i, int i2) throws zzfo {
            return b(bArr, 0, i2, q3.a());
        }

        @Override // com.google.android.gms.internal.measurement.n5
        public final /* synthetic */ l5 b() {
            return this.o0;
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    static final class c implements x3<c> {
        @Override // com.google.android.gms.internal.measurement.x3
        public final k5 a(k5 k5Var, l5 l5Var) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.x3
        public final zzip c() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.x3
        public final boolean d() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.x3
        public final boolean e() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.x3
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.x3
        public final zzim zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.x3
        public final q5 a(q5 q5Var, q5 q5Var2) {
            throw new NoSuchMethodError();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    public static abstract class d<MessageType extends d<MessageType, BuilderType>, BuilderType> extends d4<MessageType, BuilderType> implements n5 {
        protected w3<c> zzc = w3.g();

        /* JADX INFO: Access modifiers changed from: package-private */
        public final w3<c> zza() {
            if (this.zzc.b()) {
                this.zzc = (w3) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public static final int f6185a = 1;

        /* renamed from: b  reason: collision with root package name */
        public static final int f6186b = 2;

        /* renamed from: c  reason: collision with root package name */
        public static final int f6187c = 3;

        /* renamed from: d  reason: collision with root package name */
        public static final int f6188d = 4;
        public static final int e = 5;
        public static final int f = 6;
        public static final int g = 7;
        private static final /* synthetic */ int[] h = {f6185a, f6186b, f6187c, f6188d, e, f, g};
        public static final int i = 1;
        public static final int j = 2;
        private static final /* synthetic */ int[] k = {i, j};
        public static final int l = 1;
        public static final int m = 2;
        private static final /* synthetic */ int[] n = {l, m};

        public static int[] a() {
            return (int[]) h.clone();
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    public static class f<ContainingType extends l5, Type> extends r3<ContainingType, Type> {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static j4 k() {
        return g4.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static m4 l() {
        return a5.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> l4<E> m() {
        return a6.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object a(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.n5
    public final boolean a() {
        return a(this, Boolean.TRUE.booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.n5
    public final /* synthetic */ l5 b() {
        return (d4) a(e.f, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.l5
    public final /* synthetic */ k5 c() {
        b bVar = (b) a(e.e, (Object) null, (Object) null);
        bVar.a((b) this);
        return bVar;
    }

    @Override // com.google.android.gms.internal.measurement.l5
    public final /* synthetic */ k5 d() {
        return (b) a(e.e, (Object) null, (Object) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((d4) a(e.f, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return false;
        }
        return w5.a().a((w5) this).a(this, (d4) obj);
    }

    @Override // com.google.android.gms.internal.measurement.l5
    public final int f() {
        if (this.zzc == -1) {
            this.zzc = w5.a().a((w5) this).d(this);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.m2
    final int h() {
        return this.zzc;
    }

    public int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        this.zza = w5.a().a((w5) this).a(this);
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends d4<MessageType, BuilderType>, BuilderType extends b<MessageType, BuilderType>> BuilderType i() {
        return (BuilderType) ((b) a(e.e, (Object) null, (Object) null));
    }

    public final BuilderType j() {
        BuilderType buildertype = (BuilderType) ((b) a(e.e, (Object) null, (Object) null));
        buildertype.a(this);
        return buildertype;
    }

    public String toString() {
        return m5.a(this, super.toString());
    }

    @Override // com.google.android.gms.internal.measurement.m2
    final void a(int i) {
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.measurement.l5
    public final void a(zzen zzenVar) throws IOException {
        w5.a().a((w5) this).a((b6) this, (o7) p3.a(zzenVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends d4<?, ?>> T a(Class<T> cls) {
        d4<?, ?> d4Var = zzd.get(cls);
        if (d4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                d4Var = zzd.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (d4Var == null) {
            d4Var = (T) ((d4) ((d4) z6.a(cls)).a(e.f, (Object) null, (Object) null));
            if (d4Var != null) {
                zzd.put(cls, d4Var);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) d4Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends d4<?, ?>> void a(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object a(l5 l5Var, String str, Object[] objArr) {
        return new z5(l5Var, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    protected static final <T extends d4<T, ?>> boolean a(T t, boolean z) {
        byte byteValue = ((Byte) t.a(e.f6185a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean b2 = w5.a().a((w5) t).b(t);
        if (z) {
            t.a(e.f6186b, b2 ? t : null, null);
        }
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static m4 a(m4 m4Var) {
        int size = m4Var.size();
        return m4Var.i(size == 0 ? 10 : size << 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> l4<E> a(l4<E> l4Var) {
        int size = l4Var.size();
        return l4Var.zza(size == 0 ? 10 : size << 1);
    }
}
