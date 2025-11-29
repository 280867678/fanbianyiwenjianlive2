package org.eclipse.jetty.util.ajax;

import java.util.Map;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.ajax.JSON;
import org.seamless.xhtml.XHTML;

/* loaded from: classes12.dex */
public class JSONPojoConvertorFactory implements JSON.Convertor {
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // org.eclipse.jetty.util.ajax.JSON.Convertor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void toJSON(Object obj, JSON.Output output) {
        ClassNotFoundException e;
        JSONPojoConvertor jSONPojoConvertor;
        String name = obj.getClass().getName();
        JSON.Convertor convertorFor = this._json.getConvertorFor(name);
        if (convertorFor == null) {
            try {
                jSONPojoConvertor = new JSONPojoConvertor(Loader.loadClass(JSON.class, name), this._fromJson);
            } catch (ClassNotFoundException e2) {
                e = e2;
            }
            try {
                this._json.addConvertorFor(name, jSONPojoConvertor);
                convertorFor = jSONPojoConvertor;
            } catch (ClassNotFoundException e3) {
                e = e3;
                convertorFor = jSONPojoConvertor;
                JSON.LOG.warn(e);
                if (convertorFor == null) {
                }
            }
        }
        if (convertorFor == null) {
            convertorFor.toJSON(obj, output);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // org.eclipse.jetty.util.ajax.JSON.Convertor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object fromJSON(Map map) {
        ClassNotFoundException e;
        String str = (String) map.get(XHTML.ATTR.CLASS);
        if (str == null) {
            return map;
        }
        JSON.Convertor convertorFor = this._json.getConvertorFor(str);
        if (convertorFor == null) {
            try {
                JSONPojoConvertor jSONPojoConvertor = new JSONPojoConvertor(Loader.loadClass(JSON.class, str), this._fromJson);
                try {
                    this._json.addConvertorFor(str, jSONPojoConvertor);
                    convertorFor = jSONPojoConvertor;
                } catch (ClassNotFoundException e2) {
                    e = e2;
                    convertorFor = jSONPojoConvertor;
                    JSON.LOG.warn(e);
                    if (convertorFor == null) {
                    }
                }
            } catch (ClassNotFoundException e3) {
                e = e3;
            }
        }
        return convertorFor == null ? convertorFor.fromJSON(map) : map;
    }
}
