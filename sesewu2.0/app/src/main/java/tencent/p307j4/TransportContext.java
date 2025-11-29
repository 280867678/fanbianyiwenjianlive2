package tencent.p307j4;

import android.util.Base64;
import com.google.auto.value.AutoValue;
import tencent.p214g4.EnumC2096b;
import tencent.p307j4.AutoValue_TransportContext;

@AutoValue
/* renamed from: tencent.j4.p */
/* loaded from: classes.dex */
public abstract class TransportContext {

    /* compiled from: TransportContext.java */
    @AutoValue.Builder
    /* renamed from: tencent.j4.p$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2588a {
        /* renamed from: a */
        public abstract TransportContext mo7836a();

        /* renamed from: b */
        public abstract AbstractC2588a mo7835b(String str);

        /* renamed from: c */
        public abstract AbstractC2588a mo7834c(EnumC2096b bVar);
    }

    /* renamed from: a */
    public static AbstractC2588a m7840a() {
        AutoValue_TransportContext.C2583b bVar = new AutoValue_TransportContext.C2583b();
        bVar.mo7834c(EnumC2096b.DEFAULT);
        return bVar;
    }

    /* renamed from: b */
    public abstract String mo7839b();

    /* renamed from: c */
    public abstract byte[] mo7838c();

    /* renamed from: d */
    public abstract EnumC2096b mo7837d();

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = mo7839b();
        objArr[1] = mo7837d();
        objArr[2] = mo7838c() == null ? "" : Base64.encodeToString(mo7838c(), 2);
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }
}
