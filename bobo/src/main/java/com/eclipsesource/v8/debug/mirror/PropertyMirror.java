package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Object;
import com.microsoft.appcenter.ingestion.models.CommonProperties;

public class PropertyMirror extends Mirror {
    @Override // com.eclipsesource.v8.debug.mirror.Mirror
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
        V8Object executeObjectFunction = this.v8Object.executeObjectFunction(CommonProperties.VALUE, null);
        try {
            return createMirror(executeObjectFunction);
        } finally {
            executeObjectFunction.close();
        }
    }
}
