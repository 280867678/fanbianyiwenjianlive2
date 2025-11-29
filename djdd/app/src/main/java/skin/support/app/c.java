package skin.support.app;

import a.b.a.g0;
import a.b.a.h0;
import a.b.w.a.a;
import a.b.w.h.d;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.v4.view.b0;
import android.support.v7.widget.x0;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import skin.support.widget.SkinCompatAutoCompleteTextView;
import skin.support.widget.SkinCompatButton;
import skin.support.widget.SkinCompatCheckBox;
import skin.support.widget.SkinCompatCheckedTextView;
import skin.support.widget.SkinCompatEditText;
import skin.support.widget.SkinCompatFrameLayout;
import skin.support.widget.SkinCompatImageButton;
import skin.support.widget.SkinCompatImageView;
import skin.support.widget.SkinCompatLinearLayout;
import skin.support.widget.SkinCompatMultiAutoCompleteTextView;
import skin.support.widget.SkinCompatProgressBar;
import skin.support.widget.SkinCompatRadioButton;
import skin.support.widget.SkinCompatRadioGroup;
import skin.support.widget.SkinCompatRatingBar;
import skin.support.widget.SkinCompatRelativeLayout;
import skin.support.widget.SkinCompatScrollView;
import skin.support.widget.SkinCompatSeekBar;
import skin.support.widget.SkinCompatSpinner;
import skin.support.widget.SkinCompatTextView;
import skin.support.widget.SkinCompatToolbar;
import skin.support.widget.SkinCompatView;

