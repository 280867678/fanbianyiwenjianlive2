package com.niming.weipa.p274ui.hot_video.widget;

import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.weipa.ui.hot_video.widget.b */
/* loaded from: classes2.dex */
public abstract class OnRecyclerItemClickListener implements RecyclerView.AbstractC0818j {

    /* renamed from: a */
    private GestureDetectorCompat f27963a;

    /* renamed from: b */
    private RecyclerView f27964b;

    /* renamed from: a */
    public abstract void mo7830a();

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
    /* renamed from: a */
    public void mo7828a(boolean z) {
    }

    /* renamed from: b */
    public abstract void mo7827b();

    public OnRecyclerItemClickListener(RecyclerView recyclerView) {
        this.f27964b = recyclerView;
        this.f27963a = new GestureDetectorCompat(recyclerView.getContext(), new C5153a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
    /* renamed from: a */
    public boolean mo7829a(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f27963a.m34713a(motionEvent);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
    /* renamed from: b */
    public void mo7826b(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f27963a.m34713a(motionEvent);
    }

    /* compiled from: OnRecyclerItemClickListener.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.b$a */
    /* loaded from: classes2.dex */
    private class C5153a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        final int f27965a;

        /* renamed from: b */
        final int f27966b;

        private C5153a() {
            this.f27965a = 100;
            this.f27966b = 200;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (motionEvent.getX() - motionEvent2.getX() > 100.0f && Math.abs(f) > 200.0f) {
                Log.i("niming", "===Fling left");
            } else if (motionEvent2.getX() - motionEvent.getX() > 100.0f && Math.abs(f) > 200.0f) {
                Log.i("niming", "===Fling right");
            }
            OnRecyclerItemClickListener.this.mo7827b();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            OnRecyclerItemClickListener.this.mo7830a();
            return true;
        }
    }
}
