package com.eclipsesource.v8;

import com.eclipsesource.v8.inspector.V8InspectorDelegate;
import com.eclipsesource.v8.utils.V8Executor;
import com.eclipsesource.v8.utils.V8Map;
import com.eclipsesource.v8.utils.V8Runnable;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class V8 extends V8Object {
    private static boolean initialized;
    private static Object invalid = new Object();
    private static Object lock = new Object();
    private static boolean nativeLibraryLoaded;
    private static Error nativeLoadError;
    private static Exception nativeLoadException;
    private static volatile int runtimeCounter;
    private static V8Value undefined = new Undefined();
    private static String v8Flags;
    private Map<String, Object> data;
    private V8Map<V8Executor> executors;
    private boolean forceTerminateExecutors;
    private Map<Long, V8$MethodDescriptor> functionRegistry;
    private final V8Locker locker;
    private long objectReferences;
    private LinkedList<ReferenceHandler> referenceHandlers;
    private LinkedList<V8Runnable> releaseHandlers;
    private List<Releasable> resources;
    private SignatureProvider signatureProvider;
    private long v8RuntimePtr;
    protected Map<Long, V8Value> v8WeakReferences;

    private native void _acquireLock(long j);

    private native void _add(long j, long j2, String str, double d);

    private native void _add(long j, long j2, String str, int i);

    private native void _add(long j, long j2, String str, String str2);

    private native void _add(long j, long j2, String str, boolean z);

    private native void _addArrayBooleanItem(long j, long j2, boolean z);

    private native void _addArrayDoubleItem(long j, long j2, double d);

    private native void _addArrayIntItem(long j, long j2, int i);

    private native void _addArrayNullItem(long j, long j2);

    private native void _addArrayObjectItem(long j, long j2, long j3);

    private native void _addArrayStringItem(long j, long j2, String str);

    private native void _addArrayUndefinedItem(long j, long j2);

    private native void _addNull(long j, long j2, String str);

    private native void _addObject(long j, long j2, String str, long j3);

    private native void _addUndefined(long j, long j2, String str);

    private native Object _arrayGet(long j, int i, long j2, int i2);

    private native boolean _arrayGetBoolean(long j, long j2, int i);

    private native int _arrayGetBooleans(long j, long j2, int i, int i2, boolean[] zArr);

    private native boolean[] _arrayGetBooleans(long j, long j2, int i, int i2);

    private native byte _arrayGetByte(long j, long j2, int i);

    private native int _arrayGetBytes(long j, long j2, int i, int i2, byte[] bArr);

    private native byte[] _arrayGetBytes(long j, long j2, int i, int i2);

    private native double _arrayGetDouble(long j, long j2, int i);

    private native int _arrayGetDoubles(long j, long j2, int i, int i2, double[] dArr);

    private native double[] _arrayGetDoubles(long j, long j2, int i, int i2);

    private native int _arrayGetInteger(long j, long j2, int i);

    private native int _arrayGetIntegers(long j, long j2, int i, int i2, int[] iArr);

    private native int[] _arrayGetIntegers(long j, long j2, int i, int i2);

    private native int _arrayGetSize(long j, long j2);

    private native String _arrayGetString(long j, long j2, int i);

    private native int _arrayGetStrings(long j, long j2, int i, int i2, String[] strArr);

    private native String[] _arrayGetStrings(long j, long j2, int i, int i2);

    private native void _clearWeak(long j, long j2);

    private native boolean _contains(long j, long j2, String str);

    private native long _createInspector(long j, V8InspectorDelegate v8InspectorDelegate, String str);

    private native long _createIsolate(String str);

    private native void _createTwin(long j, long j2, long j3);

    private native ByteBuffer _createV8ArrayBufferBackingStore(long j, long j2, int i);

    private native void _dispatchProtocolMessage(long j, long j2, String str);

    private native boolean _equals(long j, long j2, long j3);

    private native boolean _executeBooleanFunction(long j, long j2, String str, long j3);

    private native boolean _executeBooleanScript(long j, String str, String str2, int i);

    private native double _executeDoubleFunction(long j, long j2, String str, long j3);

    private native double _executeDoubleScript(long j, String str, String str2, int i);

    private native Object _executeFunction(long j, int i, long j2, String str, long j3);

    private native Object _executeFunction(long j, long j2, long j3, long j4);

    private native int _executeIntegerFunction(long j, long j2, String str, long j3);

    private native int _executeIntegerScript(long j, String str, String str2, int i);

    private native Object _executeScript(long j, int i, String str, String str2, int i2);

    private native String _executeStringFunction(long j, long j2, String str, long j3);

    private native String _executeStringScript(long j, String str, String str2, int i);

    private native void _executeVoidFunction(long j, long j2, String str, long j3);

    private native void _executeVoidScript(long j, String str, String str2, int i);

    private native Object _get(long j, int i, long j2, String str);

    private native int _getArrayType(long j, long j2);

    private native boolean _getBoolean(long j, long j2, String str);

    private static native long _getBuildID();

    private native String _getConstructorName(long j, long j2);

    private native double _getDouble(long j, long j2, String str);

    private native long _getGlobalObject(long j);

    private native int _getInteger(long j, long j2, String str);

    private native String[] _getKeys(long j, long j2);

    private native String _getString(long j, long j2, String str);

    private native int _getType(long j, long j2);

    private native int _getType(long j, long j2, int i);

    private native int _getType(long j, long j2, int i, int i2);

    private native int _getType(long j, long j2, String str);

    private static native String _getVersion();

    private native int _identityHash(long j, long j2);

    private native long _initEmptyContainer(long j);

    private native long _initNewV8Array(long j);

    private native long _initNewV8ArrayBuffer(long j, int i);

    private native long _initNewV8ArrayBuffer(long j, ByteBuffer byteBuffer, int i);

    private native long _initNewV8Float32Array(long j, long j2, int i, int i2);

    private native long _initNewV8Float64Array(long j, long j2, int i, int i2);

    private native long[] _initNewV8Function(long j);

    private native long _initNewV8Int16Array(long j, long j2, int i, int i2);

    private native long _initNewV8Int32Array(long j, long j2, int i, int i2);

    private native long _initNewV8Int8Array(long j, long j2, int i, int i2);

    private native long _initNewV8Object(long j);

    private native long _initNewV8UInt16Array(long j, long j2, int i, int i2);

    private native long _initNewV8UInt32Array(long j, long j2, int i, int i2);

    private native long _initNewV8UInt8Array(long j, long j2, int i, int i2);

    private native long _initNewV8UInt8ClampedArray(long j, long j2, int i, int i2);

    private static native boolean _isNodeCompatible();

    private static native boolean _isRunning(long j);

    private native boolean _isWeak(long j, long j2);

    private native void _lowMemoryNotification(long j);

    private static native boolean _pumpMessageLoop(long j);

    private native long _registerJavaMethod(long j, long j2, String str, boolean z);

    private native void _release(long j, long j2);

    private native void _releaseLock(long j);

    private native void _releaseMethodDescriptor(long j, long j2);

    private native void _releaseRuntime(long j);

    private native boolean _sameValue(long j, long j2, long j3);

    private native void _schedulePauseOnNextStatement(long j, long j2, String str);

    private static native void _setFlags(String str);

    private native void _setPrototype(long j, long j2, long j3);

    private native void _setWeak(long j, long j2);

    private static native void _startNodeJS(long j, String str);

    private native boolean _strictEquals(long j, long j2, long j3);

    private native void _terminateExecution(long j);

    private native String _toString(long j, long j2);

    public static String getSCMRevision() {
        return "Unknown revision ID";
    }

    private static synchronized void load(String str) {
        synchronized (V8.class) {
            try {
                LibraryLoader.loadLibrary(str);
                nativeLibraryLoaded = true;
            } catch (String str2) {
                nativeLoadError = str2;
            } catch (String str22) {
                nativeLoadException = str22;
            }
        }
    }

    public static boolean isLoaded() {
        return nativeLibraryLoaded;
    }

    public static void setFlags(String str) {
        v8Flags = str;
        initialized = null;
    }

    public static V8 createV8Runtime() {
        return createV8Runtime(null, null);
    }

    public static V8 createV8Runtime(String str) {
        return createV8Runtime(str, null);
    }

    public static V8 createV8Runtime(String str, String str2) {
        if (!nativeLibraryLoaded) {
            synchronized (lock) {
                if (!nativeLibraryLoaded) {
                    load(str2);
                }
            }
        }
        checkNativeLibraryLoaded();
        if (initialized == null) {
            _setFlags(v8Flags);
            initialized = true;
        }
        str2 = new V8(str);
        synchronized (lock) {
            runtimeCounter++;
        }
        return str2;
    }

    public void setSignatureProvider(SignatureProvider signatureProvider) {
        this.signatureProvider = signatureProvider;
    }

    public void addReferenceHandler(ReferenceHandler referenceHandler) {
        this.referenceHandlers.add(0, referenceHandler);
    }

    public void addReleaseHandler(V8Runnable v8Runnable) {
        this.releaseHandlers.add(v8Runnable);
    }

    public void removeReferenceHandler(ReferenceHandler referenceHandler) {
        this.referenceHandlers.remove(referenceHandler);
    }

    public void removeReleaseHandler(V8Runnable v8Runnable) {
        this.releaseHandlers.remove(v8Runnable);
    }

    public synchronized void setData(String str, Object obj) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(str, obj);
    }

    public Object getData(String str) {
        Map map = this.data;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    private void notifyReleaseHandlers(V8 v8) {
        Iterator it = this.releaseHandlers.iterator();
        while (it.hasNext()) {
            ((V8Runnable) it.next()).run(v8);
        }
    }

    private void notifyReferenceCreated(V8Value v8Value) {
        Iterator it = this.referenceHandlers.iterator();
        while (it.hasNext()) {
            ((ReferenceHandler) it.next()).v8HandleCreated(v8Value);
        }
    }

    private void notifyReferenceDisposed(V8Value v8Value) {
        Iterator it = this.referenceHandlers.iterator();
        while (it.hasNext()) {
            ((ReferenceHandler) it.next()).v8HandleDisposed(v8Value);
        }
    }

    private static void checkNativeLibraryLoaded() {
        if (!nativeLibraryLoaded) {
            String computeLibraryShortName = LibraryLoader.computeLibraryShortName(true);
            String computeLibraryShortName2 = LibraryLoader.computeLibraryShortName(false);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("J2V8 native library not loaded (");
            stringBuilder.append(computeLibraryShortName2);
            stringBuilder.append("/");
            stringBuilder.append(computeLibraryShortName);
            stringBuilder.append(")");
            computeLibraryShortName = stringBuilder.toString();
            Throwable th = nativeLoadError;
            if (th == null) {
                th = nativeLoadException;
                if (th != null) {
                    throw new IllegalStateException(computeLibraryShortName, th);
                }
                throw new IllegalStateException(computeLibraryShortName);
            }
            throw new IllegalStateException(computeLibraryShortName, th);
        }
    }

    protected V8() {
        this(null);
    }

    protected V8(String str) {
        super(null);
        this.v8WeakReferences = new HashMap();
        this.data = null;
        this.signatureProvider = null;
        this.objectReferences = 0;
        this.v8RuntimePtr = 0;
        this.resources = null;
        this.executors = null;
        this.forceTerminateExecutors = false;
        this.functionRegistry = new HashMap();
        this.referenceHandlers = new LinkedList();
        this.releaseHandlers = new LinkedList();
        this.released = false;
        this.v8RuntimePtr = _createIsolate(str);
        this.locker = new V8Locker(this);
        checkThread();
        this.objectHandle = _getGlobalObject(this.v8RuntimePtr);
    }

    public long createInspector(V8InspectorDelegate v8InspectorDelegate, String str) {
        return _createInspector(this.v8RuntimePtr, v8InspectorDelegate, str);
    }

    public void dispatchProtocolMessage(long j, String str) {
        checkThread();
        _dispatchProtocolMessage(this.v8RuntimePtr, j, str);
    }

    public void schedulePauseOnNextStatement(long j, String str) {
        checkThread();
        _schedulePauseOnNextStatement(this.v8RuntimePtr, j, str);
    }

    public static V8Value getUndefined() {
        return undefined;
    }

    public static int getActiveRuntimes() {
        return runtimeCounter;
    }

    public long getObjectReferenceCount() {
        return this.objectReferences - ((long) this.v8WeakReferences.size());
    }

    protected long getV8RuntimePtr() {
        return this.v8RuntimePtr;
    }

    public static String getV8Version() {
        return _getVersion();
    }

    public void close() {
        release(true);
    }

    @Deprecated
    public void release() {
        release(true);
    }

    public void terminateExecution() {
        this.forceTerminateExecutors = true;
        terminateExecution(this.v8RuntimePtr);
    }

    public void release(boolean z) {
        if (!isReleased()) {
            checkThread();
            StringBuilder stringBuilder;
            try {
                notifyReleaseHandlers(this);
                releaseResources();
                shutdownExecutors(this.forceTerminateExecutors);
                V8Map v8Map = this.executors;
                if (v8Map != null) {
                    v8Map.clear();
                }
                releaseNativeMethodDescriptors();
                synchronized (lock) {
                    runtimeCounter--;
                }
                _releaseRuntime(this.v8RuntimePtr);
                this.v8RuntimePtr = 0;
                this.released = true;
                if (z) {
                    if (getObjectReferenceCount() > 0) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(getObjectReferenceCount());
                        stringBuilder.append(" Object(s) still exist in runtime");
                        throw new IllegalStateException(stringBuilder.toString());
                    }
                }
            } catch (Throwable th) {
                releaseResources();
                shutdownExecutors(this.forceTerminateExecutors);
                V8Map v8Map2 = this.executors;
                if (v8Map2 != null) {
                    v8Map2.clear();
                }
                releaseNativeMethodDescriptors();
                synchronized (lock) {
                    runtimeCounter--;
                    _releaseRuntime(this.v8RuntimePtr);
                    this.v8RuntimePtr = 0;
                    this.released = true;
                    if (z && getObjectReferenceCount() > 0) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(getObjectReferenceCount());
                        stringBuilder.append(" Object(s) still exist in runtime");
                        z = new IllegalStateException(stringBuilder.toString());
                    }
                }
            }
        }
    }

    private void releaseNativeMethodDescriptors() {
        for (Long longValue : this.functionRegistry.keySet()) {
            releaseMethodDescriptor(this.v8RuntimePtr, longValue.longValue());
        }
    }

    private void releaseResources() {
        List<Releasable> list = this.resources;
        if (list != null) {
            for (Releasable release : list) {
                release.release();
            }
            this.resources.clear();
            this.resources = null;
        }
    }

    public void registerV8Executor(V8Object v8Object, V8Executor v8Executor) {
        checkThread();
        if (this.executors == null) {
            this.executors = new V8Map();
        }
        this.executors.put(v8Object, v8Executor);
    }

    public V8Executor removeExecutor(V8Object v8Object) {
        checkThread();
        V8Map v8Map = this.executors;
        if (v8Map == null) {
            return null;
        }
        return (V8Executor) v8Map.remove(v8Object);
    }

    public V8Executor getExecutor(V8Object v8Object) {
        checkThread();
        V8Map v8Map = this.executors;
        if (v8Map == null) {
            return null;
        }
        return (V8Executor) v8Map.get(v8Object);
    }

    public void shutdownExecutors(boolean z) {
        checkThread();
        V8Map v8Map = this.executors;
        if (v8Map != null) {
            for (V8Executor v8Executor : v8Map.values()) {
                if (z) {
                    v8Executor.forceTermination();
                } else {
                    v8Executor.shutdown();
                }
            }
        }
    }

    public void registerResource(Releasable releasable) {
        checkThread();
        if (this.resources == null) {
            this.resources = new ArrayList();
        }
        this.resources.add(releasable);
    }

    public int executeIntegerScript(String str) {
        return executeIntegerScript(str, null, 0);
    }

    public int executeIntegerScript(String str, String str2, int i) {
        checkThread();
        checkScript(str);
        return executeIntegerScript(this.v8RuntimePtr, str, str2, i);
    }

    protected void createTwin(V8Value v8Value, V8Value v8Value2) {
        checkThread();
        createTwin(this.v8RuntimePtr, v8Value.getHandle(), v8Value2.getHandle());
    }

    public double executeDoubleScript(String str) {
        return executeDoubleScript(str, null, 0);
    }

    public double executeDoubleScript(String str, String str2, int i) {
        checkThread();
        checkScript(str);
        return executeDoubleScript(this.v8RuntimePtr, str, str2, i);
    }

    public String executeStringScript(String str) {
        return executeStringScript(str, null, 0);
    }

    public String executeStringScript(String str, String str2, int i) {
        checkThread();
        checkScript(str);
        return executeStringScript(this.v8RuntimePtr, str, str2, i);
    }

    public boolean executeBooleanScript(String str) {
        return executeBooleanScript(str, null, 0);
    }

    public boolean executeBooleanScript(String str, String str2, int i) {
        checkThread();
        checkScript(str);
        return executeBooleanScript(this.v8RuntimePtr, str, str2, i);
    }

    public V8Array executeArrayScript(String str) {
        return executeArrayScript(str, null, 0);
    }

    public V8Array executeArrayScript(String str, String str2, int i) {
        checkThread();
        str = executeScript(str, str2, i);
        if ((str instanceof V8Array) != null) {
            return (V8Array) str;
        }
        throw new V8ResultUndefined();
    }

    public Object executeScript(String str) {
        return executeScript(str, null, 0);
    }

    public Object executeScript(String str, String str2) {
        checkThread();
        checkScript(str);
        return executeScript(getV8RuntimePtr(), 0, str, str2, 0);
    }

    public Object executeScript(String str, String str2, int i) {
        checkThread();
        checkScript(str);
        return executeScript(getV8RuntimePtr(), 0, str, str2, i);
    }

    public Object executeModule(String str, String str2, String str3, String str4) {
        checkThread();
        checkScript(str);
        long v8RuntimePtr = getV8RuntimePtr();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(str);
        stringBuilder.append(str3);
        return executeScript(v8RuntimePtr, 0, stringBuilder.toString(), str4, 0);
    }

    public V8Object executeObjectScript(String str) {
        return executeObjectScript(str, null, 0);
    }

    public V8Object executeObjectScript(String str, String str2, int i) {
        checkThread();
        str = executeScript(str, str2, i);
        if ((str instanceof V8Object) != null) {
            return (V8Object) str;
        }
        throw new V8ResultUndefined();
    }

    public void executeVoidScript(String str) {
        executeVoidScript(str, null, 0);
    }

    public void executeVoidScript(String str, String str2, int i) {
        checkThread();
        checkScript(str);
        executeVoidScript(this.v8RuntimePtr, str, str2, i);
    }

    public V8Locker getLocker() {
        return this.locker;
    }

    public static long getBuildID() {
        return _getBuildID();
    }

    public void lowMemoryNotification() {
        checkThread();
        lowMemoryNotification(getV8RuntimePtr());
    }

    void checkRuntime(V8Value v8Value) {
        if (v8Value != null) {
            if (!v8Value.isUndefined()) {
                v8Value = v8Value.getRuntime();
                if (v8Value == null || v8Value.isReleased() || v8Value != this) {
                    throw new Error("Invalid target runtime");
                }
            }
        }
    }

    void checkThread() {
        this.locker.checkThread();
        if (isReleased()) {
            throw new Error("Runtime disposed error");
        }
    }

    static void checkScript(String str) {
        if (str == null) {
            throw new NullPointerException("Script is null");
        }
    }

    void registerCallback(Object obj, Method method, long j, String str, boolean z) {
        V8$MethodDescriptor v8$MethodDescriptor = new V8$MethodDescriptor(this, null);
        v8$MethodDescriptor.object = obj;
        v8$MethodDescriptor.method = method;
        v8$MethodDescriptor.includeReceiver = z;
        this.functionRegistry.put(Long.valueOf(registerJavaMethod(getV8RuntimePtr(), j, str, isVoidMethod(method))), v8$MethodDescriptor);
    }

    void registerVoidCallback(JavaVoidCallback javaVoidCallback, long j, String str) {
        V8$MethodDescriptor v8$MethodDescriptor = new V8$MethodDescriptor(this, null);
        v8$MethodDescriptor.voidCallback = javaVoidCallback;
        this.functionRegistry.put(Long.valueOf(registerJavaMethod(getV8RuntimePtr(), j, str, true)), v8$MethodDescriptor);
    }

    void registerCallback(JavaCallback javaCallback, long j, String str) {
        createAndRegisterMethodDescriptor(javaCallback, registerJavaMethod(getV8RuntimePtr(), j, str, false));
    }

    void createAndRegisterMethodDescriptor(JavaCallback javaCallback, long j) {
        V8$MethodDescriptor v8$MethodDescriptor = new V8$MethodDescriptor(this, null);
        v8$MethodDescriptor.callback = javaCallback;
        this.functionRegistry.put(Long.valueOf(j), v8$MethodDescriptor);
    }

    private boolean isVoidMethod(Method method) {
        return method.getReturnType().equals(Void.TYPE) != null ? true : null;
    }

    private Object getDefaultValue(Class<?> cls) {
        if (cls.equals(V8Object.class)) {
            return new Undefined();
        }
        if (cls.equals(V8Array.class) != null) {
            return new Undefined();
        }
        return invalid;
    }

    protected void disposeMethodID(long j) {
        this.functionRegistry.remove(Long.valueOf(j));
    }

    protected void weakReferenceReleased(long r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.v8WeakReferences;
        r1 = java.lang.Long.valueOf(r3);
        r0 = r0.get(r1);
        r0 = (com.eclipsesource.v8.V8Value) r0;
        if (r0 == 0) goto L_0x001a;
    L_0x000e:
        r1 = r2.v8WeakReferences;
        r3 = java.lang.Long.valueOf(r3);
        r1.remove(r3);
        r0.close();	 Catch:{ Exception -> 0x001a }
    L_0x001a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.v8.V8.weakReferenceReleased(long):void");
    }

    protected Object callObjectJavaMethod(long j, V8Object v8Object, V8Array v8Array) throws Throwable {
        V8$MethodDescriptor v8$MethodDescriptor = (V8$MethodDescriptor) this.functionRegistry.get(Long.valueOf(j));
        JavaCallback javaCallback = v8$MethodDescriptor.callback;
        if (javaCallback != null) {
            return checkResult(javaCallback.invoke(v8Object, v8Array));
        }
        boolean isVarArgs = v8$MethodDescriptor.method.isVarArgs();
        v8Object = getArgs(v8Object, v8$MethodDescriptor, v8Array, isVarArgs);
        checkArgs(v8Object);
        try {
            j = checkResult(v8$MethodDescriptor.method.invoke(v8$MethodDescriptor.object, v8Object));
            releaseArguments(v8Object, isVarArgs);
            return j;
        } catch (long j2) {
            throw j2.getTargetException();
        } catch (long j22) {
            throw j22;
        } catch (long j222) {
            throw j222;
        } catch (Throwable th) {
            releaseArguments(v8Object, isVarArgs);
        }
    }

    private Object checkResult(Object obj) {
        if (obj == null) {
            return obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (!((obj instanceof Integer) || (obj instanceof Double) || (obj instanceof Boolean))) {
            if (!(obj instanceof String)) {
                if (!(obj instanceof V8Value)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown return type: ");
                    stringBuilder.append(obj.getClass());
                    throw new V8RuntimeException(stringBuilder.toString());
                } else if (!((V8Value) obj).isReleased()) {
                    return obj;
                } else {
                    throw new V8RuntimeException("V8Value already released");
                }
            }
        }
        return obj;
    }

    protected void callVoidJavaMethod(long j, V8Object v8Object, V8Array v8Array) throws Throwable {
        V8$MethodDescriptor v8$MethodDescriptor = (V8$MethodDescriptor) this.functionRegistry.get(Long.valueOf(j));
        JavaVoidCallback javaVoidCallback = v8$MethodDescriptor.voidCallback;
        if (javaVoidCallback != null) {
            javaVoidCallback.invoke(v8Object, v8Array);
            return;
        }
        boolean isVarArgs = v8$MethodDescriptor.method.isVarArgs();
        v8Object = getArgs(v8Object, v8$MethodDescriptor, v8Array, isVarArgs);
        checkArgs(v8Object);
        try {
            v8$MethodDescriptor.method.invoke(v8$MethodDescriptor.object, v8Object);
            releaseArguments(v8Object, isVarArgs);
        } catch (long j2) {
            throw j2.getTargetException();
        } catch (long j22) {
            throw j22;
        } catch (long j222) {
            throw j222;
        } catch (Throwable th) {
            releaseArguments(v8Object, isVarArgs);
        }
    }

    private void checkArgs(Object[] objArr) {
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            if (objArr[i] != invalid) {
                i++;
            } else {
                throw new IllegalArgumentException("argument type mismatch");
            }
        }
    }

    private void releaseArguments(Object[] objArr, boolean z) {
        if (z && objArr.length <= false && (objArr[objArr.length - 1] instanceof Object[])) {
            for (Object obj : (Object[]) objArr[objArr.length - 1]) {
                if (obj instanceof V8Value) {
                    ((V8Value) obj).close();
                }
            }
        }
        for (Object obj2 : objArr) {
            if (obj2 instanceof V8Value) {
                ((V8Value) obj2).close();
            }
        }
    }

    private Object[] getArgs(V8Object v8Object, V8$MethodDescriptor v8$MethodDescriptor, V8Array v8Array, boolean z) {
        int length = v8$MethodDescriptor.method.getParameterTypes().length;
        int i = z ? length - 1 : length;
        v8Object = setDefaultValues(new Object[length], v8$MethodDescriptor.method.getParameterTypes(), v8Object, v8$MethodDescriptor.includeReceiver);
        List arrayList = new ArrayList();
        populateParamters(v8Array, i, v8Object, arrayList, v8$MethodDescriptor.includeReceiver);
        if (z) {
            v8$MethodDescriptor = getVarArgContainer(v8$MethodDescriptor.method.getParameterTypes(), arrayList.size());
            System.arraycopy(arrayList.toArray(), 0, v8$MethodDescriptor, 0, arrayList.size());
            v8Object[i] = v8$MethodDescriptor;
        }
        return v8Object;
    }

    private Object getVarArgContainer(Class<?>[] clsArr, int i) {
        clsArr = clsArr[clsArr.length - 1];
        if (clsArr.isArray()) {
            clsArr = clsArr.getComponentType();
        }
        return Array.newInstance(clsArr, i);
    }

    private void populateParamters(V8Array v8Array, int i, Object[] objArr, List<Object> list, boolean z) {
        for (int i2 = z; i2 < v8Array.length() + z; i2++) {
            if (i2 >= i) {
                list.add(getArrayItem(v8Array, i2 - z));
            } else {
                objArr[i2] = getArrayItem(v8Array, i2 - z);
            }
        }
    }

    private Object[] setDefaultValues(Object[] objArr, Class<?>[] clsArr, V8Object v8Object, boolean z) {
        int i = 0;
        if (z) {
            objArr[0] = v8Object;
            i = 1;
        }
        while (i < objArr.length) {
            objArr[i] = getDefaultValue(clsArr[i]);
            i++;
        }
        return objArr;
    }

    private java.lang.Object getArrayItem(com.eclipsesource.v8.V8Array r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r3.getType(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        r1 = 10;	 Catch:{ V8ResultUndefined -> 0x0049 }
        if (r0 == r1) goto L_0x0044;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x0008:
        r1 = 99;	 Catch:{ V8ResultUndefined -> 0x0049 }
        if (r0 == r1) goto L_0x003f;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x000c:
        switch(r0) {
            case 1: goto L_0x0036;
            case 2: goto L_0x002d;
            case 3: goto L_0x0024;
            case 4: goto L_0x001f;
            case 5: goto L_0x001a;
            case 6: goto L_0x0015;
            case 7: goto L_0x0010;
            case 8: goto L_0x001a;
            default: goto L_0x000f;
        };	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x000f:
        goto L_0x0049;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x0010:
        r3 = r3.getObject(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x0015:
        r3 = r3.getObject(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x001a:
        r3 = r3.getArray(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x001f:
        r3 = r3.getString(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x0024:
        r3 = r3.getBoolean(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        r3 = java.lang.Boolean.valueOf(r3);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x002d:
        r3 = r3.getDouble(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        r3 = java.lang.Double.valueOf(r3);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x0036:
        r3 = r3.getInteger(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        r3 = java.lang.Integer.valueOf(r3);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x003f:
        r3 = getUndefined();	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;	 Catch:{ V8ResultUndefined -> 0x0049 }
    L_0x0044:
        r3 = r3.get(r4);	 Catch:{ V8ResultUndefined -> 0x0049 }
        return r3;
    L_0x0049:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.eclipsesource.v8.V8.getArrayItem(com.eclipsesource.v8.V8Array, int):java.lang.Object");
    }

    void createNodeRuntime(String str) {
        _startNodeJS(this.v8RuntimePtr, str);
    }

    boolean pumpMessageLoop() {
        return _pumpMessageLoop(this.v8RuntimePtr);
    }

    boolean isRunning() {
        return _isRunning(this.v8RuntimePtr);
    }

    protected long initNewV8Object(long j) {
        return _initNewV8Object(j);
    }

    protected long initEmptyContainer(long j) {
        return _initEmptyContainer(j);
    }

    protected void acquireLock(long j) {
        _acquireLock(j);
    }

    protected void releaseLock(long j) {
        _releaseLock(j);
    }

    protected void lowMemoryNotification(long j) {
        _lowMemoryNotification(j);
    }

    protected void createTwin(long j, long j2, long j3) {
        _createTwin(j, j2, j3);
    }

    protected int executeIntegerScript(long j, String str, String str2, int i) {
        return _executeIntegerScript(j, str, str2, i);
    }

    protected double executeDoubleScript(long j, String str, String str2, int i) {
        return _executeDoubleScript(j, str, str2, i);
    }

    protected String executeStringScript(long j, String str, String str2, int i) {
        return _executeStringScript(j, str, str2, i);
    }

    protected boolean executeBooleanScript(long j, String str, String str2, int i) {
        return _executeBooleanScript(j, str, str2, i);
    }

    protected Object executeScript(long j, int i, String str, String str2, int i2) {
        return _executeScript(j, i, str, str2, i2);
    }

    protected void executeVoidScript(long j, String str, String str2, int i) {
        _executeVoidScript(j, str, str2, i);
    }

    protected void setWeak(long j, long j2) {
        _setWeak(j, j2);
    }

    protected void clearWeak(long j, long j2) {
        _clearWeak(j, j2);
    }

    protected boolean isWeak(long j, long j2) {
        return _isWeak(j, j2);
    }

    protected void release(long j, long j2) {
        _release(j, j2);
    }

    protected boolean contains(long j, long j2, String str) {
        return _contains(j, j2, str);
    }

    protected String[] getKeys(long j, long j2) {
        return _getKeys(j, j2);
    }

    protected int getInteger(long j, long j2, String str) {
        return _getInteger(j, j2, str);
    }

    protected boolean getBoolean(long j, long j2, String str) {
        return _getBoolean(j, j2, str);
    }

    protected double getDouble(long j, long j2, String str) {
        return _getDouble(j, j2, str);
    }

    protected String getString(long j, long j2, String str) {
        return _getString(j, j2, str);
    }

    protected Object get(long j, int i, long j2, String str) {
        return _get(j, i, j2, str);
    }

    protected int executeIntegerFunction(long j, long j2, String str, long j3) {
        return _executeIntegerFunction(j, j2, str, j3);
    }

    protected double executeDoubleFunction(long j, long j2, String str, long j3) {
        return _executeDoubleFunction(j, j2, str, j3);
    }

    protected String executeStringFunction(long j, long j2, String str, long j3) {
        return _executeStringFunction(j, j2, str, j3);
    }

    protected boolean executeBooleanFunction(long j, long j2, String str, long j3) {
        return _executeBooleanFunction(j, j2, str, j3);
    }

    protected Object executeFunction(long j, int i, long j2, String str, long j3) {
        return _executeFunction(j, i, j2, str, j3);
    }

    protected Object executeFunction(long j, long j2, long j3, long j4) {
        return _executeFunction(j, j2, j3, j4);
    }

    protected void executeVoidFunction(long j, long j2, String str, long j3) {
        _executeVoidFunction(j, j2, str, j3);
    }

    protected boolean equals(long j, long j2, long j3) {
        return _equals(j, j2, j3);
    }

    protected String toString(long j, long j2) {
        return _toString(j, j2);
    }

    protected boolean strictEquals(long j, long j2, long j3) {
        return _strictEquals(j, j2, j3);
    }

    protected boolean sameValue(long j, long j2, long j3) {
        return _sameValue(j, j2, j3);
    }

    protected int identityHash(long j, long j2) {
        return _identityHash(j, j2);
    }

    protected void add(long j, long j2, String str, int i) {
        _add(j, j2, str, i);
    }

    protected void addObject(long j, long j2, String str, long j3) {
        _addObject(j, j2, str, j3);
    }

    protected void add(long j, long j2, String str, boolean z) {
        _add(j, j2, str, z);
    }

    protected void add(long j, long j2, String str, double d) {
        _add(j, j2, str, d);
    }

    protected void add(long j, long j2, String str, String str2) {
        _add(j, j2, str, str2);
    }

    protected void addUndefined(long j, long j2, String str) {
        _addUndefined(j, j2, str);
    }

    protected void addNull(long j, long j2, String str) {
        _addNull(j, j2, str);
    }

    protected long registerJavaMethod(long j, long j2, String str, boolean z) {
        return _registerJavaMethod(j, j2, str, z);
    }

    protected long initNewV8ArrayBuffer(long j, ByteBuffer byteBuffer, int i) {
        return _initNewV8ArrayBuffer(j, byteBuffer, i);
    }

    protected long initNewV8ArrayBuffer(long j, int i) {
        return _initNewV8ArrayBuffer(j, i);
    }

    public long initNewV8Int32Array(long j, long j2, int i, int i2) {
        return _initNewV8Int32Array(j, j2, i, i2);
    }

    public long initNewV8Float32Array(long j, long j2, int i, int i2) {
        return _initNewV8Float32Array(j, j2, i, i2);
    }

    public long initNewV8Float64Array(long j, long j2, int i, int i2) {
        return _initNewV8Float64Array(j, j2, i, i2);
    }

    public long initNewV8UInt32Array(long j, long j2, int i, int i2) {
        return _initNewV8UInt32Array(j, j2, i, i2);
    }

    public long initNewV8UInt16Array(long j, long j2, int i, int i2) {
        return _initNewV8UInt16Array(j, j2, i, i2);
    }

    public long initNewV8Int16Array(long j, long j2, int i, int i2) {
        return _initNewV8Int16Array(j, j2, i, i2);
    }

    public long initNewV8UInt8Array(long j, long j2, int i, int i2) {
        return _initNewV8UInt8Array(j, j2, i, i2);
    }

    public long initNewV8Int8Array(long j, long j2, int i, int i2) {
        return _initNewV8Int8Array(j, j2, i, i2);
    }

    public long initNewV8UInt8ClampedArray(long j, long j2, int i, int i2) {
        return _initNewV8UInt8ClampedArray(j, j2, i, i2);
    }

    protected ByteBuffer createV8ArrayBufferBackingStore(long j, long j2, int i) {
        return _createV8ArrayBufferBackingStore(j, j2, i);
    }

    protected long initNewV8Array(long j) {
        return _initNewV8Array(j);
    }

    protected long[] initNewV8Function(long j) {
        checkThread();
        return _initNewV8Function(j);
    }

    protected int arrayGetSize(long j, long j2) {
        return _arrayGetSize(j, j2);
    }

    protected int arrayGetInteger(long j, long j2, int i) {
        return _arrayGetInteger(j, j2, i);
    }

    protected boolean arrayGetBoolean(long j, long j2, int i) {
        return _arrayGetBoolean(j, j2, i);
    }

    protected byte arrayGetByte(long j, long j2, int i) {
        return _arrayGetByte(j, j2, i);
    }

    protected double arrayGetDouble(long j, long j2, int i) {
        return _arrayGetDouble(j, j2, i);
    }

    protected String arrayGetString(long j, long j2, int i) {
        return _arrayGetString(j, j2, i);
    }

    protected Object arrayGet(long j, int i, long j2, int i2) {
        return _arrayGet(j, i, j2, i2);
    }

    protected void addArrayIntItem(long j, long j2, int i) {
        _addArrayIntItem(j, j2, i);
    }

    protected void addArrayBooleanItem(long j, long j2, boolean z) {
        _addArrayBooleanItem(j, j2, z);
    }

    protected void addArrayDoubleItem(long j, long j2, double d) {
        _addArrayDoubleItem(j, j2, d);
    }

    protected void addArrayStringItem(long j, long j2, String str) {
        _addArrayStringItem(j, j2, str);
    }

    protected void addArrayObjectItem(long j, long j2, long j3) {
        _addArrayObjectItem(j, j2, j3);
    }

    protected void addArrayUndefinedItem(long j, long j2) {
        _addArrayUndefinedItem(j, j2);
    }

    protected void addArrayNullItem(long j, long j2) {
        _addArrayNullItem(j, j2);
    }

    protected String getConstructorName(long j, long j2) {
        return _getConstructorName(j, j2);
    }

    protected int getType(long j, long j2) {
        return _getType(j, j2);
    }

    protected int getType(long j, long j2, String str) {
        return _getType(j, j2, str);
    }

    protected int getType(long j, long j2, int i) {
        return _getType(j, j2, i);
    }

    protected int getArrayType(long j, long j2) {
        return _getArrayType(j, j2);
    }

    protected int getType(long j, long j2, int i, int i2) {
        return _getType(j, j2, i, i2);
    }

    protected void setPrototype(long j, long j2, long j3) {
        _setPrototype(j, j2, j3);
    }

    protected int[] arrayGetIntegers(long j, long j2, int i, int i2) {
        return _arrayGetIntegers(j, j2, i, i2);
    }

    protected double[] arrayGetDoubles(long j, long j2, int i, int i2) {
        return _arrayGetDoubles(j, j2, i, i2);
    }

    protected boolean[] arrayGetBooleans(long j, long j2, int i, int i2) {
        return _arrayGetBooleans(j, j2, i, i2);
    }

    protected byte[] arrayGetBytes(long j, long j2, int i, int i2) {
        return _arrayGetBytes(j, j2, i, i2);
    }

    protected String[] arrayGetStrings(long j, long j2, int i, int i2) {
        return _arrayGetStrings(j, j2, i, i2);
    }

    protected int arrayGetIntegers(long j, long j2, int i, int i2, int[] iArr) {
        return _arrayGetIntegers(j, j2, i, i2, iArr);
    }

    protected int arrayGetDoubles(long j, long j2, int i, int i2, double[] dArr) {
        return _arrayGetDoubles(j, j2, i, i2, dArr);
    }

    protected int arrayGetBooleans(long j, long j2, int i, int i2, boolean[] zArr) {
        return _arrayGetBooleans(j, j2, i, i2, zArr);
    }

    protected int arrayGetBytes(long j, long j2, int i, int i2, byte[] bArr) {
        return _arrayGetBytes(j, j2, i, i2, bArr);
    }

    protected int arrayGetStrings(long j, long j2, int i, int i2, String[] strArr) {
        return _arrayGetStrings(j, j2, i, i2, strArr);
    }

    protected void terminateExecution(long j) {
        _terminateExecution(j);
    }

    protected void releaseMethodDescriptor(long j, long j2) {
        _releaseMethodDescriptor(j, j2);
    }

    public static boolean isNodeCompatible() {
        if (!nativeLibraryLoaded) {
            synchronized (lock) {
                if (!nativeLibraryLoaded) {
                    load(null);
                }
            }
        }
        return _isNodeCompatible();
    }

    void addObjRef(V8Value v8Value) {
        this.objectReferences++;
        if (!this.referenceHandlers.isEmpty()) {
            notifyReferenceCreated(v8Value);
        }
    }

    void releaseObjRef(V8Value v8Value) {
        if (!this.referenceHandlers.isEmpty()) {
            notifyReferenceDisposed(v8Value);
        }
        this.objectReferences--;
    }
}
