package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import java.util.Objects;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: a */
    public final Runnable f860a;

    /* renamed from: b */
    public final Runnable f861b;

    /* renamed from: androidx.core.widget.ContentLoadingProgressBar$a */
    /* loaded from: classes.dex */
    public class RunnableC0118a implements Runnable {
        public RunnableC0118a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(ContentLoadingProgressBar.this);
            Objects.requireNonNull(ContentLoadingProgressBar.this);
            ContentLoadingProgressBar.this.setVisibility(8);
        }
    }

    /* renamed from: androidx.core.widget.ContentLoadingProgressBar$b */
    /* loaded from: classes.dex */
    public class RunnableC0119b implements Runnable {
        public RunnableC0119b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Objects.requireNonNull(ContentLoadingProgressBar.this);
            Objects.requireNonNull(ContentLoadingProgressBar.this);
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            System.currentTimeMillis();
            Objects.requireNonNull(contentLoadingProgressBar);
            ContentLoadingProgressBar.this.setVisibility(0);
        }
    }

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f860a);
        removeCallbacks(this.f861b);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f860a);
        removeCallbacks(this.f861b);
    }

    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f860a = new RunnableC0118a();
        this.f861b = new RunnableC0119b();
    }
}
