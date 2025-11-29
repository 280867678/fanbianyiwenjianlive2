package com.amap.api.fence;

import android.app.PendingIntent;
import android.content.Context;
import com.amap.api.location.DPoint;
import com.p232b.C2607cm;
import com.p232b.C2653do;
import com.p232b.C2684x;
import com.p232b.GeoFenceManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class GeoFenceClient {
    public static final int GEOFENCE_IN = 1;
    public static final int GEOFENCE_OUT = 2;
    public static final int GEOFENCE_STAYED = 4;

    /* renamed from: a */
    Context f11797a;

    /* renamed from: b */
    GeoFenceManagerBase f11798b;

    public GeoFenceClient(Context context) {
        this.f11797a = null;
        this.f11798b = null;
        try {
            if (context != null) {
                this.f11797a = context.getApplicationContext();
                this.f11798b = m12799a(this.f11797a);
                return;
            }
            throw new IllegalArgumentException("Context参数不能为null");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "<init>");
        }
    }

    /* renamed from: a */
    private static GeoFenceManagerBase m12799a(Context context) {
        GeoFenceManagerBase geoFenceManagerBase;
        try {
            geoFenceManagerBase = (GeoFenceManagerBase) C2684x.m11592a(context, C2607cm.m12092b(), C2653do.m11714c("EY29tLmFtYXAuYXBpLmZlbmNlLkdlb0ZlbmNlTWFuYWdlcldyYXBwZXI="), GeoFenceManager.class, new Class[]{Context.class}, new Object[]{context});
        } catch (Throwable unused) {
            geoFenceManagerBase = new GeoFenceManager(context);
        }
        return geoFenceManagerBase == null ? new GeoFenceManager(context) : geoFenceManagerBase;
    }

    public void addGeoFence(DPoint dPoint, float f, String str) {
        try {
            this.f11798b.addRoundGeoFence(dPoint, f, str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "addGeoFence round");
        }
    }

    public void addGeoFence(String str, String str2) {
        try {
            this.f11798b.addDistrictGeoFence(str, str2);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "addGeoFence district");
        }
    }

    public void addGeoFence(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            this.f11798b.addNearbyGeoFence(str, str2, dPoint, f, i, str3);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(String str, String str2, String str3, int i, String str4) {
        try {
            this.f11798b.addKeywordGeoFence(str, str2, str3, i, str4);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "addGeoFence searche");
        }
    }

    public void addGeoFence(List<DPoint> list, String str) {
        try {
            this.f11798b.addPolygonGeoFence(list, str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "addGeoFence polygon");
        }
    }

    public PendingIntent createPendingIntent(String str) {
        try {
            return this.f11798b.createPendingIntent(str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "creatPendingIntent");
            return null;
        }
    }

    public List<GeoFence> getAllGeoFence() {
        ArrayList arrayList = new ArrayList();
        try {
            return this.f11798b.getAllGeoFence();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "getGeoFenceList");
            return arrayList;
        }
    }

    public boolean isPause() {
        try {
            return this.f11798b.isPause();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "isPause");
            return true;
        }
    }

    public void pauseGeoFence() {
        try {
            this.f11798b.pauseGeoFence();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "pauseGeoFence");
        }
    }

    public void removeGeoFence() {
        try {
            this.f11798b.removeGeoFence();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "removeGeoFence");
        }
    }

    public boolean removeGeoFence(GeoFence geoFence) {
        try {
            return this.f11798b.removeGeoFence(geoFence);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "removeGeoFence1");
            return false;
        }
    }

    public void resumeGeoFence() {
        try {
            this.f11798b.resumeGeoFence();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "resumeGeoFence");
        }
    }

    public void setActivateAction(int i) {
        try {
            this.f11798b.setActivateAction(i);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "setActivatesAction");
        }
    }

    public void setGeoFenceAble(String str, boolean z) {
        try {
            this.f11798b.setGeoFenceAble(str, z);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "setGeoFenceAble");
        }
    }

    public void setGeoFenceListener(GeoFenceListener geoFenceListener) {
        try {
            this.f11798b.setGeoFenceListener(geoFenceListener);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "GeoFenceClient", "setGeoFenceListener");
        }
    }
}
