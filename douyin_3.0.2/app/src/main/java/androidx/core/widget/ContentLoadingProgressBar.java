package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: e */
    private static final int f4197e = 500;

    /* renamed from: f */
    private static final int f4198f = 500;

    /* renamed from: a */
    long f4199a;

    /* renamed from: b */
    boolean f4200b;

    /* renamed from: c */
    boolean f4201c;

    /* renamed from: d */
    boolean f4202d;

    /* renamed from: g */
    private final Runnable f4203g;

    /* renamed from: h */
    private final Runnable f4204h;

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, null);
    }

    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4199a = -1L;
        this.f4200b = false;
        this.f4201c = false;
        this.f4202d = false;
        this.f4203g = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar.1
            @Override // java.lang.Runnable
            public void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
                contentLoadingProgressBar.f4200b = false;
                contentLoadingProgressBar.f4199a = -1L;
                contentLoadingProgressBar.setVisibility(8);
            }
        };
        this.f4204h = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar.2
            @Override // java.lang.Runnable
            public void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
                contentLoadingProgressBar.f4201c = false;
                if (!contentLoadingProgressBar.f4202d) {
                    ContentLoadingProgressBar.this.f4199a = System.currentTimeMillis();
                    ContentLoadingProgressBar.this.setVisibility(0);
                }
            }
        };
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m34606c();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m34606c();
    }

    /* renamed from: c */
    private void m34606c() {
        removeCallbacks(this.f4203g);
        removeCallbacks(this.f4204h);
    }

    /* renamed from: a */
    public synchronized void m34608a() {
        this.f4202d = true;
        removeCallbacks(this.f4204h);
        this.f4201c = false;
        long currentTimeMillis = System.currentTimeMillis() - this.f4199a;
        if (currentTimeMillis < 500 && this.f4199a != -1) {
            if (!this.f4200b) {
                postDelayed(this.f4203g, 500 - currentTimeMillis);
                this.f4200b = true;
            }
        }
        setVisibility(8);
    }

    /* renamed from: b */
    public synchronized void m34607b() {
        this.f4199a = -1L;
        this.f4202d = false;
        removeCallbacks(this.f4203g);
        this.f4200b = false;
        if (!this.f4201c) {
            postDelayed(this.f4204h, 500L);
            this.f4201c = true;
        }
    }
}
