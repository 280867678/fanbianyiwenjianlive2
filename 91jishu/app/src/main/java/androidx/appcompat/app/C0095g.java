package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.C0170x1cc7b0d0;
import androidx.appcompat.widget.C0235d0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p007a.C0872j;
import p006b.p007a.p014o.C0897d;
import p006b.p020d.C0939g;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.appcompat.app.g */
/* loaded from: classes.dex */
public class C0095g {

    /* renamed from: a */
    private static final Class<?>[] f332a = {Context.class, AttributeSet.class};

    /* renamed from: b */
    private static final int[] f333b = {16843375};

    /* renamed from: c */
    private static final String[] f334c = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: d */
    private static final C0939g<String, Constructor<? extends View>> f335d = new C0939g<>();

    /* renamed from: e */
    private final Object[] f336e = new Object[2];

    /* renamed from: androidx.appcompat.app.g$a */
    /* loaded from: classes.dex */
    public static class View$OnClickListenerC0096a implements View.OnClickListener {

        /* renamed from: a */
        private final View f337a;

        /* renamed from: b */
        private final String f338b;

        /* renamed from: c */
        private Method f339c;

        /* renamed from: d */
        private Context f340d;

        public View$OnClickListenerC0096a(View view, String str) {
            this.f337a = view;
            this.f338b = str;
        }

        /* renamed from: a */
        private void m26288a(Context context) {
            int id;
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f338b, View.class)) != null) {
                        this.f339c = method;
                        this.f340d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            if (this.f337a.getId() == -1) {
                str = "";
            } else {
                str = " with id '" + this.f337a.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f338b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f337a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f339c == null) {
                m26288a(this.f337a.getContext());
            }
            try {
                this.f339c.invoke(this.f340d, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    /* renamed from: a */
    private void m26304a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (context instanceof ContextWrapper) {
            if (Build.VERSION.SDK_INT >= 15 && !C1150w.m21575N(view)) {
                return;
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f333b);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new View$OnClickListenerC0096a(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: r */
    private View m26292r(Context context, String str, String str2) {
        String str3;
        C0939g<String, Constructor<? extends View>> c0939g = f335d;
        Constructor<? extends View> constructor = c0939g.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f332a);
            c0939g.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f336e);
    }

    /* renamed from: s */
    private View m26291s(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f336e;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m26292r(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = f334c;
                if (i >= strArr.length) {
                    return null;
                }
                View m26292r = m26292r(context, str, strArr[i]);
                if (m26292r != null) {
                    return m26292r;
                }
                i++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f336e;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* renamed from: t */
    private static Context m26290t(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0872j.f4497Q3, 0, 0);
        int resourceId = z ? obtainStyledAttributes.getResourceId(C0872j.f4502R3, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(C0872j.f4507S3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? (!(context instanceof C0897d) || ((C0897d) context).m22656c() != resourceId) ? new C0897d(context, resourceId) : context : context;
    }

    /* renamed from: u */
    private void m26289u(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* renamed from: b */
    protected AppCompatAutoCompleteTextView mo8633b(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: c */
    protected AppCompatButton mo8632c(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: d */
    protected AppCompatCheckBox mo8631d(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: e */
    protected AppCompatCheckedTextView m26303e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    /* renamed from: f */
    protected AppCompatEditText m26302f(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    /* renamed from: g */
    protected AppCompatImageButton m26301g(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    /* renamed from: h */
    protected AppCompatImageView m26300h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* renamed from: i */
    protected C0170x1cc7b0d0 m26299i(Context context, AttributeSet attributeSet) {
        return new C0170x1cc7b0d0(context, attributeSet);
    }

    /* renamed from: j */
    protected AppCompatRadioButton mo8630j(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: k */
    protected AppCompatRatingBar m26298k(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    /* renamed from: l */
    protected AppCompatSeekBar m26297l(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    /* renamed from: m */
    protected AppCompatSpinner m26296m(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* renamed from: n */
    protected AppCompatTextView mo8629n(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: o */
    protected AppCompatToggleButton m26295o(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: p */
    protected View m26294p(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: q */
    public final View m26293q(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View m26298k;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = m26290t(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = C0235d0.m25758b(context2);
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c = 0;
                    break;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = 1;
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = 2;
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 3;
                    break;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c = 4;
                    break;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = 5;
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c = 6;
                    break;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c = 7;
                    break;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c = '\b';
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = '\t';
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 11;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = '\f';
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                m26298k = m26298k(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 1:
                m26298k = m26303e(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 2:
                m26298k = m26299i(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 3:
                m26298k = mo8629n(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 4:
                m26298k = m26301g(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 5:
                m26298k = m26297l(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 6:
                m26298k = m26296m(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 7:
                m26298k = mo8630j(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case '\b':
                m26298k = m26295o(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case '\t':
                m26298k = m26300h(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case '\n':
                m26298k = mo8633b(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case 11:
                m26298k = mo8631d(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case '\f':
                m26298k = m26302f(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            case '\r':
                m26298k = mo8632c(context2, attributeSet);
                m26289u(m26298k, str);
                break;
            default:
                m26298k = m26294p(context2, str, attributeSet);
                break;
        }
        if (m26298k == null && context != context2) {
            m26298k = m26291s(context2, str, attributeSet);
        }
        if (m26298k != null) {
            m26304a(m26298k, attributeSet);
        }
        return m26298k;
    }
}
