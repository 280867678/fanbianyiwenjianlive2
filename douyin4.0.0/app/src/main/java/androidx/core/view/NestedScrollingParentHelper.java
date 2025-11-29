package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.x */
/* loaded from: classes.dex */
public class NestedScrollingParentHelper {

    /* renamed from: a */
    private int f5596a;

    /* renamed from: b */
    private int f5597b;

    public NestedScrollingParentHelper(@NonNull ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public void m38320a(@NonNull View view, @NonNull View view2, int i) {
        m38319a(view, view2, i, 0);
    }

    /* renamed from: a */
    public void m38319a(@NonNull View view, @NonNull View view2, int i, int i2) {
        if (i2 == 1) {
            this.f5597b = i;
        } else {
            this.f5596a = i;
        }
    }

    /* renamed from: a */
    public int m38323a() {
        return this.f5596a | this.f5597b;
    }

    /* renamed from: a */
    public void m38322a(@NonNull View view) {
        m38321a(view, 0);
    }

    /* renamed from: a */
    public void m38321a(@NonNull View view, int i) {
        if (i == 1) {
            this.f5597b = 0;
        } else {
            this.f5596a = 0;
        }
    }
}
