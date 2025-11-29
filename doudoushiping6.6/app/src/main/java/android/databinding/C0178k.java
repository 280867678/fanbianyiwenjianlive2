package android.databinding;

import android.app.Activity;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.exoplayer2.text.p214f.C6639b;

/* renamed from: android.databinding.k */
/* loaded from: classes3.dex */
public class C0178k {

    /* renamed from: a */
    private static AbstractC0177j f202a = new DataBinderMapperImpl();

    /* renamed from: b */
    private static DataBindingComponent f203b = null;

    private C0178k() {
    }

    /* renamed from: a */
    public static void m72289a(@AbstractC0209ag DataBindingComponent dataBindingComponent) {
        f203b = dataBindingComponent;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static DataBindingComponent m72293a() {
        return f203b;
    }

    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72285a(@AbstractC0208af LayoutInflater layoutInflater, int i, @AbstractC0209ag ViewGroup viewGroup, boolean z) {
        return (T) m72284a(layoutInflater, i, viewGroup, z, f203b);
    }

    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72284a(@AbstractC0208af LayoutInflater layoutInflater, int i, @AbstractC0209ag ViewGroup viewGroup, boolean z, @AbstractC0209ag DataBindingComponent dataBindingComponent) {
        int i2 = 0;
        boolean z2 = viewGroup != null && z;
        if (z2) {
            i2 = viewGroup.getChildCount();
        }
        View inflate = layoutInflater.inflate(i, viewGroup, z);
        if (z2) {
            return (T) m72287a(dataBindingComponent, viewGroup, i2, i);
        }
        return (T) m72288a(dataBindingComponent, inflate, i);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72283a(@AbstractC0208af View view) {
        return (T) m72282a(view, f203b);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72282a(@AbstractC0208af View view, DataBindingComponent dataBindingComponent) {
        T t = (T) m72280c(view);
        if (t != null) {
            return t;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            int layoutId = f202a.getLayoutId((String) tag);
            if (layoutId != 0) {
                return (T) f202a.getDataBinder(dataBindingComponent, view, layoutId);
            }
            throw new IllegalArgumentException("View is not a binding layout. Tag: " + tag);
        }
        throw new IllegalArgumentException("View is not a binding layout");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72286a(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        return (T) f202a.getDataBinder(dataBindingComponent, viewArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72288a(DataBindingComponent dataBindingComponent, View view, int i) {
        return (T) f202a.getDataBinder(dataBindingComponent, view, i);
    }

    @AbstractC0209ag
    /* renamed from: b */
    public static <T extends ViewDataBinding> T m72281b(@AbstractC0208af View view) {
        while (view != null) {
            T t = (T) ViewDataBinding.getBinding(view);
            if (t != null) {
                return t;
            }
            Object tag = view.getTag();
            if (tag instanceof String) {
                String str = (String) tag;
                if (str.startsWith(C6639b.f21514j) && str.endsWith("_0")) {
                    char charAt = str.charAt(6);
                    int indexOf = str.indexOf(47, 7);
                    boolean z = false;
                    if (charAt != '/' ? charAt == '-' && indexOf != -1 && str.indexOf(47, indexOf + 1) == -1 : indexOf == -1) {
                        z = true;
                    }
                    if (z) {
                        return null;
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return null;
    }

    @AbstractC0209ag
    /* renamed from: c */
    public static <T extends ViewDataBinding> T m72280c(@AbstractC0208af View view) {
        return (T) ViewDataBinding.getBinding(view);
    }

    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72291a(@AbstractC0208af Activity activity, int i) {
        return (T) m72290a(activity, i, f203b);
    }

    /* renamed from: a */
    public static <T extends ViewDataBinding> T m72290a(@AbstractC0208af Activity activity, int i, @AbstractC0209ag DataBindingComponent dataBindingComponent) {
        activity.setContentView(i);
        return (T) m72287a(dataBindingComponent, (ViewGroup) activity.getWindow().getDecorView().findViewById(16908290), 0, i);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static String m72292a(int i) {
        return f202a.convertBrIdToString(i);
    }

    /* renamed from: a */
    private static <T extends ViewDataBinding> T m72287a(DataBindingComponent dataBindingComponent, ViewGroup viewGroup, int i, int i2) {
        int childCount = viewGroup.getChildCount();
        int i3 = childCount - i;
        if (i3 == 1) {
            return (T) m72288a(dataBindingComponent, viewGroup.getChildAt(childCount - 1), i2);
        }
        View[] viewArr = new View[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            viewArr[i4] = viewGroup.getChildAt(i4 + i);
        }
        return (T) m72286a(dataBindingComponent, viewArr, i2);
    }
}
