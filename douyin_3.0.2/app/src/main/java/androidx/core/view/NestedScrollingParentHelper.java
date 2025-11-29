package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.w */
/* loaded from: classes.dex */
public class NestedScrollingParentHelper {

    /* renamed from: a */
    private int f4168a;

    /* renamed from: b */
    private int f4169b;

    public NestedScrollingParentHelper(@NonNull ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public void m34616a(@NonNull View view, @NonNull View view2, int i) {
        m34615a(view, view2, i, 0);
    }

    /* renamed from: a */
    public void m34615a(@NonNull View view, @NonNull View view2, int i, int i2) {
        if (i2 == 1) {
            this.f4169b = i;
        } else {
            this.f4168a = i;
        }
    }

    /* renamed from: a */
    public int m34619a() {
        return this.f4168a | this.f4169b;
    }

    /* renamed from: a */
    public void m34618a(@NonNull View view) {
        m34617a(view, 0);
    }

    /* renamed from: a */
    public void m34617a(@NonNull View view, int i) {
        if (i == 1) {
            this.f4169b = 0;
        } else {
            this.f4168a = 0;
        }
    }
}
