package tencent.p558r7;

import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import tencent.p279i7.C2384c;
import tencent.p465o7.C3872na;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.c9 */
/* loaded from: classes.dex */
public final class C4798c9 extends AbstractC5026v9 {

    /* renamed from: d */
    public final Map f18762d = new HashMap();

    /* renamed from: e */
    public String f18763e;

    /* renamed from: f */
    public boolean f18764f;

    /* renamed from: g */
    public long f18765g;

    /* renamed from: h */
    public final C4889k4 f18766h;

    /* renamed from: i */
    public final C4889k4 f18767i;

    /* renamed from: j */
    public final C4889k4 f18768j;

    /* renamed from: k */
    public final C4889k4 f18769k;

    /* renamed from: l */
    public final C4889k4 f18770l;

    public C4798c9(C4859ha haVar) {
        super(haVar);
        C4925n4 t = this.f18755a.m4158t();
        t.getClass();
        this.f18766h = new C4889k4(t, "last_delete_stale", 0L);
        C4925n4 t2 = this.f18755a.m4158t();
        t2.getClass();
        this.f18767i = new C4889k4(t2, "backoff", 0L);
        C4925n4 t3 = this.f18755a.m4158t();
        t3.getClass();
        this.f18768j = new C4889k4(t3, "last_upload", 0L);
        C4925n4 t4 = this.f18755a.m4158t();
        t4.getClass();
        this.f18769k = new C4889k4(t4, "last_upload_attempt", 0L);
        C4925n4 t5 = this.f18755a.m4158t();
        t5.getClass();
        this.f18770l = new C4889k4(t5, "midnight_offset", 0L);
    }

    @Override // tencent.p558r7.AbstractC5026v9
    /* renamed from: k */
    public final boolean mo3914k() {
        return false;
    }

    @Deprecated
    /* renamed from: l */
    public final Pair m4279l(String str) {
        AdvertisingIdClient.Info advertisingIdInfo;
        C4786b9 b9Var;
        AdvertisingIdClient.Info advertisingIdInfo2;
        mo4266h();
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C3872na.m5828b();
        if (this.f18755a.f18955g.m4241v(null, C4924n3.f19189p0)) {
            C4786b9 b9Var2 = (C4786b9) this.f18762d.get(str);
            if (b9Var2 != null && elapsedRealtime < b9Var2.f18733c) {
                return new Pair(b9Var2.f18731a, Boolean.valueOf(b9Var2.f18732b));
            }
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
            long r = this.f18755a.f18955g.m4245r(str, C4924n3.f19160b) + elapsedRealtime;
            try {
                advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(this.f18755a.f18949a);
            } catch (Exception e) {
                this.f18755a.mo4174d().f19585m.m3908b("Unable to get advertising id", e);
                b9Var = new C4786b9("", false, r);
            }
            if (advertisingIdInfo2 == null) {
                return new Pair("", Boolean.FALSE);
            }
            String id = advertisingIdInfo2.getId();
            if (id != null) {
                b9Var = new C4786b9(id, advertisingIdInfo2.isLimitAdTrackingEnabled(), r);
            } else {
                b9Var = new C4786b9("", advertisingIdInfo2.isLimitAdTrackingEnabled(), r);
            }
            this.f18762d.put(str, b9Var);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            return new Pair(b9Var.f18731a, Boolean.valueOf(b9Var.f18732b));
        }
        String str2 = this.f18763e;
        if (str2 != null && elapsedRealtime < this.f18765g) {
            return new Pair(str2, Boolean.valueOf(this.f18764f));
        }
        this.f18765g = this.f18755a.f18955g.m4245r(str, C4924n3.f19160b) + elapsedRealtime;
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f18755a.f18949a);
        } catch (Exception e2) {
            this.f18755a.mo4174d().f19585m.m3908b("Unable to get advertising id", e2);
            this.f18763e = "";
        }
        if (advertisingIdInfo == null) {
            return new Pair("", Boolean.FALSE);
        }
        this.f18763e = "";
        String id2 = advertisingIdInfo.getId();
        if (id2 != null) {
            this.f18763e = id2;
        }
        this.f18764f = advertisingIdInfo.isLimitAdTrackingEnabled();
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair(this.f18763e, Boolean.valueOf(this.f18764f));
    }

    /* renamed from: m */
    public final Pair m4278m(String str, C4860i iVar) {
        if (iVar.m4186e(EnumC4848h.AD_STORAGE)) {
            return m4279l(str);
        }
        return new Pair("", Boolean.FALSE);
    }

    @Deprecated
    /* renamed from: n */
    public final String m4277n(String str) {
        mo4266h();
        String str2 = (String) m4279l(str).first;
        MessageDigest s = C4943oa.m3989s();
        if (s == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, s.digest(str2.getBytes())));
    }
}
