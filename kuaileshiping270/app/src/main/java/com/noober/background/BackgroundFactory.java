package com.noober.background;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class BackgroundFactory implements LayoutInflater.Factory2 {
    public LayoutInflater.Factory mViewCreateFactory;
    public LayoutInflater.Factory2 mViewCreateFactory2;
    public static final Class<?>[] sConstructorSignature = {Context.class, AttributeSet.class};
    public static final Object[] mConstructorArgs = new Object[2];
    public static final Map<String, Constructor<? extends View>> sConstructorMap = new ArrayMap();
    public static final HashMap<String, HashMap<String, Method>> methodMap = new HashMap<>();

    /* loaded from: classes6.dex */
    public static class OooO00o implements View.OnClickListener {
        public final /* synthetic */ Method OooO0Oo;
        public final /* synthetic */ Context OooO0o0;

        public OooO00o(Method method, Context context) {
            this.OooO0Oo = method;
            this.OooO0o0 = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                this.OooO0Oo.invoke(this.OooO0o0, new Object[0]);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static View createView(Context context, String str, String str2) throws InflateException {
        String str3;
        Constructor<? extends View> constructor = sConstructorMap.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(sConstructorSignature);
                sConstructorMap.put(str, constructor);
            } catch (Exception unused) {
                String str4 = "cannot create 【" + str + "】 : ";
                return null;
            }
        }
        constructor.setAccessible(true);
        return constructor.newInstance(mConstructorArgs);
    }

    public static View createViewFromTag(Context context, String str, AttributeSet attributeSet) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            mConstructorArgs[0] = context;
            mConstructorArgs[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return createView(context, str, null);
            }
            View createView = "View".equals(str) ? createView(context, str, "android.view.") : null;
            if (createView == null) {
                createView = createView(context, str, "android.widget.");
            }
            if (createView == null) {
                createView = createView(context, str, "android.webkit.");
            }
            return createView;
        } catch (Exception unused) {
            String str2 = "cannot create 【" + str + "】 : ";
            return null;
        } finally {
            Object[] objArr = mConstructorArgs;
            objArr[0] = null;
            objArr[1] = null;
        }
    }

    public static Method findDeclaredMethod(Class cls, String str) {
        Method method = null;
        try {
            method = cls.getDeclaredMethod(str, new Class[0]);
            method.setAccessible(true);
            return method;
        } catch (NoSuchMethodException unused) {
            return cls.getSuperclass() != null ? findDeclaredMethod(cls.getSuperclass(), str) : method;
        }
    }

    public static Method findMethod(Class cls, String str) {
        try {
            return cls.getMethod(str, new Class[0]);
        } catch (NoSuchMethodException unused) {
            return findDeclaredMethod(cls, str);
        }
    }

    public static Method getMethod(Class cls, String str) {
        Method method;
        HashMap<String, Method> hashMap = methodMap.get(cls.getCanonicalName());
        if (hashMap != null) {
            method = methodMap.get(cls.getCanonicalName()).get(str);
        } else {
            hashMap = new HashMap<>();
            methodMap.put(cls.getCanonicalName(), hashMap);
            method = null;
        }
        if (method == null && (method = findMethod(cls, str)) != null) {
            hashMap.put(str, method);
        }
        return method;
    }

    public static boolean hasStatus(int i, int i2) {
        return (i & i2) == i2;
    }

    public static void setBackground(Drawable drawable, View view, TypedArray typedArray) {
        if (typedArray.hasValue(C2514R.styleable.background_bl_stroke_width) && typedArray.hasValue(C2514R.styleable.background_bl_stroke_position)) {
            float dimension = typedArray.getDimension(C2514R.styleable.background_bl_stroke_width, 0.0f);
            int i = typedArray.getInt(C2514R.styleable.background_bl_stroke_position, 0);
            float f = hasStatus(i, 2) ? dimension : -dimension;
            float f2 = hasStatus(i, 4) ? dimension : -dimension;
            float f3 = hasStatus(i, 8) ? dimension : -dimension;
            if (!hasStatus(i, 16)) {
                dimension = -dimension;
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable});
            layerDrawable.setLayerInset(0, (int) f, (int) f2, (int) f3, (int) dimension);
            drawable = layerDrawable;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static void setDrawable(Drawable drawable, View view, TypedArray typedArray, TypedArray typedArray2) {
        if (!(view instanceof TextView)) {
            setBackground(drawable, view, typedArray2);
        } else if (!typedArray.hasValue(C2514R.styleable.bl_other_bl_position)) {
            setBackground(drawable, view, typedArray2);
        } else if (typedArray.getInt(C2514R.styleable.bl_other_bl_position, 0) == 1) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(drawable, null, null, null);
        } else if (typedArray.getInt(C2514R.styleable.bl_other_bl_position, 0) == 2) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(null, drawable, null, null);
        } else if (typedArray.getInt(C2514R.styleable.bl_other_bl_position, 0) == 4) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(null, null, drawable, null);
        } else if (typedArray.getInt(C2514R.styleable.bl_other_bl_position, 0) == 8) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            ((TextView) view).setCompoundDrawables(null, null, null, drawable);
        }
    }

    @Nullable
    public static View setViewBackground(Context context, AttributeSet attributeSet, View view) {
        return setViewBackground(null, context, attributeSet, view);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View view = null;
        if (str.startsWith("com.noober.background.view")) {
            return null;
        }
        LayoutInflater.Factory2 factory2 = this.mViewCreateFactory2;
        if (factory2 != null) {
            View onCreateView = factory2.onCreateView(str, context, attributeSet);
            view = onCreateView == null ? this.mViewCreateFactory2.onCreateView(null, str, context, attributeSet) : onCreateView;
        } else {
            LayoutInflater.Factory factory = this.mViewCreateFactory;
            if (factory != null) {
                view = factory.onCreateView(str, context, attributeSet);
            }
        }
        return setViewBackground(str, context, attributeSet, view);
    }

    public void setInterceptFactory(LayoutInflater.Factory factory) {
        this.mViewCreateFactory = factory;
    }

    public void setInterceptFactory2(LayoutInflater.Factory2 factory2) {
        this.mViewCreateFactory2 = factory2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x020d A[Catch: Exception -> 0x0250, all -> 0x0252, TryCatch #0 {Exception -> 0x0250, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00fa, B:53:0x00fe, B:54:0x010d, B:56:0x0113, B:58:0x011f, B:60:0x0125, B:61:0x0139, B:63:0x013f, B:64:0x0147, B:67:0x014f, B:69:0x0155, B:70:0x015d, B:71:0x0167, B:73:0x016d, B:75:0x017c, B:77:0x0181, B:79:0x0185, B:81:0x018b, B:82:0x0196, B:84:0x019a, B:86:0x01a0, B:87:0x01aa, B:89:0x01b2, B:91:0x01ba, B:95:0x01c9, B:97:0x01dc, B:98:0x0205, B:100:0x020d, B:102:0x0219, B:104:0x0227), top: B:122:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0185 A[Catch: Exception -> 0x0250, all -> 0x0252, TryCatch #0 {Exception -> 0x0250, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00fa, B:53:0x00fe, B:54:0x010d, B:56:0x0113, B:58:0x011f, B:60:0x0125, B:61:0x0139, B:63:0x013f, B:64:0x0147, B:67:0x014f, B:69:0x0155, B:70:0x015d, B:71:0x0167, B:73:0x016d, B:75:0x017c, B:77:0x0181, B:79:0x0185, B:81:0x018b, B:82:0x0196, B:84:0x019a, B:86:0x01a0, B:87:0x01aa, B:89:0x01b2, B:91:0x01ba, B:95:0x01c9, B:97:0x01dc, B:98:0x0205, B:100:0x020d, B:102:0x0219, B:104:0x0227), top: B:122:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019a A[Catch: Exception -> 0x0250, all -> 0x0252, TryCatch #0 {Exception -> 0x0250, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00fa, B:53:0x00fe, B:54:0x010d, B:56:0x0113, B:58:0x011f, B:60:0x0125, B:61:0x0139, B:63:0x013f, B:64:0x0147, B:67:0x014f, B:69:0x0155, B:70:0x015d, B:71:0x0167, B:73:0x016d, B:75:0x017c, B:77:0x0181, B:79:0x0185, B:81:0x018b, B:82:0x0196, B:84:0x019a, B:86:0x01a0, B:87:0x01aa, B:89:0x01b2, B:91:0x01ba, B:95:0x01c9, B:97:0x01dc, B:98:0x0205, B:100:0x020d, B:102:0x0219, B:104:0x0227), top: B:122:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b2 A[Catch: Exception -> 0x0250, all -> 0x0252, TryCatch #0 {Exception -> 0x0250, blocks: (B:35:0x00c8, B:37:0x00ce, B:40:0x00d5, B:41:0x00dc, B:42:0x00dd, B:44:0x00e3, B:47:0x00ea, B:48:0x00f1, B:49:0x00f2, B:51:0x00fa, B:53:0x00fe, B:54:0x010d, B:56:0x0113, B:58:0x011f, B:60:0x0125, B:61:0x0139, B:63:0x013f, B:64:0x0147, B:67:0x014f, B:69:0x0155, B:70:0x015d, B:71:0x0167, B:73:0x016d, B:75:0x017c, B:77:0x0181, B:79:0x0185, B:81:0x018b, B:82:0x0196, B:84:0x019a, B:86:0x01a0, B:87:0x01aa, B:89:0x01b2, B:91:0x01ba, B:95:0x01c9, B:97:0x01dc, B:98:0x0205, B:100:0x020d, B:102:0x0219, B:104:0x0227), top: B:122:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01da  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.View setViewBackground(java.lang.String r19, android.content.Context r20, android.util.AttributeSet r21, android.view.View r22) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noober.background.BackgroundFactory.setViewBackground(java.lang.String, android.content.Context, android.util.AttributeSet, android.view.View):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return onCreateView(str, context, attributeSet);
    }
}
