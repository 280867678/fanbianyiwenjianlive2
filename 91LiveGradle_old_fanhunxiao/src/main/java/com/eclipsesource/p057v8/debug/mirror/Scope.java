package com.eclipsesource.p057v8.debug.mirror;

import com.eclipsesource.p057v8.V8Array;
import com.eclipsesource.p057v8.V8Object;
import com.eclipsesource.p057v8.V8Value;

/* renamed from: com.eclipsesource.v8.debug.mirror.Scope */
public class Scope extends Mirror {
    private static final String SCOPE_OBJECT = "scopeObject";
    private static final String SCOPE_TYPE = "scopeType";
    private static final String SET_VARIABLE_VALUE = "setVariableValue";

    /* renamed from: com.eclipsesource.v8.debug.mirror.Scope$ScopeType */
    public enum ScopeType {
        Global(0),
        Local(1),
        With(2),
        Closure(3),
        Catch(4),
        Block(5),
        Script(6);
        
        int index;

        private ScopeType(int i) {
            this.index = i;
        }
    }

    Scope(V8Object v8Object) {
        super(v8Object);
    }

    public ScopeType getType() {
        return ScopeType.values()[this.v8Object.executeIntegerFunction(SCOPE_TYPE, null)];
    }

    public void setVariableValue(String str, int i) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(str);
        v8Array.push(i);
        try {
            this.v8Object.executeVoidFunction(SET_VARIABLE_VALUE, v8Array);
        } finally {
            v8Array.close();
        }
    }

    public void setVariableValue(String str, V8Value v8Value) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(str);
        v8Array.push(v8Value);
        try {
            this.v8Object.executeVoidFunction(SET_VARIABLE_VALUE, v8Array);
        } finally {
            v8Array.close();
        }
    }

    public void setVariableValue(String str, boolean z) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(str);
        v8Array.push(z);
        try {
            this.v8Object.executeVoidFunction(SET_VARIABLE_VALUE, v8Array);
        } finally {
            v8Array.close();
        }
    }

    public void setVariableValue(String str, String str2) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(str);
        v8Array.push(str2);
        try {
            this.v8Object.executeVoidFunction(SET_VARIABLE_VALUE, v8Array);
        } finally {
            v8Array.close();
        }
    }

    public void setVariableValue(String str, double d) {
        V8Array v8Array = new V8Array(this.v8Object.getRuntime());
        v8Array.push(str);
        v8Array.push(d);
        try {
            this.v8Object.executeVoidFunction(SET_VARIABLE_VALUE, v8Array);
        } finally {
            v8Array.close();
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:1:0x0001 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.eclipsesource.v8.V8Array] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.eclipsesource.v8.V8Value] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.eclipsesource.v8.V8Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.eclipsesource.v8.V8Object, com.eclipsesource.v8.V8Value] */
    /* JADX WARNING: Unknown variable types count: 2 */
    public ObjectMirror getScopeObject() {
        ?? r0 = 0;
        try {
            r0 = this.v8Object.executeObjectFunction(SCOPE_OBJECT, r0);
            return (ObjectMirror) Mirror.createMirror(r0);
        } finally {
            if (r0 != 0) {
                r0.close();
            }
        }
    }
}
