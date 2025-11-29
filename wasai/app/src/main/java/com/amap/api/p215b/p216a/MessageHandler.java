package com.amap.api.p215b.p216a;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.model.MyLocationStyle;
import com.amap.api.p215b.p217b.BusLineResult;
import com.amap.api.p215b.p217b.BusLineSearch;
import com.amap.api.p215b.p217b.BusStationResult;
import com.amap.api.p215b.p217b.BusStationSearch;
import com.amap.api.p215b.p218c.CloudItemDetail;
import com.amap.api.p215b.p218c.CloudResult;
import com.amap.api.p215b.p218c.CloudSearch;
import com.amap.api.p215b.p219d.PoiItem;
import com.amap.api.p215b.p220e.DistrictResult;
import com.amap.api.p215b.p220e.DistrictSearch;
import com.amap.api.p215b.p221f.GeocodeResult;
import com.amap.api.p215b.p221f.GeocodeSearch;
import com.amap.api.p215b.p221f.RegeocodeResult;
import com.amap.api.p215b.p222g.Inputtips;
import com.amap.api.p215b.p224i.NearbySearch;
import com.amap.api.p215b.p224i.NearbySearchResult;
import com.amap.api.p215b.p225j.PoiResult;
import com.amap.api.p215b.p225j.PoiSearch;
import com.amap.api.p215b.p226k.BusRouteResult;
import com.amap.api.p215b.p226k.DistanceResult;
import com.amap.api.p215b.p226k.DistanceSearch;
import com.amap.api.p215b.p226k.DriveRouteResult;
import com.amap.api.p215b.p226k.RideRouteResult;
import com.amap.api.p215b.p226k.RouteSearch;
import com.amap.api.p215b.p226k.TruckRouteRestult;
import com.amap.api.p215b.p226k.WalkRouteResult;
import com.amap.api.p215b.p227l.RoutePOISearch;
import com.amap.api.p215b.p227l.RoutePOISearchResult;
import com.amap.api.p215b.p228m.ShareSearch;
import com.amap.api.p215b.p229n.TrafficSearch;
import com.amap.api.p215b.p229n.TrafficStatusResult;
import com.amap.api.p215b.p230o.LocalWeatherForecastResult;
import com.amap.api.p215b.p230o.LocalWeatherLiveResult;
import com.amap.api.p215b.p230o.WeatherSearch;
import com.huawei.hms.framework.common.ExceptionCode;
import io.agora.rtc.internal.RtcEngineEvent;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.a.ct */
/* loaded from: classes.dex */
public class MessageHandler extends Handler {

    /* renamed from: a */
    private static MessageHandler f11247a;

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$a */
    /* loaded from: classes.dex */
    public static class C2328a {

        /* renamed from: a */
        public BusLineResult f11248a;

        /* renamed from: b */
        public BusLineSearch.AbstractC2378a f11249b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$b */
    /* loaded from: classes.dex */
    public static class C2329b {

        /* renamed from: a */
        public BusStationResult f11250a;

        /* renamed from: b */
        public BusStationSearch.AbstractC2380a f11251b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$c */
    /* loaded from: classes.dex */
    public static class C2330c {

        /* renamed from: a */
        public CloudItemDetail f11252a;

        /* renamed from: b */
        public CloudSearch.AbstractC2383a f11253b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$d */
    /* loaded from: classes.dex */
    public static class C2331d {

        /* renamed from: a */
        public CloudResult f11254a;

        /* renamed from: b */
        public CloudSearch.AbstractC2383a f11255b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$e */
    /* loaded from: classes.dex */
    public static class C2332e {

        /* renamed from: a */
        public GeocodeResult f11256a;

        /* renamed from: b */
        public GeocodeSearch.AbstractC2391a f11257b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$f */
    /* loaded from: classes.dex */
    public static class C2333f {

        /* renamed from: a */
        public List<NearbySearch.AbstractC2394a> f11258a;

        /* renamed from: b */
        public NearbySearchResult f11259b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$g */
    /* loaded from: classes.dex */
    public static class C2334g {

        /* renamed from: a */
        public PoiItem f11260a;

