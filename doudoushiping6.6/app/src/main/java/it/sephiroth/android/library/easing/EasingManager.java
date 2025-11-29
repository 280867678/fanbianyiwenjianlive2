package it.sephiroth.android.library.easing;

import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class EasingManager {

    /* renamed from: a */
    static final int f59219a = 60;

    /* renamed from: b */
    static final int f59220b = 16;

    /* renamed from: c */
    static final Handler f59221c = new Handler();

    /* renamed from: d */
    AbstractC18614e f59222d;

    /* renamed from: e */
    Method f59223e;

    /* renamed from: f */
    boolean f59224f;

    /* renamed from: g */
    long f59225g;

    /* renamed from: h */
    int f59226h;

    /* renamed from: i */
    double f59227i;

    /* renamed from: j */
    double f59228j;

    /* renamed from: k */
    double f59229k;

    /* renamed from: l */
    boolean f59230l;

    /* renamed from: m */
    AbstractC18607a f59231m;

    /* renamed from: n */
    String f59232n = String.valueOf(System.currentTimeMillis());

    /* renamed from: o */
    RunnableC18608b f59233o;

    /* loaded from: classes.dex */
    public enum EaseType {
        EaseIn,
        EaseOut,
        EaseInOut,
        EaseNone
    }

    /* renamed from: it.sephiroth.android.library.easing.EasingManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC18607a {
        /* renamed from: a */
        void m15055a(double d);

        /* renamed from: a */
        void m15054a(double d, double d2);

        /* renamed from: b */
        void m15053b(double d);
    }

    public EasingManager(AbstractC18607a aVar) {
        this.f59231m = aVar;
    }

    /* renamed from: a */
    public void m15057a(Class<? extends AbstractC18614e> cls, EaseType easeType, double d, double d2, int i) {
        m15056a(cls, easeType, d, d2, i, 0L);
    }

    /* renamed from: a */
    public void m15056a(Class<? extends AbstractC18614e> cls, EaseType easeType, double d, double d2, int i, long j) {
        if (!this.f59224f) {
            this.f59222d = m15058a(cls);
            AbstractC18614e eVar = this.f59222d;
            if (eVar != null) {
                this.f59223e = m15059a(eVar, easeType);
                if (this.f59223e != null) {
                    this.f59230l = d > d2;
                    if (this.f59230l) {
                        this.f59227i = d2;
                        this.f59228j = d;
                    } else {
                        this.f59227i = d;
                        this.f59228j = d2;
                    }
                    this.f59229k = this.f59227i;
                    this.f59226h = i;
                    this.f59225g = SystemClock.uptimeMillis() + j;
                    this.f59224f = true;
                    this.f59233o = new RunnableC18608b();
                    long uptimeMillis = SystemClock.uptimeMillis() + 16 + j;
                    if (j == 0) {
                        this.f59231m.m15055a(d);
                    } else {
                        f59221c.postAtTime(new RunnableC18609c(d), this.f59232n, uptimeMillis - 16);
                    }
                    f59221c.postAtTime(this.f59233o, this.f59232n, uptimeMillis);
                }
            }
        }
    }

    /* renamed from: a */
    public void m15061a() {
        this.f59224f = false;
        f59221c.removeCallbacks(this.f59233o, this.f59232n);
    }

    /* renamed from: a */
    AbstractC18614e m15058a(Class<? extends AbstractC18614e> cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    Method m15059a(AbstractC18614e eVar, EaseType easeType) {
        String a = m15060a(easeType);
        if (a != null) {
            try {
                return eVar.getClass().getMethod(a, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                return null;
            } catch (SecurityException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: it.sephiroth.android.library.easing.EasingManager$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C186061 {

        /* renamed from: a */
        static final /* synthetic */ int[] f59234a = new int[EaseType.values().length];

        static {
            try {
                f59234a[EaseType.EaseIn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59234a[EaseType.EaseInOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59234a[EaseType.EaseNone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59234a[EaseType.EaseOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    String m15060a(EaseType easeType) {
        int i = C186061.f59234a[easeType.ordinal()];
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: it.sephiroth.android.library.easing.EasingManager$c */
    /* loaded from: classes.dex */
    public class RunnableC18609c implements Runnable {

        /* renamed from: a */
        double f59237a;

        public RunnableC18609c(double d) {
            this.f59237a = d;
        }

        @Override // java.lang.Runnable
        public void run() {
            EasingManager.this.f59231m.m15055a(this.f59237a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: it.sephiroth.android.library.easing.EasingManager$b */
    /* loaded from: classes.dex */
    public class RunnableC18608b implements Runnable {
        RunnableC18608b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long j = EasingManager.this.f59225g;
            long uptimeMillis = SystemClock.uptimeMillis() - j;
            double d = EasingManager.this.f59229k;
            try {
                double doubleValue = ((Double) EasingManager.this.f59223e.invoke(EasingManager.this.f59222d, Long.valueOf(uptimeMillis), Double.valueOf(EasingManager.this.f59227i), Double.valueOf(EasingManager.this.f59228j), Integer.valueOf(EasingManager.this.f59226h))).doubleValue();
                EasingManager easingManager = EasingManager.this;
                easingManager.f59229k = doubleValue;
                long j2 = j + ((((int) (uptimeMillis / 16)) + 1) * 16);
                if (uptimeMillis < easingManager.f59226h) {
                    AbstractC18607a aVar = EasingManager.this.f59231m;
                    if (EasingManager.this.f59230l) {
                        doubleValue = EasingManager.this.f59228j - doubleValue;
                    }
                    aVar.m15054a(doubleValue, d);
                    EasingManager.f59221c.postAtTime(this, EasingManager.this.f59232n, j2);
                    return;
                }
                EasingManager.this.f59231m.m15053b(EasingManager.this.f59230l ? EasingManager.this.f59228j : EasingManager.this.f59227i);
                EasingManager.this.f59224f = false;
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
        }
    }
}
