package com.eclipsesource.p157v8;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/* renamed from: com.eclipsesource.v8.NodeJS */
/* loaded from: classes2.dex */
public class NodeJS {
    private static final String GLOBAL = "global";
    private static final String NEXT_TICK = "nextTick";
    private static final String NODE = "node";
    private static final String PROCESS = "process";
    private static final String STARTUP_CALLBACK = "__run";
    private static final String STARTUP_SCRIPT = "global.__run(require, exports, module, __filename, __dirname);";
    private static final String STARTUP_SCRIPT_NAME = "startup";
    private static final String TMP_JS_EXT = ".js.tmp";
    private static final String VERSIONS = "versions";
    private String nodeVersion = null;
    private V8Function require;

    /* renamed from: v8 */
    private C4580V8 f13309v8;

    public static NodeJS createNodeJS() {
        return createNodeJS(null);
    }

    public String getNodeVersion() {
        Throwable th;
        V8Object v8Object;
        String str = this.nodeVersion;
        if (str != null) {
            return str;
        }
        V8Object v8Object2 = null;
        try {
            v8Object = this.f13309v8.getObject(PROCESS);
            try {
                v8Object2 = v8Object.getObject(VERSIONS);
                this.nodeVersion = v8Object2.getString(NODE);
                safeRelease(v8Object);
                safeRelease(v8Object2);
                return this.nodeVersion;
            } catch (Throwable th2) {
                th = th2;
                safeRelease(v8Object);
                safeRelease(v8Object2);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            v8Object = null;
        }
    }

    public static NodeJS createNodeJS(File file) {
        C4580V8 createV8Runtime = C4580V8.createV8Runtime(GLOBAL);
        NodeJS nodeJS = new NodeJS(createV8Runtime);
        createV8Runtime.registerJavaMethod(new JavaVoidCallback() { // from class: com.eclipsesource.v8.NodeJS.1
            @Override // com.eclipsesource.p157v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                V8Function v8Function = (V8Function) v8Array.get(0);
                try {
                    NodeJS.this.init(v8Function.twin());
                } finally {
                    v8Function.close();
                }
            }
        }, STARTUP_CALLBACK);
        try {
            File createTemporaryScriptFile = createTemporaryScriptFile(STARTUP_SCRIPT, "startup");
            createV8Runtime.createNodeRuntime(createTemporaryScriptFile.getAbsolutePath());
            createTemporaryScriptFile.delete();
            if (file != null) {
                nodeJS.exec(file);
            }
            return nodeJS;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public C4580V8 getRuntime() {
        return this.f13309v8;
    }

    public boolean handleMessage() {
        this.f13309v8.checkThread();
        return this.f13309v8.pumpMessageLoop();
    }

    public void release() {
        this.f13309v8.checkThread();
        if (!this.require.isReleased()) {
            this.require.close();
        }
        if (!this.f13309v8.isReleased()) {
            this.f13309v8.close();
        }
    }

    public boolean isRunning() {
        this.f13309v8.checkThread();
        return this.f13309v8.isRunning();
    }

    public V8Object require(File file) {
        this.f13309v8.checkThread();
        V8Array v8Array = new V8Array(this.f13309v8);
        try {
            v8Array.push(file.getAbsolutePath());
            return (V8Object) this.require.call(null, v8Array);
        } finally {
            v8Array.close();
        }
    }

    public void exec(File file) {
        V8Array v8Array;
        V8Object v8Object;
        Throwable th;
        V8Function createScriptExecutionCallback = createScriptExecutionCallback(file);
        try {
            v8Object = this.f13309v8.getObject(PROCESS);
            try {
                v8Array = new V8Array(this.f13309v8);
                try {
                    v8Array.push((V8Value) createScriptExecutionCallback);
                    v8Object.executeObjectFunction(NEXT_TICK, v8Array);
                    safeRelease(v8Object);
                    safeRelease(v8Array);
                    safeRelease(createScriptExecutionCallback);
                } catch (Throwable th2) {
                    th = th2;
                    safeRelease(v8Object);
                    safeRelease(v8Array);
                    safeRelease(createScriptExecutionCallback);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                v8Array = null;
            }
        } catch (Throwable th4) {
            th = th4;
            v8Array = null;
            v8Object = null;
        }
    }

    private V8Function createScriptExecutionCallback(final File file) {
        return new V8Function(this.f13309v8, new JavaCallback() { // from class: com.eclipsesource.v8.NodeJS.2
            @Override // com.eclipsesource.p157v8.JavaCallback
            public Object invoke(V8Object v8Object, V8Array v8Array) {
                V8Array v8Array2 = new V8Array(NodeJS.this.f13309v8);
                try {
                    v8Array2.push(file.getAbsolutePath());
                    return NodeJS.this.require.call(null, v8Array2);
                } finally {
                    v8Array2.close();
                }
            }
        });
    }

    private void safeRelease(Releasable releasable) {
        if (releasable != null) {
            releasable.release();
        }
    }

    private NodeJS(C4580V8 v8) {
        this.f13309v8 = v8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init(V8Function v8Function) {
        this.require = v8Function;
    }

    private static File createTemporaryScriptFile(String str, String str2) throws IOException {
        File createTempFile = File.createTempFile(str2, TMP_JS_EXT);
        PrintWriter printWriter = new PrintWriter(createTempFile, "UTF-8");
        try {
            printWriter.print(str);
            return createTempFile;
        } finally {
            printWriter.close();
        }
    }
}
