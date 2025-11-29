package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0179l;
import android.databinding.AbstractC0180m;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.widget.TimePicker;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.ag */
/* loaded from: classes3.dex */
public class C0100ag {
    @AbstractC0170d(m72314a = {"android:hour"})
    /* renamed from: a */
    public static void m72396a(TimePicker timePicker, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (timePicker.getHour() != i) {
                timePicker.setHour(i);
            }
        } else if (timePicker.getCurrentHour().intValue() != i) {
            timePicker.setCurrentHour(Integer.valueOf(i));
        }
    }

    @AbstractC0170d(m72314a = {"android:minute"})
    /* renamed from: b */
    public static void m72393b(TimePicker timePicker, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (timePicker.getMinute() != i) {
                timePicker.setMinute(i);
            }
        } else if (timePicker.getCurrentMinute().intValue() != i) {
            timePicker.setCurrentHour(Integer.valueOf(i));
        }
    }

    @AbstractC0179l(m72279a = "android:hour")
    /* renamed from: a */
    public static int m72397a(TimePicker timePicker) {
        if (Build.VERSION.SDK_INT >= 23) {
            return timePicker.getHour();
        }
        Integer currentHour = timePicker.getCurrentHour();
        if (currentHour == null) {
            return 0;
        }
        return currentHour.intValue();
    }

    @AbstractC0179l(m72279a = "android:minute")
    /* renamed from: b */
    public static int m72394b(TimePicker timePicker) {
        if (Build.VERSION.SDK_INT >= 23) {
            return timePicker.getMinute();
        }
        Integer currentMinute = timePicker.getCurrentMinute();
        if (currentMinute == null) {
            return 0;
        }
        return currentMinute.intValue();
    }

    @AbstractC0170d(m72314a = {"android:onTimeChanged", "android:hourAttrChanged", "android:minuteAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72395a(TimePicker timePicker, final TimePicker.OnTimeChangedListener onTimeChangedListener, final AbstractC0180m mVar, final AbstractC0180m mVar2) {
        if (mVar == null && mVar2 == null) {
            timePicker.setOnTimeChangedListener(onTimeChangedListener);
        } else {
            timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: android.databinding.a.ag.1
                @Override // android.widget.TimePicker.OnTimeChangedListener
                public void onTimeChanged(TimePicker timePicker2, int i, int i2) {
                    TimePicker.OnTimeChangedListener onTimeChangedListener2 = onTimeChangedListener;
                    if (onTimeChangedListener2 != null) {
                        onTimeChangedListener2.onTimeChanged(timePicker2, i, i2);
                    }
                    AbstractC0180m mVar3 = mVar;
                    if (mVar3 != null) {
                        mVar3.m72277a();
                    }
                    AbstractC0180m mVar4 = mVar2;
                    if (mVar4 != null) {
                        mVar4.m72277a();
                    }
                }
            });
        }
    }
}
