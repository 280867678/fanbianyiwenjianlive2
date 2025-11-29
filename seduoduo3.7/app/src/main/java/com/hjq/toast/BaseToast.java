package com.hjq.toast;

import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

/* loaded from: classes2.dex */
public class BaseToast extends Toast {

    /* renamed from: a */
    public TextView f32461a;

    public BaseToast(Application application) {
        super(application);
    }

    /* renamed from: a */
    public static TextView m8736a(View view) {
        TextView a;
        if (view instanceof TextView) {
            return (TextView) view;
        }
        if (view.findViewById(16908299) instanceof TextView) {
            return (TextView) view.findViewById(16908299);
        }
        if ((view instanceof ViewGroup) && (a = m8735a((ViewGroup) view)) != null) {
            return a;
        }
        throw new IllegalArgumentException("The layout must contain a TextView");
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.f32461a.setText(charSequence);
    }

    @Override // android.widget.Toast
    public void setView(View view) {
        super.setView(view);
        this.f32461a = m8736a(view);
    }

    /* renamed from: a */
    public static TextView m8735a(ViewGroup viewGroup) {
        TextView a;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                return (TextView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (a = m8735a((ViewGroup) childAt)) != null) {
                return a;
            }
        }
        return null;
    }
}
