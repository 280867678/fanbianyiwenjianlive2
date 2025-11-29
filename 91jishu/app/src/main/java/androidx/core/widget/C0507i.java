package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p036j.C1062c;
import p006b.p028g.p037k.C1081h;

/* renamed from: androidx.core.widget.i */
/* loaded from: classes.dex */
public final class C0507i {

    /* renamed from: a */
    private static Field f2912a;

    /* renamed from: b */
    private static boolean f2913b;

    /* renamed from: c */
    private static Field f2914c;

    /* renamed from: d */
    private static boolean f2915d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.widget.i$a */
    /* loaded from: classes.dex */
    public static class ActionMode$CallbackC0508a implements ActionMode.Callback {

        /* renamed from: a */
        private final ActionMode.Callback f2916a;

        /* renamed from: b */
        private final TextView f2917b;

        /* renamed from: c */
        private Class<?> f2918c;

        /* renamed from: d */
        private Method f2919d;

        /* renamed from: e */
        private boolean f2920e;

        /* renamed from: f */
        private boolean f2921f = false;

        ActionMode$CallbackC0508a(ActionMode.Callback callback, TextView textView) {
            this.f2916a = callback;
            this.f2917b = textView;
        }

        /* renamed from: a */
        private Intent m24419a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        /* renamed from: b */
        private Intent m24418b(ResolveInfo resolveInfo, TextView textView) {
            Intent putExtra = m24419a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m24416d(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return putExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* renamed from: c */
        private List<ResolveInfo> m24417c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m24419a(), 0)) {
                if (m24415e(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        /* renamed from: d */
        private boolean m24416d(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* renamed from: e */
        private boolean m24415e(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* renamed from: f */
        private void m24414f(Menu menu) {
            Context context = this.f2917b.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.f2921f) {
                this.f2921f = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f2918c = cls;
                    this.f2919d = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.f2920e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f2918c = null;
                    this.f2919d = null;
                    this.f2920e = false;
                }
            }
            try {
                Method declaredMethod = (!this.f2920e || !this.f2918c.isInstance(menu)) ? menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE) : this.f2919d;
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> m24417c = m24417c(context, packageManager);
                for (int i = 0; i < m24417c.size(); i++) {
                    ResolveInfo resolveInfo = m24417c.get(i);
                    menu.add(0, 0, i + 100, resolveInfo.loadLabel(packageManager)).setIntent(m24418b(resolveInfo, this.f2917b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f2916a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f2916a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f2916a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            m24414f(menu);
            return this.f2916a.onPrepareActionMode(actionMode, menu);
        }
    }

    /* renamed from: a */
    public static Drawable[] m24438a(TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            return textView.getCompoundDrawablesRelative();
        }
        if (i < 17) {
            return textView.getCompoundDrawables();
        }
        boolean z = true;
        if (textView.getLayoutDirection() != 1) {
            z = false;
        }
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        if (z) {
            Drawable drawable = compoundDrawables[2];
            Drawable drawable2 = compoundDrawables[0];
            compoundDrawables[0] = drawable;
            compoundDrawables[2] = drawable2;
        }
        return compoundDrawables;
    }

    /* renamed from: b */
    public static int m24437b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* renamed from: c */
    public static int m24436c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* renamed from: d */
    public static int m24435d(TextView textView) {
        if (Build.VERSION.SDK_INT >= 16) {
            return textView.getMaxLines();
        }
        if (!f2915d) {
            f2914c = m24431h("mMaxMode");
            f2915d = true;
        }
        Field field = f2914c;
        if (field == null || m24430i(field, textView) != 1) {
            return -1;
        }
        if (!f2913b) {
            f2912a = m24431h("mMaximum");
            f2913b = true;
        }
        Field field2 = f2912a;
        if (field2 == null) {
            return -1;
        }
        return m24430i(field2, textView);
    }

    /* renamed from: e */
    private static int m24434e(TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
            return 6;
        }
        return textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL ? 7 : 1;
    }

    /* renamed from: f */
    private static TextDirectionHeuristic m24433f(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(DecimalFormatSymbols.getInstance(textView.getTextLocale()).getDigitStrings()[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        if (textView.getLayoutDirection() == 1) {
            z = true;
        }
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    /* renamed from: g */
    public static C1062c.C1063a m24432g(TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new C1062c.C1063a(textView.getTextMetricsParams());
        }
        C1062c.C1063a.C1064a c1064a = new C1062c.C1063a.C1064a(new TextPaint(textView.getPaint()));
        if (i >= 23) {
            c1064a.m21869b(textView.getBreakStrategy());
            c1064a.m21868c(textView.getHyphenationFrequency());
        }
        if (i >= 18) {
            c1064a.m21867d(m24433f(textView));
        }
        return c1064a.m21870a();
    }

    /* renamed from: h */
    private static Field m24431h(String str) {
        Field field = null;
        try {
            field = TextView.class.getDeclaredField(str);
            field.setAccessible(true);
            return field;
        } catch (NoSuchFieldException unused) {
            Log.e("TextViewCompat", "Could not retrieve " + str + " field.");
            return field;
        }
    }

    /* renamed from: i */
    private static int m24430i(Field field, TextView textView) {
        try {
            return field.getInt(textView);
        } catch (IllegalAccessException unused) {
            Log.d("TextViewCompat", "Could not retrieve value of " + field.getName() + " field.");
            return -1;
        }
    }

    /* renamed from: j */
    public static void m24429j(TextView textView, ColorStateList colorStateList) {
        C1081h.m21851c(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setCompoundDrawableTintList(colorStateList);
        } else if (!(textView instanceof AbstractC0510k)) {
        } else {
            ((AbstractC0510k) textView).mo24413x8f8765f6(colorStateList);
        }
    }

    /* renamed from: k */
    public static void m24428k(TextView textView, PorterDuff.Mode mode) {
        C1081h.m21851c(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setCompoundDrawableTintMode(mode);
        } else if (!(textView instanceof AbstractC0510k)) {
        } else {
            ((AbstractC0510k) textView).mo24412x8f87eefb(mode);
        }
    }

    /* renamed from: l */
    public static void m24427l(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else if (i < 17) {
            textView.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            boolean z = true;
            if (textView.getLayoutDirection() != 1) {
                z = false;
            }
            Drawable drawable5 = z ? drawable3 : drawable;
            if (!z) {
                drawable = drawable3;
            }
            textView.setCompoundDrawables(drawable5, drawable2, drawable, drawable4);
        }
    }

    /* renamed from: m */
    public static void m24426m(TextView textView, int i) {
        C1081h.m21852b(i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            textView.setFirstBaselineToTopHeight(i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = (i2 < 16 || textView.getIncludeFontPadding()) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i <= Math.abs(i3)) {
            return;
        }
        textView.setPadding(textView.getPaddingLeft(), i + i3, textView.getPaddingRight(), textView.getPaddingBottom());
    }

    /* renamed from: n */
    public static void m24425n(TextView textView, int i) {
        C1081h.m21852b(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = (Build.VERSION.SDK_INT < 16 || textView.getIncludeFontPadding()) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    /* renamed from: o */
    public static void m24424o(TextView textView, int i) {
        C1081h.m21852b(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    /* renamed from: p */
    public static void m24423p(TextView textView, C1062c c1062c) {
        PrecomputedText precomputedText;
        if (Build.VERSION.SDK_INT >= 29) {
            precomputedText = c1062c.m21876b();
        } else {
            boolean m21875a = m24432g(textView).m21875a(c1062c.m21877a());
            precomputedText = c1062c;
            if (!m21875a) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
        }
        textView.setText(precomputedText);
    }

    /* renamed from: q */
    public static void m24422q(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i);
        } else {
            textView.setTextAppearance(textView.getContext(), i);
        }
    }

    /* renamed from: r */
    public static void m24421r(TextView textView, C1062c.C1063a c1063a) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 18) {
            textView.setTextDirection(m24434e(c1063a.m21872d()));
        }
        if (i >= 23) {
            textView.getPaint().set(c1063a.m21871e());
            textView.setBreakStrategy(c1063a.m21874b());
            textView.setHyphenationFrequency(c1063a.m21873c());
            return;
        }
        float textScaleX = c1063a.m21871e().getTextScaleX();
        textView.getPaint().set(c1063a.m21871e());
        if (textScaleX == textView.getTextScaleX()) {
            textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
        }
        textView.setTextScaleX(textScaleX);
    }

    /* renamed from: s */
    public static ActionMode.Callback m24420s(TextView textView, ActionMode.Callback callback) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof ActionMode$CallbackC0508a)) ? callback : new ActionMode$CallbackC0508a(callback, textView);
    }
}
