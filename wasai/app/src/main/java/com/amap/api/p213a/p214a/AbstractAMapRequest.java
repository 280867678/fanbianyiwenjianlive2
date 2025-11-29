package com.amap.api.p213a.p214a;

import com.amap.api.maps.MapsInitializer;
import java.util.Map;

/* renamed from: com.amap.api.a.a.dl */
/* loaded from: classes.dex */
public abstract class AbstractAMapRequest extends AbstractC2158ja {
    protected boolean isPostFlag = true;

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.AbstractC2158ja
    public Map<String, String> getRequestHead() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] makeHttpRequest() throws AMapCoreException {
        int protocol = MapsInitializer.getProtocol();
        NetManger a = NetManger.m14392a(false);
        if (protocol == 1) {
            if (this.isPostFlag) {
                return a.mo14389b(this);
            }
            return a.m14386d(this);
        } else if (protocol != 2) {
            return null;
        } else {
            if (this.isPostFlag) {
                return a.m14427a(this);
            }
            return a.m14385e(this);
        }
    }
}
