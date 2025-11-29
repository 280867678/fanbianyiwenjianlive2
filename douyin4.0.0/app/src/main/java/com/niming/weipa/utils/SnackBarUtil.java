package com.niming.weipa.utils;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.androidadvance.topsnackbar.TSnackbar;
import com.niming.framework.p291a.XStatusBarHelper;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.utils.aa */
/* loaded from: classes2.dex */
public class SnackBarUtil {

    /* renamed from: a */
    private static final int f32614a = -16777217;

    /* renamed from: b */
    private static final int f32615b = -10167017;

    /* renamed from: c */
    private static final int f32616c = -16128;

    /* renamed from: d */
    private static final int f32617d = -65536;

    /* renamed from: e */
    private static final int f32618e = -1;

    /* renamed from: a */
    public static void m6636a(Context context, View view, String str) {
        TSnackbar a = TSnackbar.m32371a(view, str, 0);
        View b = a.m32365b();
        b.setBackgroundColor(f32616c);
        b.setPadding(b.getPaddingLeft(), b.getPaddingTop() + XStatusBarHelper.m12153a(context), b.getPaddingRight(), b.getPaddingBottom());
        TextView textView = (TextView) b.findViewById(R.id.snackbar_text);
        textView.setGravity(17);
        textView.setTextColor(-1);
        a.m32360c();
    }

    /* renamed from: b */
    public static void m6635b(Context context, View view, String str) {
        TSnackbar a = TSnackbar.m32371a(view, str, 0);
        View b = a.m32365b();
        b.setBackgroundColor(f32615b);
        b.setPadding(b.getPaddingLeft(), b.getPaddingTop() + XStatusBarHelper.m12153a(context), b.getPaddingRight(), b.getPaddingBottom());
        TextView textView = (TextView) b.findViewById(R.id.snackbar_text);
        textView.setGravity(17);
        textView.setTextColor(-1);
        a.m32360c();
    }
}
