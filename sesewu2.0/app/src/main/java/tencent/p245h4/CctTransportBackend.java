package tencent.p245h4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import tencent.p030aa.DataEncoder;
import tencent.p093ca.C1341e;
import tencent.p093ca.JsonDataEncoderBuilder;
import tencent.p214g4.Encoding;
import tencent.p276i4.AndroidClientInfo;
import tencent.p276i4.AutoBatchedLogRequestEncoder;
import tencent.p276i4.AutoValue_AndroidClientInfo;
import tencent.p276i4.AutoValue_BatchedLogRequest;
import tencent.p276i4.AutoValue_ClientInfo;
import tencent.p276i4.AutoValue_LogEvent;
import tencent.p276i4.AutoValue_LogRequest;
import tencent.p276i4.AutoValue_NetworkConnectionInfo;
import tencent.p276i4.BatchedLogRequest;
import tencent.p276i4.C2356c;
import tencent.p276i4.C2357d;
import tencent.p276i4.C2358e;
import tencent.p276i4.C2359f;
import tencent.p276i4.C2360g;
import tencent.p276i4.ClientInfo;
import tencent.p276i4.LogEvent;
import tencent.p276i4.LogRequest;
import tencent.p276i4.NetworkConnectionInfo;
import tencent.p276i4.QosTier;
import tencent.p307j4.EncodedPayload;
import tencent.p307j4.EventInternal;
import tencent.p338k4.AutoValue_BackendRequest;
import tencent.p338k4.AutoValue_BackendResponse;
import tencent.p338k4.BackendRequest;
import tencent.p338k4.BackendResponse;
import tencent.p338k4.TransportBackend;
import tencent.p583s1.outline;
import tencent.p617t4.Clock;
import tencent.p676v1.C5708a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.h4.d */
/* loaded from: classes.dex */
public final class CctTransportBackend implements TransportBackend {

    /* renamed from: a */
    public final DataEncoder f10085a;

    /* renamed from: b */
    public final ConnectivityManager f10086b;

    /* renamed from: c */
    public final Context f10087c;

    /* renamed from: e */
    public final Clock f10089e;

    /* renamed from: f */
    public final Clock f10090f;

    /* renamed from: d */
    public final URL f10088d = m8347c(CCTDestination.f10079c);

    /* renamed from: g */
    public final int f10091g = 40000;

    /* compiled from: CctTransportBackend.java */
    /* renamed from: tencent.h4.d$a */
    /* loaded from: classes.dex */
    public static final class C2232a {

        /* renamed from: a */
        public final URL f10092a;

        /* renamed from: b */
        public final BatchedLogRequest f10093b;

        /* renamed from: c */
        public final String f10094c;

        public C2232a(URL url, BatchedLogRequest oVar, String str) {
            this.f10092a = url;
            this.f10093b = oVar;
            this.f10094c = str;
        }
    }

    /* compiled from: CctTransportBackend.java */
    /* renamed from: tencent.h4.d$b */
    /* loaded from: classes.dex */
    public static final class C2233b {

        /* renamed from: a */
        public final int f10095a;

        /* renamed from: b */
        public final URL f10096b;

        /* renamed from: c */
        public final long f10097c;

        public C2233b(int i, URL url, long j) {
            this.f10095a = i;
            this.f10096b = url;
            this.f10097c = j;
        }
    }

    public CctTransportBackend(Context context, Clock aVar, Clock aVar2) {
        C1341e eVar = new C1341e();
        C2356c cVar = C2356c.f10524a;
        eVar.mo9092a(BatchedLogRequest.class, cVar);
        eVar.mo9092a(AutoValue_BatchedLogRequest.class, cVar);
        C2359f fVar = C2359f.f10537a;
        eVar.mo9092a(LogRequest.class, fVar);
        eVar.mo9092a(AutoValue_LogRequest.class, fVar);
        C2357d dVar = C2357d.f10526a;
        eVar.mo9092a(ClientInfo.class, dVar);
        eVar.mo9092a(AutoValue_ClientInfo.class, dVar);
        AutoBatchedLogRequestEncoder bVar = AutoBatchedLogRequestEncoder.f10511a;
        eVar.mo9092a(AndroidClientInfo.class, bVar);
        eVar.mo9092a(AutoValue_AndroidClientInfo.class, bVar);
        C2358e eVar2 = C2358e.f10529a;
        eVar.mo9092a(LogEvent.class, eVar2);
        eVar.mo9092a(AutoValue_LogEvent.class, eVar2);
        C2360g gVar = C2360g.f10545a;
        eVar.mo9092a(NetworkConnectionInfo.class, gVar);
        eVar.mo9092a(AutoValue_NetworkConnectionInfo.class, gVar);
        eVar.f6783d = true;
        this.f10085a = new JsonDataEncoderBuilder(eVar);
        this.f10087c = context;
        this.f10086b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f10089e = aVar2;
        this.f10090f = aVar;
    }

