package com.fanchen.imovie.view.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.preference.RingtonePreference;
import android.util.AttributeSet;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class NestedRingtonePreference extends RingtonePreference {

    /* renamed from: a */
    public Object f13171a;

    public NestedRingtonePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.preference.RingtonePreference, android.preference.Preference
    public void onClick() {
        Object obj = this.f13171a;
        if (obj != null && (obj instanceof String)) {
            String obj2 = obj.toString();
            if (obj2.contains("method:")) {
                try {
                    Method declaredMethod = getContext().getClass().getDeclaredMethod(obj2.substring(7), new Class[0]);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(getContext(), null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    getContext().startActivity(new Intent(getContext(), Class.forName(obj2)));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // android.preference.RingtonePreference, android.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        Object onGetDefaultValue = super.onGetDefaultValue(typedArray, i);
        this.f13171a = onGetDefaultValue;
        return onGetDefaultValue;
    }

    public NestedRingtonePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
