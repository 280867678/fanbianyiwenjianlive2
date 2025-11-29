package tencent.p307j4;

import com.google.auto.value.AutoValue;
import java.util.HashMap;
import java.util.Map;
import tencent.p307j4.AutoValue_EventInternal;

@AutoValue
/* renamed from: tencent.j4.l */
/* loaded from: classes.dex */
public abstract class EventInternal {

    /* compiled from: EventInternal.java */
    @AutoValue.Builder
    /* renamed from: tencent.j4.l$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2585a {
        /* renamed from: a */
        public final AbstractC2585a m7848a(String str, String str2) {
            mo7846c().put(str, str2);
            return this;
        }

        /* renamed from: b */
        public abstract EventInternal mo7847b();

        /* renamed from: c */
        public abstract Map<String, String> mo7846c();

        /* renamed from: d */
        public abstract AbstractC2585a mo7845d(EncodedPayload kVar);

        /* renamed from: e */
        public abstract AbstractC2585a mo7844e(long j);

        /* renamed from: f */
        public abstract AbstractC2585a mo7843f(String str);

        /* renamed from: g */
        public abstract AbstractC2585a mo7842g(long j);
    }

    /* renamed from: a */
    public static AbstractC2585a m7858a() {
        AutoValue_EventInternal.C2581b bVar = new AutoValue_EventInternal.C2581b();
        bVar.f11453f = new HashMap();
        return bVar;
    }

    /* renamed from: b */
    public final String m7857b(String str) {
        String str2 = mo7856c().get(str);
        return str2 == null ? "" : str2;
    }

    /* renamed from: c */
    public abstract Map<String, String> mo7856c();

    /* renamed from: d */
    public abstract Integer mo7855d();

    /* renamed from: e */
    public abstract EncodedPayload mo7854e();

    /* renamed from: f */
    public abstract long mo7853f();

    /* renamed from: g */
    public final int m7852g(String str) {
        String str2 = mo7856c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: h */
    public abstract String mo7851h();

    /* renamed from: i */
    public abstract long mo7850i();

    /* renamed from: j */
    public AbstractC2585a m7849j() {
        AutoValue_EventInternal.C2581b bVar = new AutoValue_EventInternal.C2581b();
        bVar.mo7843f(mo7851h());
        bVar.f11449b = mo7855d();
        bVar.mo7845d(mo7854e());
        bVar.mo7844e(mo7853f());
        bVar.mo7842g(mo7850i());
        bVar.f11453f = new HashMap(mo7856c());
        return bVar;
    }
}
