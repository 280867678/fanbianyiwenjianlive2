package com.alexii.j2v8debugger;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, m104d2 = {"Lcom/alexii/j2v8debugger/Protocol;", "", "()V", com.alexii.j2v8debugger.Debugger.TAG, "Runtime", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Protocol {
    public static final Protocol INSTANCE = new Protocol();

    private Protocol() {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u0014\u0010!\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0006R\u0014\u0010#\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0006R\u0014\u0010%\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0006R\u000e\u0010'\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006("}, m104d2 = {"Lcom/alexii/j2v8debugger/Protocol$Debugger;", "", "()V", "BreakpointResolved", "", "getBreakpointResolved", "()Ljava/lang/String;", "Enable", "getEnable", "EvaluateOnCallFrame", "getEvaluateOnCallFrame", "Pause", "getPause", "Paused", "getPaused", "RemoveBreakpoint", "getRemoveBreakpoint", "Resume", "getResume", "Resumed", "getResumed", "ScriptParsed", "getScriptParsed", "SetAsyncCallStackDepth", "getSetAsyncCallStackDepth", "SetBreakpointByUrl", "getSetBreakpointByUrl", "SetBreakpointsActive", "getSetBreakpointsActive", "SetPauseOnExceptions", "getSetPauseOnExceptions", "SetSkipAllPauses", "getSetSkipAllPauses", "StepInto", "getStepInto", "StepOut", "getStepOut", "StepOver", "getStepOver", "domain", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class Debugger {
        public static final Debugger INSTANCE = new Debugger();
        private static final String domain = "Debugger";
        @NotNull
        private static final String BreakpointResolved = domain + ".breakpointResolved";
        @NotNull
        private static final String EvaluateOnCallFrame = domain + ".evaluateOnCallFrame";
        @NotNull
        private static final String Enable = domain + ".enable";
        @NotNull
        private static final String Pause = domain + ".pause";
        @NotNull
        private static final String Paused = domain + ".paused";
        @NotNull
        private static final String RemoveBreakpoint = domain + ".removeBreakpoint";
        @NotNull
        private static final String Resume = domain + ".resume";
        @NotNull
        private static final String Resumed = domain + ".resumed";
        @NotNull
        private static final String ScriptParsed = domain + ".scriptParsed";
        @NotNull
        private static final String SetAsyncCallStackDepth = domain + ".setAsyncCallStackDepth";
        @NotNull
        private static final String SetBreakpointsActive = domain + ".setBreakpointsActive";
        @NotNull
        private static final String SetBreakpointByUrl = domain + ".setBreakpointByUrl";
        @NotNull
        private static final String SetPauseOnExceptions = domain + ".setPauseOnExceptions";
        @NotNull
        private static final String SetSkipAllPauses = domain + ".setSkipAllPauses";
        @NotNull
        private static final String StepInto = domain + ".stepInto";
        @NotNull
        private static final String StepOut = domain + ".stepOut";
        @NotNull
        private static final String StepOver = domain + ".stepOver";

        private Debugger() {
        }

        @NotNull
        public final String getBreakpointResolved() {
            return BreakpointResolved;
        }

        @NotNull
        public final String getEvaluateOnCallFrame() {
            return EvaluateOnCallFrame;
        }

        @NotNull
        public final String getEnable() {
            return Enable;
        }

        @NotNull
        public final String getPause() {
            return Pause;
        }

        @NotNull
        public final String getPaused() {
            return Paused;
        }

        @NotNull
        public final String getRemoveBreakpoint() {
            return RemoveBreakpoint;
        }

        @NotNull
        public final String getResume() {
            return Resume;
        }

        @NotNull
        public final String getResumed() {
            return Resumed;
        }

        @NotNull
        public final String getScriptParsed() {
            return ScriptParsed;
        }

        @NotNull
        public final String getSetAsyncCallStackDepth() {
            return SetAsyncCallStackDepth;
        }

        @NotNull
        public final String getSetBreakpointsActive() {
            return SetBreakpointsActive;
        }

        @NotNull
        public final String getSetBreakpointByUrl() {
            return SetBreakpointByUrl;
        }

        @NotNull
        public final String getSetPauseOnExceptions() {
            return SetPauseOnExceptions;
        }

        @NotNull
        public final String getSetSkipAllPauses() {
            return SetSkipAllPauses;
        }

        @NotNull
        public final String getStepInto() {
            return StepInto;
        }

        @NotNull
        public final String getStepOut() {
            return StepOut;
        }

        @NotNull
        public final String getStepOver() {
            return StepOver;
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, m104d2 = {"Lcom/alexii/j2v8debugger/Protocol$Runtime;", "", "()V", "Enable", "", "getEnable", "()Ljava/lang/String;", "GetProperties", "getGetProperties", "RunIfWaitingForDebugger", "getRunIfWaitingForDebugger", "domain", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class Runtime {
        public static final Runtime INSTANCE = new Runtime();
        private static final String domain = domain;
        private static final String domain = domain;
        @NotNull
        private static final String Enable = domain + ".enable";
        @NotNull
        private static final String GetProperties = domain + ".getProperties";
        @NotNull
        private static final String RunIfWaitingForDebugger = domain + ".runIfWaitingForDebugger";

        private Runtime() {
        }

        @NotNull
        public final String getEnable() {
            return Enable;
        }

        @NotNull
        public final String getGetProperties() {
            return GetProperties;
        }

        @NotNull
        public final String getRunIfWaitingForDebugger() {
            return RunIfWaitingForDebugger;
        }
    }
}