    /* renamed from: c */
    public static URL m8347c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(outline.m3662D("Invalid url: ", str), e);
        }
    }

    @Override // tencent.p338k4.TransportBackend
    /* renamed from: a */
    public EventInternal mo7494a(EventInternal lVar) {
        int i;
        int i2;
        NetworkInfo activeNetworkInfo = this.f10086b.getActiveNetworkInfo();
        EventInternal.AbstractC2585a j = lVar.m7849j();
        j.mo7846c().put("sdk-version", String.valueOf(Build.VERSION.SDK_INT));
        j.mo7846c().put("model", Build.MODEL);
        j.mo7846c().put("hardware", Build.HARDWARE);
        j.mo7846c().put("device", Build.DEVICE);
        j.mo7846c().put("product", Build.PRODUCT);
        j.mo7846c().put("os-uild", Build.ID);
        j.mo7846c().put("manufacturer", Build.MANUFACTURER);
        j.mo7846c().put("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        j.mo7846c().put("tz-offset", String.valueOf(TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / IjkMediaCodecInfo.RANK_MAX));
        if (activeNetworkInfo == null) {
            i = NetworkConnectionInfo.EnumC2370b.NONE.m8165a();
        } else {
            i = activeNetworkInfo.getType();
        }
        j.mo7846c().put("net-type", String.valueOf(i));
        int i3 = -1;
        if (activeNetworkInfo == null) {
            i2 = NetworkConnectionInfo.EnumC2369a.UNKNOWN_MOBILE_SUBTYPE.m8166a();
        } else {
            i2 = activeNetworkInfo.getSubtype();
            if (i2 == -1) {
                i2 = NetworkConnectionInfo.EnumC2369a.COMBINED.m8166a();
            } else if (NetworkConnectionInfo.EnumC2369a.f10611v.get(i2) == null) {
                i2 = 0;
            }
        }
        j.mo7846c().put("mobile-subtype", String.valueOf(i2));
        j.mo7846c().put(UMCommonContent.f4322N, Locale.getDefault().getCountry());
        j.mo7846c().put("locale", Locale.getDefault().getLanguage());
        j.mo7846c().put("mcc_mnc", ((TelephonyManager) this.f10087c.getSystemService("phone")).getSimOperator());
        Context context = this.f10087c;
        try {
            i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            C5708a.m2918P("CctTransportBackend", "Unable to find version code for package", e);
        }
        j.mo7846c().put("application_build", Integer.toString(i3));
        return j.mo7847b();
    }

    @Override // tencent.p338k4.TransportBackend
    /* renamed from: b */
    public BackendResponse mo7493b(BackendRequest fVar) {
        BackendResponse.EnumC2827a aVar;
        IOException e;
        String str;
        Integer num;
        BackendResponse.EnumC2827a aVar2;
        AutoValue_LogEvent.C2364b bVar;
        BackendResponse.EnumC2827a aVar3 = BackendResponse.EnumC2827a.TRANSIENT_ERROR;
        HashMap hashMap = new HashMap();
        AutoValue_BackendRequest aVar4 = (AutoValue_BackendRequest) fVar;
        for (EventInternal lVar : aVar4.f12382a) {
            String h = lVar.mo7851h();
            if (!hashMap.containsKey(h)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(lVar);
                hashMap.put(h, arrayList);
            } else {
                ((List) hashMap.get(h)).add(lVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = hashMap.entrySet().iterator();
        while (true) {
            String str2 = null;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                EventInternal lVar2 = (EventInternal) ((List) entry.getValue()).get(0);
                QosTier uVar = QosTier.DEFAULT;
                Long valueOf = Long.valueOf(this.f10090f.mo3412a());
                Long valueOf2 = Long.valueOf(this.f10089e.mo3412a());
                AutoValue_ClientInfo jVar = new AutoValue_ClientInfo(ClientInfo.EnumC2367a.ANDROID_FIREBASE, new AutoValue_AndroidClientInfo(Integer.valueOf(lVar2.m7852g("sdk-version")), lVar2.m7857b("model"), lVar2.m7857b("hardware"), lVar2.m7857b("device"), lVar2.m7857b("product"), lVar2.m7857b("os-uild"), lVar2.m7857b("manufacturer"), lVar2.m7857b("fingerprint"), lVar2.m7857b("locale"), lVar2.m7857b(UMCommonContent.f4322N), lVar2.m7857b("mcc_mnc"), lVar2.m7857b("application_build"), null), null);
                try {
                    str = null;
                    num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                } catch (NumberFormatException unused) {
                    str = (String) entry.getKey();
                    num = null;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((List) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    EventInternal lVar3 = (EventInternal) it2.next();
                    EncodedPayload e2 = lVar3.mo7854e();
                    it = it;
                    Encoding aVar5 = e2.f11473a;
                    it2 = it2;
                    if (aVar5.equals(new Encoding("proto"))) {
                        byte[] bArr = e2.f11474b;
                        bVar = new AutoValue_LogEvent.C2364b();
                        bVar.f10573d = bArr;
                    } else if (aVar5.equals(new Encoding("json"))) {
                        String str3 = new String(e2.f11474b, Charset.forName("UTF-8"));
                        bVar = new AutoValue_LogEvent.C2364b();
                        bVar.f10574e = str3;
                    } else {
                        aVar2 = aVar3;
                        Log.w(C5708a.m2909Y("CctTransportBackend"), String.format("Received event of unsupported encoding %s. Skipping...", aVar5));
                        aVar3 = aVar2;
                    }
                    bVar.f10570a = Long.valueOf(lVar3.mo7853f());
                    bVar.f10572c = Long.valueOf(lVar3.mo7850i());
                    String str4 = lVar3.mo7856c().get("tz-offset");
                    bVar.f10575f = Long.valueOf(str4 == null ? 0L : Long.valueOf(str4).longValue());
                    aVar2 = aVar3;
                    bVar.f10576g = new AutoValue_NetworkConnectionInfo(NetworkConnectionInfo.EnumC2370b.f10632t.get(lVar3.m7852g("net-type")), NetworkConnectionInfo.EnumC2369a.f10611v.get(lVar3.m7852g("mobile-subtype")), null);
                    if (lVar3.mo7855d() != null) {
                        bVar.f10571b = lVar3.mo7855d();
                    }
                    String str5 = bVar.f10570a == null ? " eventTimeMs" : "";
                    if (bVar.f10572c == null) {
                        str5 = outline.m3662D(str5, " eventUptimeMs");
                    }
                    if (bVar.f10575f == null) {
                        str5 = outline.m3662D(str5, " timezoneOffsetSeconds");
                    }
                    if (str5.isEmpty()) {
                        arrayList3.add(new AutoValue_LogEvent(bVar.f10570a.longValue(), bVar.f10571b, bVar.f10572c.longValue(), bVar.f10573d, bVar.f10574e, bVar.f10575f.longValue(), bVar.f10576g, null));
                        aVar3 = aVar2;
                    } else {
                        throw new IllegalStateException(outline.m3662D("Missing required properties:", str5));
                    }
                }
                it = it;
                aVar3 = aVar3;
                String str6 = valueOf == null ? " requestTimeMs" : "";
                if (valueOf2 == null) {
                    str6 = outline.m3662D(str6, " requestUptimeMs");
                }
                if (str6.isEmpty()) {
                    arrayList2.add(new AutoValue_LogRequest(valueOf.longValue(), valueOf2.longValue(), jVar, num, str, arrayList3, uVar, null));
                } else {
                    throw new IllegalStateException(outline.m3662D("Missing required properties:", str6));
                }
            } else {
                BackendResponse.EnumC2827a aVar6 = aVar3;
                AutoValue_BatchedLogRequest iVar = new AutoValue_BatchedLogRequest(arrayList2);
                URL url = this.f10088d;
                if (aVar4.f12383b != null) {
                    try {
                        CCTDestination a = CCTDestination.m8349a(((AutoValue_BackendRequest) fVar).f12383b);
                        String str7 = a.f10084b;
                        if (str7 != null) {
                            str2 = str7;
                        }
                        String str8 = a.f10083a;
                        if (str8 != null) {
                            url = m8347c(str8);
                        }
                    } catch (IllegalArgumentException unused2) {
                        return BackendResponse.m7503a();
                    }
                }
                try {
                    C2233b bVar2 = (C2233b) C5708a.m2860x0(5, new C2232a(url, iVar, str2), new C2231b(this), C2230a.f10077a);
                    int i = bVar2.f10095a;
                    if (i == 200) {
                        return new AutoValue_BackendResponse(BackendResponse.EnumC2827a.OK, bVar2.f10097c);
                    }
                    if (i < 500 && i != 404) {
                        if (i == 400) {
                            return new AutoValue_BackendResponse(BackendResponse.EnumC2827a.INVALID_PAYLOAD, -1L);
                        }
                        return BackendResponse.m7503a();
                    }
                    aVar = aVar6;
                    try {
                        return new AutoValue_BackendResponse(aVar, -1L);
                    } catch (IOException e3) {
                        e = e3;
                        C5708a.m2918P("CctTransportBackend", "Could not make request to the backend", e);
                        return new AutoValue_BackendResponse(aVar, -1L);
                    }
                } catch (IOException e4) {
                    e = e4;
                    aVar = aVar6;
                }
            }
        }
    }
}
