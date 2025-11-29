package it.sephiroth.android.library.easing;

import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class EasingManager {
    static final int FPS = 60;
    static final int FRAME_TIME = 16;
    static final Handler mHandler = new Handler();
    long mBase;
    int mDuration;
    Easing mEasing;
    EasingCallback mEasingCallback;
    double mEndValue;
    boolean mInverted;
    Method mMethod;
    boolean mRunning;
    double mStartValue;
    Ticker mTicker;
    String mToken = String.valueOf(System.currentTimeMillis());
    double mValue;

    /* renamed from: it.sephiroth.android.library.easing.EasingManager$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType = new int[EaseType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = it.sephiroth.android.library.easing.EasingManager.EaseType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType = r0;
            r0 = $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = it.sephiroth.android.library.easing.EasingManager.EaseType.EaseIn;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = it.sephiroth.android.library.easing.EasingManager.EaseType.EaseInOut;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = it.sephiroth.android.library.easing.EasingManager.EaseType.EaseNone;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = it.sephiroth.android.library.easing.EasingManager.EaseType.EaseOut;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: it.sephiroth.android.library.easing.EasingManager.1.<clinit>():void");
        }
    }

    public enum EaseType {
        EaseIn,
        EaseOut,
        EaseInOut,
        EaseNone
    }

    public interface EasingCallback {
        void onEasingFinished(double d);

        void onEasingStarted(double d);

        void onEasingValueChanged(double d, double d2);
    }

    class Ticker implements Runnable {
        Ticker() {
        }

        public void run() {
            long j = EasingManager.this.mBase;
            long uptimeMillis = SystemClock.uptimeMillis() - j;
            EasingManager easingManager = EasingManager.this;
            double d = easingManager.mValue;
            try {
                double doubleValue = ((Double) easingManager.mMethod.invoke(easingManager.mEasing, new Object[]{Long.valueOf(uptimeMillis), Double.valueOf(EasingManager.this.mStartValue), Double.valueOf(EasingManager.this.mEndValue), Integer.valueOf(EasingManager.this.mDuration)})).doubleValue();
                easingManager = EasingManager.this;
                easingManager.mValue = doubleValue;
                j += (long) ((((int) (uptimeMillis / 16)) + 1) * 16);
                if (uptimeMillis < ((long) easingManager.mDuration)) {
                    EasingCallback easingCallback = easingManager.mEasingCallback;
                    if (easingManager.mInverted) {
                        doubleValue = easingManager.mEndValue - doubleValue;
                    }
                    easingCallback.onEasingValueChanged(doubleValue, d);
                    EasingManager.mHandler.postAtTime(this, EasingManager.this.mToken, j);
                } else {
                    easingManager.mEasingCallback.onEasingFinished(easingManager.mInverted ? easingManager.mEndValue : easingManager.mStartValue);
                    EasingManager.this.mRunning = false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
    }

    class TickerStart implements Runnable {
        double mValue;

        public TickerStart(double d) {
            this.mValue = d;
        }

        public void run() {
            EasingManager.this.mEasingCallback.onEasingStarted(this.mValue);
        }
    }

    public EasingManager(EasingCallback easingCallback) {
        this.mEasingCallback = easingCallback;
    }

    public void start(Class<? extends Easing> cls, EaseType easeType, double d, double d2, int i) {
        start(cls, easeType, d, d2, i, 0);
    }

    public void start(Class<? extends Easing> cls, EaseType easeType, double d, double d2, int i, long j) {
        if (!this.mRunning) {
            this.mEasing = createInstance(cls);
            cls = this.mEasing;
            if (cls != null) {
                this.mMethod = getEasingMethod(cls, easeType);
                if (this.mMethod != null) {
                    this.mInverted = d > d2 ? true : null;
                    if (this.mInverted != null) {
                        this.mStartValue = d2;
                        this.mEndValue = d;
                    } else {
                        this.mStartValue = d;
                        this.mEndValue = d2;
                    }
                    this.mValue = this.mStartValue;
                    this.mDuration = i;
                    this.mBase = SystemClock.uptimeMillis() + j;
                    this.mRunning = true;
                    this.mTicker = new Ticker();
                    cls = (SystemClock.uptimeMillis() + 16) + j;
                    if (j == 0) {
                        this.mEasingCallback.onEasingStarted(d);
                    } else {
                        mHandler.postAtTime(new TickerStart(d), this.mToken, cls - 7.9E-323d);
                    }
                    mHandler.postAtTime(this.mTicker, this.mToken, cls);
                }
            }
        }
    }

    public void stop() {
        this.mRunning = false;
        mHandler.removeCallbacks(this.mTicker, this.mToken);
    }

    Easing createInstance(Class<? extends Easing> cls) {
        try {
            return (Easing) cls.newInstance();
        } catch (Class<? extends Easing> cls2) {
            cls2.printStackTrace();
            return null;
        } catch (Class<? extends Easing> cls22) {
            cls22.printStackTrace();
            return null;
        }
    }

    Method getEasingMethod(Easing easing, EaseType easeType) {
        easeType = getMethodName(easeType);
        if (easeType != null) {
            try {
                return easing.getClass().getMethod(easeType, new Class[]{Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE});
            } catch (Easing easing2) {
                easing2.printStackTrace();
            } catch (Easing easing22) {
                easing22.printStackTrace();
                return null;
            }
        }
        return null;
    }

    String getMethodName(EaseType easeType) {
        easeType = AnonymousClass1.$SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType[easeType.ordinal()];
        if (easeType == 1) {
            return "easeIn";
        }
        if (easeType == 2) {
            return "easeInOut";
        }
        if (easeType != 3) {
            return easeType != 4 ? null : "easeOut";
        } else {
            return "easeNone";
        }
    }
}
