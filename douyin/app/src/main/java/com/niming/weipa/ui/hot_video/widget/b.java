package com.niming.weipa.ui.hot_video.widget;

import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.view.g;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OnRecyclerItemClickListener.java */
/* loaded from: classes2.dex */
public abstract class b implements RecyclerView.p {

    /* renamed from: a  reason: collision with root package name */
    private g f8889a;

    /* renamed from: b  reason: collision with root package name */
    private RecyclerView f8890b;

    /* compiled from: OnRecyclerItemClickListener.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private class C0323b extends GestureDetector.SimpleOnGestureListener {
        final int o0;
        final int p0;

        private C0323b() {
            this.o0 = 100;
            this.p0 = 200;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (motionEvent.getX() - motionEvent2.getX() > 100.0f && Math.abs(f) > 200.0f) {
                Log.i("niming", "===Fling left");
            } else if (motionEvent2.getX() - motionEvent.getX() > 100.0f && Math.abs(f) > 200.0f) {
                Log.i("niming", "===Fling right");
            }
            b.this.a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            b.this.b();
            return true;
        }
    }

    public b(RecyclerView recyclerView) {
        this.f8890b = recyclerView;
        this.f8889a = new g(recyclerView.getContext(), new C0323b());
    }

    public abstract void a();

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f8889a.a(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a(boolean z) {
    }

    public abstract void b();

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f8889a.a(motionEvent);
        return false;
    }
}
