package androidx.appcompat.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.TintContextWrapper;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class AppCompatViewInflater {

    /* renamed from: a */
    public static final Class<?>[] f326a = {Context.class, AttributeSet.class};

    /* renamed from: b */
    public static final int[] f327b = {16843375};

    /* renamed from: c */
    public static final String[] f328c = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: d */
    public static final SimpleArrayMap<String, Constructor<? extends View>> f329d = new SimpleArrayMap<>();

    /* renamed from: e */
    public final Object[] f330e = new Object[2];

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class DeclaredOnClickListener implements View.OnClickListener {

        /* renamed from: a */
        public final View f331a;

        /* renamed from: b */
        public final String f332b;

        /* renamed from: c */
        public Method f333c;

        /* renamed from: d */
        public Context f334d;

        public DeclaredOnClickListener(@NonNull View view, @NonNull String str) {
            this.f331a = view;
            this.f332b = str;
        }

        /* renamed from: a */
        public final void m42546a(@Nullable Context context) {
            int id;
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f332b, View.class)) != null) {
                        this.f333c = method;
                        this.f334d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            if (this.f331a.getId() == -1) {
                str = "";
            } else {
                str = " with id '" + this.f331a.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f332b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f331a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NonNull View view) {
            if (this.f333c == null) {
                m42546a(this.f331a.getContext());
            }
            try {
                this.f333c.invoke(this.f334d, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public View m42561a(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: a */
    public final View m42557a(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View view2;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = m42562a(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = TintContextWrapper.m41689b(context2);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c = 11;
                    break;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = '\b';
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 0;
                    break;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c = 5;
                    break;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = '\f';
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c = 4;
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
                    c = '\r';
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = 1;
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\t';
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 6;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = 3;
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                view2 = mo19525m(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 1:
                view2 = m42552g(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 2:
                view2 = mo19528b(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 3:
                view2 = m42554e(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 4:
                view2 = m42548l(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 5:
                view2 = m42553f(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 6:
                view2 = mo19527c(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 7:
                view2 = mo19526i(context2, attributeSet);
                m42558a(view2, str);
                break;
            case '\b':
                view2 = m42555d(context2, attributeSet);
                m42558a(view2, str);
                break;
            case '\t':
                view2 = mo19529a(context2, attributeSet);
                m42558a(view2, str);
                break;
            case '\n':
                view2 = m42551h(context2, attributeSet);
                m42558a(view2, str);
                break;
            case 11:
                view2 = m42550j(context2, attributeSet);
                m42558a(view2, str);
                break;
            case '\f':
                view2 = m42549k(context2, attributeSet);
                m42558a(view2, str);
                break;
            case '\r':
                view2 = m42547n(context2, attributeSet);
                m42558a(view2, str);
                break;
            default:
                view2 = m42561a(context2, str, attributeSet);
                break;
        }
        if (view2 == null && context != context2) {
            view2 = m42556b(context2, str, attributeSet);
        }
        if (view2 != null) {
            m42559a(view2, attributeSet);
        }
        return view2;
    }

    @NonNull
    /* renamed from: b */
    public AppCompatButton mo19528b(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    @NonNull
    /* renamed from: c */
    public AppCompatCheckBox mo19527c(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    @NonNull
    /* renamed from: d */
    public AppCompatCheckedTextView m42555d(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: e */
    public AppCompatEditText m42554e(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    @NonNull
    /* renamed from: f */
    public AppCompatImageButton m42553f(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    @NonNull
    /* renamed from: g */
    public AppCompatImageView m42552g(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    @NonNull
    /* renamed from: h */
    public AppCompatMultiAutoCompleteTextView m42551h(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: i */
    public AppCompatRadioButton mo19526i(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    @NonNull
    /* renamed from: j */
    public AppCompatRatingBar m42550j(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    @NonNull
    /* renamed from: k */
    public AppCompatSeekBar m42549k(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    @NonNull
    /* renamed from: l */
    public AppCompatSpinner m42548l(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    @NonNull
    /* renamed from: m */
    public AppCompatTextView mo19525m(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: n */
    public AppCompatToggleButton m42547n(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: b */
    public final View m42556b(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            this.f330e[0] = context;
            this.f330e[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m42560a(context, str, (String) null);
            }
            for (int i = 0; i < f328c.length; i++) {
                View a = m42560a(context, str, f328c[i]);
                if (a != null) {
                    return a;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr = this.f330e;
            objArr[0] = null;
            objArr[1] = null;
        }
    }

    @NonNull
    /* renamed from: a */
    public AppCompatAutoCompleteTextView mo19529a(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: a */
    public final void m42558a(View view, String str) {
        if (view == null) {
            throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
        }
    }

    /* renamed from: a */
    public final void m42559a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (!(context instanceof ContextWrapper)) {
            return;
        }
        if (Build.VERSION.SDK_INT < 15 || ViewCompat.m39671F(view)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f327b);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new DeclaredOnClickListener(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public final View m42560a(Context context, String str, String str2) throws ClassNotFoundException, InflateException {
        String str3;
        Constructor<? extends View> constructor = f329d.get(str);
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
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f326a);
            f329d.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f330e);
    }

    /* renamed from: a */
    public static Context m42562a(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.View, 0, 0);
        int resourceId = z ? obtainStyledAttributes.getResourceId(C0072R.styleable.View_android_theme, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(C0072R.styleable.View_theme, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? (!(context instanceof ContextThemeWrapper) || ((ContextThemeWrapper) context).m42388b() != resourceId) ? new ContextThemeWrapper(context, resourceId) : context : context;
    }
}
