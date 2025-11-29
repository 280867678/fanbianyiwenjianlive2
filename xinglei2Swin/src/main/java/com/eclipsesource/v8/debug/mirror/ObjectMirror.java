package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;

public class ObjectMirror extends ValueMirror {
    private static final String PROPERTIES = "properties";
    private static final String PROPERTY_NAMES = "propertyNames";

    public boolean isObject() {
        return true;
    }

    public String toString() {
        return this.v8Object.toString();
    }

    ObjectMirror(V8Object v8Object) {
        super(v8Object);
    }

    public String[] getPropertyNames(ObjectMirror$PropertyKind objectMirror$PropertyKind, int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(objectMirror$PropertyKind.index);
        v8Array.push(i);
        objectMirror$PropertyKind = null;
        try {
            objectMirror$PropertyKind = this.v8Object.executeArrayFunction(PROPERTY_NAMES, v8Array);
            i = new String[objectMirror$PropertyKind.length()];
            for (int i2 = 0; i2 < i.length; i2++) {
                i[i2] = objectMirror$PropertyKind.getString(i2);
            }
            return i;
        } finally {
            v8Array.close();
            if (objectMirror$PropertyKind != null) {
                objectMirror$PropertyKind.close();
            }
        }
    }

    public PropertiesArray getProperties(ObjectMirror$PropertyKind objectMirror$PropertyKind, int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(objectMirror$PropertyKind.index);
        v8Array.push(i);
        objectMirror$PropertyKind = null;
        try {
            objectMirror$PropertyKind = this.v8Object.executeArrayFunction(PROPERTIES, v8Array);
            i = new PropertiesArray(objectMirror$PropertyKind);
            return i;
        } finally {
            v8Array.close();
            if (!(objectMirror$PropertyKind == null || objectMirror$PropertyKind.isReleased())) {
                objectMirror$PropertyKind.close();
            }
        }
    }
}
