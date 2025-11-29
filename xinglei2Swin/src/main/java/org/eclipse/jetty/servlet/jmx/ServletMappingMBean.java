package org.eclipse.jetty.servlet.jmx;

import org.eclipse.jetty.jmx.ObjectMBean;
import org.eclipse.jetty.servlet.ServletMapping;

public class ServletMappingMBean extends ObjectMBean {
    public ServletMappingMBean(Object obj) {
        super(obj);
    }

    public String getObjectNameBasis() {
        if (this._managed != null && (this._managed instanceof ServletMapping)) {
            String servletName = ((ServletMapping) this._managed).getServletName();
            if (servletName != null) {
                return servletName;
            }
        }
        return super.getObjectNameBasis();
    }
}
