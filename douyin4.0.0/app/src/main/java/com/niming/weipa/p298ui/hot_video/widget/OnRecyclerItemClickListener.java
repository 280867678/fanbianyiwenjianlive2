package com.niming.weipa.p298ui.hot_video.widget;

import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.weipa.ui.hot_video.widget.b */
/* loaded from: classes2.dex */
public abstract class OnRecyclerItemClickListener implements RecyclerView.AbstractC0945i {

    /* renamed from: a */
    private GestureDetectorCompat f30974a;

    /* renamed from: b */
    private RecyclerView f30975b;

    /* renamed from: a */
    public abstract void mo8833a();

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
    /* renamed from: a */
    public void mo8831a(boolean z) {
    }

    /* renamed from: b */
    public abstract void mo8830b();

    public OnRecyclerItemClickListener(RecyclerView recyclerView) {
        this.f30975b = recyclerView;
        this.f30974a = new GestureDetectorCompat(recyclerView.getContext(), new C5912a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
    /* renamed from: a */
    public boolean mo8832a(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f30974a.m38417a(motionEvent);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0945i
    /* renamed from: b */
    public void mo8829b(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f30974a.m38417a(motionEvent);
    }

    /* compiled from: OnRecyclerItemClickListener.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.b$a */
    /* loaded from: classes2.dex */
    private class C5912a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        final int f30976a;

        /* renamed from: b */
        final int f30977b;

        private C5912a() {
            this.f30976a = 100;
            this.f30977b = 200;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (motionEvent.getX() - motionEvent2.getX() > 100.0f && Math.abs(f) > 200.0f) {
                Log.i("niming", "===Fling left");
            } else if (motionEvent2.getX() - motionEvent.getX() > 100.0f && Math.abs(f) > 200.0f) {
                Log.i("niming", "===Fling right");
            }
            OnRecyclerItemClickListener.this.mo8830b();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            OnRecyclerItemClickListener.this.mo8833a();
            return true;
        }
    }
}
