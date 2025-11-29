package com.ogaclejapan.smarttablayout;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;

/* compiled from: Utils.java */
/* renamed from: com.ogaclejapan.smarttablayout.d */
/* loaded from: classes2.dex */
final class C5597d {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m6057a(View view) {
        if (view == null) {
            return 0;
        }
        return view.getMeasuredWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m6055b(View view) {
        if (view == null) {
            return 0;
        }
        return view.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m6053c(View view) {
        return m6055b(view) + m6045k(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m6052d(View view) {
        return m6056a(view, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m6056a(View view, boolean z) {
        if (view == null) {
            return 0;
        }
        return m6044l(view) ? z ? view.getRight() - m6050f(view) : view.getRight() : z ? view.getLeft() + m6050f(view) : view.getLeft();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m6051e(View view) {
        return m6054b(view, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m6054b(View view, boolean z) {
        if (view == null) {
            return 0;
        }
        return m6044l(view) ? z ? view.getLeft() + m6049g(view) : view.getLeft() : z ? view.getRight() - m6049g(view) : view.getRight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static int m6050f(View view) {
        if (view == null) {
            return 0;
        }
        return ViewCompat.m35179w(view);
    }

    /* renamed from: g */
    static int m6049g(View view) {
        if (view == null) {
            return 0;
        }
        return ViewCompat.m35178x(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static int m6048h(View view) {
        if (view == null) {
            return 0;
        }
        return view.getPaddingLeft() + view.getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static int m6047i(View view) {
        if (view == null) {
            return 0;
        }
        return MarginLayoutParamsCompat.m34687a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m6046j(View view) {
        if (view == null) {
            return 0;
        }
        return MarginLayoutParamsCompat.m34685b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static int m6045k(View view) {
        if (view == null) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m34687a(marginLayoutParams) + MarginLayoutParamsCompat.m34685b(marginLayoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static boolean m6044l(View view) {
        return ViewCompat.m35191p(view) == 1;
    }

    private C5597d() {
    }
}
