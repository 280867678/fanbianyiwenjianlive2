package com.eclipsesource.p057v8.debug;

import com.bumptech.glide.load.Key;
import com.eclipsesource.p057v8.C1274V8;
import com.eclipsesource.p057v8.JavaVoidCallback;
import com.eclipsesource.p057v8.Releasable;
import com.eclipsesource.p057v8.V8Array;
import com.eclipsesource.p057v8.V8Function;
import com.eclipsesource.p057v8.V8Object;
import com.eclipsesource.p057v8.V8Value;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.eclipsesource.v8.debug.V8DebugServer */
public class V8DebugServer {
    private static final String DEBUG_BREAK_HANDLER = "__j2v8_debug_handler";
    public static String DEBUG_OBJECT_NAME = "__j2v8_Debug";
    private static final String HEADER_EMBEDDING_HOST = "Embedding-Host: ";
    private static final String HEADER_PROTOCOL_VERSION = "Protocol-Version: ";
    private static final String HEADER_TYPE = "Type: ";
    private static final String HEADER_V8_VERSION = "V8-Version: ";
    private static final String J2V8_VERSION = "4.0.0";
    private static final String MAKE_BREAK_EVENT = "__j2v8_MakeBreakEvent";
    private static final String MAKE_COMPILE_EVENT = "__j2v8_MakeCompileEvent";
    private static final int PROTOCOL_BUFFER_SIZE = 4096;
    private static final Charset PROTOCOL_CHARSET = Charset.forName(Key.STRING_CHARSET_NAME);
    private static final byte[] PROTOCOL_CONTENT_LENGTH_BYTES = PROTOCOL_CONTENT_LENGTH_HEADER.getBytes(PROTOCOL_CHARSET);
    private static final String PROTOCOL_CONTENT_LENGTH_HEADER = "Content-Length:";
    private static final String PROTOCOL_EOL = "\r\n";
    private static final byte[] PROTOCOL_EOL_BYTES = PROTOCOL_EOL.getBytes(PROTOCOL_CHARSET);
    private static final String PROTOCOL_VERSION = "1";
    private static final String SET_LISTENER = "setListener";
    private static final String V8_DEBUG_OBJECT = "Debug";
    private static final String V8_VERSION = "4.10.253";
    private Socket client;
    private Object clientLock = new Object();
    private V8Object debugObject;
    private List<String> requests = new LinkedList();
    private V8Object runningStateDcp;
    private C1274V8 runtime;
    private ServerSocket server;
    private V8Object stoppedStateDcp;
    private boolean traceCommunication = false;
    private boolean waitForConnection;