/* compiled from: SkinCompatViewInflater.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: e  reason: collision with root package name */
    private static final String f13247e = "SkinCompatViewInflater";

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f13249a = new Object[2];

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?>[] f13244b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f13245c = {16843375};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f13246d = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Constructor<? extends View>> f13248f = new a.b.v.l.a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinCompatViewInflater.java */
    /* loaded from: classes.dex */
    public static class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        private final View f13250a;

        /* renamed from: b  reason: collision with root package name */
        private final String f13251b;

        /* renamed from: c  reason: collision with root package name */
        private Method f13252c;

        /* renamed from: d  reason: collision with root package name */
        private Context f13253d;

        public a(@g0 View view, @g0 String str) {
            this.f13250a = view;
            this.f13251b = str;
        }

        @g0
        private void a(@h0 Context context, @g0 String str) {
            int id;
            String str2;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f13251b, View.class)) != null) {
                        this.f13252c = method;
                        this.f13253d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            if (this.f13250a.getId() == -1) {
                str2 = "";
            } else {
                str2 = " with id '" + this.f13250a.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f13251b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f13250a.getClass() + str2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@g0 View view) {
            if (this.f13252c == null) {
                a(this.f13250a.getContext(), this.f13251b);
            }
            try {
                this.f13252c.invoke(this.f13253d, view);
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
            } catch (InvocationTargetException e3) {
                throw new IllegalStateException("Could not execute method for android:onClick", e3);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [skin.support.widget.SkinCompatImageButton, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, skin.support.widget.SkinCompatCheckBox] */
    /* JADX WARN: Type inference failed for: r1v12, types: [skin.support.widget.SkinCompatRadioButton, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v14, types: [skin.support.widget.SkinCompatCheckedTextView, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v15, types: [android.view.View, skin.support.widget.SkinCompatAutoCompleteTextView] */
    /* JADX WARN: Type inference failed for: r1v16, types: [skin.support.widget.SkinCompatMultiAutoCompleteTextView, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v17, types: [skin.support.widget.SkinCompatRatingBar, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v18, types: [skin.support.widget.SkinCompatSeekBar, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View, skin.support.widget.SkinCompatTextView] */
    /* JADX WARN: Type inference failed for: r1v6, types: [skin.support.widget.SkinCompatImageView, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v7, types: [skin.support.widget.SkinCompatButton, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v8, types: [skin.support.widget.SkinCompatEditText, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View, skin.support.widget.SkinCompatSpinner] */
    private View b(Context context, String str, AttributeSet attributeSet) {
        if (str.contains(".")) {
            return null;
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c2 = 16;
                    break;
                }
                break;
            case -1495589242:
                if (str.equals("ProgressBar")) {
                    c2 = 18;
                    break;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c2 = '\r';
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c2 = 15;
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c2 = 4;
                    break;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c2 = 17;
                    break;
                }
                break;
            case -443652810:
                if (str.equals("RelativeLayout")) {
                    c2 = 2;
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 2666181:
                if (str.equals("View")) {
                    c2 = 0;
                    break;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1127291599:
                if (str.equals("LinearLayout")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1310765783:
                if (str.equals("FrameLayout")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c2 = 14;
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c2 = 7;
                    break;
                }
                break;
            case 1969230692:
                if (str.equals("RadioGroup")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c2 = 6;
                    break;
                }
                break;
            case 2059813682:
                if (str.equals("ScrollView")) {
                    c2 = 19;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return new SkinCompatView(context, attributeSet);
            case 1:
                return new SkinCompatLinearLayout(context, attributeSet);
            case 2:
                return new SkinCompatRelativeLayout(context, attributeSet);
            case 3:
                return new SkinCompatFrameLayout(context, attributeSet);
            case 4:
                return new SkinCompatTextView(context, attributeSet);
            case 5:
                return new SkinCompatImageView(context, attributeSet);
            case 6:
                return new SkinCompatButton(context, attributeSet);
            case 7:
                return new SkinCompatEditText(context, attributeSet);
            case '\b':
                return new SkinCompatSpinner(context, attributeSet);
            case '\t':
                return new SkinCompatImageButton(context, attributeSet);
            case '\n':
                return new SkinCompatCheckBox(context, attributeSet);
            case 11:
                return new SkinCompatRadioButton(context, attributeSet);
            case '\f':
                return new SkinCompatRadioGroup(context, attributeSet);
            case '\r':
                return new SkinCompatCheckedTextView(context, attributeSet);
            case 14:
                return new SkinCompatAutoCompleteTextView(context, attributeSet);
            case 15:
                return new SkinCompatMultiAutoCompleteTextView(context, attributeSet);
            case 16:
                return new SkinCompatRatingBar(context, attributeSet);
            case 17:
                return new SkinCompatSeekBar(context, attributeSet);
            case 18:
                return new SkinCompatProgressBar(context, attributeSet);
            case 19:
                return new SkinCompatScrollView(context, attributeSet);
            default:
                return null;
        }
    }

    private View c(Context context, String str, AttributeSet attributeSet) {
        Iterator<d> it = j.a.c.n().f().iterator();
        View view = null;
        while (it.hasNext() && (view = it.next().a(context, str, attributeSet)) == null) {
        }
        return view;
    }

    private View d(Context context, String str, AttributeSet attributeSet) {
        Iterator<d> it = j.a.c.n().g().iterator();
        View view = null;
        while (it.hasNext() && (view = it.next().a(context, str, attributeSet)) == null) {
        }
        return view;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [skin.support.widget.SkinCompatToolbar, android.view.View] */
    private View e(Context context, String str, AttributeSet attributeSet) {
        if (((str.hashCode() == -254446176 && str.equals("android.support.v7.widget.Toolbar")) ? (char) 0 : (char) 65535) != 0) {
            return null;
        }
        return new SkinCompatToolbar(context, attributeSet);
    }

    public final View a(View view, String str, @g0 Context context, @g0 AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        if (z && view != null) {
            context = view.getContext();
        }
        if (z2 || z3) {
            context = a(context, attributeSet, z2, z3);
        }
        if (z4) {
            context = x0.b(context);
        }
        View c2 = c(context, str, attributeSet);
        if (c2 == null) {
            c2 = b(context, str, attributeSet);
        }
        if (c2 == null) {
            c2 = e(context, str, attributeSet);
        }
        if (c2 == null) {
            c2 = d(context, str, attributeSet);
        }
        if (c2 == null) {
            c2 = a(context, str, attributeSet);
        }
        if (c2 != null) {
            a(c2, attributeSet);
        }
        return c2;
    }

    public View a(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            this.f13249a[0] = context;
            this.f13249a[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return a(context, str, (String) null);
            }
            for (int i2 = 0; i2 < f13246d.length; i2++) {
                View a2 = a(context, str, f13246d[i2]);
                if (a2 != null) {
                    return a2;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr = this.f13249a;
            objArr[0] = null;
            objArr[1] = null;
        }
    }

    private void a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (!(context instanceof ContextWrapper)) {
            return;
        }
        if (Build.VERSION.SDK_INT < 15 || b0.W(view)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f13245c);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    private View a(Context context, String str, String str2) throws ClassNotFoundException, InflateException {
        String str3;
        Constructor<? extends View> constructor = f13248f.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(f13244b);
                f13248f.put(str, constructor);
            } catch (Exception unused) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f13249a);
    }

    private static Context a(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.l.View, 0, 0);
        int resourceId = z ? obtainStyledAttributes.getResourceId(a.l.View_android_theme, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = obtainStyledAttributes.getResourceId(a.l.View_theme, 0)) != 0) {
            Log.i(f13247e, "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        return resourceId != 0 ? (!(context instanceof d) || ((d) context).a() != resourceId) ? new d(context, resourceId) : context : context;
    }
}
