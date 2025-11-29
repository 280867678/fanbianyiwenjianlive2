package com.eclipsesource.p029v8.debug;

import com.eclipsesource.p029v8.V8Object;
import com.eclipsesource.p029v8.debug.DebugHandler;

/* renamed from: com.eclipsesource.v8.debug.BreakHandler */
/* loaded from: classes7.dex */
public interface BreakHandler {
    void onBreak(DebugHandler.DebugEvent debugEvent, ExecutionState executionState, EventData eventData, V8Object v8Object);
}
