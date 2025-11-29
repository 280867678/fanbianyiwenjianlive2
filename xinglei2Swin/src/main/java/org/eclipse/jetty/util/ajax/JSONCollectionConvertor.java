package org.eclipse.jetty.util.ajax;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.ajax.JSON.Convertor;
import org.eclipse.jetty.util.ajax.JSON.Output;
import org.seamless.xhtml.XHTML.ATTR;

public class JSONCollectionConvertor implements Convertor {
    public void toJSON(Object obj, Output output) {
        output.addClass(obj.getClass());
        output.add("list", ((Collection) obj).toArray());
    }

    public Object fromJSON(Map map) {
        try {
            Collection collection = (Collection) Loader.loadClass(getClass(), (String) map.get(ATTR.CLASS)).newInstance();
            Collections.addAll(collection, (Object[]) map.get("list"));
            return collection;
        } catch (Map map2) {
            if (map2 instanceof RuntimeException) {
                throw ((RuntimeException) map2);
            }
            throw new RuntimeException(map2);
        }
    }
}
