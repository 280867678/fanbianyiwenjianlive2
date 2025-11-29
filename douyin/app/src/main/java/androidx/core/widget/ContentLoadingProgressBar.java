package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    private static final int u0 = 500;
    private static final int v0 = 500;
    long o0;
    boolean p0;
    boolean q0;
    boolean r0;
    private final Runnable s0;
    private final Runnable t0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            contentLoadingProgressBar.p0 = false;
            contentLoadingProgressBar.o0 = -1L;
            contentLoadingProgressBar.setVisibility(8);
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
            contentLoadingProgressBar.q0 = false;
            if (!contentLoadingProgressBar.r0) {
                contentLoadingProgressBar.o0 = System.currentTimeMillis();
                ContentLoadingProgressBar.this.setVisibility(0);
            }
        }
    }

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, null);
    }

    private void c() {
        removeCallbacks(this.s0);
        removeCallbacks(this.t0);
    }

    public synchronized void a() {
        this.r0 = true;
        removeCallbacks(this.t0);
        this.q0 = false;
        long currentTimeMillis = System.currentTimeMillis() - this.o0;
        if (currentTimeMillis < 500 && this.o0 != -1) {
            if (!this.p0) {
                postDelayed(this.s0, 500 - currentTimeMillis);
                this.p0 = true;
            }
        }
        setVisibility(8);
    }

    public synchronized void b() {
        this.o0 = -1L;
        this.r0 = false;
        removeCallbacks(this.s0);
        this.p0 = false;
        if (!this.q0) {
            postDelayed(this.t0, 500L);
            this.q0 = true;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.o0 = -1L;
        this.p0 = false;
        this.q0 = false;
        this.r0 = false;
        this.s0 = new a();
        this.t0 = new b();
    }
}
