package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;

public class PropertyMirror extends Mirror {
    public boolean isProperty() {
        return true;
    }

    PropertyMirror(V8Object v8Object) {
        super(v8Object);
    }

    public String getName() {
        return this.v8Object.executeStringFunction("name", null);
    }

    public Mirror getValue() {
        V8Value executeObjectFunction = this.v8Object.executeObjectFunction("value", null);
        try {
            Mirror createMirror = Mirror.createMirror(executeObjectFunction);
            return createMirror;
        } finally {
            executeObjectFunction.close();
        }
    }
}
