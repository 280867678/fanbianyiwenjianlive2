package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Object;

/* renamed from: com.eclipsesource.v8.debug.mirror.PropertyMirror */
public class PropertyMirror extends Mirror {
    @Override // com.eclipsesource.p057v8.debug.mirror.Mirror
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
        V8Object executeObjectFunction = this.v8Object.executeObjectFunction("value", null);
        try {
            return Mirror.createMirror(executeObjectFunction);
        } finally {
            executeObjectFunction.close();
        }
    }
}
