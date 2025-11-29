package com.limit.cache.p343ui.widget;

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
    private AbstractC6104b f22415G;

    /* renamed from: C */
    private boolean f22413C = false;

    /* renamed from: D */
    private int f22414D = 0;

    /* renamed from: H */
    private final Handler f22416H = new Handler(Looper.getMainLooper(), new C6103a());

    /* renamed from: com.limit.cache.ui.widget.ObservableScrollView$a */
    /* loaded from: classes.dex */
    class C6103a implements Handler.Callback {

        /* renamed from: a */
        private int f22417a = Integer.MIN_VALUE;

        C6103a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                int scrollY = ObservableScrollView.this.getScrollY();
                ObservableScrollView observableScrollView = ObservableScrollView.this;
                observableScrollView.m26702X("handleMessage, lastY = " + this.f22417a + ", y = " + scrollY);
                if (ObservableScrollView.this.f22413C || this.f22417a != scrollY) {
                    this.f22417a = scrollY;
                    ObservableScrollView.this.m26703Y();
                } else {
                    this.f22417a = Integer.MIN_VALUE;
                    ObservableScrollView.this.setScrollState(0);
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.limit.cache.ui.widget.ObservableScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC6104b {
        /* renamed from: a */
        void mo21906a(ObservableScrollView observableScrollView, boolean z, int i, int i2, int i3, int i4);

        /* renamed from: b */
        void mo21907b(ObservableScrollView observableScrollView, int i);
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
    private void m26700V(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return;
        }
        m26702X("handleEvent, action = " + motionEvent.getAction());
        this.f22413C = true;
    }

    /* renamed from: W */
    private void m26701W(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            m26702X("handleEvent, action = " + motionEvent.getAction());
            this.f22413C = false;
            m26703Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m26702X(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m26703Y() {
        this.f22416H.removeMessages(1);
        this.f22416H.sendEmptyMessageDelayed(1, 80L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        int i2 = this.f22414D;
        if (i2 != i) {
            m26702X(String.format("---- onScrollStateChanged, state: %d --> %d", Integer.valueOf(i2), Integer.valueOf(i)));
            this.f22414D = i;
            AbstractC6104b abstractC6104b = this.f22415G;
            if (abstractC6104b == null) {
                return;
            }
            abstractC6104b.mo21907b(this, i);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m26700V(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        m26702X(String.format("onScrollChanged, isTouched = %s, l: %d --> %d, t: %d --> %d", Boolean.valueOf(this.f22413C), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i2)));
        if (this.f22413C) {
            setScrollState(1);
        } else {
            setScrollState(2);
            m26703Y();
        }
        AbstractC6104b abstractC6104b = this.f22415G;
        if (abstractC6104b != null) {
            abstractC6104b.mo21906a(this, this.f22413C, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m26701W(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public void setOnScrollListener(AbstractC6104b abstractC6104b) {
        this.f22415G = abstractC6104b;
    }
}
