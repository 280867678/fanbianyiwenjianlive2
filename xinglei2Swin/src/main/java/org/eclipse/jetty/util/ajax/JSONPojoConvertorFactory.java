package org.eclipse.jetty.util.ajax;

import java.util.Map;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.ajax.JSON.Convertor;
import org.eclipse.jetty.util.ajax.JSON.Output;
import org.seamless.xhtml.XHTML.ATTR;

public class JSONPojoConvertorFactory implements Convertor {
    private final boolean _fromJson;
    private final JSON _json;

    public JSONPojoConvertorFactory(JSON json) {
        if (json != null) {
            this._json = json;
            this._fromJson = true;
            return;
        }
        throw new IllegalArgumentException();
    }

    public JSONPojoConvertorFactory(JSON json, boolean z) {
        if (json != null) {
            this._json = json;
            this._fromJson = z;
            return;
        }
        throw new IllegalArgumentException();
    }

    public void toJSON(Object obj, Output output) {
        Throwable e;
        String name = obj.getClass().getName();
        Convertor convertorFor = this._json.getConvertorFor(name);
        if (convertorFor == null) {
            try {
                Convertor jSONPojoConvertor = new JSONPojoConvertor(Loader.loadClass(JSON.class, name), this._fromJson);
                try {
                    this._json.addConvertorFor(name, jSONPojoConvertor);
                    convertorFor = jSONPojoConvertor;
                } catch (ClassNotFoundException e2) {
                    e = e2;
                    convertorFor = jSONPojoConvertor;
                    JSON.LOG.warn(e);
                    if (convertorFor == null) {
                        convertorFor.toJSON(obj, output);
                    }
                }
            } catch (ClassNotFoundException e3) {
                e = e3;
                JSON.LOG.warn(e);
                if (convertorFor == null) {
                    convertorFor.toJSON(obj, output);
                }
            }
        }
        if (convertorFor == null) {
            convertorFor.toJSON(obj, output);
        }
    }

    public Object fromJSON(Map map) {
        Throwable e;
        String str = (String) map.get(ATTR.CLASS);
        if (str == null) {
            return map;
        }
        Convertor convertorFor = this._json.getConvertorFor(str);
        if (convertorFor == null) {
            try {
                Convertor jSONPojoConvertor = new JSONPojoConvertor(Loader.loadClass(JSON.class, str), this._fromJson);
                try {
                    this._json.addConvertorFor(str, jSONPojoConvertor);
                    convertorFor = jSONPojoConvertor;
                } catch (ClassNotFoundException e2) {
                    e = e2;
                    convertorFor = jSONPojoConvertor;
                    JSON.LOG.warn(e);
                    return convertorFor != null ? convertorFor.fromJSON(map) : map;
                }
            } catch (ClassNotFoundException e3) {
                e = e3;
                JSON.LOG.warn(e);
                if (convertorFor != null) {
                }
            }
        }
        if (convertorFor != null) {
        }
    }
}
