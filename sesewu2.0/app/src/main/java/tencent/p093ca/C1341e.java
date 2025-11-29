package tencent.p093ca;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import tencent.p030aa.ObjectEncoder;
import tencent.p030aa.ValueEncoder;
import tencent.p030aa.ValueEncoderContext;
import tencent.p061ba.EncoderConfig;

/* compiled from: JsonDataEncoderBuilder.java */
/* renamed from: tencent.ca.e */
/* loaded from: classes.dex */
public final class C1341e implements EncoderConfig<C1341e> {

    /* renamed from: e */
    public static final C1342a f6779e = new C1342a(null);

    /* renamed from: a */
    public final Map<Class<?>, ObjectEncoder<?>> f6780a;

    /* renamed from: b */
    public final Map<Class<?>, ValueEncoder<?>> f6781b;

    /* renamed from: c */
    public ObjectEncoder<Object> f6782c = C1338a.f6776a;

    /* renamed from: d */
    public boolean f6783d = false;

    /* compiled from: JsonDataEncoderBuilder.java */
    /* renamed from: tencent.ca.e$a */
    /* loaded from: classes.dex */
    public static final class C1342a implements ValueEncoder<Date> {

        /* renamed from: a */
        public static final DateFormat f6784a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f6784a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        public C1342a(JsonDataEncoderBuilder dVar) {
        }

        @Override // tencent.p030aa.Encoder
        /* renamed from: a */
        public void mo4709a(Object obj, ValueEncoderContext hVar) {
            hVar.mo9091d(f6784a.format((Date) obj));
        }
    }

    public C1341e() {
        HashMap hashMap = new HashMap();
        this.f6780a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f6781b = hashMap2;
        hashMap2.put(String.class, C1339b.f6777a);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, C1340c.f6778a);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, f6779e);
        hashMap.remove(Date.class);
    }

    @Override // tencent.p061ba.EncoderConfig
    /* renamed from: a */
    public C1341e mo9092a(Class cls, ObjectEncoder eVar) {
        this.f6780a.put(cls, eVar);
        this.f6781b.remove(cls);
        return this;
    }
}
