package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.AbstractC1902tr;
import com.google.android.exoplayer2.util.AbstractC1938ur;
import com.google.android.exoplayer2.util.EnumC1975vr;
import com.google.android.exoplayer2.util.EnumC2011wr;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {
    public static AbstractC1902tr OooO;
    public static final EnumMap<EnumC2011wr, Integer> OooO00o;
    public static final EnumMap<EnumC1975vr, Integer> OooO0O0;
    public static AbstractC1938ur OooO0oO;
    public final long nativeHandle;
    public static final EnumC1975vr[] OooO0OO = {EnumC1975vr.LevelDebug, EnumC1975vr.LevelInfo, EnumC1975vr.LevelWarning, EnumC1975vr.LevelError, EnumC1975vr.LevelNone};
    public static final Set<Long> OooO0Oo = new HashSet();
    public static String OooO0o0 = null;
    public static boolean OooO0o = true;
    public static boolean OooO0oo = false;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC1975vr.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC1975vr.LevelDebug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC1975vr.LevelWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC1975vr.LevelError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC1975vr.LevelNone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[EnumC1975vr.LevelInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface OooO0O0 {
        void loadLibrary(String str);
    }

    static {
        EnumMap<EnumC2011wr, Integer> enumMap = new EnumMap<>(EnumC2011wr.class);
        OooO00o = enumMap;
        enumMap.put((EnumMap<EnumC2011wr, Integer>) EnumC2011wr.OnErrorDiscard, (EnumC2011wr) 0);
        OooO00o.put((EnumMap<EnumC2011wr, Integer>) EnumC2011wr.OnErrorRecover, (EnumC2011wr) 1);
        EnumMap<EnumC1975vr, Integer> enumMap2 = new EnumMap<>(EnumC1975vr.class);
        OooO0O0 = enumMap2;
        enumMap2.put((EnumMap<EnumC1975vr, Integer>) EnumC1975vr.LevelDebug, (EnumC1975vr) 0);
        OooO0O0.put((EnumMap<EnumC1975vr, Integer>) EnumC1975vr.LevelInfo, (EnumC1975vr) 1);
        OooO0O0.put((EnumMap<EnumC1975vr, Integer>) EnumC1975vr.LevelWarning, (EnumC1975vr) 2);
        OooO0O0.put((EnumMap<EnumC1975vr, Integer>) EnumC1975vr.LevelError, (EnumC1975vr) 3);
        OooO0O0.put((EnumMap<EnumC1975vr, Integer>) EnumC1975vr.LevelNone, (EnumC1975vr) 4);
        new HashMap();
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    public static void OooO() {
        synchronized (OooO0Oo) {
            OooO0o = false;
        }
    }

    public static MMKV OooO00o(long j, String str, int i) throws RuntimeException {
        String str2;
        if (j == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [" + str + "] in JNI");
        } else if (!OooO0o) {
            return new MMKV(j);
        } else {
            synchronized (OooO0Oo) {
                if (!OooO0Oo.contains(Long.valueOf(j))) {
                    if (!checkProcessMode(j)) {
                        if (i == 1) {
                            str2 = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            str2 = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                        }
                        throw new IllegalArgumentException(str2);
                    }
                    OooO0Oo.add(Long.valueOf(j));
                }
            }
            return new MMKV(j);
        }
    }

    public static MMKV OooO0oo() throws RuntimeException {
        if (OooO0o0 != null) {
            return OooO00o(getDefaultMMKV(1, null), "DefaultMMKV", 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static String OooOO0(String str, OooO0O0 oooO0O0, EnumC1975vr vrVar) {
        if (oooO0O0 != null) {
            oooO0O0.loadLibrary("c++_shared");
            oooO0O0.loadLibrary("mmkv");
        } else {
            System.loadLibrary("c++_shared");
            System.loadLibrary("mmkv");
        }
        jniInitialize(str, OooOo0O(vrVar));
        OooO0o0 = str;
        return str;
    }

    public static void OooOO0O() {
        synchronized (OooO0Oo) {
            OooO0o = true;
        }
    }

    public static void OooOo(EnumC1975vr vrVar, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        Integer num = OooO0O0.get(vrVar);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    public static String OooOo0(Context context, String str, OooO0O0 oooO0O0, EnumC1975vr vrVar) {
        if ((context.getApplicationInfo().flags & 2) == 0) {
            OooO();
        } else {
            OooOO0O();
        }
        OooOO0(str, oooO0O0, vrVar);
        return str;
    }

    public static String OooOo00(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + "/mmkv";
        OooOo0(context, str, null, EnumC1975vr.LevelInfo);
        return str;
    }

    public static int OooOo0O(EnumC1975vr vrVar) {
        int i = OooO00o.OooO00o[vrVar.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 2;
        }
        if (i != 3) {
            return i != 4 ? 1 : 4;
        }
        return 3;
    }

    private native long actualSize(long j);

    public static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j);

    public static native long createNB(int i);

    private native boolean decodeBool(long j, String str, boolean z);

    @Nullable
    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d);

    private native float decodeFloat(long j, String str, float f);

    private native int decodeInt(long j, String str, int i);

    private native long decodeLong(long j, String str, long j2);

    @Nullable
    private native String decodeString(long j, String str, @Nullable String str2);

    @Nullable
    private native String[] decodeStringSet(long j, String str);

    public static native void destroyNB(long j, int i);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBytes(long j, String str, @Nullable byte[] bArr);

    private native boolean encodeDouble(long j, String str, double d);

    private native boolean encodeFloat(long j, String str, float f);

    private native boolean encodeInt(long j, String str, int i);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeSet(long j, String str, @Nullable String[] strArr);

    private native boolean encodeString(long j, String str, @Nullable String str2);

    public static native long getDefaultMMKV(int i, @Nullable String str);

    public static native long getMMKVWithAshmemFD(String str, int i, int i2, @Nullable String str2);

    public static native long getMMKVWithID(String str, int i, @Nullable String str2, @Nullable String str3);

    public static native long getMMKVWithIDAndSize(String str, int i, int i2, @Nullable String str2);

    public static native boolean isFileValid(String str, @Nullable String str2);

    public static native void jniInitialize(String str, int i);

    public static void mmkvLogImp(int i, String str, int i2, String str2, String str3) {
        AbstractC1938ur urVar = OooO0oO;
        if (urVar == null || !OooO0oo) {
            int i3 = OooO00o.OooO00o[OooO0OO[i].ordinal()];
        } else {
            urVar.OooO0O0(OooO0OO[i], str, i2, str2, str3);
        }
    }

    public static void onContentChangedByOuterProcess(String str) {
        AbstractC1902tr trVar = OooO;
        if (trVar != null) {
            trVar.OooO00o(str);
        }
    }

    public static native void onExit();

    public static int onMMKVCRCCheckFail(String str) {
        EnumC2011wr wrVar = EnumC2011wr.OnErrorDiscard;
        AbstractC1938ur urVar = OooO0oO;
        if (urVar != null) {
            wrVar = urVar.OooO0OO(str);
        }
        EnumC1975vr vrVar = EnumC1975vr.LevelInfo;
        OooOo(vrVar, "Recover strategic for " + str + " is " + wrVar);
        Integer num = OooO00o.get(wrVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static int onMMKVFileLengthError(String str) {
        EnumC2011wr wrVar = EnumC2011wr.OnErrorDiscard;
        AbstractC1938ur urVar = OooO0oO;
        if (urVar != null) {
            wrVar = urVar.OooO00o(str);
        }
        EnumC1975vr vrVar = EnumC1975vr.LevelInfo;
        OooOo(vrVar, "Recover strategic for " + str + " is " + wrVar);
        Integer num = OooO00o.get(wrVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    private native void removeValueForKey(long j, String str);

    public static native void setCallbackHandler(boolean z, boolean z2);

    public static native void setLogLevel(int i);

    public static native void setWantsContentChangeNotify(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i);

    public boolean OooO0O0(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public int OooO0OO(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    public long OooO0Oo(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Nullable
    public Set<String> OooO0o(String str, @Nullable Set<String> set) {
        return OooO0oO(str, set, HashSet.class);
    }

    @Nullable
    public String OooO0o0(String str, @Nullable String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Nullable
    public Set<String> OooO0oO(String str, @Nullable Set<String> set, Class<? extends Set> cls) {
        String[] decodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (decodeStringSet == null) {
            return set;
        }
        try {
            Set<String> newInstance = cls.newInstance();
            newInstance.addAll(Arrays.asList(decodeStringSet));
            return newInstance;
        } catch (IllegalAccessException | InstantiationException unused) {
            return set;
        }
    }

    public boolean OooOO0o(String str, double d) {
        return encodeDouble(this.nativeHandle, str, d);
    }

    public boolean OooOOO(String str, int i) {
        return encodeInt(this.nativeHandle, str, i);
    }

    public boolean OooOOO0(String str, float f) {
        return encodeFloat(this.nativeHandle, str, f);
    }

    public boolean OooOOOO(String str, long j) {
        return encodeLong(this.nativeHandle, str, j);
    }

    public boolean OooOOOo(String str, @Nullable String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    public boolean OooOOo(String str, boolean z) {
        return encodeBool(this.nativeHandle, str, z);
    }

    public boolean OooOOo0(String str, @Nullable Set<String> set) {
        return encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
    }

    public boolean OooOOoo(String str, @Nullable byte[] bArr) {
        return encodeBytes(this.nativeHandle, str, bArr);
    }

    public void OooOo0o(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    @Nullable
    public native String[] allKeys();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@Nullable String str);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return OooO0O0(str);
    }

    @Nullable
    public native String cryptKey();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String str, @Nullable String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String str, @Nullable Set<String> set) {
        return OooO0o(str, set);
    }

    public native void lock();

    public native String mmapID();

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        encodeFloat(this.nativeHandle, str, f);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        encodeInt(this.nativeHandle, str, i);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, @Nullable String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, @Nullable Set<String> set) {
        OooOOo0(str, set);
        return this;
    }

    public native boolean reKey(@Nullable String str);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        OooOo0o(str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }
}
