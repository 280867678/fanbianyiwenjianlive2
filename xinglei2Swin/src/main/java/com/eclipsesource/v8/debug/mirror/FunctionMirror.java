package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;

public class FunctionMirror extends ObjectMirror {
    private static final String NAME = "name";
    private static final String SCRIPT = "script";

    public boolean isFunction() {
        return true;
    }

    FunctionMirror(V8Object v8Object) {
        super(v8Object);
    }

    public String getName() {
        return this.v8Object.executeStringFunction("name", null);
    }

    public String getScriptName() {
        V8Value executeObjectFunction = this.v8Object.executeObjectFunction(SCRIPT, null);
        try {
            String executeStringFunction = executeObjectFunction.executeStringFunction("name", null);
            return executeStringFunction;
        } finally {
            executeObjectFunction.close();
        }
    }
}
