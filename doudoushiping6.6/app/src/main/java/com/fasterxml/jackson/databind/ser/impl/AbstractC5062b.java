package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.databind.ser.impl.b */
/* loaded from: classes4.dex */
public abstract class AbstractC5062b {

    /* renamed from: a */
    protected final boolean f14955a;

    /* renamed from: a */
    public abstract AbstractC4926g<Object> mo52936a(Class<?> cls);

    /* renamed from: b */
    public abstract AbstractC5062b mo52935b(Class<?> cls, AbstractC4926g<Object> gVar);

    protected AbstractC5062b(boolean z) {
        this.f14955a = z;
    }

    protected AbstractC5062b(AbstractC5062b bVar) {
        this.f14955a = bVar.f14955a;
    }

    /* renamed from: a */
    public final C5066d m52942a(Class<?> cls, AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> findPrimaryPropertySerializer = lVar.findPrimaryPropertySerializer(cls, beanProperty);
        return new C5066d(findPrimaryPropertySerializer, mo52935b(cls, findPrimaryPropertySerializer));
    }

    /* renamed from: a */
    public final C5066d m52945a(JavaType javaType, AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> findPrimaryPropertySerializer = lVar.findPrimaryPropertySerializer(javaType, beanProperty);
        return new C5066d(findPrimaryPropertySerializer, mo52935b(javaType.getRawClass(), findPrimaryPropertySerializer));
    }

    /* renamed from: b */
    public final C5066d m52939b(Class<?> cls, AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> findValueSerializer = lVar.findValueSerializer(cls, beanProperty);
        return new C5066d(findValueSerializer, mo52935b(cls, findValueSerializer));
    }

    /* renamed from: b */
    public final C5066d m52940b(JavaType javaType, AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> findValueSerializer = lVar.findValueSerializer(javaType, beanProperty);
        return new C5066d(findValueSerializer, mo52935b(javaType.getRawClass(), findValueSerializer));
    }

    /* renamed from: a */
    public final C5066d m52943a(Class<?> cls, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC4926g<Object> findTypedValueSerializer = lVar.findTypedValueSerializer(cls, false, (BeanProperty) null);
        return new C5066d(findTypedValueSerializer, mo52935b(cls, findTypedValueSerializer));
    }

    /* renamed from: a */
    public final C5066d m52946a(JavaType javaType, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC4926g<Object> findTypedValueSerializer = lVar.findTypedValueSerializer(javaType, false, (BeanProperty) null);
        return new C5066d(findTypedValueSerializer, mo52935b(javaType.getRawClass(), findTypedValueSerializer));
    }

    /* renamed from: c */
    public final C5066d m52937c(Class<?> cls, AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> findKeySerializer = lVar.findKeySerializer(cls, beanProperty);
        return new C5066d(findKeySerializer, mo52935b(cls, findKeySerializer));
    }

    /* renamed from: a */
    public final C5066d m52944a(Class<?> cls, AbstractC4926g<Object> gVar) {
        return new C5066d(gVar, mo52935b(cls, gVar));
    }

    /* renamed from: a */
    public final C5066d m52947a(JavaType javaType, AbstractC4926g<Object> gVar) {
        return new C5066d(gVar, mo52935b(javaType.getRawClass(), gVar));
    }

    @Deprecated
    /* renamed from: a */
    public static AbstractC5062b m52948a() {
        return m52941b();
    }

    /* renamed from: b */
    public static AbstractC5062b m52941b() {
        return C5064b.f14960b;
    }

