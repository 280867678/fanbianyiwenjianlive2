package a.b.i.i;

import android.support.design.internal.b;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: InterpolateOnScrollPositionChangeHelper.java */
@b("The shapes API is currently experimental and subject to change")
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private View f155a;

    /* renamed from: b  reason: collision with root package name */
    private e f156b;

    /* renamed from: c  reason: collision with root package name */
    private ScrollView f157c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f158d = new int[2];

    /* renamed from: e  reason: collision with root package name */
    private final int[] f159e = new int[2];

    /* renamed from: f  reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f160f = new a();

    /* compiled from: InterpolateOnScrollPositionChangeHelper.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnScrollChangedListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            d.this.a();
        }
    }

    public d(View view, e eVar, ScrollView scrollView) {
        this.f155a = view;
        this.f156b = eVar;
        this.f157c = scrollView;
    }

    public void a(e eVar) {
        this.f156b = eVar;
    }

    public void b(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f160f);
    }

    public void a(ScrollView scrollView) {
        this.f157c = scrollView;
    }

    public void a(ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f160f);
    }

    public void a() {
        ScrollView scrollView = this.f157c;
        if (scrollView != null) {
            if (scrollView.getChildCount() != 0) {
                this.f157c.getLocationInWindow(this.f158d);
                this.f157c.getChildAt(0).getLocationInWindow(this.f159e);
                int top = (this.f155a.getTop() - this.f158d[1]) + this.f159e[1];
                int height = this.f155a.getHeight();
                int height2 = this.f157c.getHeight();
                if (top < 0) {
                    this.f156b.a(Math.max((float) CropImageView.DEFAULT_ASPECT_RATIO, Math.min(1.0f, (top / height) + 1.0f)));
                    this.f155a.invalidate();
                    return;
                }
                int i2 = top + height;
                if (i2 > height2) {
                    this.f156b.a(Math.max((float) CropImageView.DEFAULT_ASPECT_RATIO, Math.min(1.0f, 1.0f - ((i2 - height2) / height))));
                    this.f155a.invalidate();
                } else if (this.f156b.a() != 1.0f) {
                    this.f156b.a(1.0f);
                    this.f155a.invalidate();
                }
            } else {
                throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
            }
        }
    }
}
