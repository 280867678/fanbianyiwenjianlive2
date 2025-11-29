package io.agora.rtc.audio;

import android.content.Context;
import io.agora.rtc.internal.Logging;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class HuaweiHardwareEarback implements IHardwareEarback {
    private static final String TAG = "HuaweiHardwareEarback";
    private Context mContext;
    private Object mHwAudioKit = null;
    private Object mHwAudioKaraokeFeatureKit = null;
    private boolean mInited = false;
    private boolean mEarbackEnabled = false;
    private int latency = 0;
    private int volume = 0;
    Class clsHwAudioKit = null;
    Class clsAudioKitCallback = null;
    Class clsHwAudioKaraokeFeatureKit = null;
    private boolean mClsInited = false;

    public HuaweiHardwareEarback(Context context) {
        this.mContext = null;
        Logging.m117d(TAG, ">>ctor");
        this.mContext = context;
        initialize();
    }

    public static boolean hasHwAudioKitClass() {
        return (ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback") == null || ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.HwAudioKit") == null || ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit") == null) ? false : true;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        Constructor constructor;
        if (this.mContext == null) {
            Logging.m115e(TAG, "mContext is null!");
            return;
        }
        Logging.m117d(TAG, ">>initialize");
        this.clsHwAudioKit = ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.HwAudioKit");
        this.clsAudioKitCallback = ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback");
        this.clsHwAudioKaraokeFeatureKit = ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit");
        Class cls = this.clsAudioKitCallback;
        if (cls != null && this.clsHwAudioKit != null && this.clsHwAudioKaraokeFeatureKit != null) {
            Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{this.clsAudioKitCallback}, new InvocationHandler() { // from class: io.agora.rtc.audio.HuaweiHardwareEarback.1
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    if (!method.getName().equals("onResult")) {
                        return null;
                    }
                    int intValue = ((Integer) objArr[0]).intValue();
                    if (intValue == 0) {
                        Logging.m112i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKit init success");
                        return null;
                    } else if (intValue == 2) {
                        Logging.m112i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: audio kit not installed");
                        return null;
                    } else if (intValue != 1000) {
                        Logging.m115e(HuaweiHardwareEarback.TAG, "IAudioKitCallback: onResult error number " + intValue);
                        return null;
                    } else {
                        HuaweiHardwareEarback.this.mInited = true;
                        Logging.m112i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKaraokeFeatureKit init success ");
                        return null;
                    }
                }
            });
            Method method = null;
            try {
                constructor = this.clsHwAudioKit.getConstructor(Context.class, this.clsAudioKitCallback);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                constructor = null;
            }
            if (constructor == null) {
                Logging.m115e(TAG, "find HwAudioKit constructor failed");
                return;
            }
            try {
                this.mHwAudioKit = constructor.newInstance(this.mContext, newProxyInstance);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (this.mHwAudioKit == null) {
                Logging.m115e(TAG, "create HwAudioKit failed");
                return;
            }
            try {
                Method method2 = this.clsHwAudioKit.getMethod("initialize", new Class[0]);
                if (method2 != null) {
                    method2.invoke(this.mHwAudioKit, new Object[0]);
                }
                Class<?> safeFindClass = ReflectUtils.safeFindClass("com.huawei.multimedia.audiokit.interfaces.HwAudioKit$FeatureType");
                if (safeFindClass == null) {
                    Logging.m115e(TAG, "cannot find class  HwAudioKit$FeatureType initialize failed");
                    return;
                }
                Object obj = safeFindClass.isEnum() ? safeFindClass.getEnumConstants()[0] : null;
                if (obj == null) {
                    Logging.m115e(TAG, "cannot find class  HwAudioKit$FeatureType initialize failed");
                    return;
                }
                try {
                    method = this.clsHwAudioKit.getMethod("createFeature", safeFindClass);
                } catch (NoSuchMethodException e3) {
                    e3.printStackTrace();
                }
                if (method == null) {
                    Logging.m115e(TAG, "cannot find method createFeature ");
                    return;
                }
                try {
                    this.mHwAudioKaraokeFeatureKit = method.invoke(this.mHwAudioKit, obj);
                } catch (IllegalAccessException e4) {
                    e4.printStackTrace();
                } catch (InvocationTargetException e5) {
                    e5.printStackTrace();
                }
                if (this.mHwAudioKaraokeFeatureKit == null) {
                    Logging.m115e(TAG, " createFeature failed");
                } else {
                    this.mClsInited = true;
                }
            } catch (IllegalAccessException e6) {
                e6.printStackTrace();
                Logging.m115e(TAG, "create HwAudioKit initialize failed");
            } catch (NoSuchMethodException e7) {
                e7.printStackTrace();
                Logging.m115e(TAG, "create HwAudioKit initialize failed");
            } catch (InvocationTargetException e8) {
                e8.printStackTrace();
                Logging.m115e(TAG, "create HwAudioKit initialize failed");
            }
        }
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public boolean isHardwareEarbackSupported() {
        boolean z = false;
        if (!this.mInited || !this.mClsInited) {
            return false;
        }
        Logging.m117d(TAG, ">>isHardwareEarbackSupported");
        try {
            z = ((Boolean) ReflectUtils.safeCallMethod(this.clsHwAudioKaraokeFeatureKit, this.mHwAudioKaraokeFeatureKit, "isKaraokeFeatureSupport", new Class[0], new Object[0])).booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
        }
        Logging.m117d(TAG, "isSupported " + z);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0084 A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000b, B:13:0x002c, B:15:0x0035, B:18:0x003e, B:20:0x0048, B:24:0x0052, B:27:0x005b, B:29:0x0065, B:37:0x0079, B:40:0x007f, B:42:0x0084, B:45:0x008d, B:47:0x00b3, B:49:0x00b9, B:52:0x00d1), top: B:60:0x0001, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.agora.rtc.audio.IHardwareEarback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized int setHardwareEarbackVolume(int r12) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.audio.HuaweiHardwareEarback.setHardwareEarbackVolume(int):int");
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public synchronized int enableEarbackFeature(boolean z) {
        if (this.mInited && this.mClsInited) {
            Logging.m117d(TAG, ">>enableEarbackFeature " + z);
            Object safeCallMethod = ReflectUtils.safeCallMethod(this.clsHwAudioKaraokeFeatureKit, this.mHwAudioKaraokeFeatureKit, "isKaraokeFeatureSupport", new Class[0], new Object[0]);
            if (safeCallMethod != null && safeCallMethod.getClass().equals(Boolean.class)) {
                if (!((Boolean) safeCallMethod).booleanValue()) {
                    Logging.m115e(TAG, "karaoke not supported");
                    return -1;
                }
                Object safeCallMethod2 = ReflectUtils.safeCallMethod(this.clsHwAudioKaraokeFeatureKit, this.mHwAudioKaraokeFeatureKit, "enableKaraokeFeature", new Class[]{Boolean.TYPE}, new Object[]{Boolean.valueOf(z)});
                if (safeCallMethod2 != null && safeCallMethod2.getClass().equals(Integer.class)) {
                    int intValue = ((Integer) safeCallMethod2).intValue();
                    if (intValue != 0) {
                        Logging.m115e(TAG, "enableKaraokeFeature failed ret " + intValue);
                        return -1;
                    }
                    this.mEarbackEnabled = z;
                    if (this.mEarbackEnabled) {
                        Object safeCallMethod3 = ReflectUtils.safeCallMethod(this.clsHwAudioKaraokeFeatureKit, this.mHwAudioKaraokeFeatureKit, "getKaraokeLatency", new Class[0], new Object[0]);
                        if (safeCallMethod3 == null || !safeCallMethod3.getClass().equals(Integer.class)) {
                            this.latency = ((Integer) safeCallMethod3).intValue();
                        }
                        Logging.m112i(TAG, "latency " + this.latency);
                    }
                    return 0;
                }
                return -1;
            }
            return -1;
        }
        return -7;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void destroy() {
        Logging.m117d(TAG, ">>destroy");
        Object obj = this.mHwAudioKaraokeFeatureKit;
        if (obj != null) {
            ReflectUtils.safeCallMethod(this.clsHwAudioKaraokeFeatureKit, obj, "destroy", new Class[0], new Object[0]);
        }
        Object obj2 = this.mHwAudioKit;
        if (obj2 != null) {
            ReflectUtils.safeCallMethod(this.clsHwAudioKit, obj2, "destroy", new Class[0], new Object[0]);
        }
    }

    protected void finalize() throws Throwable {
        Logging.m117d(TAG, ">>finalize");
        destroy();
        super.finalize();
    }
}
