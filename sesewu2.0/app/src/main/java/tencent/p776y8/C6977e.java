package tencent.p776y8;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.google.android.material.timepicker.TimePickerView;
import java.util.Objects;

/* compiled from: TimePickerView.java */
/* renamed from: tencent.y8.e */
/* loaded from: classes.dex */
public class C6977e extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ TimePickerView this$0;

    public C6977e(TimePickerView timePickerView) {
        this.this$0 = timePickerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        boolean onDoubleTap = super.onDoubleTap(motionEvent);
        TimePickerView timePickerView = this.this$0;
        int i = TimePickerView.f2592v;
        Objects.requireNonNull(timePickerView);
        return onDoubleTap;
    }
}