    /* renamed from: c */
    public static AbstractC5062b m52938c() {
        return C5064b.f14961c;
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.b$d */
    /* loaded from: classes4.dex */
    public static final class C5066d {

        /* renamed from: a */
        public final AbstractC4926g<Object> f14964a;

        /* renamed from: b */
        public final AbstractC5062b f14965b;

        public C5066d(AbstractC4926g<Object> gVar, AbstractC5062b bVar) {
            this.f14964a = gVar;
            this.f14965b = bVar;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.b$f */
    /* loaded from: classes4.dex */
    private static final class C5068f {

        /* renamed from: a */
        public final Class<?> f14968a;

        /* renamed from: b */
        public final AbstractC4926g<Object> f14969b;

        public C5068f(Class<?> cls, AbstractC4926g<Object> gVar) {
            this.f14968a = cls;
            this.f14969b = gVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.ser.impl.b$b */
    /* loaded from: classes4.dex */
    public static final class C5064b extends AbstractC5062b {

        /* renamed from: b */
        public static final C5064b f14960b = new C5064b(false);

        /* renamed from: c */
        public static final C5064b f14961c = new C5064b(true);

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: a */
        public AbstractC4926g<Object> mo52936a(Class<?> cls) {
            return null;
        }

        protected C5064b(boolean z) {
            super(z);
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: b */
        public AbstractC5062b mo52935b(Class<?> cls, AbstractC4926g<Object> gVar) {
            return new C5067e(this, cls, gVar);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.b$e */
    /* loaded from: classes4.dex */
    private static final class C5067e extends AbstractC5062b {

        /* renamed from: b */
        private final Class<?> f14966b;

        /* renamed from: c */
        private final AbstractC4926g<Object> f14967c;

        public C5067e(AbstractC5062b bVar, Class<?> cls, AbstractC4926g<Object> gVar) {
            super(bVar);
            this.f14966b = cls;
            this.f14967c = gVar;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: a */
        public AbstractC4926g<Object> mo52936a(Class<?> cls) {
            if (cls == this.f14966b) {
                return this.f14967c;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: b */
        public AbstractC5062b mo52935b(Class<?> cls, AbstractC4926g<Object> gVar) {
            return new C5063a(this, this.f14966b, this.f14967c, cls, gVar);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.b$a */
    /* loaded from: classes4.dex */
    private static final class C5063a extends AbstractC5062b {

        /* renamed from: b */
        private final Class<?> f14956b;

        /* renamed from: c */
        private final Class<?> f14957c;

        /* renamed from: d */
        private final AbstractC4926g<Object> f14958d;

        /* renamed from: e */
        private final AbstractC4926g<Object> f14959e;

        public C5063a(AbstractC5062b bVar, Class<?> cls, AbstractC4926g<Object> gVar, Class<?> cls2, AbstractC4926g<Object> gVar2) {
            super(bVar);
            this.f14956b = cls;
            this.f14958d = gVar;
            this.f14957c = cls2;
            this.f14959e = gVar2;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: a */
        public AbstractC4926g<Object> mo52936a(Class<?> cls) {
            if (cls == this.f14956b) {
                return this.f14958d;
            }
            if (cls == this.f14957c) {
                return this.f14959e;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: b */
        public AbstractC5062b mo52935b(Class<?> cls, AbstractC4926g<Object> gVar) {
            return new C5065c(this, new C5068f[]{new C5068f(this.f14956b, this.f14958d), new C5068f(this.f14957c, this.f14959e), new C5068f(cls, gVar)});
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.b$c */
    /* loaded from: classes4.dex */
    private static final class C5065c extends AbstractC5062b {

        /* renamed from: b */
        private static final int f14962b = 8;

        /* renamed from: c */
        private final C5068f[] f14963c;

        public C5065c(AbstractC5062b bVar, C5068f[] fVarArr) {
            super(bVar);
            this.f14963c = fVarArr;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: a */
        public AbstractC4926g<Object> mo52936a(Class<?> cls) {
            int length = this.f14963c.length;
            for (int i = 0; i < length; i++) {
                C5068f fVar = this.f14963c[i];
                if (fVar.f14968a == cls) {
                    return fVar.f14969b;
                }
            }
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.AbstractC5062b
        /* renamed from: b */
        public AbstractC5062b mo52935b(Class<?> cls, AbstractC4926g<Object> gVar) {
            C5068f[] fVarArr = this.f14963c;
            int length = fVarArr.length;
            if (length == 8) {
                return this.f14955a ? new C5067e(this, cls, gVar) : this;
            }
            C5068f[] fVarArr2 = (C5068f[]) Arrays.copyOf(fVarArr, length + 1);
            fVarArr2[length] = new C5068f(cls, gVar);
            return new C5065c(this, fVarArr2);
        }
    }
}