        /* renamed from: b */
        public PoiSearch.AbstractC2398a f11261b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$h */
    /* loaded from: classes.dex */
    public static class C2335h {

        /* renamed from: a */
        public PoiResult f11262a;

        /* renamed from: b */
        public PoiSearch.AbstractC2398a f11263b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$i */
    /* loaded from: classes.dex */
    public static class C2336i {

        /* renamed from: a */
        public RegeocodeResult f11264a;

        /* renamed from: b */
        public GeocodeSearch.AbstractC2391a f11265b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$j */
    /* loaded from: classes.dex */
    public static class C2337j {

        /* renamed from: a */
        public RoutePOISearchResult f11266a;

        /* renamed from: b */
        public RoutePOISearch.AbstractC2446a f11267b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$k */
    /* loaded from: classes.dex */
    public static class C2338k {

        /* renamed from: a */
        public LocalWeatherForecastResult f11268a;

        /* renamed from: b */
        public WeatherSearch.AbstractC2452a f11269b;
    }

    /* compiled from: MessageHandler.java */
    /* renamed from: com.amap.api.b.a.ct$l */
    /* loaded from: classes.dex */
    public static class C2339l {

        /* renamed from: a */
        public LocalWeatherLiveResult f11270a;

        /* renamed from: b */
        public WeatherSearch.AbstractC2452a f11271b;
    }

    /* renamed from: a */
    public static synchronized MessageHandler m13291a() {
        MessageHandler ctVar;
        synchronized (MessageHandler.class) {
            if (f11247a == null) {
                if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
                    f11247a = new MessageHandler();
                }
                f11247a = new MessageHandler(Looper.getMainLooper());
            }
            ctVar = f11247a;
        }
        return ctVar;
    }

    MessageHandler() {
    }

    MessageHandler(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            switch (message.arg1) {
                case 1:
                    m13280k(message);
                    break;
                case 2:
                    m13283h(message);
                    break;
                case 3:
                    m13281j(message);
                    break;
                case 4:
                    m13282i(message);
                    break;
                case 5:
                    m13284g(message);
                    break;
                case 6:
                    m13285f(message);
                    break;
                case 7:
                    m13286e(message);
                    break;
                case 8:
                    m13287d(message);
                    break;
                case 9:
                    m13288c(message);
                    break;
                case 10:
                    m13289b(message);
                    break;
                case 11:
                    m13290a(message);
                    break;
                case 12:
                    m13278m(message);
                    break;
                case 13:
                    m13277n(message);
                    break;
                case 14:
                    m13276o(message);
                    break;
                case 15:
                    m13275p(message);
                    break;
                case 16:
                    m13274q(message);
                    break;
                case 17:
                    m13279l(message);
                    break;
            }
        } catch (Throwable th) {
            C2325co.m13318a(th, "MessageHandler", "handleMessage");
        }
    }

