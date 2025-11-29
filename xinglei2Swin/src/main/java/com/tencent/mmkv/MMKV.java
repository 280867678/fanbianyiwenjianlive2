package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.os.Process;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MMKV implements SharedPreferences, Editor {
    private static final int ASHMEM_MODE = 8;
    private static final int CONTEXT_MODE_MULTI_PROCESS = 4;
    public static final int MULTI_PROCESS_MODE = 2;
    public static final int SINGLE_PROCESS_MODE = 1;
    private static MMKVHandler gCallbackHandler;
    private static boolean gWantLogReDirecting = false;
    private static MMKVLogLevel[] index2LogLevel = new MMKVLogLevel[]{MMKVLogLevel.LevelDebug, MMKVLogLevel.LevelInfo, MMKVLogLevel.LevelWarning, MMKVLogLevel.LevelError, MMKVLogLevel.LevelNone};
    private static EnumMap<MMKVLogLevel, Integer> logLevel2Index = new EnumMap(MMKVLogLevel.class);
    private static final HashMap<String, Creator<?>> mCreators = new HashMap();
    private static EnumMap<MMKVRecoverStrategic, Integer> recoverIndex = new EnumMap(MMKVRecoverStrategic.class);
    private static String rootDir = null;
    private long nativeHandle;

    /* renamed from: com.tencent.mmkv.MMKV$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$mmkv$MMKVLogLevel = new int[MMKVLogLevel.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.tencent.mmkv.MMKVLogLevel.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$tencent$mmkv$MMKVLogLevel = r0;
            r0 = $SwitchMap$com$tencent$mmkv$MMKVLogLevel;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.tencent.mmkv.MMKVLogLevel.LevelDebug;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$tencent$mmkv$MMKVLogLevel;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.tencent.mmkv.MMKVLogLevel.LevelInfo;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$tencent$mmkv$MMKVLogLevel;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.tencent.mmkv.MMKVLogLevel.LevelWarning;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$tencent$mmkv$MMKVLogLevel;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.tencent.mmkv.MMKVLogLevel.LevelError;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$tencent$mmkv$MMKVLogLevel;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.tencent.mmkv.MMKVLogLevel.LevelNone;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mmkv.MMKV.1.<clinit>():void");
        }
    }

    public interface LibLoader {
        void loadLibrary(String str);
    }

    private native boolean containsKey(long j, String str);

    private native long count(long j);

    private static native long createNB(int i);

    private native boolean decodeBool(long j, String str, boolean z);

    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d);

    private native float decodeFloat(long j, String str, float f);

    private native int decodeInt(long j, String str, int i);

    private native long decodeLong(long j, String str, long j2);

    private native String decodeString(long j, String str, String str2);

    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBytes(long j, String str, byte[] bArr);

    private native boolean encodeDouble(long j, String str, double d);

    private native boolean encodeFloat(long j, String str, float f);

    private native boolean encodeInt(long j, String str, int i);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeSet(long j, String str, String[] strArr);

    private native boolean encodeString(long j, String str, String str2);

    private static native long getDefaultMMKV(int i, String str);

    private static native long getMMKVWithAshmemFD(String str, int i, int i2, String str2);

    private static native long getMMKVWithID(String str, int i, String str2, String str3);

    private static native long getMMKVWithIDAndSize(String str, int i, int i2, String str2);

    public static native boolean isFileValid(String str);

    private static native void jniInitialize(String str);

    public static native void onExit();

    public static native int pageSize();

    private native void removeValueForKey(long j, String str);

    private static native void setLogLevel(int i);

    private static native void setLogReDirecting(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z);

    private native int writeValueToNB(long j, String str, long j2, int i);

    public native String[] allKeys();

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public native void checkReSetCryptKey(String str);

    public native void clearAll();

    public native void clearMemoryCache();

    public native void close();

    public native String cryptKey();

    public Editor edit() {
        return this;
    }

    public native void lock();

    public native String mmapID();

    public native boolean reKey(String str);

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    static {
        EnumMap enumMap = recoverIndex;
        Enum enumR = MMKVRecoverStrategic.OnErrorDiscard;
        Integer valueOf = Integer.valueOf(0);
        enumMap.put(enumR, valueOf);
        enumMap = recoverIndex;
        enumR = MMKVRecoverStrategic.OnErrorRecover;
        Integer valueOf2 = Integer.valueOf(1);
        enumMap.put(enumR, valueOf2);
        logLevel2Index.put(MMKVLogLevel.LevelDebug, valueOf);
        logLevel2Index.put(MMKVLogLevel.LevelInfo, valueOf2);
        logLevel2Index.put(MMKVLogLevel.LevelWarning, Integer.valueOf(2));
        logLevel2Index.put(MMKVLogLevel.LevelError, Integer.valueOf(3));
        logLevel2Index.put(MMKVLogLevel.LevelNone, Integer.valueOf(4));
    }

    public static String initialize(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(context.getFilesDir().getAbsolutePath());
        stringBuilder.append("/mmkv");
        return initialize(stringBuilder.toString(), null);
    }

    public static String initialize(String str) {
        return initialize(str, null);
    }

    public static String initialize(String str, LibLoader libLoader) {
        String str2 = "c++_shared";
        String str3 = "mmkv";
        if (libLoader != null) {
            libLoader.loadLibrary(str2);
            libLoader.loadLibrary(str3);
        } else {
            System.loadLibrary(str2);
            System.loadLibrary(str3);
        }
        rootDir = str;
        jniInitialize(rootDir);
        return str;
    }

    public static String getRootDir() {
        return rootDir;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void setLogLevel(com.tencent.mmkv.MMKVLogLevel r4) {
        /*
        r0 = com.tencent.mmkv.MMKV.AnonymousClass1.$SwitchMap$com$tencent$mmkv$MMKVLogLevel;
        r4 = r4.ordinal();
        r4 = r0[r4];
        r0 = 4;
        r1 = 3;
        r2 = 2;
        r3 = 1;
        if (r4 == r3) goto L_0x001d;
    L_0x000e:
        if (r4 == r2) goto L_0x0017;
    L_0x0010:
        if (r4 == r1) goto L_0x001b;
    L_0x0012:
        if (r4 == r0) goto L_0x0019;
    L_0x0014:
        r1 = 5;
        if (r4 == r1) goto L_0x001e;
    L_0x0017:
        r0 = 1;
        goto L_0x001e;
    L_0x0019:
        r0 = 3;
        goto L_0x001e;
    L_0x001b:
        r0 = 2;
        goto L_0x001e;
    L_0x001d:
        r0 = 0;
    L_0x001e:
        setLogLevel(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mmkv.MMKV.setLogLevel(com.tencent.mmkv.MMKVLogLevel):void");
    }

    public static MMKV mmkvWithID(String str) {
        if (rootDir != null) {
            return new MMKV(getMMKVWithID(str, 1, null, null));
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static MMKV mmkvWithID(String str, int i) {
        if (rootDir != null) {
            return new MMKV(getMMKVWithID(str, i, null, null));
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static MMKV mmkvWithID(String str, int i, String str2) {
        if (rootDir != null) {
            return new MMKV(getMMKVWithID(str, i, str2, null));
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Nullable
    public static MMKV mmkvWithID(String str, String str2) {
        if (rootDir != null) {
            str = getMMKVWithID(str, 1, null, str2);
            if (str == 0) {
                return null;
            }
            return new MMKV(str);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Nullable
    public static MMKV mmkvWithID(String str, int i, String str2, String str3) {
        if (rootDir != null) {
            str = getMMKVWithID(str, i, str2, str3);
            if (str == null) {
                return null;
            }
            return new MMKV(str);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Nullable
    public static MMKV mmkvWithAshmemID(Context context, String str, int i, int i2, String str2) {
        if (rootDir != null) {
            String processNameByPID = MMKVContentProvider.getProcessNameByPID(context, Process.myPid());
            if (processNameByPID != null) {
                if (processNameByPID.length() != 0) {
                    if (processNameByPID.contains(":")) {
                        Uri contentUri = MMKVContentProvider.contentUri(context);
                        if (contentUri == null) {
                            simpleLog(MMKVLogLevel.LevelError, "MMKVContentProvider has invalid authority");
                            return null;
                        }
                        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelInfo;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("getting parcelable mmkv in process, Uri = ");
                        stringBuilder.append(contentUri);
                        simpleLog(mMKVLogLevel, stringBuilder.toString());
                        Bundle bundle = new Bundle();
                        bundle.putInt("KEY_SIZE", i);
                        bundle.putInt("KEY_MODE", i2);
                        if (str2 != null) {
                            bundle.putString("KEY_CRYPT", str2);
                        }
                        context = context.getContentResolver().call(contentUri, "mmkvFromAshmemID", str, bundle);
                        if (context != null) {
                            context.setClassLoader(ParcelableMMKV.class.getClassLoader());
                            ParcelableMMKV parcelableMMKV = (ParcelableMMKV) context.getParcelable("KEY");
                            if (parcelableMMKV != null) {
                                context = parcelableMMKV.toMMKV();
                                if (context != null) {
                                    str = MMKVLogLevel.LevelInfo;
                                    i = new StringBuilder();
                                    i.append(context.mmapID());
                                    i.append(" fd = ");
                                    i.append(context.ashmemFD());
                                    i.append(", meta fd = ");
                                    i.append(context.ashmemMetaFD());
                                    simpleLog(str, i.toString());
                                }
                                return context;
                            }
                        }
                        return null;
                    }
                    simpleLog(MMKVLogLevel.LevelInfo, "getting mmkv in main process");
                    return new MMKV(getMMKVWithIDAndSize(str, i, i2 | 8, str2));
                }
            }
            simpleLog(MMKVLogLevel.LevelError, "process name detect fail, try again later");
            return null;
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static MMKV defaultMMKV() {
        if (rootDir != null) {
            return new MMKV(getDefaultMMKV(1, null));
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static MMKV defaultMMKV(int i, String str) {
        if (rootDir != null) {
            return new MMKV(getDefaultMMKV(i, str));
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, boolean z) {
        return encodeBool(this.nativeHandle, str, z);
    }

    public boolean decodeBool(String str) {
        return decodeBool(this.nativeHandle, str, false);
    }

    public boolean decodeBool(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    public boolean encode(String str, int i) {
        return encodeInt(this.nativeHandle, str, i);
    }

    public int decodeInt(String str) {
        return decodeInt(this.nativeHandle, str, 0);
    }

    public int decodeInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    public boolean encode(String str, long j) {
        return encodeLong(this.nativeHandle, str, j);
    }

    public long decodeLong(String str) {
        return decodeLong(this.nativeHandle, str, 0);
    }

    public long decodeLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    public boolean encode(String str, float f) {
        return encodeFloat(this.nativeHandle, str, f);
    }

    public float decodeFloat(String str) {
        return decodeFloat(this.nativeHandle, str, 0.0f);
    }

    public float decodeFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    public boolean encode(String str, double d) {
        return encodeDouble(this.nativeHandle, str, d);
    }

    public double decodeDouble(String str) {
        return decodeDouble(this.nativeHandle, str, 0.0d);
    }

    public double decodeDouble(String str, double d) {
        return decodeDouble(this.nativeHandle, str, d);
    }

    public boolean encode(String str, String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    public String decodeString(String str) {
        return decodeString(this.nativeHandle, str, null);
    }

    public String decodeString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    public boolean encode(String str, Set<String> set) {
        return encodeSet(this.nativeHandle, str, (String[]) set.toArray(new String[set.size()]));
    }

    public Set<String> decodeStringSet(String str) {
        return decodeStringSet(str, null);
    }

    public Set<String> decodeStringSet(String str, Set<String> set) {
        str = decodeStringSet(this.nativeHandle, str);
        if (str == null) {
            return set;
        }
        return new HashSet(Arrays.asList(str));
    }

    public boolean encode(String str, byte[] bArr) {
        return encodeBytes(this.nativeHandle, str, bArr);
    }

    public byte[] decodeBytes(String str) {
        return decodeBytes(this.nativeHandle, str);
    }

    public boolean encode(String str, Parcelable parcelable) {
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, parcelable.describeContents());
        parcelable = obtain.marshall();
        obtain.recycle();
        return encodeBytes(this.nativeHandle, str, parcelable);
    }

    public <T extends Parcelable> T decodeParcelable(String str, Class<T> cls) {
        return decodeParcelable(str, cls, null);
    }

    public <T extends Parcelable> T decodeParcelable(String str, Class<T> cls, T t) {
        if (cls == null) {
            return t;
        }
        str = decodeBytes(this.nativeHandle, str);
        if (str == null) {
            return t;
        }
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(str, 0, str.length);
        obtain.setDataPosition(0);
        try {
            Creator creator;
            str = cls.toString();
            synchronized (mCreators) {
                creator = (Creator) mCreators.get(str);
                if (creator == null) {
                    creator = (Creator) cls.getField("CREATOR").get(null);
                    if (creator != null) {
                        mCreators.put(str, creator);
                    }
                }
            }
            if (creator != null) {
                Parcelable parcelable = (Parcelable) creator.createFromParcel(obtain);
                obtain.recycle();
                return parcelable;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Parcelable protocol requires a non-null static Parcelable.Creator object called CREATOR on class ");
            stringBuilder.append(str);
            throw new Exception(stringBuilder.toString());
        } catch (String str2) {
            try {
                simpleLog(MMKVLogLevel.LevelError, str2.toString());
                return t;
            } finally {
                obtain.recycle();
            }
        }
    }

    public int getValueSize(String str) {
        return valueSize(this.nativeHandle, str, false);
    }

    public int getValueActualSize(String str) {
        return valueSize(this.nativeHandle, str, true);
    }

    public boolean containsKey(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public long count() {
        return count(this.nativeHandle);
    }

    public long totalSize() {
        return totalSize(this.nativeHandle);
    }

    public void removeValueForKey(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    public void sync() {
        sync(true);
    }

    public void async() {
        sync(false);
    }

    public int importFromSharedPreferences(SharedPreferences sharedPreferences) {
        sharedPreferences = sharedPreferences.getAll();
        if (sharedPreferences != null) {
            if (sharedPreferences.size() > 0) {
                for (Entry entry : sharedPreferences.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (str != null) {
                        if (value != null) {
                            if (value instanceof Boolean) {
                                encodeBool(this.nativeHandle, str, ((Boolean) value).booleanValue());
                            } else if (value instanceof Integer) {
                                encodeInt(this.nativeHandle, str, ((Integer) value).intValue());
                            } else if (value instanceof Long) {
                                encodeLong(this.nativeHandle, str, ((Long) value).longValue());
                            } else if (value instanceof Float) {
                                encodeFloat(this.nativeHandle, str, ((Float) value).floatValue());
                            } else if (value instanceof Double) {
                                encodeDouble(this.nativeHandle, str, ((Double) value).doubleValue());
                            } else if (value instanceof String) {
                                encodeString(this.nativeHandle, str, (String) value);
                            } else if (value instanceof Set) {
                                encode(str, (Set) value);
                            } else {
                                MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelError;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("unknown type: ");
                                stringBuilder.append(value.getClass());
                                simpleLog(mMKVLogLevel, stringBuilder.toString());
                            }
                        }
                    }
                }
                return sharedPreferences.size();
            }
        }
        return null;
    }

    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Nullable
    public String getString(String str, @Nullable String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    public Editor putString(String str, @Nullable String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Nullable
    public Set<String> getStringSet(String str, @Nullable Set<String> set) {
        return decodeStringSet(str, (Set) set);
    }

    public Editor putStringSet(String str, @Nullable Set<String> set) {
        encode(str, (Set) set);
        return this;
    }

    public int getInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    public Editor putInt(String str, int i) {
        encodeInt(this.nativeHandle, str, i);
        return this;
    }

    public long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    public Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    public float getFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    public Editor putFloat(String str, float f) {
        encodeFloat(this.nativeHandle, str, f);
        return this;
    }

    public boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    public Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    public Editor remove(String str) {
        removeValueForKey(str);
        return this;
    }

    public Editor clear() {
        clearAll();
        return this;
    }

    public boolean commit() {
        sync(true);
        return true;
    }

    public void apply() {
        sync(false);
    }

    public boolean contains(String str) {
        return containsKey(str);
    }

    public void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    public void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    public static MMKV mmkvWithAshmemFD(String str, int i, int i2, String str2) {
        return new MMKV(getMMKVWithAshmemFD(str, i, i2, str2));
    }

    public static NativeBuffer createNativeBuffer(int i) {
        long createNB = createNB(i);
        if (createNB <= 0) {
            return 0;
        }
        return new NativeBuffer(createNB, i);
    }

    public static void destroyNativeBuffer(NativeBuffer nativeBuffer) {
        destroyNB(nativeBuffer.pointer, nativeBuffer.size);
    }

    public int writeValueToNativeBuffer(String str, NativeBuffer nativeBuffer) {
        return writeValueToNB(this.nativeHandle, str, nativeBuffer.pointer, nativeBuffer.size);
    }

    public static void registerHandler(MMKVHandler mMKVHandler) {
        gCallbackHandler = mMKVHandler;
        if (gCallbackHandler.wantLogRedirecting() != null) {
            setLogReDirecting(true);
            gWantLogReDirecting = true;
            return;
        }
        setLogReDirecting(false);
        gWantLogReDirecting = false;
    }

    public static void unregisterHandler() {
        gCallbackHandler = null;
        setLogReDirecting(false);
        gWantLogReDirecting = false;
    }

    private static int onMMKVCRCCheckFail(String str) {
        Object obj = MMKVRecoverStrategic.OnErrorDiscard;
        MMKVHandler mMKVHandler = gCallbackHandler;
        if (mMKVHandler != null) {
            obj = mMKVHandler.onMMKVCRCCheckFail(str);
        }
        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Recover strategic for ");
        stringBuilder.append(str);
        stringBuilder.append(" is ");
        stringBuilder.append(obj);
        simpleLog(mMKVLogLevel, stringBuilder.toString());
        return ((Integer) recoverIndex.get(obj)).intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        Object obj = MMKVRecoverStrategic.OnErrorDiscard;
        MMKVHandler mMKVHandler = gCallbackHandler;
        if (mMKVHandler != null) {
            obj = mMKVHandler.onMMKVFileLengthError(str);
        }
        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Recover strategic for ");
        stringBuilder.append(str);
        stringBuilder.append(" is ");
        stringBuilder.append(obj);
        simpleLog(mMKVLogLevel, stringBuilder.toString());
        return ((Integer) recoverIndex.get(obj)).intValue();
    }

    private static void mmkvLogImp(int i, String str, int i2, String str2, String str3) {
        MMKVHandler mMKVHandler = gCallbackHandler;
        if (mMKVHandler == null || !gWantLogReDirecting) {
            i = AnonymousClass1.$SwitchMap$com$tencent$mmkv$MMKVLogLevel[index2LogLevel[i].ordinal()];
            i2 = "MMKV";
            if (i == 1) {
                Log.d(i2, str3);
                return;
            } else if (i == 2) {
                Log.i(i2, str3);
                return;
            } else if (i == 3) {
                Log.w(i2, str3);
                return;
            } else if (i == 4) {
                Log.e(i2, str3);
                return;
            } else {
                return;
            }
        }
        mMKVHandler.mmkvLog(index2LogLevel[i], str, i2, str2, str3);
    }

    private static void simpleLog(MMKVLogLevel mMKVLogLevel, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        mmkvLogImp(((Integer) logLevel2Index.get(mMKVLogLevel)).intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private MMKV(long j) {
        this.nativeHandle = j;
    }
}
