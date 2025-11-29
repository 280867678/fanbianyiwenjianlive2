package com.eclipsesource.v8.debug.mirror;

import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;

public class Frame extends Mirror {
    private static final String ARGUMENT_COUNT = "argumentCount";
    private static final String ARGUMENT_NAME = "argumentName";
    private static final String ARGUMENT_VALUE = "argumentValue";
    private static final String COLUMN = "column";
    private static final String FUNC = "func";
    private static final String LINE = "line";
    private static final String LOCAL_COUNT = "localCount";
    private static final String LOCAL_NAME = "localName";
    private static final String LOCAL_VALUE = "localValue";
    private static final String NAME = "name";
    private static final String POSITION = "position";
    private static final String SCOPE = "scope";
    private static final String SCOPE_COUNT = "scopeCount";
    private static final String SCRIPT = "script";
    private static final String SOURCE_LOCATION = "sourceLocation";
    private static final String SOURCE_TEXT = "sourceText";

    public boolean isFrame() {
        return true;
    }

    public Frame(V8Object v8Object) {
        super(v8Object);
    }

    public int getScopeCount() {
        return this.v8Object.executeIntegerFunction(SCOPE_COUNT, null);
    }

    public SourceLocation getSourceLocation() {
        V8Array v8Array = null;
        V8Value executeObjectFunction = this.v8Object.executeObjectFunction(SOURCE_LOCATION, null);
        Mirror function = getFunction();
        String scriptName = function.getScriptName();
        try {
            V8Object v8Object = (V8Object) executeObjectFunction.get(SCRIPT);
            if (v8Object != null) {
                v8Array = v8Object.getString("name");
                v8Object.close();
            }
            if (v8Array != null || scriptName == null) {
                scriptName = "undefined";
            }
            SourceLocation sourceLocation = new SourceLocation(scriptName, executeObjectFunction.getInteger("position"), executeObjectFunction.getInteger(LINE), executeObjectFunction.getInteger(COLUMN), executeObjectFunction.getString(SOURCE_TEXT));
            return sourceLocation;
        } finally {
            function.close();
            executeObjectFunction.close();
        }
    }

    public int getArgumentCount() {
        return this.v8Object.executeIntegerFunction(ARGUMENT_COUNT, null);
    }

    public String getArgumentName(int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i);
        try {
            i = this.v8Object.executeStringFunction(ARGUMENT_NAME, v8Array);
            return i;
        } finally {
            v8Array.close();
        }
    }

    public ValueMirror getArgumentValue(int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i);
        i = 0;
        try {
            i = this.v8Object.executeObjectFunction(ARGUMENT_VALUE, v8Array);
            if (Mirror.isValue(i)) {
                ValueMirror valueMirror = new ValueMirror(i);
                return valueMirror;
            }
            throw new IllegalStateException("Argument value is not a ValueMirror");
        } finally {
            v8Array.close();
            if (i != 0) {
                i.close();
            }
        }
    }

    public ValueMirror getLocalValue(int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i);
        i = 0;
        try {
            i = this.v8Object.executeObjectFunction(LOCAL_VALUE, v8Array);
            if (Mirror.isValue(i)) {
                ValueMirror createMirror = Mirror.createMirror(i);
                return createMirror;
            }
            throw new IllegalStateException("Local value is not a ValueMirror");
        } finally {
            v8Array.close();
            if (i != 0) {
                i.close();
            }
        }
    }

    public int getLocalCount() {
        return this.v8Object.executeIntegerFunction(LOCAL_COUNT, null);
    }

    public String getLocalName(int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i);
        try {
            i = this.v8Object.executeStringFunction(LOCAL_NAME, v8Array);
            return i;
        } finally {
            v8Array.close();
        }
    }

    public Scope getScope(int i) {
        V8Value v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(i);
        i = 0;
        try {
            i = this.v8Object.executeObjectFunction(SCOPE, v8Array);
            Scope scope = new Scope(i);
            return scope;
        } finally {
            v8Array.close();
            if (i != 0) {
                i.close();
            }
        }
    }

    public FunctionMirror getFunction() {
        V8Value v8Value = null;
        try {
            v8Value = this.v8Object.executeObjectFunction(FUNC, null);
            FunctionMirror functionMirror = new FunctionMirror(v8Value);
            return functionMirror;
        } finally {
            if (v8Value != null) {
                v8Value.close();
            }
        }
    }
}
