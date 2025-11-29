package b.b.a.a.b0;

import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public class k implements AutoCompleteTextView.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f2001a;

    public k(h hVar) {
        this.f2001a = hVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public void onDismiss() {
        h hVar = this.f2001a;
        hVar.i = true;
        hVar.k = System.currentTimeMillis();
        h.f(this.f2001a, false);
    }
}
