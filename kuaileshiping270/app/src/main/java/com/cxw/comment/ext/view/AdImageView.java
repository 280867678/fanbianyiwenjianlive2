package com.cxw.comment.ext.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.exoplayer2.util.C1482i;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class AdImageView extends AppCompatImageView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1907tw.OooO0o0(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Context context = getContext();
        C1907tw.OooO0Oo(context, "context");
        C1482i.OooO00o(context, "http://www.towelive.com/web/index.html");
        return true;
    }
}
