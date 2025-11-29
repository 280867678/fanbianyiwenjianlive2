package com.cxw.comment.ext.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1401fo;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2058y0;

@SuppressLint({"SetTextI18n"})
/* loaded from: classes3.dex */
public final class SpeedText extends AppCompatTextView {
    public float OooO0Oo = 1.0f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeedText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1907tw.OooO0o0(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C1907tw.OooO0o0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        float f = this.OooO0Oo;
        if (f == 1.0f) {
            this.OooO0Oo = 1.25f;
            setText("1.25X");
        } else if (f == 1.25f) {
            this.OooO0Oo = 1.5f;
            setText("1.5X");
        } else if (f == 1.5f) {
            this.OooO0Oo = 1.75f;
            setText("1.75X");
        } else if (f == 1.75f) {
            this.OooO0Oo = 2.0f;
            setText("2X");
        } else if (f == 2.0f) {
            this.OooO0Oo = 0.5f;
            setText("0.5X");
        } else if (f == 0.5f) {
            this.OooO0Oo = 1.0f;
            setText("1.0X");
        }
        C2058y0 y0Var = C2058y0.OooO00o;
        C1401fo.OooO0O0("currentSpeed", Float.class).OooO00o(Float.valueOf(this.OooO0Oo));
        return super.onTouchEvent(motionEvent);
    }
}
