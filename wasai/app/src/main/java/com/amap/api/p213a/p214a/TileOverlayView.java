package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.RemoteException;
import com.amap.api.maps.AMap;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.TileOverlay;
import com.amap.api.maps.model.TileOverlayOptions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.amap.api.a.a.h */
/* loaded from: classes.dex */
public class TileOverlayView {

    /* renamed from: d */
    TileOverlayDelegateImp f10015d;

    /* renamed from: f */
    private IAMapDelegate f10017f;

    /* renamed from: g */
    private Context f10018g;

    /* renamed from: a */
    List<ITileOverlayDelegate> f10012a = new ArrayList();

    /* renamed from: b */
    C2113a f10013b = new C2113a();

    /* renamed from: c */
    List<Integer> f10014c = new ArrayList();

    /* renamed from: e */
    float[] f10016e = new float[16];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TileOverlayView.java */
    /* renamed from: com.amap.api.a.a.h$a */
    /* loaded from: classes.dex */
    public static class C2113a implements Serializable, Comparator<Object> {
        C2113a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            ITileOverlayDelegate coVar = (ITileOverlayDelegate) obj;
            ITileOverlayDelegate coVar2 = (ITileOverlayDelegate) obj2;
            if (coVar == null || coVar2 == null) {
                return 0;
            }
            try {
                return Float.compare(coVar.getZIndex(), coVar2.getZIndex());
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "TileOverlayView", "compare");
                th.printStackTrace();
                return 0;
            }
        }
    }

    public TileOverlayView(Context context, IAMapDelegate lmVar) {
        this.f10015d = null;
        this.f10017f = lmVar;
        this.f10018g = context;
        TileOverlayOptions tileProvider = new TileOverlayOptions().tileProvider(new BaseTileProvider(256, 256, this.f10017f.getMapConfig()));
        tileProvider.memCacheSize(10485760);
        tileProvider.diskCacheSize(20480);
        this.f10015d = new TileOverlayDelegateImp(tileProvider, this, true);
    }

    /* renamed from: a */
    public IAMapDelegate m14803a() {
        return this.f10017f;
    }

    /* renamed from: b */
    public void m14797b() {
        try {
            for (Integer num : this.f10014c) {
                C2044en.m15392b(num.intValue());
            }
            this.f10014c.clear();
            if (m14788i() && this.f10015d != null) {
                this.f10015d.mo15707a();
            }
            synchronized (this.f10012a) {
                int size = this.f10012a.size();
                for (int i = 0; i < size; i++) {
                    ITileOverlayDelegate coVar = this.f10012a.get(i);
                    if (coVar.isVisible()) {
                        coVar.mo15707a();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m14794c() {
        synchronized (this.f10012a) {
            int size = this.f10012a.size();
            for (int i = 0; i < size; i++) {
                ITileOverlayDelegate coVar = this.f10012a.get(i);
                if (coVar != null) {
                    coVar.destroy(true);
                }
            }
            this.f10012a.clear();
        }
    }

    /* renamed from: d */
    public void m14793d() {
        synchronized (this.f10012a) {
            Collections.sort(this.f10012a, this.f10013b);
        }
    }

    /* renamed from: a */
    public TileOverlay m14800a(TileOverlayOptions tileOverlayOptions) throws RemoteException {
        if (tileOverlayOptions == null || tileOverlayOptions.getTileProvider() == null) {
            return null;
        }
        try {
            TileOverlayDelegateImp cxVar = new TileOverlayDelegateImp(tileOverlayOptions, this, false);
            m14801a(cxVar);
            cxVar.mo15700a(true);
            this.f10017f.setRunLowFrame(false);
            return new TileOverlay(cxVar);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m14801a(ITileOverlayDelegate coVar) {
        synchronized (this.f10012a) {
            m14796b(coVar);
            this.f10012a.add(coVar);
        }
        m14793d();
    }

    /* renamed from: b */
    public boolean m14796b(ITileOverlayDelegate coVar) {
        boolean remove;
        synchronized (this.f10012a) {
            remove = this.f10012a.remove(coVar);
        }
        return remove;
    }

    /* renamed from: a */
    public void m14798a(boolean z) {
        try {
            if (m14788i()) {
                CameraPosition cameraPosition = this.f10017f.getCameraPosition();
                if (cameraPosition == null) {
                    return;
                }
                if (!cameraPosition.isAbroad || cameraPosition.zoom <= 7.0f) {
                    if (this.f10015d != null) {
                        if (this.f10017f.getMapConfig().getMapLanguage().equals(AMap.ENGLISH)) {
                            this.f10015d.mo15700a(z);
                        } else {
                            this.f10015d.m15699b();
                        }
                    }
                } else if (this.f10017f.getMapType() == 1) {
                    if (this.f10015d != null) {
                        this.f10015d.mo15700a(z);
                    }
                } else if (this.f10015d != null) {
                    this.f10015d.m15699b();
                }
            }
            synchronized (this.f10012a) {
                int size = this.f10012a.size();
                for (int i = 0; i < size; i++) {
                    ITileOverlayDelegate coVar = this.f10012a.get(i);
                    if (coVar != null && coVar.isVisible()) {
                        coVar.mo15700a(z);
                    }
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "TileOverlayView", "refresh");
        }
    }

    /* renamed from: i */
    private boolean m14788i() {
        if (this.f10017f == null) {
            return false;
        }
        return MapsInitializer.isLoadWorldGridMap() || this.f10017f.getMapConfig().getMapLanguage().equals(AMap.ENGLISH);
    }

    /* renamed from: b */
    public void m14795b(boolean z) {
        TileOverlayDelegateImp cxVar = this.f10015d;
        if (cxVar != null) {
            cxVar.mo15695b(z);
        }
        synchronized (this.f10012a) {
            int size = this.f10012a.size();
            for (int i = 0; i < size; i++) {
                ITileOverlayDelegate coVar = this.f10012a.get(i);
                if (coVar != null) {
                    coVar.mo15695b(z);
                }
            }
        }
    }

    /* renamed from: e */
    public Context m14792e() {
        return this.f10018g;
    }

    /* renamed from: a */
    public void m14802a(int i) {
        this.f10014c.add(Integer.valueOf(i));
    }

    /* renamed from: f */
    public void m14791f() {
        m14794c();
        TileOverlayDelegateImp cxVar = this.f10015d;
        if (cxVar != null) {
            cxVar.m15694c();
            this.f10015d.destroy(false);
        }
        this.f10015d = null;
    }

    /* renamed from: g */
    public float[] m14790g() {
        IAMapDelegate lmVar = this.f10017f;
        if (lmVar != null) {
            return lmVar.mo13881w();
        }
        return this.f10016e;
    }

    /* renamed from: a */
    public void m14799a(String str) {
        TileOverlayDelegateImp cxVar = this.f10015d;
        if (cxVar != null) {
            cxVar.m15701a(str);
        }
    }

    /* renamed from: h */
    public void m14789h() {
        TileOverlayDelegateImp cxVar = this.f10015d;
        if (cxVar != null) {
            cxVar.clearTileCache();
            PreferenceTools.m15483a(this.f10018g, "Map3DCache", "time", (Object) Long.valueOf(System.currentTimeMillis()));
        }
        synchronized (this.f10012a) {
            int size = this.f10012a.size();
            for (int i = 0; i < size; i++) {
                ITileOverlayDelegate coVar = this.f10012a.get(i);
                if (coVar != null) {
                    coVar.clearTileCache();
                }
            }
        }
    }
}
