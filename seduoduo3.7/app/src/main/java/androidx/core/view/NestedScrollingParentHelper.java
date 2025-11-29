package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class NestedScrollingParentHelper {

    /* renamed from: a */
    public int f3594a;

    /* renamed from: b */
    public int f3595b;

    public NestedScrollingParentHelper(@NonNull ViewGroup viewGroup) {
    }

    /* renamed from: a */
    public void m39684a(@NonNull View view, @NonNull View view2, int i) {
        m39683a(view, view2, i, 0);
    }

    /* renamed from: a */
    public void m39683a(@NonNull View view, @NonNull View view2, int i, int i2) {
        if (i2 == 1) {
            this.f3595b = i;
        } else {
            this.f3594a = i;
        }
    }

    /* renamed from: a */
    public int m39687a() {
        return this.f3594a | this.f3595b;
    }

    /* renamed from: a */
    public void m39686a(@NonNull View view) {
        m39685a(view, 0);
    }

    /* renamed from: a */
    public void m39685a(@NonNull View view, int i) {
        if (i == 1) {
            this.f3595b = 0;
        } else {
            this.f3594a = 0;
        }
    }
}
