package tencent.p219g9;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import tencent.p219g9.AbstractC2142a;
import tencent.p250h9.C2238b;
import tencent.p250h9.C2240d;
import tencent.p250h9.C2242f;
import tencent.p527q7.C4479a;

/* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
/* renamed from: tencent.g9.b */
/* loaded from: classes.dex */
public class C2145b implements AbstractC2142a {

    /* renamed from: c */
    public static volatile AbstractC2142a f9868c;

    /* renamed from: a */
    public final C4479a f9869a;

    /* renamed from: b */
    public final Map f9870b = new ConcurrentHashMap();

    /* compiled from: com.google.android.gms:play-services-measurement-api@@20.1.2 */
    /* renamed from: tencent.g9.b$a */
    /* loaded from: classes.dex */
    public class C2146a implements AbstractC2142a.AbstractC2143a {
        public C2146a(C2145b bVar, String str) {
        }
    }

    public C2145b(C4479a aVar) {
        Objects.requireNonNull(aVar, "null reference");
        this.f9869a = aVar;
    }

    @Override // tencent.p219g9.AbstractC2142a
    /* renamed from: a */
    public AbstractC2142a.AbstractC2143a mo8436a(String str, AbstractC2142a.AbstractC2144b bVar) {
        Object obj;
        Objects.requireNonNull(bVar, "null reference");
        if (!C2238b.m8318a(str)) {
            return null;
        }
        if (!str.isEmpty() && this.f9870b.containsKey(str) && this.f9870b.get(str) != null) {
            return null;
        }
        C4479a aVar = this.f9869a;
        if ("fiam".equals(str)) {
            obj = new C2240d(aVar, bVar);
        } else {
            obj = ("crash".equals(str) || "clx".equals(str)) ? new C2242f(aVar, bVar) : null;
        }
        if (obj == null) {
            return null;
        }
        this.f9870b.put(str, obj);
        return new C2146a(this, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    @Override // tencent.p219g9.AbstractC2142a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo8435b(java.lang.String r8, java.lang.String r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p219g9.C2145b.mo8435b(java.lang.String, java.lang.String, android.os.Bundle):void");
    }
}
