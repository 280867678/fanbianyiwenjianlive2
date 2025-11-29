package com.niming.weipa.utils;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.androidadvance.topsnackbar.TSnackbar;
import com.lili.dwalulu.R;
import com.niming.framework.p267a.XStatusBarHelper;

/* renamed from: com.niming.weipa.utils.w */
/* loaded from: classes2.dex */
public class SnackBarUtil {

    /* renamed from: a */
    private static final int f29195a = -16777217;

    /* renamed from: b */
    private static final int f29196b = -10167017;

    /* renamed from: c */
    private static final int f29197c = -16128;

    /* renamed from: d */
    private static final int f29198d = -65536;

    /* renamed from: e */
    private static final int f29199e = -1;

    /* renamed from: a */
    public static void m6342a(Context context, View view, String str) {
        TSnackbar a = TSnackbar.m28527a(view, str, 0);
        View b = a.m28521b();
        b.setBackgroundColor(f29197c);
        b.setPadding(b.getPaddingLeft(), b.getPaddingTop() + XStatusBarHelper.m9763a(context), b.getPaddingRight(), b.getPaddingBottom());
        TextView textView = (TextView) b.findViewById(R.id.snackbar_text);
        textView.setGravity(17);
        textView.setTextColor(-1);
        a.m28516c();
    }

    /* renamed from: b */
    public static void m6341b(Context context, View view, String str) {
        TSnackbar a = TSnackbar.m28527a(view, str, 0);
        View b = a.m28521b();
        b.setBackgroundColor(f29196b);
        b.setPadding(b.getPaddingLeft(), b.getPaddingTop() + XStatusBarHelper.m9763a(context), b.getPaddingRight(), b.getPaddingBottom());
        TextView textView = (TextView) b.findViewById(R.id.snackbar_text);
        textView.setGravity(17);
        textView.setTextColor(-1);
        a.m28516c();
    }
}
