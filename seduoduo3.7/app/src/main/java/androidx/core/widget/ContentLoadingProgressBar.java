package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* renamed from: a */
    public long f3798a;

    /* renamed from: b */
    public boolean f3799b;

    /* renamed from: c */
    public boolean f3800c;

    /* renamed from: d */
    public boolean f3801d;

    /* renamed from: e */
    public final Runnable f3802e;

    /* renamed from: f */
    public final Runnable f3803f;

    public ContentLoadingProgressBar(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m39261a() {
        removeCallbacks(this.f3802e);
        removeCallbacks(this.f3803f);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m39261a();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m39261a();
    }

    public ContentLoadingProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3798a = -1L;
        this.f3799b = false;
        this.f3800c = false;
        this.f3801d = false;
        this.f3802e = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar.1
            @Override // java.lang.Runnable
            public void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
                contentLoadingProgressBar.f3799b = false;
                contentLoadingProgressBar.f3798a = -1L;
                contentLoadingProgressBar.setVisibility(8);
            }
        };
        this.f3803f = new Runnable() { // from class: androidx.core.widget.ContentLoadingProgressBar.2
            @Override // java.lang.Runnable
            public void run() {
                ContentLoadingProgressBar contentLoadingProgressBar = ContentLoadingProgressBar.this;
                contentLoadingProgressBar.f3800c = false;
                if (!contentLoadingProgressBar.f3801d) {
                    contentLoadingProgressBar.f3798a = System.currentTimeMillis();
                    ContentLoadingProgressBar.this.setVisibility(0);
                }
            }
        };
    }
}
