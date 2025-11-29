package com.limit.cache.p348ui.widget;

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
    private AbstractC6472b f25313G;

    /* renamed from: C */
    private boolean f25311C = false;

    /* renamed from: D */
    private int f25312D = 0;

    /* renamed from: H */
    private final Handler f25314H = new Handler(Looper.getMainLooper(), new C6471a());

    /* renamed from: com.limit.cache.ui.widget.ObservableScrollView$a */
    /* loaded from: classes.dex */
    class C6471a implements Handler.Callback {

        /* renamed from: a */
        private int f25315a = Integer.MIN_VALUE;

        C6471a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                int scrollY = ObservableScrollView.this.getScrollY();
                ObservableScrollView observableScrollView = ObservableScrollView.this;
                observableScrollView.m5373X("handleMessage, lastY = " + this.f25315a + ", y = " + scrollY);
                if (ObservableScrollView.this.f25311C || this.f25315a != scrollY) {
                    this.f25315a = scrollY;
                    ObservableScrollView.this.m5372Y();
                } else {
                    this.f25315a = Integer.MIN_VALUE;
                    ObservableScrollView.this.setScrollState(0);
                }
                return true;
            }
            return false;
        }
    }

    /* renamed from: com.limit.cache.ui.widget.ObservableScrollView$b */
    /* loaded from: classes.dex */
    public interface AbstractC6472b {
        /* renamed from: a */
        void m5371a(ObservableScrollView observableScrollView, boolean z, int i, int i2, int i3, int i4);

        /* renamed from: b */
        void m5370b(ObservableScrollView observableScrollView, int i);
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
    private void m5375V(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return;
        }
        m5373X("handleEvent, action = " + motionEvent.getAction());
        this.f25311C = true;
    }

    /* renamed from: W */
    private void m5374W(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            m5373X("handleEvent, action = " + motionEvent.getAction());
            this.f25311C = false;
            m5372Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m5373X(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m5372Y() {
        this.f25314H.removeMessages(1);
        this.f25314H.sendEmptyMessageDelayed(1, 80L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        int i2 = this.f25312D;
        if (i2 != i) {
            m5373X(String.format("---- onScrollStateChanged, state: %d --> %d", Integer.valueOf(i2), Integer.valueOf(i)));
            this.f25312D = i;
            AbstractC6472b abstractC6472b = this.f25313G;
            if (abstractC6472b == null) {
                return;
            }
            abstractC6472b.m5370b(this, i);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m5375V(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        m5373X(String.format("onScrollChanged, isTouched = %s, l: %d --> %d, t: %d --> %d", Boolean.valueOf(this.f25311C), Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i2)));
        if (this.f25311C) {
            setScrollState(1);
        } else {
            setScrollState(2);
            m5372Y();
        }
        AbstractC6472b abstractC6472b = this.f25313G;
        if (abstractC6472b != null) {
            abstractC6472b.m5371a(this, this.f25311C, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m5374W(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public void setOnScrollListener(AbstractC6472b abstractC6472b) {
        this.f25313G = abstractC6472b;
    }
}
