package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* compiled from: NestedScrollingParentHelper.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private int f1207a;

    /* renamed from: b  reason: collision with root package name */
    private int f1208b;

    public x(@NonNull ViewGroup viewGroup) {
    }

    public void a(@NonNull View view, @NonNull View view2, int i) {
        a(view, view2, i, 0);
    }

    public void a(@NonNull View view, @NonNull View view2, int i, int i2) {
        if (i2 == 1) {
            this.f1208b = i;
        } else {
            this.f1207a = i;
        }
    }

    public int a() {
        return this.f1207a | this.f1208b;
    }

    public void a(@NonNull View view) {
        a(view, 0);
    }

    public void a(@NonNull View view, int i) {
        if (i == 1) {
            this.f1208b = 0;
        } else {
            this.f1207a = 0;
        }
    }
}
