package com.gen.p060mh.webapps.container;

import com.gen.p060mh.webapps.container.impl.AppContainerImpl;
import com.gen.p060mh.webapps.container.impl.WebContainerImpl;

/* renamed from: com.gen.mh.webapps.container.ContainerFactory */
public class ContainerFactory {
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004c  */
    public Container createContainer(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != 96801) {
            if (hashCode != 117588) {
                if (hashCode == 3165170 && str.equals("game")) {
                    c = 1;
                    if (c != 0) {
                        return new WebContainerImpl();
                    }
                    if (c == 1) {
                        return new WebContainerImpl();
                    }
                    if (c != 2) {
                        return null;
                    }
                    return new AppContainerImpl();
                }
            } else if (str.equals("web")) {
                c = 0;
                if (c != 0) {
                }
            }
        } else if (str.equals("app")) {
            c = 2;
            if (c != 0) {
            }
        }
        c = 65535;
        if (c != 0) {
        }
    }
}
