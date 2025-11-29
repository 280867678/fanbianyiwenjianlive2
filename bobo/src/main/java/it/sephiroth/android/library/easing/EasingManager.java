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

    public EasingManager(EasingCallback easingCallback) {
        this.mEasingCallback = easingCallback;
    }

    public void start(Class<? extends Easing> cls, EaseType easeType, double d, double d2, int i) {
        start(cls, easeType, d, d2, i, 0);
    }

    public void start(Class<? extends Easing> cls, EaseType easeType, double d, double d2, int i, long j) {
        if (!this.mRunning) {
            this.mEasing = createInstance(cls);
            Easing easing = this.mEasing;
            if (easing != null) {
                this.mMethod = getEasingMethod(easing, easeType);
                if (this.mMethod != null) {
                    this.mInverted = d > d2;
                    if (this.mInverted) {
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
                    long uptimeMillis = SystemClock.uptimeMillis() + 16 + j;
                    if (j == 0) {
                        this.mEasingCallback.onEasingStarted(d);
                    } else {
                        mHandler.postAtTime(new TickerStart(d), this.mToken, uptimeMillis - 16);
                    }
                    mHandler.postAtTime(this.mTicker, this.mToken, uptimeMillis);
                }
            }
        }
    }

    public void stop() {
        this.mRunning = false;
        mHandler.removeCallbacks(this.mTicker, this.mToken);
    }

    /* access modifiers changed from: package-private */
    public Easing createInstance(Class<? extends Easing> cls) {
        try {
            return (Easing) cls.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public Method getEasingMethod(Easing easing, EaseType easeType) {
        String methodName = getMethodName(easeType);
        if (methodName != null) {
            try {
                return easing.getClass().getMethod(methodName, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
            } catch (SecurityException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: it.sephiroth.android.library.easing.EasingManager$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType = new int[EaseType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType[EaseType.EaseIn.ordinal()] = 1;
            $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType[EaseType.EaseInOut.ordinal()] = 2;
            $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType[EaseType.EaseNone.ordinal()] = 3;
            try {
                $SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType[EaseType.EaseOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* access modifiers changed from: package-private */
    public String getMethodName(EaseType easeType) {
        int i = AnonymousClass1.$SwitchMap$it$sephiroth$android$library$easing$EasingManager$EaseType[easeType.ordinal()];
        if (i == 1) {
            return "easeIn";
        }
        if (i == 2) {
            return "easeInOut";
        }
        if (i == 3) {
            return "easeNone";
        }
        if (i != 4) {
            return null;
        }
        return "easeOut";
    }

    /* access modifiers changed from: package-private */
    public class TickerStart implements Runnable {
        double mValue;

        public TickerStart(double d) {
            this.mValue = d;
        }

        public void run() {
            EasingManager.this.mEasingCallback.onEasingStarted(this.mValue);
        }
    }

    /* access modifiers changed from: package-private */
    public class Ticker implements Runnable {
        Ticker() {
        }

        public void run() {
            long j = EasingManager.this.mBase;
            long uptimeMillis = SystemClock.uptimeMillis() - j;
            double d = EasingManager.this.mValue;
            try {
                double doubleValue = ((Double) EasingManager.this.mMethod.invoke(EasingManager.this.mEasing, Long.valueOf(uptimeMillis), Double.valueOf(EasingManager.this.mStartValue), Double.valueOf(EasingManager.this.mEndValue), Integer.valueOf(EasingManager.this.mDuration))).doubleValue();
                EasingManager easingManager = EasingManager.this;
                easingManager.mValue = doubleValue;
                long j2 = j + ((long) ((((int) (uptimeMillis / 16)) + 1) * 16));
                if (uptimeMillis < ((long) easingManager.mDuration)) {
                    EasingCallback easingCallback = EasingManager.this.mEasingCallback;
                    if (EasingManager.this.mInverted) {
                        doubleValue = EasingManager.this.mEndValue - doubleValue;
                    }
                    easingCallback.onEasingValueChanged(doubleValue, d);
                    EasingManager.mHandler.postAtTime(this, EasingManager.this.mToken, j2);
                    return;
                }
                EasingManager.this.mEasingCallback.onEasingFinished(EasingManager.this.mInverted ? EasingManager.this.mEndValue : EasingManager.this.mStartValue);
                EasingManager.this.mRunning = false;
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
    }
}
