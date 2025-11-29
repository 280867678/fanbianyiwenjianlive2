package com.ogaclejapan.smarttablayout;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;

/* compiled from: Utils.java */
/* renamed from: com.ogaclejapan.smarttablayout.d */
/* loaded from: classes2.dex */
final class C6667d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m5978a(View view) {
        if (view == null) {
            return 0;
        }
        return view.getMeasuredWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m5976b(View view) {
        if (view == null) {
            return 0;
        }
        return view.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m5974c(View view) {
        return m5976b(view) + m5966k(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m5973d(View view) {
        return m5977a(view, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m5977a(View view, boolean z) {
        if (view == null) {
            return 0;
        }
        return m5965l(view) ? z ? view.getRight() - m5971f(view) : view.getRight() : z ? view.getLeft() + m5971f(view) : view.getLeft();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m5972e(View view) {
        return m5975b(view, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m5975b(View view, boolean z) {
        if (view == null) {
            return 0;
        }
        return m5965l(view) ? z ? view.getLeft() + m5970g(view) : view.getLeft() : z ? view.getRight() - m5970g(view) : view.getRight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static int m5971f(View view) {
        if (view == null) {
            return 0;
        }
        return ViewCompat.m38941w(view);
    }

    /* renamed from: g */
    static int m5970g(View view) {
        if (view == null) {
            return 0;
        }
        return ViewCompat.m38940x(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static int m5969h(View view) {
        if (view == null) {
            return 0;
        }
        return view.getPaddingLeft() + view.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static int m5968i(View view) {
        if (view == null) {
            return 0;
        }
        return MarginLayoutParamsCompat.m38391a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m5967j(View view) {
        if (view == null) {
            return 0;
        }
        return MarginLayoutParamsCompat.m38389b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static int m5966k(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m38391a(marginLayoutParams) + MarginLayoutParamsCompat.m38389b(marginLayoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static boolean m5965l(View view) {
        return ViewCompat.m38953p(view) == 1;
    }

    private C6667d() {
    }
}
