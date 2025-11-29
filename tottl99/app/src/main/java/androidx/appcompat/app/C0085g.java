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
import androidx.appcompat.widget.C0224d0;
import androidx.appcompat.widget.C7844x1cc7b0d0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p006b.p007a.C0854j;
import p006b.p007a.p014o.C0879d;
import p006b.p020d.C0921g;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.app.g */
/* loaded from: classes.dex */
public class C0085g {

    /* renamed from: a */
    private static final Class<?>[] f332a = {Context.class, AttributeSet.class};

    /* renamed from: b */
    private static final int[] f333b = {16843375};

    /* renamed from: c */
    private static final String[] f334c = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: d */
    private static final C0921g<String, Constructor<? extends View>> f335d = new C0921g<>();

    /* renamed from: e */
    private final Object[] f336e = new Object[2];

    /* renamed from: androidx.appcompat.app.g$a */
    /* loaded from: classes.dex */
    public static class View$OnClickListenerC0086a implements View.OnClickListener {

        /* renamed from: a */
        private final View f337a;

        /* renamed from: b */
        private final String f338b;

        /* renamed from: c */
        private Method f339c;

        /* renamed from: d */
        private Context f340d;

        public View$OnClickListenerC0086a(View view, String str) {
            this.f337a = view;
            this.f338b = str;
        }

        /* renamed from: a */
        private void m383a(Context context) {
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
                m383a(this.f337a.getContext());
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
    private void m362a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (context instanceof ContextWrapper) {
            if (Build.VERSION.SDK_INT >= 15 && !C1132w.m6273N(view)) {
                return;
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f333b);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new View$OnClickListenerC0086a(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: r */
    private View m363r(Context context, String str, String str2) {
        String str3;
        C0921g<String, Constructor<? extends View>> c0921g = f335d;
        Constructor<? extends View> constructor = c0921g.get(str);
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
            c0921g.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f336e);
    }

    /* renamed from: s */
    private View m364s(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f336e;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m363r(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = f334c;
                if (i >= strArr.length) {
                    return null;
                }
                View m363r = m363r(context, str, strArr[i]);
                if (m363r != null) {
                    return m363r;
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
    private static Context m365t(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0854j.f4491Q3, 0, 0);
        int resourceId = z ? obtainStyledAttributes.getResourceId(C0854j.f4496R3, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(C0854j.f4501S3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? (!(context instanceof C0879d) || ((C0879d) context).mo5161c() != resourceId) ? new C0879d(context, resourceId) : context : context;
    }

    /* renamed from: u */
    private void m366u(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* renamed from: b */
    protected AppCompatAutoCompleteTextView mo383b(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: c */
    protected AppCompatButton mo384c(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: d */
    protected AppCompatCheckBox mo385d(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: e */
    protected AppCompatCheckedTextView mo386e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    /* renamed from: f */
    protected AppCompatEditText mo387f(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    /* renamed from: g */
    protected AppCompatImageButton mo388g(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    /* renamed from: h */
    protected AppCompatImageView mo389h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* renamed from: i */
    protected C7844x1cc7b0d0 mo390i(Context context, AttributeSet attributeSet) {
        return new C7844x1cc7b0d0(context, attributeSet);
    }

    /* renamed from: j */
    protected AppCompatRadioButton mo391j(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: k */
    protected AppCompatRatingBar mo392k(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    /* renamed from: l */
    protected AppCompatSeekBar mo393l(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    /* renamed from: m */
    protected AppCompatSpinner mo394m(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* renamed from: n */
    protected AppCompatTextView mo395n(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: o */
    protected AppCompatToggleButton mo396o(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: p */
    protected View mo397p(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: q */
    public final View mo398q(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View mo392k;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = m365t(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = C0224d0.m1149b(context2);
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
                mo392k = mo392k(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 1:
                mo392k = mo386e(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 2:
                mo392k = mo390i(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 3:
                mo392k = mo395n(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 4:
                mo392k = mo388g(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 5:
                mo392k = mo393l(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 6:
                mo392k = mo394m(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 7:
                mo392k = mo391j(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case '\b':
                mo392k = mo396o(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case '\t':
                mo392k = mo389h(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case '\n':
                mo392k = mo383b(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case 11:
                mo392k = mo385d(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case '\f':
                mo392k = mo387f(context2, attributeSet);
                m366u(mo392k, str);
                break;
            case '\r':
                mo392k = mo384c(context2, attributeSet);
                m366u(mo392k, str);
                break;
            default:
                mo392k = mo397p(context2, str, attributeSet);
                break;
        }
        if (mo392k == null && context != context2) {
            mo392k = m364s(context2, str, attributeSet);
        }
        if (mo392k != null) {
            m362a(mo392k, attributeSet);
        }
        return mo392k;
    }
}
