package org.eclipse.jetty.util.ajax;

import java.lang.reflect.Method;
import java.util.Map;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.ajax.JSON.Convertor;
import org.eclipse.jetty.util.ajax.JSON.Output;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.seamless.xhtml.XHTML.ATTR;

public class JSONEnumConvertor implements Convertor {
    private static final Logger LOG = Log.getLogger(JSONEnumConvertor.class);
    private boolean _fromJSON;
    private Method _valueOf;

    public JSONEnumConvertor() {
        this(false);
    }

    public JSONEnumConvertor(boolean z) {
        try {
            this._valueOf = Loader.loadClass(getClass(), "java.lang.Enum").getMethod("valueOf", new Class[]{Class.class, String.class});
            this._fromJSON = z;
        } catch (boolean z2) {
            throw new RuntimeException("!Enums", z2);
        }
    }

    public Object fromJSON(Map map) {
        if (this._fromJSON) {
            try {
                Class loadClass = Loader.loadClass(getClass(), (String) map.get(ATTR.CLASS));
                return this._valueOf.invoke(null, new Object[]{loadClass, map.get("value")});
            } catch (Map map2) {
                LOG.warn(map2);
                return null;
            }
        }
        throw new UnsupportedOperationException();
    }

    public void toJSON(Object obj, Output output) {
        if (this._fromJSON) {
            output.addClass(obj.getClass());
            output.add("value", ((Enum) obj).name());
            return;
        }
        output.add(((Enum) obj).name());
    }
}
