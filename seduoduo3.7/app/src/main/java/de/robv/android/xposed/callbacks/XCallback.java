package de.robv.android.xposed.callbacks;

import de.robv.android.xposed.XposedBridge;
import java.io.Serializable;

/* loaded from: classes2.dex */
public abstract class XCallback implements Comparable<XCallback> {
    public static final int PRIORITY_DEFAULT = 50;
    public static final int PRIORITY_HIGHEST = 10000;
    public static final int PRIORITY_LOWEST = -10000;
    public final int priority;

    @Deprecated
    public XCallback() {
        this.priority = 50;
    }

    public static void callAll(Param param) {
        if (param.f35162a != null) {
            int i = 0;
            while (true) {
                Object[] objArr = param.f35162a;
                if (i < objArr.length) {
                    try {
                        ((XCallback) objArr[i]).call(param);
                    } catch (Throwable th) {
                        XposedBridge.m6106a(th);
                    }
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalStateException("This object was not created for use with callAll");
        }
    }

    public void call(Param param) throws Throwable {
    }

    /* loaded from: classes2.dex */
    public static abstract class Param {

        /* renamed from: a */
        public final Object[] f35162a;

        /* loaded from: classes2.dex */
        private static class SerializeWrapper implements Serializable {
        }

        @Deprecated
        public Param() {
            this.f35162a = null;
        }

        public Param(XposedBridge.CopyOnWriteSortedSet<? extends XCallback> copyOnWriteSortedSet) {
            this.f35162a = copyOnWriteSortedSet.m6103a();
        }
    }

    public int compareTo(XCallback xCallback) {
        if (this == xCallback) {
            return 0;
        }
        int i = xCallback.priority;
        int i2 = this.priority;
        return i != i2 ? i - i2 : System.identityHashCode(this) < System.identityHashCode(xCallback) ? -1 : 1;
    }

    public XCallback(int i) {
        this.priority = i;
    }
}
