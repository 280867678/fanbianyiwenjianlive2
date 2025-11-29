package com.amap.api.maps.model;

import com.amap.api.p213a.p214a.IBuildingDelegate;
import java.util.List;

/* loaded from: classes.dex */
public class BuildingOverlay {

    /* renamed from: a */
    private IBuildingDelegate f11991a;

    public BuildingOverlay(IBuildingDelegate ccVar) {
        this.f11991a = ccVar;
    }

    public void setDefaultOptions(BuildingOverlayOptions buildingOverlayOptions) {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            ccVar.mo15889a(buildingOverlayOptions);
        }
    }

    public BuildingOverlayOptions getDefaultOptions() {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            return ccVar.mo15886d();
        }
        return null;
    }

    public void setCustomOptions(List<BuildingOverlayOptions> list) {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            ccVar.mo15888a(list);
        }
    }

    public List<BuildingOverlayOptions> getCustomOptions() {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            return ccVar.mo15887b();
        }
        return null;
    }

    public void destroy() {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            ccVar.destroy();
        }
    }

    public String getId() {
        IBuildingDelegate ccVar = this.f11991a;
        return ccVar != null ? ccVar.getId() : "";
    }

    public void setZIndex(float f) {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            ccVar.setZIndex(f);
        }
    }

    public float getZIndex() {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            return ccVar.getZIndex();
        }
        return 0.0f;
    }

    public void setVisible(boolean z) {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            ccVar.setVisible(z);
        }
    }

    public boolean isVisible() {
        IBuildingDelegate ccVar = this.f11991a;
        if (ccVar != null) {
            return ccVar.isVisible();
        }
        return false;
    }
}
