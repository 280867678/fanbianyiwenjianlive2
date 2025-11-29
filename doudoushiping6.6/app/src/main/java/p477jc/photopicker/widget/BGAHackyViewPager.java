package p477jc.photopicker.widget;

import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* renamed from: jc.photopicker.widget.BGAHackyViewPager */
/* loaded from: classes.dex */
public class BGAHackyViewPager extends ViewPager {
    public BGAHackyViewPager(Context context) {
        super(context);
    }

    public BGAHackyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.support.p019v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }
}
