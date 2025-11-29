package org.eclipse.jetty.util.ajax;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.eclipse.jetty.util.ajax.JSON.Convertor;
import org.eclipse.jetty.util.ajax.JSON.Output;

public class JSONObjectConvertor implements Convertor {
    private Set _excluded;
    private boolean _fromJSON;

    public JSONObjectConvertor() {
        this._excluded = null;
        this._fromJSON = false;
    }

    public JSONObjectConvertor(boolean z) {
        this._excluded = null;
        this._fromJSON = z;
    }

    public JSONObjectConvertor(boolean z, String[] strArr) {
        this._excluded = null;
        this._fromJSON = z;
        if (strArr != null) {
            this._excluded = new HashSet(Arrays.asList(strArr));
        }
    }

    public Object fromJSON(Map map) {
        if (!this._fromJSON) {
            return map;
        }
        throw new UnsupportedOperationException();
    }

    public void toJSON(Object obj, Output output) {
        try {
            obj.getClass();
            if (this._fromJSON) {
                output.addClass(obj.getClass());
            }
            Method[] methods = obj.getClass().getMethods();
            for (Method method : methods) {
                if (!(Modifier.isStatic(method.getModifiers()) || method.getParameterTypes().length != 0 || method.getReturnType() == null || method.getDeclaringClass() == Object.class)) {
                    String name = method.getName();
                    StringBuilder stringBuilder;
                    if (name.startsWith("is")) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(name.substring(2, 3).toLowerCase(Locale.ENGLISH));
                        stringBuilder.append(name.substring(3));
                        name = stringBuilder.toString();
                    } else if (name.startsWith("get")) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(name.substring(3, 4).toLowerCase(Locale.ENGLISH));
                        stringBuilder.append(name.substring(4));
                        name = stringBuilder.toString();
                    }
                    if (includeField(name, obj, method)) {
                        output.add(name, method.invoke(obj, null));
                    }
                }
            }
        } catch (Object obj2) {
            output = new IllegalArgumentException(obj2);
        }
    }

    protected boolean includeField(String str, Object obj, Method method) {
        obj = this._excluded;
        if (obj != null) {
            if (obj.contains(str) != null) {
                return null;
            }
        }
        return true;
    }
}
