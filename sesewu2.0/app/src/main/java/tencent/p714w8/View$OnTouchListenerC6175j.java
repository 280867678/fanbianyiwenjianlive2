package tencent.p714w8;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* compiled from: DropdownMenuEndIconDelegate.java */
/* renamed from: tencent.w8.j */
/* loaded from: classes.dex */
public class View$OnTouchListenerC6175j implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ AutoCompleteTextView f23630a;
    public final /* synthetic */ DropdownMenuEndIconDelegate this$0;

    public View$OnTouchListenerC6175j(DropdownMenuEndIconDelegate hVar, AutoCompleteTextView autoCompleteTextView) {
        this.this$0 = hVar;
        this.f23630a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.this$0.m1821j()) {
                this.this$0.f23620i = false;
            }
            DropdownMenuEndIconDelegate.m1823h(this.this$0, this.f23630a);
        }
        return false;
    }
}
