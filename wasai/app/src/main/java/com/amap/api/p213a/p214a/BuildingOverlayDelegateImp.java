package com.amap.api.p213a.p214a;

import android.os.RemoteException;
import com.amap.api.maps.model.BuildingOverlayOptions;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.AMapNativeBuildingRenderer;
import com.autonavi.amap.mapcore.MapConfig;
import com.autonavi.amap.mapcore.interfaces.IOverlay;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.bx */
/* loaded from: classes.dex */
public class BuildingOverlayDelegateImp implements IBuildingDelegate, IOverlayDelegate {

    /* renamed from: b */
    private GlOverlayLayer f8778b;

    /* renamed from: c */
    private BuildingOverlayOptions f8779c;

    /* renamed from: e */
    private List<BuildingOverlayOptions> f8781e;

    /* renamed from: g */
    private String f8783g;

    /* renamed from: h */
    private float f8784h;

    /* renamed from: i */
    private boolean f8785i;

    /* renamed from: j */
    private GlShaderManager f8786j;

    /* renamed from: a */
    long f8777a = -1;

    /* renamed from: d */
    private List<BuildingOverlayOptions> f8780d = new ArrayList();

    /* renamed from: f */
    private boolean f8782f = true;

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public boolean mo15766a() {
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: c */
    public boolean mo15752c() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean equalsRemote(IOverlay iOverlay) throws RemoteException {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public int hashCodeRemote() throws RemoteException {
        return 0;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isAboveMaskLayer() {
        return false;
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void remove() throws RemoteException {
    }

    @Override // com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setAboveMaskLayer(boolean z) {
    }

    public BuildingOverlayDelegateImp(GlOverlayLayer lkVar) {
        try {
            this.f8778b = lkVar;
            if (this.f8779c == null) {
                this.f8779c = new BuildingOverlayOptions();
                this.f8779c.setVisible(true);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new LatLng(84.9d, -179.9d));
                arrayList.add(new LatLng(84.9d, 179.9d));
                arrayList.add(new LatLng(-84.9d, 179.9d));
                arrayList.add(new LatLng(-84.9d, -179.9d));
                this.f8779c.setBuildingLatlngs(arrayList);
                this.f8779c.setBuildingTopColor(-65536);
                this.f8779c.setBuildingSideColor(-12303292);
                this.f8779c.setVisible(true);
                this.f8779c.setZIndex(1.0f);
                this.f8780d.add(this.f8779c);
                m15926a(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate, com.autonavi.amap.mapcore.interfaces.IOverlay
    public String getId() {
        if (this.f8783g == null) {
            this.f8783g = this.f8778b.m13975a("Building");
        }
        return this.f8783g;
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate, com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setZIndex(float f) {
        try {
            this.f8784h = f;
            this.f8778b.m13966e();
            synchronized (this) {
                this.f8779c.setZIndex(this.f8784h);
            }
            m15926a(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate, com.autonavi.amap.mapcore.interfaces.IOverlay
    public float getZIndex() {
        return this.f8784h;
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate, com.autonavi.amap.mapcore.interfaces.IOverlay
    public void setVisible(boolean z) {
        this.f8782f = z;
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate, com.autonavi.amap.mapcore.interfaces.IOverlay
    public boolean isVisible() {
        return this.f8782f;
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate
    /* renamed from: a */
    public void mo15889a(BuildingOverlayOptions buildingOverlayOptions) {
        if (buildingOverlayOptions != null) {
            synchronized (this) {
                this.f8779c = buildingOverlayOptions;
            }
            m15926a(true);
        }
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate
    /* renamed from: a */
    public void mo15888a(List<BuildingOverlayOptions> list) {
        if (list != null && list.size() > 0) {
            synchronized (this) {
                this.f8781e = list;
            }
            m15926a(false);
        }
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate
    /* renamed from: b */
    public List<BuildingOverlayOptions> mo15887b() {
        return this.f8781e;
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate
    /* renamed from: d */
    public BuildingOverlayOptions mo15886d() {
        BuildingOverlayOptions buildingOverlayOptions;
        synchronized (this) {
            buildingOverlayOptions = this.f8779c;
        }
        return buildingOverlayOptions;
    }

    /* renamed from: a */
    private void m15926a(boolean z) {
        try {
            synchronized (this) {
                if (z) {
                    this.f8780d.set(0, this.f8779c);
                } else {
                    this.f8780d.removeAll(this.f8781e);
                    this.f8780d.set(0, this.f8779c);
                    this.f8780d.addAll(this.f8781e);
                }
                this.f8785i = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.amap.api.p213a.p214a.IBuildingDelegate, com.autonavi.amap.mapcore.interfaces.IOverlay
    public void destroy() {
        synchronized (this) {
            if (this.f8777a != -1) {
                AMapNativeBuildingRenderer.nativeDestory(this.f8777a);
                if (this.f8780d != null) {
                    this.f8780d.clear();
                }
                this.f8781e = null;
                this.f8779c = null;
                this.f8777a = -1L;
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.IOverlayDelegate
    /* renamed from: a */
    public void mo15758a(MapConfig mapConfig) throws RemoteException {
        if (mapConfig != null) {
            try {
                if (this.f8777a != -1) {
                    synchronized (this) {
                        if (this.f8777a != -1) {
                            if (this.f8785i) {
                                AMapNativeBuildingRenderer.nativeClearBuildingOptions(this.f8777a);
                                for (int i = 0; i < this.f8780d.size(); i++) {
                                    AMapNativeBuildingRenderer.addBuildingOptions(this.f8777a, this.f8780d.get(i));
                                }
                                this.f8785i = false;
                            }
                            AMapNativeBuildingRenderer.render(this.f8777a, mapConfig.getViewMatrix(), mapConfig.getProjectionMatrix(), mapConfig.getSX(), mapConfig.getSY(), mapConfig.getSZ(), mapConfig.getCurTileIds());
                        }
                    }
                    return;
                }
                this.f8777a = AMapNativeBuildingRenderer.nativeCreate();
                if (!(this.f8777a == -1 || this.f8786j == null)) {
                    AMapNativeBuildingRenderer.nativeSetGLShaderManager(this.f8777a, this.f8786j.m15675a());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m15927a(GlShaderManager czVar) {
        this.f8786j = czVar;
    }
}
