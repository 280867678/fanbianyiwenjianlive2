package com.amap.api.p213a.p214a;

import android.os.RemoteException;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.MultiPointItem;
import com.amap.api.maps.model.MultiPointOverlayOptions;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.IMultiPointOverlay;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.ae */
/* loaded from: classes.dex */
public class MultiPointOverlayManagerLayer {

    /* renamed from: a */
    GlShaderManager f8602a;

    /* renamed from: b */
    private List<IMultiPointOverlay> f8603b = new ArrayList();

    /* renamed from: c */
    private AMap.OnMultiPointClickListener f8604c;

    /* renamed from: d */
    private IAMapDelegate f8605d;

    public MultiPointOverlayManagerLayer(IAMapDelegate lmVar) {
        this.f8605d = lmVar;
    }

    /* renamed from: a */
    public GlShaderManager m16201a() {
        this.f8602a = this.f8605d.mo13880x();
        return this.f8602a;
    }

    /* renamed from: b */
    public synchronized void m16194b() {
        this.f8604c = null;
        synchronized (this.f8603b) {
            for (IMultiPointOverlay iMultiPointOverlay : this.f8603b) {
                iMultiPointOverlay.destroy(false);
            }
            this.f8603b.clear();
        }
    }

    /* renamed from: c */
    public synchronized void m16193c() {
        try {
            synchronized (this.f8603b) {
                this.f8603b.clear();
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MultiPointOverlayManagerLayer", "clear");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public synchronized IMultiPointOverlay m16198a(MultiPointOverlayOptions multiPointOverlayOptions) throws RemoteException {
        if (multiPointOverlayOptions == null) {
            return null;
        }
        MultiPointOverlayDelegate adVar = new MultiPointOverlayDelegate(multiPointOverlayOptions, this);
        m16195a((IMultiPointOverlay) adVar);
        return adVar;
    }

    /* renamed from: a */
    private void m16195a(IMultiPointOverlay iMultiPointOverlay) throws RemoteException {
        synchronized (this.f8603b) {
            this.f8603b.add(iMultiPointOverlay);
        }
    }

    /* renamed from: a */
    public void m16196a(MapConfig mapConfig, float[] fArr, float[] fArr2) {
        try {
            synchronized (this.f8603b) {
                for (IMultiPointOverlay iMultiPointOverlay : this.f8603b) {
                    iMultiPointOverlay.draw(mapConfig, fArr, fArr2);
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "MultiPointOverlayManagerLayer", "draw");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public boolean m16197a(IPoint iPoint) {
        MultiPointItem onClick;
        boolean z = false;
        if (this.f8604c == null) {
            return false;
        }
        synchronized (this.f8603b) {
            for (IMultiPointOverlay iMultiPointOverlay : this.f8603b) {
                if (!(iMultiPointOverlay == null || (onClick = iMultiPointOverlay.onClick(iPoint)) == null)) {
                    if (this.f8604c != null) {
                        z = this.f8604c.onPointClick(onClick);
                    }
                    return z;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    public void m16199a(AMap.OnMultiPointClickListener onMultiPointClickListener) {
        this.f8604c = onMultiPointClickListener;
    }

    /* renamed from: d */
    public void m16192d() {
        IAMapDelegate lmVar = this.f8605d;
        if (lmVar != null) {
            lmVar.setRunLowFrame(false);
        }
    }

    /* renamed from: a */
    public void m16200a(MultiPointOverlayDelegate adVar) {
        this.f8603b.remove(adVar);
    }
}
