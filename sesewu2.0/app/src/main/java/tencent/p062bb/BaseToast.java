package tencent.p062bb;

import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

/* renamed from: tencent.bb.a */
/* loaded from: classes.dex */
public class BaseToast extends Toast {

    /* renamed from: a */
    public TextView f5989a;

    public BaseToast(Application application) {
        super(application);
    }

    /* renamed from: a */
    public static TextView m9705a(ViewGroup viewGroup) {
        TextView a;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof TextView) {
                return (TextView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (a = m9705a((ViewGroup) childAt)) != null) {
                return a;
            }
        }
        return null;
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.f5989a.setText(charSequence);
    }

    @Override // android.widget.Toast
    public void setView(View view) {
        TextView textView;
        super.setView(view);
        if (view instanceof TextView) {
            textView = (TextView) view;
        } else if (view.findViewById(16908299) instanceof TextView) {
            textView = (TextView) view.findViewById(16908299);
        } else if (!(view instanceof ViewGroup) || (textView = m9705a((ViewGroup) view)) == null) {
            throw new IllegalArgumentException("The layout must contain a TextView");
        }
        this.f5989a = textView;
    }
}
