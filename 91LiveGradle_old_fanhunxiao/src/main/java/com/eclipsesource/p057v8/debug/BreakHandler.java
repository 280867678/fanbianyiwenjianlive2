package com.eclipsesource.p057v8.debug;

import com.eclipsesource.p057v8.V8Object;
import com.eclipsesource.p057v8.debug.DebugHandler;

/* renamed from: com.eclipsesource.v8.debug.BreakHandler */
public interface BreakHandler {
    void onBreak(DebugHandler.DebugEvent debugEvent, ExecutionState executionState, EventData eventData, V8Object v8Object);
}
