package com.cxw.comment.ext.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import com.cxw.comment.R$drawable;
import com.google.android.exoplayer2.util.C1401fo;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2058y0;

/* loaded from: classes3.dex */
public final class PlayStatusImageView extends AppCompatImageView {
    public int OooO0Oo = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatusImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1907tw.OooO0o0(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C1907tw.OooO0o0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int i = this.OooO0Oo;
        if (i == 1) {
            this.OooO0Oo = 2;
            setImageResource(R$drawable.ic_player_repeat_one);
        } else if (i == 2) {
            this.OooO0Oo = 3;
            setImageResource(R$drawable.ic_player_circle);
        } else if (i == 3) {
            this.OooO0Oo = 1;
            setImageResource(R$drawable.ic_player_random);
        }
        C2058y0 y0Var = C2058y0.OooO00o;
        C1401fo.OooO0O0("currentStatus", Integer.class).OooO00o(Integer.valueOf(this.OooO0Oo));
        return super.onTouchEvent(motionEvent);
    }
}
