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
import p006b.p007a.C0880j;
import p006b.p007a.p014o.C0905d;
import p006b.p020d.C0947g;
import p006b.p028g.p038l.C1158w;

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
    private static final C0947g<String, Constructor<? extends View>> f335d = new C0947g<>();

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
        private void m27323a(Context context) {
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
                m27323a(this.f337a.getContext());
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
    private void m27339a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (context instanceof ContextWrapper) {
            if (Build.VERSION.SDK_INT >= 15 && !C1158w.m22620N(view)) {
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
    private View m27327r(Context context, String str, String str2) {
        String str3;
        C0947g<String, Constructor<? extends View>> c0947g = f335d;
        Constructor<? extends View> constructor = c0947g.get(str);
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
            c0947g.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f336e);
    }

    /* renamed from: s */
    private View m27326s(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f336e;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m27327r(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = f334c;
                if (i >= strArr.length) {
                    return null;
                }
                View m27327r = m27327r(context, str, strArr[i]);
                if (m27327r != null) {
                    return m27327r;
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
    private static Context m27325t(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0880j.f4482Q3, 0, 0);
        int resourceId = z ? obtainStyledAttributes.getResourceId(C0880j.f4487R3, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(C0880j.f4492S3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? (!(context instanceof C0905d) || ((C0905d) context).m23701c() != resourceId) ? new C0905d(context, resourceId) : context : context;
    }

    /* renamed from: u */
    private void m27324u(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* renamed from: b */
    protected AppCompatAutoCompleteTextView mo9543b(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: c */
    protected AppCompatButton mo9542c(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: d */
    protected AppCompatCheckBox mo9541d(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: e */
    protected AppCompatCheckedTextView m27338e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    /* renamed from: f */
    protected AppCompatEditText m27337f(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    /* renamed from: g */
    protected AppCompatImageButton m27336g(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    /* renamed from: h */
    protected AppCompatImageView m27335h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* renamed from: i */
    protected C0170x1cc7b0d0 m27334i(Context context, AttributeSet attributeSet) {
        return new C0170x1cc7b0d0(context, attributeSet);
    }

    /* renamed from: j */
    protected AppCompatRadioButton mo9540j(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: k */
    protected AppCompatRatingBar m27333k(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    /* renamed from: l */
    protected AppCompatSeekBar m27332l(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    /* renamed from: m */
    protected AppCompatSpinner m27331m(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* renamed from: n */
    protected AppCompatTextView mo9539n(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: o */
    protected AppCompatToggleButton m27330o(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: p */
    protected View m27329p(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: q */
    public final View m27328q(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View m27333k;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = m27325t(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = C0235d0.m26793b(context2);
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
                m27333k = m27333k(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 1:
                m27333k = m27338e(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 2:
                m27333k = m27334i(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 3:
                m27333k = mo9539n(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 4:
                m27333k = m27336g(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 5:
                m27333k = m27332l(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 6:
                m27333k = m27331m(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 7:
                m27333k = mo9540j(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case '\b':
                m27333k = m27330o(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case '\t':
                m27333k = m27335h(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case '\n':
                m27333k = mo9543b(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case 11:
                m27333k = mo9541d(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case '\f':
                m27333k = m27337f(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            case '\r':
                m27333k = mo9542c(context2, attributeSet);
                m27324u(m27333k, str);
                break;
            default:
                m27333k = m27329p(context2, str, attributeSet);
                break;
        }
        if (m27333k == null && context != context2) {
            m27333k = m27326s(context2, str, attributeSet);
        }
        if (m27333k != null) {
            m27339a(m27333k, attributeSet);
        }
        return m27333k;
    }
}
