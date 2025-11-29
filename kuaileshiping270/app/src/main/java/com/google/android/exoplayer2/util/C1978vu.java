package com.google.android.exoplayer2.util;

import androidx.core.app.NotificationCompatJellybean;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.lang.reflect.Field;

/* renamed from: com.google.android.exoplayer2.util.vu */
/* loaded from: classes5.dex */
public final class C1978vu {
    public static final void OooO00o(int i, int i2) {
        if (i2 > i) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
        }
    }

    public static final AbstractC1941uu OooO0O0(AbstractC1762pu puVar) {
        return (AbstractC1941uu) puVar.getClass().getAnnotation(AbstractC1941uu.class);
    }

    public static final int OooO0OO(AbstractC1762pu puVar) {
        try {
            Field declaredField = puVar.getClass().getDeclaredField(NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0Oo(declaredField, "field");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(puVar);
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement OooO0Oo(AbstractC1762pu puVar) {
        String str;
        C1907tw.OooO0o0(puVar, "$this$getStackTraceElementImpl");
        AbstractC1941uu OooO0O0 = OooO0O0(puVar);
        if (OooO0O0 == null) {
            return null;
        }
        OooO00o(1, OooO0O0.m948v());
        int OooO0OO = OooO0OO(puVar);
        int i = OooO0OO < 0 ? -1 : OooO0O0.m950l()[OooO0OO];
        String OooO0O02 = C2051xu.OooO0OO.OooO0O0(puVar);
        if (OooO0O02 == null) {
            str = OooO0O0.m952c();
        } else {
            str = OooO0O02 + WebvttCueParser.CHAR_SLASH + OooO0O0.m952c();
        }
        return new StackTraceElement(str, OooO0O0.m949m(), OooO0O0.m951f(), i);
    }
}
