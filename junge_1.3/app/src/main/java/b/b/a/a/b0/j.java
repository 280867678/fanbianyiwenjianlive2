package b.b.a.a.b0;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* loaded from: classes.dex */
public class j implements View.OnTouchListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f1999b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f2000c;

    public j(h hVar, AutoCompleteTextView autoCompleteTextView) {
        this.f2000c = hVar;
        this.f1999b = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.f2000c.i()) {
                this.f2000c.i = false;
            }
            h.g(this.f2000c, this.f1999b);
        }
        return false;
    }
}
