package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.p215b.p216a.MessageHandler;
import com.amap.api.p215b.p219d.C2384a;
import com.amap.api.p215b.p219d.LatLonPoint;
import com.amap.api.p215b.p223h.IPoiSearch;
import com.amap.api.p215b.p225j.PoiResult;
import com.amap.api.p215b.p225j.PoiSearch;
import com.p416ut.device.AidConstants;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.amap.api.b.a.f */
/* loaded from: classes.dex */
public class PoiSearchCore implements IPoiSearch {

    /* renamed from: i */
    private static HashMap<Integer, PoiResult> f11283i;

    /* renamed from: a */
    private PoiSearch.C2400c f11284a;

    /* renamed from: b */
    private PoiSearch.C2399b f11285b;

    /* renamed from: c */
    private Context f11286c;

    /* renamed from: d */
    private PoiSearch.AbstractC2398a f11287d;

    /* renamed from: e */
    private String f11288e = "zh-CN";

    /* renamed from: f */
    private PoiSearch.C2399b f11289f;

    /* renamed from: g */
    private PoiSearch.C2400c f11290g;

    /* renamed from: h */
    private int f11291h;

    /* renamed from: j */
    private Handler f11292j;

    public PoiSearchCore(Context context, PoiSearch.C2399b bVar) {
        this.f11292j = null;
        this.f11286c = context.getApplicationContext();
        m13258a(bVar);
        this.f11292j = MessageHandler.m13291a();
    }

    @Override // com.amap.api.p215b.p223h.IPoiSearch
    /* renamed from: a */
    public void mo12964a(PoiSearch.AbstractC2398a aVar) {
        this.f11287d = aVar;
    }

    /* renamed from: d */
    private boolean m13254d() {
        PoiSearch.C2399b bVar = this.f11285b;
        if (bVar == null) {
            return false;
        }
        return !C2325co.m13319a(bVar.m12935b()) || !C2325co.m13319a(this.f11285b.m12931c());
    }

    /* renamed from: e */
    private boolean m13253e() {
        PoiSearch.C2400c c = m13255c();
        return c != null && c.m12916e().equals("Bound");
    }

    /* renamed from: f */
    private boolean m13252f() {
        PoiSearch.C2400c c = m13255c();
        if (c == null) {
            return true;
        }
        if (c.m12916e().equals("Bound")) {
            return c.m12918c() != null;
        }
        if (c.m12916e().equals("Polygon")) {
            List<LatLonPoint> g = c.m12914g();
            if (g == null || g.size() == 0) {
                return false;
            }
            for (int i = 0; i < g.size(); i++) {
                if (g.get(i) == null) {
                    return false;
                }
            }
            return true;
        } else if (!c.m12916e().equals("Rectangle")) {
            return true;
        } else {
            LatLonPoint a = c.m12920a();
            LatLonPoint b = c.m12919b();
            return a != null && b != null && a.m13039b() < b.m13039b() && a.m13040a() < b.m13040a();
        }
    }

    /* renamed from: a */
    public PoiResult m13262a() throws C2384a {
        try {
            ManifestConfig.m13294a(this.f11286c);
            if (!m13253e() && !m13254d()) {
                throw new C2384a(AMapException.ERROR_INVALID_PARAMETER);
            }
            if (!m13252f()) {
                throw new C2384a(AMapException.ERROR_INVALID_PARAMETER);
            } else if (this.f11285b != null) {
                if ((!this.f11285b.m12938a(this.f11289f) && this.f11284a == null) || (!this.f11285b.m12938a(this.f11289f) && !this.f11284a.equals(this.f11290g))) {
                    this.f11291h = 0;
                    this.f11289f = this.f11285b.clone();
                    if (this.f11284a != null) {
                        this.f11290g = this.f11284a.clone();
                    }
                    if (f11283i != null) {
                        f11283i.clear();
                    }
                }
                PoiSearch.C2400c cVar = null;
                if (this.f11284a != null) {
                    cVar = this.f11284a.clone();
                }
                if (this.f11291h == 0) {
                    PoiResult c = new PoiSearchKeywordsHandler(this.f11286c, new QueryInternal(this.f11285b.clone(), cVar)).m13708c();
                    m13259a(c);
                    return c;
                }
                PoiResult a = m13261a(this.f11285b.m12928e());
                if (a != null) {
                    return a;
                }
                PoiResult c2 = new PoiSearchKeywordsHandler(this.f11286c, new QueryInternal(this.f11285b.clone(), cVar)).m13708c();
                f11283i.put(Integer.valueOf(this.f11285b.m12928e()), c2);
                return c2;
            } else {
                throw new C2384a(AMapException.ERROR_INVALID_PARAMETER);
            }
        } catch (C2384a e) {
            C2325co.m13318a(e, "PoiSearch", "searchPOI");
            throw new C2384a(e.m13042c());
        }
    }

