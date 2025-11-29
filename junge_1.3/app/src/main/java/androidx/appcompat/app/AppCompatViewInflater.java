package androidx.appcompat.app;

import a.b.i.d;
import a.b.i.f;
import a.b.i.g;
import a.b.i.r;
import a.b.i.z;
import a.e.h;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import com.junge.algorithmAide.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes.dex */
public class AppCompatViewInflater {

    /* renamed from: b  reason: collision with root package name */
    public static final Class<?>[] f1579b = {Context.class, AttributeSet.class};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f1580c = {16843375};

    /* renamed from: d  reason: collision with root package name */
    public static final String[] f1581d = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: e  reason: collision with root package name */
    public static final Map<String, Constructor<? extends View>> f1582e = new a.e.a();

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f1583a = new Object[2];

    /* loaded from: classes.dex */
    public static class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final View f1584b;

        /* renamed from: c  reason: collision with root package name */
        public final String f1585c;

        /* renamed from: d  reason: collision with root package name */
        public Method f1586d;

        /* renamed from: e  reason: collision with root package name */
        public Context f1587e;

        public a(View view, String str) {
            this.f1584b = view;
            this.f1585c = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            Method method;
            if (this.f1586d == null) {
                Context context = this.f1584b.getContext();
                while (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(this.f1585c, View.class)) != null) {
                            this.f1586d = method;
                            this.f1587e = context;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                }
                int id = this.f1584b.getId();
                if (id == -1) {
                    str = "";
                } else {
                    StringBuilder i = b.a.a.a.a.i(" with id '");
                    i.append(this.f1584b.getContext().getResources().getResourceEntryName(id));
                    i.append("'");
                    str = i.toString();
                }
                StringBuilder i2 = b.a.a.a.a.i("Could not find method ");
                i2.append(this.f1585c);
                i2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                i2.append(this.f1584b.getClass());
                i2.append(str);
                throw new IllegalStateException(i2.toString());
            }
            try {
                this.f1586d.invoke(this.f1587e, view);
            } catch (IllegalAccessException e2) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e2);
            } catch (InvocationTargetException e3) {
                throw new IllegalStateException("Could not execute method for android:onClick", e3);
            }
        }
    }

    public d a(Context context, AttributeSet attributeSet) {
        return new d(context, attributeSet);
    }

    public f b(Context context, AttributeSet attributeSet) {
        return new f(context, attributeSet);
    }

    public g c(Context context, AttributeSet attributeSet) {
        return new g(context, attributeSet);
    }

    public r d(Context context, AttributeSet attributeSet) {
        return new r(context, attributeSet, R.attr.radioButtonStyle);
    }

    public z e(Context context, AttributeSet attributeSet) {
        return new z(context, attributeSet);
    }

    public View f() {
        return null;
    }

    public final View g(Context context, String str, String str2) {
        String str3;
        Map<String, Constructor<? extends View>> map = f1582e;
        Constructor constructor = (Constructor) ((h) map).get(str);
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
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f1579b);
            ((h) map).put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f1583a);
    }

    public final void h(View view, String str) {
        if (view == null) {
            throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
        }
    }
}
