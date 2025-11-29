package com.limit.cache.p342ui.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;

/* renamed from: com.limit.cache.ui.widget.ObservableScrollView */
/* loaded from: classes.dex */
public class ObservableScrollView extends NestedScrollView {

    /* renamed from: G */
    private AbstractC6131b f24567G;

    /* renamed from: C */
    private boolean f24565C = false;

    /* renamed from: D */
    private int f24566D = 0;

    /* renamed from: H */
    private final Handler f24568H = new Handler(Looper.getMainLooper(), new C6130a());

    /* renamed from: com.limit.cache.ui.widget.ObservableScrollView$a */
    /* loaded from: classes.dex */
    class C6130a implements Handler.Callback {

        /* renamed from: a */
        private int f24569a = Integer.MIN_VALUE;

        C6130a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                int scrollY = ObservableScrollView.this.getScrollY();
                ObservableScrollView observableScrollView = ObservableScrollView.this;
                observableScrollView.m5243X("handleMessage, lastY = " + this.f24569a + ", y = " + scrollY);
                if (ObservableScrollView.this.f24565C || this.f24569a != scrollY) {
                    this.f24569a = scrollY;
                    ObservableScrollView.this.m5242Y();
                } else {
                    this.f24569a = Integer.MIN_VALUE;
                    ObservableScrollView.this.setScrollState(0);
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.limit.cache.ui.widget.ObservableScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC6131b {
        /* renamed from: a */
        void m5241a(ObservableScrollView observableScrollView, boolean z, int i, int i2, int i3, int i4);

        /* renamed from: b */
        void m5240b(ObservableScrollView observableScrollView, int i);
    }

    public ObservableScrollView(Context context) {
        super(context);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: V */
    private void m5245V(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return;
        }
        m5243X("handleEvent, action = " + motionEvent.getAction());
        this.f24565C = true;
    }

    /* renamed from: W */
    private void m5244W(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            m5243X("handleEvent, action = " + motionEvent.getAction());
            this.f24565C = false;
            m5242Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m5243X(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m5242Y() {
        this.f24568H.removeMessages(1);
        this.f24568H.sendEmptyMessageDelayed(1, 80L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        int i2 = this.f24566D;
        if (i2 != i) {
            m5243X(String.format("---- onScrollStateChanged, state: %d --> %d", Integer.valueOf(i2), Integer.valueOf(i)));
            this.f24566D = i;
            AbstractC6131b abstractC6131b = this.f24567G;
            if (abstractC6131b == null) {
                return;
            }
            abstractC6131b.m5240b(this, i);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m5245V(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        m5243X(String.format("onScrollChanged, isTouched = %s, l: %d --> %d, t: %d --> %d", Boolean.valueOf(this.f24565C), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i2)));
        if (this.f24565C) {
            setScrollState(1);
        } else {
            setScrollState(2);
            m5242Y();
        }
        AbstractC6131b abstractC6131b = this.f24567G;
        if (abstractC6131b != null) {
            abstractC6131b.m5241a(this, this.f24565C, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m5244W(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public void setOnScrollListener(AbstractC6131b abstractC6131b) {
        this.f24567G = abstractC6131b;
    }
}
