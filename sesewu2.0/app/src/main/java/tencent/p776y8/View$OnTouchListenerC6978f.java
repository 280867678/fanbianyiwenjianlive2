package tencent.p776y8;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import com.google.android.material.timepicker.TimePickerView;

/* compiled from: TimePickerView.java */
/* renamed from: tencent.y8.f */
/* loaded from: classes.dex */
public class View$OnTouchListenerC6978f implements View.OnTouchListener {

    /* renamed from: a */
    public final /* synthetic */ GestureDetector f26425a;

    public View$OnTouchListenerC6978f(TimePickerView timePickerView, GestureDetector gestureDetector) {
        this.f26425a = gestureDetector;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (((Checkable) view).isChecked()) {
            return this.f26425a.onTouchEvent(motionEvent);
        }
        return false;
    }
}
