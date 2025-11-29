package f.d;

import android.content.Context;
import f.b.c.e;
import f.c.d.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.network.domain.a;
import mtopsdk.network.domain.d;
import mtopsdk.network.domain.h;
import org.json.JSONObject;

/* compiled from: AbstractCallImpl.java */
/* loaded from: classes.dex */
public abstract class b implements c, d {

    /* renamed from: f  reason: collision with root package name */
    private static final String f11663f = "mtopsdk.AbstractCallImpl";

    /* renamed from: g  reason: collision with root package name */
    protected static AtomicBoolean f11664g = new AtomicBoolean(false);
    public static volatile boolean isDebugApk;
    public static volatile boolean isOpenMock;

    /* renamed from: a  reason: collision with root package name */
    protected d f11665a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f11666b;

    /* renamed from: c  reason: collision with root package name */
    protected volatile boolean f11667c;

    /* renamed from: d  reason: collision with root package name */
    protected Future f11668d;

    /* renamed from: e  reason: collision with root package name */
    protected String f11669e;

    /* JADX INFO: Access modifiers changed from: protected */
    public b(d dVar, Context context) {
        this.f11665a = dVar;
        d dVar2 = this.f11665a;
        if (dVar2 != null) {
            this.f11669e = dVar2.f12937e;
        }
        this.f11666b = context;
        if (this.f11666b != null && f11664g.compareAndSet(false, true)) {
            isDebugApk = f.b.c.b.b(this.f11666b);
            isOpenMock = f.b.c.b.c(this.f11666b);
            String str = this.f11669e;
            e.c(f11663f, str, "isDebugApk=" + isDebugApk + ",isOpenMock=" + isOpenMock);
        }
    }

    @Override // f.d.c
    public d W() {
        return this.f11665a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public k a(String str) {
        k kVar;
        Exception e2;
        JSONObject jSONObject;
        if (str == null) {
            e.b(f11663f, this.f11669e, "[getMockResponse] apiName is null!");
            return null;
        } else if (this.f11666b == null) {
            e.b(f11663f, this.f11669e, "[getMockResponse] mContext is null!");
            return null;
        } else {
            try {
                byte[] e3 = f.b.c.b.e(this.f11666b.getFilesDir().getCanonicalPath() + "/mock/deMock/" + str + ".json");
                if (e3 == null) {
                    return null;
                }
                try {
                    jSONObject = new JSONObject(new String(e3));
                    kVar = new k();
                } catch (Exception e4) {
                    e2 = e4;
                    kVar = null;
                }
                try {
                    kVar.f11547a = str;
                    String optString = jSONObject.optString("mock_body");
                    if (optString != null) {
                        kVar.f11550d = optString.getBytes("utf-8");
                    }
                    JSONObject optJSONObject = jSONObject.optJSONObject("response_header");
                    if (optJSONObject != null) {
                        kVar.f11549c = new HashMap();
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            String string = optJSONObject.getString(next);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(string);
                            kVar.f11549c.put(next, arrayList);
                        }
                    }
                    String optString2 = jSONObject.optString("response_status");
                    if (optString2 == null) {
                        return kVar;
                    }
                    kVar.f11548b = Integer.parseInt(optString2);
                    return kVar;
                } catch (Exception e5) {
                    e2 = e5;
                    e.a(f11663f, this.f11669e, "[getMockData] get MockData error.api=" + str, e2);
                    return kVar;
                }
            } catch (IOException e6) {
                e.a(f11663f, this.f11669e, "[getMockResponse] parse ExternalFilesDir/mock/deMock/" + str + ".json filePath error.", e6);
                return null;
            }
        }
    }

    @Override // f.d.c
    public void cancel() {
        if (e.a(e.a.InfoEnable)) {
            e.c(f11663f, "try to cancel call.");
        }
        this.f11667c = true;
        Future future = this.f11668d;
        if (future != null) {
            future.cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h a(d dVar, int i2, String str, Map<String, List<String>> map, byte[] bArr, a aVar) {
        return new h.a().a(dVar).a(i2).a(str).a(map).a(new a(this, map, bArr)).a(aVar).a();
    }
}
