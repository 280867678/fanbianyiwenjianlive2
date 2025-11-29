package b.b.a.a.r;

import android.annotation.SuppressLint;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class t extends ImageButton {

    /* renamed from: b  reason: collision with root package name */
    public int f2301b;

    public final void b(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f2301b = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f2301b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f2301b = i;
    }
}
