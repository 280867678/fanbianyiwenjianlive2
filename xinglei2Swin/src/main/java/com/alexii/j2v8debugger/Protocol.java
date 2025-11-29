package com.alexii.j2v8debugger;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/alexii/j2v8debugger/Protocol;", "", "()V", "Debugger", "Runtime", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class Protocol {
    public static final Protocol INSTANCE = new Protocol();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u0014\u0010!\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0006R\u0014\u0010#\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0006R\u0014\u0010%\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0006R\u000e\u0010'\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/alexii/j2v8debugger/Protocol$Debugger;", "", "()V", "BreakpointResolved", "", "getBreakpointResolved", "()Ljava/lang/String;", "Enable", "getEnable", "EvaluateOnCallFrame", "getEvaluateOnCallFrame", "Pause", "getPause", "Paused", "getPaused", "RemoveBreakpoint", "getRemoveBreakpoint", "Resume", "getResume", "Resumed", "getResumed", "ScriptParsed", "getScriptParsed", "SetAsyncCallStackDepth", "getSetAsyncCallStackDepth", "SetBreakpointByUrl", "getSetBreakpointByUrl", "SetBreakpointsActive", "getSetBreakpointsActive", "SetPauseOnExceptions", "getSetPauseOnExceptions", "SetSkipAllPauses", "getSetSkipAllPauses", "StepInto", "getStepInto", "StepOut", "getStepOut", "StepOver", "getStepOver", "domain", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
    public static final class Debugger {
        @NotNull
        private static final String BreakpointResolved;
        @NotNull
        private static final String Enable;
        @NotNull
        private static final String EvaluateOnCallFrame;
        public static final Debugger INSTANCE = new Debugger();
        @NotNull
        private static final String Pause;
        @NotNull
        private static final String Paused;
        @NotNull
        private static final String RemoveBreakpoint;
        @NotNull
        private static final String Resume;
        @NotNull
        private static final String Resumed;
        @NotNull
        private static final String ScriptParsed;
        @NotNull
        private static final String SetAsyncCallStackDepth;
        @NotNull
        private static final String SetBreakpointByUrl;
        @NotNull
        private static final String SetBreakpointsActive;
        @NotNull
        private static final String SetPauseOnExceptions;
        @NotNull
        private static final String SetSkipAllPauses;
        @NotNull
        private static final String StepInto;
        @NotNull
        private static final String StepOut;
        @NotNull
        private static final String StepOver;
        private static final String domain = "Debugger";

        static {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".breakpointResolved");
            BreakpointResolved = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".evaluateOnCallFrame");
            EvaluateOnCallFrame = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".enable");
            Enable = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".pause");
            Pause = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".paused");
            Paused = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".removeBreakpoint");
            RemoveBreakpoint = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".resume");
            Resume = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".resumed");
            Resumed = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".scriptParsed");
            ScriptParsed = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".setAsyncCallStackDepth");
            SetAsyncCallStackDepth = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".setBreakpointsActive");
            SetBreakpointsActive = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".setBreakpointByUrl");
            SetBreakpointByUrl = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".setPauseOnExceptions");
            SetPauseOnExceptions = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".setSkipAllPauses");
            SetSkipAllPauses = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".stepInto");
            StepInto = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".stepOut");
            StepOut = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".stepOver");
            StepOver = stringBuilder.toString();
        }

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

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u000e\u0010\u000b\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/alexii/j2v8debugger/Protocol$Runtime;", "", "()V", "Enable", "", "getEnable", "()Ljava/lang/String;", "GetProperties", "getGetProperties", "RunIfWaitingForDebugger", "getRunIfWaitingForDebugger", "domain", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
    public static final class Runtime {
        @NotNull
        private static final String Enable;
        @NotNull
        private static final String GetProperties;
        public static final Runtime INSTANCE = new Runtime();
        @NotNull
        private static final String RunIfWaitingForDebugger;
        private static final String domain = domain;

        static {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".enable");
            Enable = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".getProperties");
            GetProperties = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(domain);
            stringBuilder.append(".runIfWaitingForDebugger");
            RunIfWaitingForDebugger = stringBuilder.toString();
        }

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

    private Protocol() {
    }
}
