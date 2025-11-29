package tencent.p126db;

import android.view.GestureDetector;
import android.view.MotionEvent;
import tencent.p158eb.LoopPagerAdapter;

/* renamed from: tencent.db.d */
/* loaded from: classes.dex */
public class RollPagerView extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ com.jude.rollviewpager.RollPagerView this$0;

    public RollPagerView(com.jude.rollviewpager.RollPagerView rollPagerView) {
        this.this$0 = rollPagerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        com.jude.rollviewpager.RollPagerView rollPagerView = this.this$0;
        OnItemClickListener bVar = rollPagerView.f2623c;
        if (bVar != null) {
            if (rollPagerView.f2622b instanceof LoopPagerAdapter) {
                bVar.m9088a(rollPagerView.f2621a.getCurrentItem() % ((LoopPagerAdapter) this.this$0.f2622b).m8891g());
            } else {
                bVar.m9088a(rollPagerView.f2621a.getCurrentItem());
            }
        }
        return super.onSingleTapUp(motionEvent);
    }
}
