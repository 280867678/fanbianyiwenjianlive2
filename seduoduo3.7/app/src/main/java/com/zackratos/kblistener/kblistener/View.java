package com.zackratos.kblistener.kblistener;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.zackratos.kblistener.kblistener.ViewKt */
/* loaded from: classes2.dex */
public final class View {
    /* renamed from: h */
    public static final void m6286h(final android.view.View view) {
        if (!Intrinsics.m3933a(view.getTag(C5110R.C5111id.kbl_keyboard_listener), (Object) true)) {
            int height = view.getHeight();
            if (height > 0) {
                m6293d(view, height);
                m6290e(view, height);
            }
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zackratos.kblistener.kblistener.ViewKt$addKeyboardListener$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int l;
                    int o;
                    int m;
                    int m2;
                    boolean j;
                    boolean j2;
                    int n;
                    int n2;
                    Function1 i;
                    int l2;
                    Function1 k;
                    l = View.m6282l(view);
                    if (l < 0) {
                        View view2 = view;
                        View.m6293d(view2, view2.getHeight());
                    }
                    o = View.m6279o(view);
                    m = View.m6281m(view);
                    if (m < 0) {
                        View.m6290e(view, o);
                    }
                    m2 = View.m6281m(view);
                    int i2 = m2 - o;
                    j = View.m6284j(view);
                    if (!j && i2 > ResExt.m6306a(100)) {
                        k = View.m6283k(view);
                        if (k != null) {
                            Unit unit = (Unit) k.mo238a(Integer.valueOf(i2));
                        }
                        View.m6298b(view, true);
                    }
                    j2 = View.m6284j(view);
                    if (j2) {
                        n = View.m6280n(view);
                        if (n > 0) {
                            n2 = View.m6280n(view);
                            if (o - n2 > ResExt.m6306a(100)) {
                                i = View.m6285i(view);
                                if (i != null) {
                                    l2 = View.m6282l(view);
                                    Unit unit2 = (Unit) i.mo238a(Integer.valueOf(l2));
                                }
                                View.m6298b(view, false);
                            }
                        }
                    }
                    View.m6288f(view, o);
                }
            });
            view.setTag(C5110R.C5111id.kbl_keyboard_listener, true);
        }
    }

    /* renamed from: i */
    public static final Function1<Integer, Unit> m6285i(android.view.View view) {
        Object tag = view.getTag(C5110R.C5111id.kbl_close_keyboard);
        TypeIntrinsics.m3884a(tag, 1);
        return (Function1) tag;
    }

    /* renamed from: j */
    public static final boolean m6284j(android.view.View view) {
        return Intrinsics.m3933a(view.getTag(C5110R.C5111id.kbl_keyboard_opened), (Object) true);
    }

    /* renamed from: k */
    public static final Function1<Integer, Unit> m6283k(android.view.View view) {
        Object tag = view.getTag(C5110R.C5111id.kbl_open_keyboard);
        TypeIntrinsics.m3884a(tag, 1);
        return (Function1) tag;
    }

    /* renamed from: l */
    public static final int m6282l(android.view.View view) {
        Object tag = view.getTag(C5110R.C5111id.kbl_origin_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    /* renamed from: m */
    public static final int m6281m(android.view.View view) {
        Object tag = view.getTag(C5110R.C5111id.kbl_origin_visible_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    /* renamed from: n */
    public static final int m6280n(android.view.View view) {
        Object tag = view.getTag(C5110R.C5111id.kbl_visible_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    /* renamed from: o */
    public static final int m6279o(android.view.View view) {
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return rect.height();
    }

    /* renamed from: d */
    public static final void m6292d(android.view.View view, Function1<? super Integer, Unit> function1) {
        view.setTag(C5110R.C5111id.kbl_open_keyboard, function1);
    }

    /* renamed from: e */
    public static final void m6290e(android.view.View view, int i) {
        view.setTag(C5110R.C5111id.kbl_origin_visible_height, Integer.valueOf(i));
    }

    /* renamed from: f */
    public static final void m6288f(android.view.View view, int i) {
        view.setTag(C5110R.C5111id.kbl_visible_height, Integer.valueOf(i));
    }

    /* renamed from: b */
    public static final void m6299b(@NotNull android.view.View onKeyboardOpen, @Nullable Function1<? super Integer, Unit> function1) {
        Intrinsics.m3923c(onKeyboardOpen, "$this$onKeyboardOpen");
        m6286h(onKeyboardOpen);
        m6292d(onKeyboardOpen, function1);
    }

    /* renamed from: c */
    public static final void m6295c(android.view.View view, Function1<? super Integer, Unit> function1) {
        view.setTag(C5110R.C5111id.kbl_close_keyboard, function1);
    }

    /* renamed from: d */
    public static final void m6293d(android.view.View view, int i) {
        view.setTag(C5110R.C5111id.kbl_origin_height, Integer.valueOf(i));
    }

    /* renamed from: a */
    public static final void m6303a(@NotNull android.view.View onKeyboardClose, @Nullable Function1<? super Integer, Unit> function1) {
        Intrinsics.m3923c(onKeyboardClose, "$this$onKeyboardClose");
        m6286h(onKeyboardClose);
        m6295c(onKeyboardClose, function1);
    }

    /* renamed from: b */
    public static final void m6298b(android.view.View view, boolean z) {
        view.setTag(C5110R.C5111id.kbl_keyboard_opened, Boolean.valueOf(z));
    }
}
