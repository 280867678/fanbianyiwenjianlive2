package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: a */
    long f2837a;

    /* renamed from: b */
    boolean f2838b;

    /* renamed from: c */
    boolean f2839c;

    /* renamed from: d */
    boolean f2840d;

    /* renamed from: e */
    private final Runnable f2841e;

    /* renamed from: f */
    private final Runnable f2842f;

    /* renamed from: androidx.core.widget.ContentLoadingProgressBar$a */
    /* loaded from: classes.dex */
    class RunnableC0480a implements Runnable {
        RunnableC0480a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            contentLoadingProgressBar.f2838b = false;
            contentLoadingProgressBar.f2837a = -1L;
            contentLoadingProgressBar.setVisibility(8);
        }
    }

    /* renamed from: androidx.core.widget.ContentLoadingProgressBar$b */
    /* loaded from: classes.dex */
    class RunnableC0481b implements Runnable {
        RunnableC0481b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            contentLoadingProgressBar.f2839c = false;
            if (!contentLoadingProgressBar.f2840d) {
                contentLoadingProgressBar.f2837a = System.currentTimeMillis();
                ContentLoadingProgressBar.this.setVisibility(0);
            }
        }
    }

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f2837a = -1L;
        this.f2838b = false;
        this.f2839c = false;
        this.f2840d = false;
        this.f2841e = new RunnableC0480a();
        this.f2842f = new RunnableC0481b();
    }

    /* renamed from: a */
    private void m2590a() {
        removeCallbacks(this.f2841e);
        removeCallbacks(this.f2842f);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2590a();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2590a();
    }
}