    /* renamed from: a */
    private void m13290a(Message message) {
        int i = message.arg2;
        ShareSearch.AbstractC2447a aVar = (ShareSearch.AbstractC2447a) message.obj;
        String string = message.getData().getString("shareurlkey");
        if (aVar != null) {
            switch (message.what) {
                case 1100:
                    aVar.m12814a(string, i);
                    return;
                case RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY /* 1101 */:
                    aVar.m12813b(string, i);
                    return;
                case 1102:
                    aVar.m12812c(string, i);
                    return;
                case ExceptionCode.CRASH_EXCEPTION /* 1103 */:
                    aVar.m12811d(string, i);
                    return;
                case 1104:
                    aVar.m12809f(string, i);
                    return;
                case RtcEngineEvent.EvtType.EVT_AUDIO_DEVICE_STATE_CHANGED /* 1105 */:
                    aVar.m12810e(string, i);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: b */
    private void m13289b(Message message) {
        List<NearbySearch.AbstractC2394a> list = (List) message.obj;
        if (!(list == null || list.size() == 0)) {
            for (NearbySearch.AbstractC2394a aVar : list) {
                aVar.m12959b(message.what);
            }
        }
    }

    /* renamed from: c */
    private void m13288c(Message message) {
        List<NearbySearch.AbstractC2394a> list;
        C2333f fVar = (C2333f) message.obj;
        if (!(fVar == null || (list = fVar.f11258a) == null || list.size() == 0)) {
            NearbySearchResult bVar = null;
            if (message.what == 1000) {
                bVar = fVar.f11259b;
            }
            for (NearbySearch.AbstractC2394a aVar : list) {
                aVar.m12960a(bVar, message.what);
            }
        }
    }

    /* renamed from: d */
    private void m13287d(Message message) {
        List<NearbySearch.AbstractC2394a> list = (List) message.obj;
        if (!(list == null || list.size() == 0)) {
            for (NearbySearch.AbstractC2394a aVar : list) {
                aVar.m12961a(message.what);
            }
        }
    }

    /* renamed from: e */
    private void m13286e(Message message) {
        BusStationSearch.AbstractC2380a aVar;
        C2329b bVar = (C2329b) message.obj;
        if (bVar != null && (aVar = bVar.f11251b) != null) {
            BusStationResult eVar = null;
            if (message.what == 1000) {
                eVar = bVar.f11250a;
            }
            aVar.m13052a(eVar, message.what);
        }
    }

    /* renamed from: f */
    private void m13285f(Message message) {
        C2334g gVar;
        PoiSearch.AbstractC2398a aVar;
        Bundle data;
        if (message.what == 600) {
            C2335h hVar = (C2335h) message.obj;
            if (hVar != null && (aVar = hVar.f11263b) != null && (data = message.getData()) != null) {
                aVar.onPoiSearched(hVar.f11262a, data.getInt(MyLocationStyle.ERROR_CODE));
            }
        } else if (message.what == 602 && (gVar = (C2334g) message.obj) != null) {
            PoiSearch.AbstractC2398a aVar2 = gVar.f11261b;
            Bundle data2 = message.getData();
            if (data2 != null) {
                aVar2.onPoiItemSearched(gVar.f11260a, data2.getInt(MyLocationStyle.ERROR_CODE));
            }
        }
    }

    /* renamed from: g */
    private void m13284g(Message message) {
        Inputtips.AbstractC2392a aVar = (Inputtips.AbstractC2392a) message.obj;
        if (aVar != null) {
            ArrayList arrayList = null;
            if (message.what == 1000) {
                arrayList = message.getData().getParcelableArrayList("result");
            }
            aVar.mo4653a(arrayList, message.what);
        }
    }

    /* renamed from: h */
    private void m13283h(Message message) {
        C2332e eVar;
        GeocodeSearch.AbstractC2391a aVar;
        GeocodeSearch.AbstractC2391a aVar2;
        if (message.what == 201) {
            C2336i iVar = (C2336i) message.obj;
            if (iVar != null && (aVar2 = iVar.f11265b) != null) {
                aVar2.m12986a(iVar.f11264a, message.arg2);
            }
        } else if (message.what == 200 && (eVar = (C2332e) message.obj) != null && (aVar = eVar.f11257b) != null) {
            aVar.m12987a(eVar.f11256a, message.arg2);
        }
    }

    /* renamed from: i */
    private void m13282i(Message message) {
        DistrictSearch.AbstractC2389a aVar = (DistrictSearch.AbstractC2389a) message.obj;
        if (aVar != null) {
            aVar.m12998a((DistrictResult) message.getData().getParcelable("result"));
        }
    }

    /* renamed from: j */
    private void m13281j(Message message) {
        BusLineSearch.AbstractC2378a aVar;
        C2328a aVar2 = (C2328a) message.obj;
        if (aVar2 != null && (aVar = aVar2.f11249b) != null) {
            BusLineResult bVar = null;
            if (message.what == 1000) {
                bVar = aVar2.f11248a;
            }
            aVar.m13056a(bVar, message.what);
        }
    }

    /* renamed from: k */
    private void m13280k(Message message) {
        Bundle data;
        RouteSearch.AbstractC2437d dVar = (RouteSearch.AbstractC2437d) message.obj;
        if (dVar != null) {
            if (message.what == 100) {
                Bundle data2 = message.getData();
                if (data2 != null) {
                    dVar.m12833a((BusRouteResult) message.getData().getParcelable("result"), data2.getInt(MyLocationStyle.ERROR_CODE));
                }
            } else if (message.what == 101) {
                Bundle data3 = message.getData();
                if (data3 != null) {
                    dVar.m12832a((DriveRouteResult) message.getData().getParcelable("result"), data3.getInt(MyLocationStyle.ERROR_CODE));
                }
            } else if (message.what == 102) {
                Bundle data4 = message.getData();
                if (data4 != null) {
                    dVar.m12834a((WalkRouteResult) message.getData().getParcelable("result"), data4.getInt(MyLocationStyle.ERROR_CODE));
                }
            } else if (message.what == 103) {
                Bundle data5 = message.getData();
                if (data5 != null) {
                    dVar.m12831a((RideRouteResult) message.getData().getParcelable("result"), data5.getInt(MyLocationStyle.ERROR_CODE));
                }
            } else if (message.what == 104 && (data = message.getData()) != null) {
                dVar.m12831a((RideRouteResult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
            }
        }
    }

    /* renamed from: l */
    private void m13279l(Message message) {
        Bundle data;
        RouteSearch.AbstractC2438e eVar = (RouteSearch.AbstractC2438e) message.obj;
        if (eVar != null && message.what == 104 && (data = message.getData()) != null) {
            eVar.m12830a((TruckRouteRestult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
        }
    }

    /* renamed from: m */
    private void m13278m(Message message) {
        C2330c cVar;
        if (message.what == 700) {
            C2331d dVar = (C2331d) message.obj;
            if (dVar != null) {
                dVar.f11255b.m13046a(dVar.f11254a, message.arg2);
            }
        } else if (message.what == 701 && (cVar = (C2330c) message.obj) != null) {
            cVar.f11253b.m13047a(cVar.f11252a, message.arg2);
        }
    }

    /* renamed from: n */
    private void m13277n(Message message) {
        C2338k kVar;
        WeatherSearch.AbstractC2452a aVar;
        Bundle data;
        WeatherSearch.AbstractC2452a aVar2;
        Bundle data2;
        if (message.what == 1301) {
            C2339l lVar = (C2339l) message.obj;
            if (lVar != null && (aVar2 = lVar.f11271b) != null && (data2 = message.getData()) != null) {
                aVar2.m12800a(lVar.f11270a, data2.getInt(MyLocationStyle.ERROR_CODE));
            }
        } else if (message.what == 1302 && (kVar = (C2338k) message.obj) != null && (aVar = kVar.f11269b) != null && (data = message.getData()) != null) {
            aVar.m12801a(kVar.f11268a, data.getInt(MyLocationStyle.ERROR_CODE));
        }
    }

    /* renamed from: o */
    private void m13276o(Message message) {
        RoutePOISearch.AbstractC2446a aVar;
        Bundle data;
        C2337j jVar = (C2337j) message.obj;
        if (jVar != null && (aVar = jVar.f11267b) != null && (data = message.getData()) != null) {
            aVar.m12815a(jVar.f11266a, data.getInt(MyLocationStyle.ERROR_CODE));
        }
    }

    /* renamed from: p */
    private void m13275p(Message message) {
        TrafficSearch.AbstractC2448a aVar = (TrafficSearch.AbstractC2448a) message.obj;
        if (aVar != null) {
            if (message.what == 300) {
                Bundle data = message.getData();
                if (data != null) {
                    aVar.m12808a((TrafficStatusResult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
                }
            } else if (message.what == 301) {
                Bundle data2 = message.getData();
                if (data2 != null) {
                    aVar.m12808a((TrafficStatusResult) message.getData().getParcelable("result"), data2.getInt(MyLocationStyle.ERROR_CODE));
                }
            } else if (message.what == 302) {
                message.getData();
            }
        }
    }

    /* renamed from: q */
    private void m13274q(Message message) {
        Bundle data;
        DistanceSearch.AbstractC2414a aVar = (DistanceSearch.AbstractC2414a) message.obj;
        if (aVar != null && message.what == 400 && (data = message.getData()) != null) {
            aVar.m12883a((DistanceResult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
        }
    }
}