    @Override // com.amap.api.p215b.p223h.IPoiSearch
    /* renamed from: b */
    public void mo12962b() {
        try {
            ThreadPoolExecutorUtil.m13269a().m13268a(new Runnable() { // from class: com.amap.api.b.a.f.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v2, types: [android.os.Bundle] */
                /* JADX WARN: Type inference failed for: r1v7, types: [android.os.Handler] */
                @Override // java.lang.Runnable
                public void run() {
                    MessageHandler.C2335h hVar;
                    Message obtainMessage = PoiSearchCore.this.f11292j.obtainMessage();
                    obtainMessage.arg1 = 6;
                    obtainMessage.what = 600;
                    Bundle bundle = new Bundle();
                    PoiResult dVar = null;
                    try {
                        try {
                            dVar = PoiSearchCore.this.m13262a();
                            bundle.putInt(MyLocationStyle.ERROR_CODE, AidConstants.EVENT_REQUEST_STARTED);
                            hVar = new MessageHandler.C2335h();
                        } catch (C2384a e) {
                            bundle.putInt(MyLocationStyle.ERROR_CODE, e.m13041d());
                            hVar = new MessageHandler.C2335h();
                        }
                        hVar.f11263b = PoiSearchCore.this.f11287d;
                        hVar.f11262a = dVar;
                        obtainMessage.obj = hVar;
                        obtainMessage.setData(bundle);
                        bundle = PoiSearchCore.this.f11292j;
                        bundle.sendMessage(obtainMessage);
                    } catch (Throwable th) {
                        MessageHandler.C2335h hVar2 = new MessageHandler.C2335h();
                        hVar2.f11263b = PoiSearchCore.this.f11287d;
                        hVar2.f11262a = dVar;
                        obtainMessage.obj = hVar2;
                        obtainMessage.setData(bundle);
                        PoiSearchCore.this.f11292j.sendMessage(obtainMessage);
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m13258a(PoiSearch.C2399b bVar) {
        this.f11285b = bVar;
    }

    @Override // com.amap.api.p215b.p223h.IPoiSearch
    /* renamed from: a */
    public void mo12963a(PoiSearch.C2400c cVar) {
        this.f11284a = cVar;
    }

    /* renamed from: c */
    public PoiSearch.C2400c m13255c() {
        return this.f11284a;
    }

    /* renamed from: a */
    private void m13259a(PoiResult dVar) {
        int i;
        f11283i = new HashMap<>();
        PoiSearch.C2399b bVar = this.f11285b;
        if (bVar != null && dVar != null && (i = this.f11291h) > 0 && i > bVar.m12928e()) {
            f11283i.put(Integer.valueOf(this.f11285b.m12928e()), dVar);
        }
    }

    /* renamed from: a */
    protected PoiResult m13261a(int i) {
        if (m13257b(i)) {
            return f11283i.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException("page out of range");
    }

    /* renamed from: b */
    private boolean m13257b(int i) {
        return i <= this.f11291h && i >= 0;
    }
}
