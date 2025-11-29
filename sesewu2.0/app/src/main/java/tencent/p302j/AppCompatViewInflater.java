package tencent.p302j;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import tencent.p583s1.outline;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.j.p */
/* loaded from: classes.dex */
public class AppCompatViewInflater {

    /* renamed from: b */
    public static final Class<?>[] f11085b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f11086c = {16843375};

    /* renamed from: d */
    public static final String[] f11087d = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: e */
    public static final SimpleArrayMap<String, Constructor<? extends View>> f11088e = new SimpleArrayMap<>();

    /* renamed from: a */
    public final Object[] f11089a = new Object[2];

    /* compiled from: AppCompatViewInflater.java */
    /* renamed from: tencent.j.p$a */
    /* loaded from: classes.dex */
    public static class View$OnClickListenerC2520a implements View.OnClickListener {

        /* renamed from: a */
        public final View f11090a;

        /* renamed from: b */
        public final String f11091b;

        /* renamed from: c */
        public Method f11092c;

        /* renamed from: d */
        public Context f11093d;

        public View$OnClickListenerC2520a(View view, String str) {
            this.f11090a = view;
            this.f11091b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            Method method;
            if (this.f11092c == null) {
                Context context = this.f11090a.getContext();
                while (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(this.f11091b, View.class)) != null) {
                            this.f11092c = method;
                            this.f11093d = context;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                }
                int id = this.f11090a.getId();
                if (id == -1) {
                    str = "";
                } else {
                    StringBuilder T = outline.m3646T(" with id '");
                    T.append(this.f11090a.getContext().getResources().getResourceEntryName(id));
                    T.append("'");
                    str = T.toString();
                }
                StringBuilder T2 = outline.m3646T("Could not find method ");
                T2.append(this.f11091b);
                T2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                T2.append(this.f11090a.getClass());
                T2.append(str);
                throw new IllegalStateException(T2.toString());
            }
            try {
                this.f11092c.invoke(this.f11093d, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    /* renamed from: a */
    public AppCompatAutoCompleteTextView mo7990a(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* renamed from: b */
    public AppCompatButton mo7989b(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* renamed from: c */
    public AppCompatCheckBox mo7988c(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* renamed from: d */
    public AppCompatRadioButton mo7987d(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* renamed from: e */
    public AppCompatTextView mo7986e(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* renamed from: f */
    public View m7985f() {
        return null;
    }

    /* renamed from: g */
    public final View m7984g(Context context, String str, String str2) {
        String str3;
        SimpleArrayMap<String, Constructor<? extends View>> hVar = f11088e;
        Constructor<? extends View> orDefault = hVar.getOrDefault(str, null);
        if (orDefault == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            orDefault = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f11085b);
            hVar.put(str, orDefault);
        }
        orDefault.setAccessible(true);
        return orDefault.newInstance(this.f11089a);
    }

    /* renamed from: h */
    public final void m7983h(View view, String str) {
        if (view == null) {
            throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
        }
    }
}
