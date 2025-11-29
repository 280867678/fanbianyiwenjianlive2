package com.p271e.p273b;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.BufferedSource;
import p462d.ByteString;
import p462d.Okio;

/* renamed from: com.e.b.f */
/* loaded from: classes.dex */
public abstract class ProtoAdapter<E> {

    /* renamed from: c */
    public static final ProtoAdapter<Boolean> f14834c = new ProtoAdapter<Boolean>(FieldEncoding.VARINT, Boolean.class) { // from class: com.e.b.f.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Boolean bool) {
            return 1;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Boolean bool) throws IOException {
            hVar.m9929g(bool.booleanValue() ? 1 : 0);
        }

        /* renamed from: a */
        public Boolean mo6896b(ProtoReader gVar) throws IOException {
            int f = gVar.m9951f();
            if (f == 0) {
                return Boolean.FALSE;
            }
            if (f == 1) {
                return Boolean.TRUE;
            }
            throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(f)));
        }
    };

    /* renamed from: d */
    public static final ProtoAdapter<Integer> f14835d = new ProtoAdapter<Integer>(FieldEncoding.VARINT, Integer.class) { // from class: com.e.b.f.7
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Integer num) {
            return ProtoWriter.m9940b(num.intValue());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Integer num) throws IOException {
            hVar.m9930f(num.intValue());
        }

        /* renamed from: a */
        public Integer mo6896b(ProtoReader gVar) throws IOException {
            return Integer.valueOf(gVar.m9951f());
        }
    };

    /* renamed from: e */
    public static final ProtoAdapter<Integer> f14836e = new ProtoAdapter<Integer>(FieldEncoding.VARINT, Integer.class) { // from class: com.e.b.f.8
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Integer num) {
            return ProtoWriter.m9936c(num.intValue());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Integer num) throws IOException {
            hVar.m9929g(num.intValue());
        }

        /* renamed from: a */
        public Integer mo6896b(ProtoReader gVar) throws IOException {
            return Integer.valueOf(gVar.m9951f());
        }
    };

    /* renamed from: f */
    public static final ProtoAdapter<Integer> f14837f = new ProtoAdapter<Integer>(FieldEncoding.VARINT, Integer.class) { // from class: com.e.b.f.9
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Integer num) {
            return ProtoWriter.m9936c(ProtoWriter.m9934d(num.intValue()));
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Integer num) throws IOException {
            hVar.m9929g(ProtoWriter.m9934d(num.intValue()));
        }

        /* renamed from: a */
        public Integer mo6896b(ProtoReader gVar) throws IOException {
            return Integer.valueOf(ProtoWriter.m9932e(gVar.m9951f()));
        }
    };

    /* renamed from: g */
    public static final ProtoAdapter<Integer> f14838g = new ProtoAdapter<Integer>(FieldEncoding.FIXED32, Integer.class) { // from class: com.e.b.f.10
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Integer num) {
            return 4;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Integer num) throws IOException {
            hVar.m9928h(num.intValue());
        }

        /* renamed from: a */
        public Integer mo6896b(ProtoReader gVar) throws IOException {
            return Integer.valueOf(gVar.m9949h());
        }
    };

    /* renamed from: h */
    public static final ProtoAdapter<Integer> f14839h = f14838g;

    /* renamed from: i */
    public static final ProtoAdapter<Long> f14840i = new ProtoAdapter<Long>(FieldEncoding.VARINT, Long.class) { // from class: com.e.b.f.11
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Long l) {
            return ProtoWriter.m9943a(l.longValue());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Long l) throws IOException {
            hVar.m9933d(l.longValue());
        }

        /* renamed from: a */
        public Long mo6896b(ProtoReader gVar) throws IOException {
            return Long.valueOf(gVar.m9950g());
        }
    };

    /* renamed from: j */
    public static final ProtoAdapter<Long> f14841j = new ProtoAdapter<Long>(FieldEncoding.VARINT, Long.class) { // from class: com.e.b.f.12
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Long l) {
            return ProtoWriter.m9943a(l.longValue());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Long l) throws IOException {
            hVar.m9933d(l.longValue());
        }

        /* renamed from: a */
        public Long mo6896b(ProtoReader gVar) throws IOException {
            return Long.valueOf(gVar.m9950g());
        }
    };

    /* renamed from: k */
    public static final ProtoAdapter<Long> f14842k = new ProtoAdapter<Long>(FieldEncoding.VARINT, Long.class) { // from class: com.e.b.f.13
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Long l) {
            return ProtoWriter.m9943a(ProtoWriter.m9938b(l.longValue()));
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Long l) throws IOException {
            hVar.m9933d(ProtoWriter.m9938b(l.longValue()));
        }

        /* renamed from: a */
        public Long mo6896b(ProtoReader gVar) throws IOException {
            return Long.valueOf(ProtoWriter.m9935c(gVar.m9950g()));
        }
    };

    /* renamed from: l */
    public static final ProtoAdapter<Long> f14843l = new ProtoAdapter<Long>(FieldEncoding.FIXED64, Long.class) { // from class: com.e.b.f.14
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Long l) {
            return 8;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Long l) throws IOException {
            hVar.m9931e(l.longValue());
        }

        /* renamed from: a */
        public Long mo6896b(ProtoReader gVar) throws IOException {
            return Long.valueOf(gVar.m9948i());
        }
    };

    /* renamed from: m */
    public static final ProtoAdapter<Long> f14844m = f14843l;

    /* renamed from: n */
    public static final ProtoAdapter<Float> f14845n = new ProtoAdapter<Float>(FieldEncoding.FIXED32, Float.class) { // from class: com.e.b.f.2
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Float f) {
            return 4;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Float f) throws IOException {
            hVar.m9928h(Float.floatToIntBits(f.floatValue()));
        }

        /* renamed from: a */
        public Float mo6896b(ProtoReader gVar) throws IOException {
            return Float.valueOf(Float.intBitsToFloat(gVar.m9949h()));
        }
    };

    /* renamed from: o */
    public static final ProtoAdapter<Double> f14846o = new ProtoAdapter<Double>(FieldEncoding.FIXED64, Double.class) { // from class: com.e.b.f.3
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(Double d) {
            return 8;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, Double d) throws IOException {
            hVar.m9931e(Double.doubleToLongBits(d.doubleValue()));
        }

        /* renamed from: a */
        public Double mo6896b(ProtoReader gVar) throws IOException {
            return Double.valueOf(Double.longBitsToDouble(gVar.m9948i()));
        }
    };

    /* renamed from: p */
    public static final ProtoAdapter<String> f14847p = new ProtoAdapter<String>(FieldEncoding.LENGTH_DELIMITED, String.class) { // from class: com.e.b.f.4
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(String str) {
            return ProtoWriter.m9941a(str);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, String str) throws IOException {
            hVar.m9937b(str);
        }

        /* renamed from: a */
        public String mo6896b(ProtoReader gVar) throws IOException {
            return gVar.m9952e();
        }
    };

    /* renamed from: q */
    public static final ProtoAdapter<ByteString> f14848q = new ProtoAdapter<ByteString>(FieldEncoding.LENGTH_DELIMITED, ByteString.class) { // from class: com.e.b.f.5
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo6897a(ByteString fVar) {
            return fVar.mo187g();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo6899a(ProtoWriter hVar, ByteString fVar) throws IOException {
            hVar.m9942a(fVar);
        }

        /* renamed from: a */
        public ByteString mo6896b(ProtoReader gVar) throws IOException {
            return gVar.m9953d();
        }
    };

    /* renamed from: a */
    final Class<?> f14849a;

    /* renamed from: b */
    ProtoAdapter<List<E>> f14850b;

    /* renamed from: r */
    private final FieldEncoding f14851r;

    /* renamed from: a */
    public abstract int mo6897a(E e);

    /* renamed from: a */
    public abstract void mo6899a(ProtoWriter hVar, E e) throws IOException;

    /* renamed from: b */
    public abstract E mo6896b(ProtoReader gVar) throws IOException;

    public ProtoAdapter(FieldEncoding cVar, Class<?> cls) {
        this.f14851r = cVar;
        this.f14849a = cls;
    }

    /* renamed from: a */
    public static <K, V> ProtoAdapter<Map<K, V>> m10021a(ProtoAdapter<K> fVar, ProtoAdapter<V> fVar2) {
        return new C3024c(fVar, fVar2);
    }

    /* renamed from: a */
    public int mo9966a(int i, E e) {
        if (e == null) {
            return 0;
        }
        int a = mo6897a((ProtoAdapter<E>) e);
        if (this.f14851r == FieldEncoding.LENGTH_DELIMITED) {
            a += ProtoWriter.m9936c(a);
        }
        return a + ProtoWriter.m9945a(i);
    }

    /* renamed from: a */
    public void mo9963a(ProtoWriter hVar, int i, E e) throws IOException {
        if (e != null) {
            hVar.m9944a(i, this.f14851r);
            if (this.f14851r == FieldEncoding.LENGTH_DELIMITED) {
                hVar.m9929g(mo6897a((ProtoAdapter<E>) e));
            }
            mo6899a(hVar, (ProtoWriter) e);
        }
    }

    /* renamed from: a */
    public final void m10020a(BufferedSink dVar, E e) throws IOException {
        C3007e.m10023a(e, "value == null");
        C3007e.m10023a(dVar, "sink == null");
        mo6899a(new ProtoWriter(dVar), (ProtoWriter) e);
    }

    /* renamed from: b */
    public final byte[] m10015b(E e) {
        C3007e.m10023a(e, "value == null");
        Buffer cVar = new Buffer();
        try {
            m10020a((BufferedSink) cVar, (Buffer) e);
            return cVar.mo207s();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    public final E m10017a(byte[] bArr) throws IOException {
        C3007e.m10023a(bArr, "bytes == null");
        return m10019a((BufferedSource) new Buffer().mo242c(bArr));
    }

    /* renamed from: a */
    public final E m10018a(InputStream inputStream) throws IOException {
        C3007e.m10023a(inputStream, "stream == null");
        return m10019a(Okio.m259a(Okio.m257a(inputStream)));
    }

    /* renamed from: a */
    public final E m10019a(BufferedSource eVar) throws IOException {
        C3007e.m10023a(eVar, "source == null");
        return mo6896b(new ProtoReader(eVar));
    }

    /* renamed from: c */
    public String m10014c(E e) {
        return e.toString();
    }

    /* renamed from: a */
    public final ProtoAdapter<List<E>> m10022a() {
        ProtoAdapter<List<E>> fVar = this.f14850b;
        if (fVar != null) {
            return fVar;
        }
        ProtoAdapter<List<E>> b = m10016b();
        this.f14850b = b;
        return b;
    }

    /* renamed from: b */
    private ProtoAdapter<List<E>> m10016b() {
        return new ProtoAdapter<List<E>>(this.f14851r, List.class) { // from class: com.e.b.f.6
            @Override // com.p271e.p273b.ProtoAdapter
            /* renamed from: a */
            public /* bridge */ /* synthetic */ int mo9966a(int i, Object obj) {
                return m9983a(i, (List) ((List) obj));
            }

            @Override // com.p271e.p273b.ProtoAdapter
            /* renamed from: a */
            public /* bridge */ /* synthetic */ int mo6897a(Object obj) {
                return m9979a((List) ((List) obj));
            }

            @Override // com.p271e.p273b.ProtoAdapter
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo9963a(ProtoWriter hVar, int i, Object obj) throws IOException {
                m9981a(hVar, i, (List) ((List) obj));
            }

            @Override // com.p271e.p273b.ProtoAdapter
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo6899a(ProtoWriter hVar, Object obj) throws IOException {
                m9980a(hVar, (List) ((List) obj));
            }

            /* renamed from: a */
            public int m9979a(List<E> list) {
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
            }

            /* renamed from: a */
            public int m9983a(int i, List<E> list) {
                int size = list.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    i2 += ProtoAdapter.this.mo9966a(i, (int) list.get(i3));
                }
                return i2;
            }

            /* renamed from: a */
            public void m9980a(ProtoWriter hVar, List<E> list) {
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
            }

            /* renamed from: a */
            public void m9981a(ProtoWriter hVar, int i, List<E> list) throws IOException {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ProtoAdapter.this.mo9963a(hVar, i, list.get(i2));
                }
            }

            /* renamed from: a */
            public List<E> mo6896b(ProtoReader gVar) throws IOException {
                return Collections.singletonList(ProtoAdapter.this.mo6896b(gVar));
            }
        };
    }

    /* compiled from: ProtoAdapter.java */
    /* renamed from: com.e.b.f$a */
    /* loaded from: classes.dex */
    public static final class C3022a extends IllegalArgumentException {

        /* renamed from: a */
        public final int f14853a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3022a(int i, Class<?> cls) {
            super("Unknown enum tag " + i + " for " + cls.getCanonicalName());
            this.f14853a = i;
        }
    }

    /* compiled from: ProtoAdapter.java */
    /* renamed from: com.e.b.f$c */
    /* loaded from: classes.dex */
    private static final class C3024c<K, V> extends ProtoAdapter<Map<K, V>> {

        /* renamed from: r */
        private final C3023b<K, V> f14856r;

        @Override // com.p271e.p273b.ProtoAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo9966a(int i, Object obj) {
            return m9965a(i, (Map) ((Map) obj));
        }

        @Override // com.p271e.p273b.ProtoAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo6897a(Object obj) {
            return m9960a((Map) ((Map) obj));
        }

        @Override // com.p271e.p273b.ProtoAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo9963a(ProtoWriter hVar, int i, Object obj) throws IOException {
            m9962a(hVar, i, (Map) ((Map) obj));
        }

        @Override // com.p271e.p273b.ProtoAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6899a(ProtoWriter hVar, Object obj) throws IOException {
            m9961a(hVar, (Map) ((Map) obj));
        }

        C3024c(ProtoAdapter<K> fVar, ProtoAdapter<V> fVar2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.f14856r = new C3023b<>(fVar, fVar2);
        }

        /* renamed from: a */
        public int m9960a(Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        /* renamed from: a */
        public int m9965a(int i, Map<K, V> map) {
            int i2 = 0;
            for (Map.Entry<K, V> entry : map.entrySet()) {
                i2 += this.f14856r.mo9966a(i, (int) entry);
            }
            return i2;
        }

        /* renamed from: a */
        public void m9961a(ProtoWriter hVar, Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        /* renamed from: a */
        public void m9962a(ProtoWriter hVar, int i, Map<K, V> map) throws IOException {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                this.f14856r.mo9963a(hVar, i, entry);
            }
        }

        /* renamed from: a */
        public Map<K, V> mo6896b(ProtoReader gVar) throws IOException {
            long a = gVar.m9959a();
            K k = null;
            V v = null;
            while (true) {
                int b = gVar.m9956b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            k = this.f14856r.f14854r.mo6896b(gVar);
                            break;
                        case 2:
                            v = this.f14856r.f14855s.mo6896b(gVar);
                            break;
                    }
                } else {
                    gVar.m9957a(a);
                    if (k == null) {
                        throw new IllegalStateException("Map entry with null key");
                    } else if (v != null) {
                        return Collections.singletonMap(k, v);
                    } else {
                        throw new IllegalStateException("Map entry with null value");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProtoAdapter.java */
    /* renamed from: com.e.b.f$b */
    /* loaded from: classes.dex */
    public static final class C3023b<K, V> extends ProtoAdapter<Map.Entry<K, V>> {

        /* renamed from: r */
        final ProtoAdapter<K> f14854r;

        /* renamed from: s */
        final ProtoAdapter<V> f14855s;

        @Override // com.p271e.p273b.ProtoAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo6897a(Object obj) {
            return m9967a((Map.Entry) ((Map.Entry) obj));
        }

        @Override // com.p271e.p273b.ProtoAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6899a(ProtoWriter hVar, Object obj) throws IOException {
            m9968a(hVar, (Map.Entry) ((Map.Entry) obj));
        }

        C3023b(ProtoAdapter<K> fVar, ProtoAdapter<V> fVar2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.f14854r = fVar;
            this.f14855s = fVar2;
        }

        /* renamed from: a */
        public int m9967a(Map.Entry<K, V> entry) {
            return this.f14854r.mo9966a(1, (int) entry.getKey()) + this.f14855s.mo9966a(2, (int) entry.getValue());
        }

        /* renamed from: a */
        public void m9968a(ProtoWriter hVar, Map.Entry<K, V> entry) throws IOException {
            this.f14854r.mo9963a(hVar, 1, entry.getKey());
            this.f14855s.mo9963a(hVar, 2, entry.getValue());
        }

        /* renamed from: a */
        public Map.Entry<K, V> mo6896b(ProtoReader gVar) {
            throw new UnsupportedOperationException();
        }
    }
}
