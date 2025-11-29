package a.l.a;

import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public class d extends f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Fragment f1009a;

    public d(Fragment fragment) {
        this.f1009a = fragment;
    }

    @Override // a.l.a.f
    public View b(int i) {
        View view = this.f1009a.F;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + this + " does not have a view");
    }

    @Override // a.l.a.f
    public boolean e() {
        return this.f1009a.F != null;
    }
}
