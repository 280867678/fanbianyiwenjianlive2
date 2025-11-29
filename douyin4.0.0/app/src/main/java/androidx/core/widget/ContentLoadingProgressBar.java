package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: e */
    private static final int f5601e = 500;

    /* renamed from: f */
    private static final int f5602f = 500;

    /* renamed from: a */
    long f5603a;

    /* renamed from: b */
    boolean f5604b;

    /* renamed from: c */
    boolean f5605c;

    /* renamed from: d */
    boolean f5606d;

    /* renamed from: g */
    private final Runnable f5607g;

    /* renamed from: h */
    private final Runnable f5608h;

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, null);
    }

    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5603a = -1L;
        this.f5604b = false;
        this.f5605c = false;
        this.f5606d = false;
        this.f5607g = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar.1
            @Override // java.lang.Runnable
            public void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
                contentLoadingProgressBar.f5604b = false;
                contentLoadingProgressBar.f5603a = -1L;
                contentLoadingProgressBar.setVisibility(8);
            }
        };
        this.f5608h = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar.2
            @Override // java.lang.Runnable
            public void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
                contentLoadingProgressBar.f5605c = false;
                if (!contentLoadingProgressBar.f5606d) {
                    ContentLoadingProgressBar.this.f5603a = System.currentTimeMillis();
                    ContentLoadingProgressBar.this.setVisibility(0);
                }
            }
        };
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m38314c();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m38314c();
    }

    /* renamed from: c */
    private void m38314c() {
        removeCallbacks(this.f5607g);
        removeCallbacks(this.f5608h);
    }

    /* renamed from: a */
    public synchronized void m38316a() {
        this.f5606d = true;
        removeCallbacks(this.f5608h);
        this.f5605c = false;
        long currentTimeMillis = System.currentTimeMillis() - this.f5603a;
        if (currentTimeMillis < 500 && this.f5603a != -1) {
            if (!this.f5604b) {
                postDelayed(this.f5607g, 500 - currentTimeMillis);
                this.f5604b = true;
            }
        }
        setVisibility(8);
    }

    /* renamed from: b */
    public synchronized void m38315b() {
        this.f5603a = -1L;
        this.f5606d = false;
        removeCallbacks(this.f5607g);
        this.f5604b = false;
        if (!this.f5605c) {
            postDelayed(this.f5608h, 500L);
            this.f5605c = true;
        }
    }
}