    public static void configureV8ForDebugging() {
        try {
            C1274V8.setFlags("-expose-debug-as=" + DEBUG_OBJECT_NAME);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: finally extract failed */
    public V8DebugServer(C1274V8 v8, int i, boolean z) {
        this.runtime = v8;
        this.waitForConnection = z;
        V8Object object = v8.getObject(DEBUG_OBJECT_NAME);
        if (object == null) {
            System.err.println("Cannot initialize debugger server - global debug object not found.");
            return;
        }
        try {
            this.debugObject = object.getObject(V8_DEBUG_OBJECT);
            object.close();
            v8.executeVoidScript("(function() {\n " + DEBUG_OBJECT_NAME + ".Debug. " + MAKE_BREAK_EVENT + " = function (break_id,breakpoints_hit) {\n  return new " + DEBUG_OBJECT_NAME + ".BreakEvent(break_id,breakpoints_hit);\n }\n " + DEBUG_OBJECT_NAME + ".Debug. " + MAKE_COMPILE_EVENT + " = function(script,type) {\n  var scripts = " + DEBUG_OBJECT_NAME + ".Debug.scripts()\n  for (var i in scripts) {\n   if (scripts[i].id == script.id()) {\n     return new " + DEBUG_OBJECT_NAME + ".CompileEvent(scripts[i], type);\n   }\n  }\n  return {toJSONProtocol: function() {return ''}}\n }\n})()");
            try {
                this.server = new ServerSocket(i);
            } catch (Exception e) {
                logError(e);
            }
        } catch (Throwable th) {
            object.close();
            throw th;
        }
    }

    public int getPort() {
        ServerSocket serverSocket = this.server;
        if (serverSocket == null || !serverSocket.isBound()) {
            return -1;
        }
        return this.server.getLocalPort();
    }

    public void setTraceCommunication(boolean z) {
        this.traceCommunication = z;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0046 */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0046 A[LOOP:0: B:7:0x0046->B:20:0x0046, LOOP_START, SYNTHETIC] */
    public void start() {
        if (this.server != null) {
            boolean z = this.waitForConnection;
            Thread thread = new Thread(new ClientLoop(), "J2V8 Debugger Server");
            thread.setDaemon(true);
            thread.start();
            setupEventHandler();
            C1274V8 v8 = this.runtime;
            this.runningStateDcp = v8.executeObjectScript("(function() {return new " + DEBUG_OBJECT_NAME + ".DebugCommandProcessor(null, true)})()");
            if (z) {
                synchronized (this.clientLock) {
                    while (this.waitForConnection) {
                        this.clientLock.wait();
                    }
                }
                try {
                    processRequests(100);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public void stop() {
        try {
            this.server.close();
            synchronized (this.clientLock) {
                if (this.client != null) {
                    this.client.close();
                    this.client = null;
                }
            }
        } catch (IOException e) {
            logError(e);
        }
        V8Object v8Object = this.runningStateDcp;
        if (v8Object != null) {
            v8Object.close();
            this.runningStateDcp = null;
        }
        V8Object v8Object2 = this.debugObject;
        if (v8Object2 != null) {
            v8Object2.close();
            this.debugObject = null;
        }
        V8Object v8Object3 = this.stoppedStateDcp;
        if (v8Object3 != null) {
            v8Object3.close();
            this.stoppedStateDcp = null;
        }
    }

    private void sendJson(String str) throws IOException {
        sendMessage("", str.replace("\\/", "/"));
    }

    /* access modifiers changed from: protected */
    public void logError(Throwable th) {
        th.printStackTrace();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendMessage(String str, String str2) throws IOException {
        synchronized (this.clientLock) {
            if (isConnected()) {
                byte[] bytes = str2.getBytes(PROTOCOL_CHARSET);
                this.client.getOutputStream().write((str + PROTOCOL_CONTENT_LENGTH_HEADER + Integer.toString(bytes.length) + PROTOCOL_EOL + PROTOCOL_EOL).getBytes(PROTOCOL_CHARSET));
                if (bytes.length > 0) {
                    this.client.getOutputStream().write(bytes);
                }
            } else {
                throw new IOException("There is no connected client.");
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isConnected() {
        boolean z;
        synchronized (this.clientLock) {
            z = (this.server == null || this.client == null || !this.client.isConnected()) ? false : true;
        }
        return z;
    }

    public void processRequests(long j) throws InterruptedException {
        String[] strArr;
        if (this.server != null) {
            long currentTimeMillis = System.currentTimeMillis();
            while (true) {
                synchronized (this.requests) {
                    strArr = (String[]) this.requests.toArray(new String[this.requests.size()]);
                    this.requests.clear();
                }
                for (String str : strArr) {
                    try {
                        processRequest(str);
                    } catch (Exception e) {
                        logError(e);
                    }
                }
                if (strArr.length <= 0) {
                    int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
                    if (i > 0) {
                        Thread.sleep(10);
                    }
                    if (i <= 0 || currentTimeMillis + j <= System.currentTimeMillis()) {
                        return;
                    }
                }
            }
        }
    }

    private void processRequest(String str) throws IOException {
        if (this.traceCommunication) {
            PrintStream printStream = System.out;
            printStream.println("Got message: \n" + str.substring(0, Math.min(str.length(), 1000)));
        }
        V8Array v8Array = new V8Array(this.runtime);
        v8Array.push(str);
        V8Object v8Object = this.stoppedStateDcp;
        if (v8Object == null) {
            v8Object = this.runningStateDcp;
        }
        String obj = v8Object.executeFunction("processDebugJSONRequest", v8Array).toString();
        if (this.stoppedStateDcp == null && obj.contains("\"running\":false")) {
            obj = obj.replace("\"running\":false", "\"running\":true").replace("\"success\":true", "\"success\":false").replace("{\"", "{\"message\":\"Client requested suspension is not supported on J2V8.\",\"");
            v8Object.add("running_", true);
        }
        if (this.traceCommunication) {
            PrintStream printStream2 = System.out;
            printStream2.println("Returning response: \n" + obj.substring(0, Math.min(obj.length(), 1000)));
        }
        sendJson(obj);
    }

    private void setupEventHandler() {
        V8Array v8Array;
        Throwable th;
        V8Function v8Function;
        this.debugObject.registerJavaMethod(new EventHandler(), DEBUG_BREAK_HANDLER);
        try {
            v8Function = (V8Function) this.debugObject.getObject(DEBUG_BREAK_HANDLER);
            try {
                v8Array = new V8Array(this.runtime);
            } catch (Throwable th2) {
                v8Array = null;
                th = th2;
                v8Function.close();
                v8Array.close();
                throw th;
            }
            try {
                v8Array.push((V8Value) v8Function);
                this.debugObject.executeFunction(SET_LISTENER, v8Array);
                if (v8Function != null && !v8Function.isReleased()) {
                    v8Function.close();
                }
                if (!v8Array.isReleased()) {
                    v8Array.close();
                }
            } catch (Throwable th3) {
                th = th3;
                v8Function.close();
                v8Array.close();
                throw th;
            }
        } catch (Throwable th4) {
            v8Array = null;
            th = th4;
            v8Function = null;
            if (v8Function != null && !v8Function.isReleased()) {
                v8Function.close();
            }
            if (v8Array != null && !v8Array.isReleased()) {
                v8Array.close();
            }
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0097  */
    private void enterBreakLoop(V8Object v8Object, V8Object v8Object2) throws IOException {
        V8Object v8Object3;
        Throwable th;
        try {
            V8Array v8Array = new V8Array(this.runtime);
            try {
                v8Array.push(false);
                this.stoppedStateDcp = v8Object.executeObjectFunction("debugCommandProcessor", v8Array);
                v8Array.close();
                int integer = v8Object.getInteger("break_id");
                V8Array array = v8Object2.getArray("break_points_hit_");
                V8Array v8Array2 = new V8Array(this.runtime);
                try {
                    v8Array2.push(integer);
                    v8Array2.push((V8Value) array);
                    v8Object3 = this.debugObject.executeObjectFunction(MAKE_BREAK_EVENT, v8Array2);
                    try {
                        String executeStringFunction = v8Object3.executeStringFunction("toJSONProtocol", null);
                        if (this.traceCommunication) {
                            System.out.println("Sending event (Break):\n" + executeStringFunction);
                        }
                        sendJson(executeStringFunction);
                        v8Array2.close();
                        array.close();
                        if (v8Object3 != null) {
                            v8Object3.close();
                        }
                        while (isConnected() && !this.stoppedStateDcp.executeBooleanFunction("isRunning", null)) {
                            try {
                                processRequests(10);
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        v8Array2.close();
                        array.close();
                        if (v8Object3 != null) {
                            v8Object3.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    v8Object3 = null;
                    v8Array2.close();
                    array.close();
                    if (v8Object3 != null) {
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                v8Array.close();
                throw th4;
            }
        } finally {
            this.stoppedStateDcp.close();
            this.stoppedStateDcp = null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0080  */
    private void sendCompileEvent(V8Object v8Object) throws IOException {
        Throwable th;
        V8Object v8Object2;
        if (isConnected()) {
            int integer = v8Object.getInteger("type_");
            V8Object object = v8Object.getObject("script_");
            V8Array v8Array = new V8Array(this.runtime);
            try {
                v8Array.push((V8Value) object);
                v8Array.push(integer);
                v8Object2 = this.debugObject.executeObjectFunction(MAKE_COMPILE_EVENT, v8Array);
                try {
                    String executeStringFunction = v8Object2.executeStringFunction("toJSONProtocol", null);
                    if (this.traceCommunication) {
                        System.out.println("Sending event (CompileEvent):\n" + executeStringFunction.substring(0, Math.min(executeStringFunction.length(), 1000)));
                    }
                    if (executeStringFunction.length() > 0) {
                        sendJson(executeStringFunction);
                    }
                    v8Array.close();
                    object.close();
                    if (v8Object2 != null) {
                        v8Object2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    v8Array.close();
                    object.close();
                    if (v8Object2 != null) {
                        v8Object2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                v8Object2 = null;
                v8Array.close();
                object.close();
                if (v8Object2 != null) {
                }
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.eclipsesource.v8.debug.V8DebugServer$EventHandler */
    public class EventHandler implements JavaVoidCallback {
        private EventHandler() {
        }

        @Override // com.eclipsesource.p057v8.JavaVoidCallback
        public void invoke(V8Object v8Object, V8Array v8Array) {
            Throwable th;
            V8Object v8Object2;
            V8Object v8Object3;
            Exception e;
            if (v8Array != null && !v8Array.isUndefined()) {
                V8Object v8Object4 = null;
                try {
                    int integer = v8Array.getInteger(0);
                    v8Object2 = v8Array.getObject(1);
                    try {
                        V8Object object = v8Array.getObject(2);
                        if (V8DebugServer.this.traceCommunication) {
                            String str = "unknown";
                            switch (integer) {
                                case 1:
                                    str = "Break";
                                    break;
                                case 2:
                                    str = "Exception";
                                    break;
                                case 3:
                                    str = "NewFunction";
                                    break;
                                case 4:
                                    str = "BeforeCompile";
                                    break;
                                case 5:
                                    str = "AfterCompile";
                                    break;
                                case 6:
                                    str = "CompileError";
                                    break;
                                case 7:
                                    str = "PromiseEvent";
                                    break;
                                case 8:
                                    str = "AsyncTaskEvent";
                                    break;
                            }
                            System.out.println("V8 has emmitted an event of type " + str);
                        }
                        if (!V8DebugServer.this.isConnected()) {
                            safeRelease(v8Object2);
                            safeRelease(object);
                            return;
                        }
                        if (integer == 1) {
                            V8DebugServer.this.enterBreakLoop(v8Object2, object);
                        } else if (integer == 5 || integer == 6) {
                            V8DebugServer.this.sendCompileEvent(object);
                        }
                        safeRelease(v8Object2);
                        safeRelease(object);
                    } catch (Exception e2) {
                        e = e2;
                        v8Object3 = null;
                        v8Object4 = v8Object2;
                        try {
                            V8DebugServer.this.logError(e);
                            safeRelease(v8Object4);
                            safeRelease(v8Object3);
                        } catch (Throwable th2) {
                            th = th2;
                            v8Object2 = v8Object4;
                            v8Object4 = v8Object3;
                            safeRelease(v8Object2);
                            safeRelease(v8Object4);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        safeRelease(v8Object2);
                        safeRelease(v8Object4);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    v8Object3 = null;
                    V8DebugServer.this.logError(e);
                    safeRelease(v8Object4);
                    safeRelease(v8Object3);
                } catch (Throwable th4) {
                    th = th4;
                    v8Object2 = null;
                    safeRelease(v8Object2);
                    safeRelease(v8Object4);
                    throw th;
                }
            }
        }

        private void safeRelease(Releasable releasable) {
            if (releasable != null) {
                releasable.release();
            }
        }
    }

    /* renamed from: com.eclipsesource.v8.debug.V8DebugServer$ClientLoop */
    private class ClientLoop implements Runnable {
        private int from;

        private ClientLoop() {
        }

        public void run() {
            while (true) {
                try {
                    Socket accept = V8DebugServer.this.server.accept();
                    accept.setTcpNoDelay(true);
                    synchronized (V8DebugServer.this.clientLock) {
                        V8DebugServer.this.client = accept;
                        V8DebugServer.this.waitForConnection = false;
                        V8DebugServer.this.clientLock.notifyAll();
                    }
                    startHandshake();
                    processClientRequests();
                } catch (Exception e) {
                    synchronized (V8DebugServer.this.clientLock) {
                        if (V8DebugServer.this.client != null) {
                            try {
                                V8DebugServer.this.client.close();
                            } catch (IOException unused) {
                            }
                            V8DebugServer.this.client = null;
                        }
                        V8DebugServer.this.logError(e);
                    }
                }
            }
        }

        private void startHandshake() throws IOException {
            V8DebugServer.this.sendMessage(V8DebugServer.HEADER_V8_VERSION + V8DebugServer.V8_VERSION + V8DebugServer.PROTOCOL_EOL + V8DebugServer.HEADER_PROTOCOL_VERSION + "1" + V8DebugServer.PROTOCOL_EOL + V8DebugServer.HEADER_EMBEDDING_HOST + "j2v8 " + V8DebugServer.J2V8_VERSION + V8DebugServer.PROTOCOL_EOL + V8DebugServer.HEADER_TYPE + "connect" + V8DebugServer.PROTOCOL_EOL, "");
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0056  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0077  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x007c A[EDGE_INSN: B:44:0x007c->B:31:0x007c ?: BREAK  , SYNTHETIC] */
        private void processClientRequests() throws IOException {
            InputStream inputStream;
            int i;
            byte[] bArr = new byte[0];
            byte[] bArr2 = new byte[4096];
            synchronized (V8DebugServer.this.clientLock) {
                inputStream = V8DebugServer.this.client.getInputStream();
            }
            byte[] bArr3 = bArr;
            int i2 = 0;
            boolean z = false;
            int i3 = -1;
            while (true) {
                int read = inputStream.read(bArr2, i2, 4096 - i2);
                if (read > 0) {
                    int i4 = read + i2;
                    this.from = 0;
                    while (true) {
                        if (i3 >= 0) {
                            i = i3;
                            if (z && !(z = skipToolInfo(bArr2, i4))) {
                                break;
                            }
                            int min = Math.min(i - bArr3.length, i4 - this.from);
                            bArr3 = join(bArr3, bArr2, this.from, min);
                            this.from += min;
                            if (bArr3.length != i) {
                                String str = new String(bArr3, V8DebugServer.PROTOCOL_CHARSET);
                                synchronized (V8DebugServer.this.requests) {
                                    V8DebugServer.this.requests.add(str);
                                }
                                bArr3 = bArr;
                                z = false;
                                i3 = -1;
                            } else {
                                i3 = i;
                            }
                            if (this.from >= i4) {
                                break;
                            }
                        } else {
                            i = readContentLength(bArr2, i4);
                            if (i < 0) {
                                break;
                            }
                            if (z) {
                            }
                            int min2 = Math.min(i - bArr3.length, i4 - this.from);
                            bArr3 = join(bArr3, bArr2, this.from, min2);
                            this.from += min2;
                            if (bArr3.length != i) {
                            }
                            if (this.from >= i4) {
                            }
                        }
                    }
                    i3 = i;
                    int i5 = this.from;
                    if (i5 < i4) {
                        System.arraycopy(bArr2, i5, bArr2, 0, i4 - i5);
                        i2 = i4 - this.from;
                    } else {
                        i2 = 0;
                    }
                } else {
                    return;
                }
            }
        }

        private int readContentLength(byte[] bArr, int i) throws IOException {
            int length;
            int indexOf;
            int indexOf2 = indexOf(V8DebugServer.PROTOCOL_CONTENT_LENGTH_BYTES, bArr, this.from, i);
            if (indexOf2 < 0 || (indexOf = indexOf(V8DebugServer.PROTOCOL_EOL_BYTES, bArr, (length = indexOf2 + V8DebugServer.PROTOCOL_CONTENT_LENGTH_BYTES.length), i)) < 0) {
                return -1;
            }
            String str = new String(bArr, length, indexOf - length, V8DebugServer.PROTOCOL_CHARSET);
            try {
                int parseInt = Integer.parseInt(str.trim());
                this.from = indexOf + V8DebugServer.PROTOCOL_EOL_BYTES.length;
                return parseInt;
            } catch (Exception unused) {
                throw new IOException("Invalid content length header: '" + str + "' in message" + new String(bArr, V8DebugServer.PROTOCOL_CHARSET));
            }
        }

        private boolean skipToolInfo(byte[] bArr, int i) {
            int indexOf = indexOf(V8DebugServer.PROTOCOL_EOL_BYTES, bArr, this.from, i);
            if (indexOf < 0) {
                return false;
            }
            this.from = indexOf + V8DebugServer.PROTOCOL_EOL_BYTES.length;
            return true;
        }

        private int indexOf(byte[] bArr, byte[] bArr2, int i, int i2) {
            int length = bArr.length;
            while (i < i2) {
                for (int i3 = 0; i3 <= length; i3++) {
                    if (i3 == length) {
                        return i;
                    }
                    int i4 = i + i3;
                    if (i4 >= i2 || bArr2[i4] != bArr[i3]) {
                        break;
                    }
                }
                i++;
            }
            return -1;
        }

        private byte[] join(byte[] bArr, byte[] bArr2, int i, int i2) {
            byte[] bArr3 = new byte[(bArr.length + i2)];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, i, bArr3, bArr.length, i2);
            return bArr3;
        }
    }
}
