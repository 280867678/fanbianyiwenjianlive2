package com.seven.movie.home.mvp.p080ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m231d2 = {"Lcom/seven/movie/home/mvp/ui/view/DispatchEventRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initialX", "", "initialY", "touchSlop", "", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "initPosition", "", "module_home_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.view.DispatchEventRecyclerView */
/* loaded from: classes12.dex */
public final class DispatchEventRecyclerView extends RecyclerView {
    private HashMap _$_findViewCache;
    private float initialX;
    private float initialY;
    private int touchSlop;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatchEventRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        if (r0 != 3) goto L15;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L5e
            if (r0 == r1) goto L55
            r1 = 2
            if (r0 == r1) goto L15
            r1 = 3
            if (r0 == r1) goto L55
            goto L71
        L15:
            float r0 = r5.getX()
            int r0 = (int) r0
            float r1 = r5.getY()
            int r1 = (int) r1
            float r0 = (float) r0
            float r2 = r4.initialX
            float r2 = r0 - r2
            float r2 = java.lang.Math.abs(r2)
            float r1 = (float) r1
            float r3 = r4.initialY
            float r3 = r1 - r3
            float r3 = java.lang.Math.abs(r3)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L45
            android.view.ViewParent r1 = r4.getParent()
            float r2 = r4.initialX
            float r2 = r2 - r0
            int r0 = (int) r2
            boolean r0 = r4.canScrollHorizontally(r0)
            r1.requestDisallowInterceptTouchEvent(r0)
            goto L71
        L45:
            android.view.ViewParent r0 = r4.getParent()
            float r2 = r4.initialY
            float r2 = r2 - r1
            int r1 = (int) r2
            boolean r1 = r4.canScrollVertically(r1)
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L71
        L55:
            android.view.ViewParent r0 = r4.getParent()
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L71
        L5e:
            float r0 = r5.getX()
            r4.initialX = r0
            float r0 = r5.getY()
            r4.initialY = r0
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
        L71:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.p080ui.view.DispatchEventRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void initPosition() {
        Log.e("initPosition", "recycler initPosition");
    }
}
