package com.amap.api.p213a.p214a;

import com.amap.api.maps.model.BuildingOverlayOptions;
import java.util.List;

/* renamed from: com.amap.api.a.a.cc */
/* loaded from: classes.dex */
public interface IBuildingDelegate {
    /* renamed from: a */
    void mo15889a(BuildingOverlayOptions buildingOverlayOptions);

    /* renamed from: a */
    void mo15888a(List<BuildingOverlayOptions> list);

    /* renamed from: b */
    List<BuildingOverlayOptions> mo15887b();

    /* renamed from: d */
    BuildingOverlayOptions mo15886d();

    void destroy();

    String getId();

    float getZIndex();

    boolean isVisible();

    void setVisible(boolean z);

    void setZIndex(float f);
}
