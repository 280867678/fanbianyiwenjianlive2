package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Utils;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.SystemInfoPlugin */
/* loaded from: classes4.dex */
public class SystemInfoPlugin extends Plugin {
    Map settingMap;

    public SystemInfoPlugin() {
        super("systeminfo");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        if (this.settingMap == null) {
            this.settingMap = Utils.launchSettings(getWebViewFragment().getActivity(), null);
        }
        bVar.response(this.settingMap);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        super.unload();
        if (this.settingMap != null) {
            this.settingMap = null;
        }
    }
}
