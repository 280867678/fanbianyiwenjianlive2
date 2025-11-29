package me.imid.swipebacklayout.lib;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import me.imid.swipebacklayout.lib.ViewDragHelper;
import me.imid.swipebacklayout.lib.app.SwipeBackListenerActivityAdapter;

/* loaded from: classes.dex */
public class SwipeBackLayout extends FrameLayout {

    /* renamed from: a */
    public static final int[] f40989a = {1, 2, 8, 11};

    /* renamed from: b */
    public int f40990b;

    /* renamed from: c */
    public float f40991c;

    /* renamed from: d */
    public Activity f40992d;

    /* renamed from: e */
    public boolean f40993e;

    /* renamed from: f */
    public View f40994f;

    /* renamed from: g */
    public ViewDragHelper f40995g;

    /* renamed from: h */
    public float f40996h;

    /* renamed from: i */
    public int f40997i;

    /* renamed from: j */
    public int f40998j;

    /* renamed from: k */
    public List<SwipeListener> f40999k;

    /* renamed from: l */
    public Drawable f41000l;

    /* renamed from: m */
    public Drawable f41001m;

    /* renamed from: n */
    public Drawable f41002n;

    /* renamed from: o */
    public float f41003o;

    /* renamed from: p */
    public int f41004p;

    /* renamed from: q */
    public boolean f41005q;
    @NonNull

    /* renamed from: r */
    public Rect f41006r;

    /* renamed from: s */
    public int f41007s;

    /* loaded from: classes.dex */
    public interface SwipeListener {
        /* renamed from: a */
        void mo3550a(int i);

        /* renamed from: a */
        void mo3549a(int i, float f);

        /* renamed from: b */
        void mo3548b();
    }

    /* loaded from: classes.dex */
    public interface SwipeListenerEx extends SwipeListener {
        /* renamed from: a */
        void mo3551a();
    }

    /* loaded from: classes.dex */
    private class ViewDragCallback extends ViewDragHelper.Callback {

        /* renamed from: a */
        public boolean f41008a;

        public ViewDragCallback() {
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo3566a(View view) {
            return SwipeBackLayout.this.f40990b & 3;
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: b */
        public boolean mo3558b(View view, int i) {
            boolean z;
            boolean e = SwipeBackLayout.this.f40995g.m3571e(SwipeBackLayout.this.f40990b, i);
            boolean z2 = true;
            if (e) {
                if (SwipeBackLayout.this.f40995g.m3571e(1, i)) {
                    SwipeBackLayout.this.f41007s = 1;
                } else if (SwipeBackLayout.this.f40995g.m3571e(2, i)) {
                    SwipeBackLayout.this.f41007s = 2;
                } else if (SwipeBackLayout.this.f40995g.m3571e(8, i)) {
                    SwipeBackLayout.this.f41007s = 8;
                }
                if (SwipeBackLayout.this.f40999k != null && !SwipeBackLayout.this.f40999k.isEmpty()) {
                    for (SwipeListener swipeListener : SwipeBackLayout.this.f40999k) {
                        swipeListener.mo3550a(SwipeBackLayout.this.f41007s);
                    }
                }
                this.f41008a = true;
            }
            if (SwipeBackLayout.this.f40990b == 1 || SwipeBackLayout.this.f40990b == 2) {
                z = SwipeBackLayout.this.f40995g.m3600a(2, i);
            } else if (SwipeBackLayout.this.f40990b == 8) {
                z = SwipeBackLayout.this.f40995g.m3600a(1, i);
            } else {
                if (SwipeBackLayout.this.f40990b != 11) {
                    z2 = false;
                }
                return e & z2;
            }
            z2 = true ^ z;
            return e & z2;
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: c */
        public void mo3556c(int i) {
            super.mo3556c(i);
            if (!(SwipeBackLayout.this.f40999k == null || SwipeBackLayout.this.f40999k.isEmpty())) {
                for (SwipeListener swipeListener : SwipeBackLayout.this.f40999k) {
                    swipeListener.mo3549a(i, SwipeBackLayout.this.f40996h);
                }
            }
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo3562a(View view, int i, int i2, int i3, int i4) {
            super.mo3562a(view, i, i2, i3, i4);
            if ((SwipeBackLayout.this.f41007s & 1) != 0) {
                SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
                swipeBackLayout.f40996h = Math.abs(i / (swipeBackLayout.f40994f.getWidth() + SwipeBackLayout.this.f41000l.getIntrinsicWidth()));
            } else if ((SwipeBackLayout.this.f41007s & 2) != 0) {
                SwipeBackLayout swipeBackLayout2 = SwipeBackLayout.this;
                swipeBackLayout2.f40996h = Math.abs(i / (swipeBackLayout2.f40994f.getWidth() + SwipeBackLayout.this.f41001m.getIntrinsicWidth()));
            } else if ((SwipeBackLayout.this.f41007s & 8) != 0) {
                SwipeBackLayout swipeBackLayout3 = SwipeBackLayout.this;
                swipeBackLayout3.f40996h = Math.abs(i2 / (swipeBackLayout3.f40994f.getHeight() + SwipeBackLayout.this.f41002n.getIntrinsicHeight()));
            }
            SwipeBackLayout.this.f40997i = i;
            SwipeBackLayout.this.f40998j = i2;
            SwipeBackLayout.this.invalidate();
            if (SwipeBackLayout.this.f40996h < SwipeBackLayout.this.f40991c && !this.f41008a) {
                this.f41008a = true;
            }
            if (SwipeBackLayout.this.f40999k != null && !SwipeBackLayout.this.f40999k.isEmpty()) {
                for (SwipeListener swipeListener : SwipeBackLayout.this.f40999k) {
                    swipeListener.mo3549a(SwipeBackLayout.this.f40995g.m3580c(), SwipeBackLayout.this.f40996h);
                }
            }
            if (SwipeBackLayout.this.f40999k != null && !SwipeBackLayout.this.f40999k.isEmpty() && SwipeBackLayout.this.f40995g.m3580c() == 1 && SwipeBackLayout.this.f40996h >= SwipeBackLayout.this.f40991c && this.f41008a) {
                this.f41008a = false;
                for (SwipeListener swipeListener2 : SwipeBackLayout.this.f40999k) {
                    swipeListener2.mo3548b();
                }
            }
            if (!(SwipeBackLayout.this.f40996h < 1.0f || SwipeBackLayout.this.f40999k == null || SwipeBackLayout.this.f40999k.isEmpty())) {
                for (SwipeListener swipeListener3 : SwipeBackLayout.this.f40999k) {
                    if (swipeListener3 instanceof SwipeListenerEx) {
                        ((SwipeListenerEx) swipeListener3).mo3551a();
                    }
                }
            }
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: b */
        public int mo3559b(View view) {
            return SwipeBackLayout.this.f40990b & 8;
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: b */
        public int mo3557b(@NonNull View view, int i, int i2) {
            if ((SwipeBackLayout.this.f41007s & 8) != 0) {
                return Math.min(0, Math.max(i, -view.getHeight()));
            }
            return 0;
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo3565a(@NonNull View view, float f, float f2) {
            int i;
            int width = view.getWidth();
            int height = view.getHeight();
            int i2 = 0;
            if ((SwipeBackLayout.this.f41007s & 1) != 0) {
                int i3 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i2 = (i3 > 0 || (i3 == 0 && SwipeBackLayout.this.f40996h > SwipeBackLayout.this.f40991c)) ? width + SwipeBackLayout.this.f41000l.getIntrinsicWidth() + 10 : 0;
            } else if ((SwipeBackLayout.this.f41007s & 2) != 0) {
                i2 = (f < 0.0f || (f == 0.0f && SwipeBackLayout.this.f40996h > SwipeBackLayout.this.f40991c)) ? -(width + SwipeBackLayout.this.f41000l.getIntrinsicWidth() + 10) : 0;
            } else if ((SwipeBackLayout.this.f41007s & 8) != 0 && (f2 < 0.0f || (f2 == 0.0f && SwipeBackLayout.this.f40996h > SwipeBackLayout.this.f40991c))) {
                i = -(height + SwipeBackLayout.this.f41002n.getIntrinsicHeight() + 10);
                SwipeBackLayout.this.f40995g.m3569f(i2, i);
                SwipeBackLayout.this.invalidate();
            }
            i = 0;
            SwipeBackLayout.this.f40995g.m3569f(i2, i);
            SwipeBackLayout.this.invalidate();
        }

        @Override // me.imid.swipebacklayout.lib.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo3563a(@NonNull View view, int i, int i2) {
            if ((SwipeBackLayout.this.f41007s & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i, 0));
            }
            if ((SwipeBackLayout.this.f41007s & 2) != 0) {
                return Math.min(0, Math.max(i, -view.getWidth()));
            }
            return 0;
        }
    }

    public SwipeBackLayout(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f41003o = 1.0f - this.f40996h;
        if (this.f40995g.m3591a(true)) {
            ViewCompat.m39662O(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@NonNull Canvas canvas, @NonNull View view, long j) {
        boolean z = view == this.f40994f;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f41003o > 0.0f && z && this.f40995g.m3580c() != 0) {
            m3622b(canvas, view);
            m3628a(canvas, view);
        }
        return drawChild;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        if (!this.f40993e) {
            return false;
        }
        try {
            return this.f40995g.m3576c(motionEvent);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f41005q = true;
        View view = this.f40994f;
        if (view != null) {
            int i5 = this.f40997i;
            view.layout(i5, this.f40998j, view.getMeasuredWidth() + i5, this.f40998j + this.f40994f.getMeasuredHeight());
        }
        this.f41005q = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (!this.f40993e) {
            return false;
        }
        this.f40995g.m3597a(motionEvent);
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f41005q) {
            super.requestLayout();
        }
    }

    public void setContentView(View view) {
        this.f40994f = view;
    }

    public void setEdgeSize(int i) {
        this.f40995g.m3572e(i);
    }

    public void setEdgeTrackingEnabled(int i) {
        this.f40990b = i;
        this.f40995g.m3570f(this.f40990b);
    }

    public void setEnableGesture(boolean z) {
        this.f40993e = z;
    }

    public void setScrimColor(int i) {
        this.f41004p = i;
        invalidate();
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f40991c = f;
    }

    @Deprecated
    public void setSwipeListener(SwipeListener swipeListener) {
        m3626a(swipeListener);
    }

    public SwipeBackLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5189R.attr.SwipeBackLayoutStyle);
    }

    public SwipeBackLayout(@NonNull Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.f40991c = 0.3f;
        this.f40993e = true;
        this.f41004p = -1728053248;
        this.f41006r = new Rect();
        this.f40995g = ViewDragHelper.m3592a(this, new ViewDragCallback());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5189R.styleable.SwipeBackLayout, i, C5189R.C5196style.SwipeBackLayout);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C5189R.styleable.SwipeBackLayout_edge_size, -1);
        if (dimensionPixelSize > 0) {
            setEdgeSize(dimensionPixelSize);
        }
        setEdgeTrackingEnabled(f40989a[obtainStyledAttributes.getInt(C5189R.styleable.SwipeBackLayout_edge_flag, 0)]);
        int resourceId = obtainStyledAttributes.getResourceId(C5189R.styleable.SwipeBackLayout_shadow_left, C5189R.C5192drawable.shadow_left);
        int resourceId2 = obtainStyledAttributes.getResourceId(C5189R.styleable.SwipeBackLayout_shadow_right, C5189R.C5192drawable.shadow_right);
        int resourceId3 = obtainStyledAttributes.getResourceId(C5189R.styleable.SwipeBackLayout_shadow_bottom, C5189R.C5192drawable.shadow_bottom);
        m3630a(resourceId, 1);
        m3630a(resourceId2, 2);
        m3630a(resourceId3, 8);
        obtainStyledAttributes.recycle();
        float f = getResources().getDisplayMetrics().density * 400.0f;
        this.f40995g.m3579c(f);
        this.f40995g.m3589b(f * 2.0f);
    }

    /* renamed from: b */
    public final void m3622b(@NonNull Canvas canvas, @NonNull View view) {
        Rect rect = this.f41006r;
        view.getHitRect(rect);
        if ((this.f40990b & 1) != 0) {
            Drawable drawable = this.f41000l;
            drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            this.f41000l.setAlpha((int) (this.f41003o * 255.0f));
            this.f41000l.draw(canvas);
        }
        if ((this.f40990b & 2) != 0) {
            Drawable drawable2 = this.f41001m;
            int i = rect.right;
            drawable2.setBounds(i, rect.top, drawable2.getIntrinsicWidth() + i, rect.bottom);
            this.f41001m.setAlpha((int) (this.f41003o * 255.0f));
            this.f41001m.draw(canvas);
        }
        if ((this.f40990b & 8) != 0) {
            Drawable drawable3 = this.f41002n;
            int i2 = rect.left;
            int i3 = rect.bottom;
            drawable3.setBounds(i2, i3, rect.right, drawable3.getIntrinsicHeight() + i3);
            this.f41002n.setAlpha((int) (this.f41003o * 255.0f));
            this.f41002n.draw(canvas);
        }
    }

    /* renamed from: a */
    public void m3626a(SwipeListener swipeListener) {
        if (this.f40999k == null) {
            this.f40999k = new ArrayList();
        }
        this.f40999k.add(swipeListener);
    }

    /* renamed from: a */
    public void m3627a(Drawable drawable, int i) {
        if ((i & 1) != 0) {
            this.f41000l = drawable;
        } else if ((i & 2) != 0) {
            this.f41001m = drawable;
        } else if ((i & 8) != 0) {
            this.f41002n = drawable;
        }
        invalidate();
    }

    /* renamed from: a */
    public void m3630a(int i, int i2) {
        m3627a(getResources().getDrawable(i), i2);
    }

    /* renamed from: a */
    public void m3631a() {
        int i;
        int width = this.f40994f.getWidth();
        int height = this.f40994f.getHeight();
        int i2 = this.f40990b;
        int i3 = 0;
        if ((i2 & 1) != 0) {
            i = width + this.f41000l.getIntrinsicWidth() + 10;
            this.f41007s = 1;
        } else if ((i2 & 2) != 0) {
            i = ((-width) - this.f41001m.getIntrinsicWidth()) - 10;
            this.f41007s = 2;
        } else {
            if ((i2 & 8) != 0) {
                i3 = ((-height) - this.f41002n.getIntrinsicHeight()) - 10;
                this.f41007s = 8;
            }
            i = 0;
        }
        this.f40995g.m3581b(this.f40994f, i, i3);
        invalidate();
    }

    /* renamed from: a */
    public final void m3628a(@NonNull Canvas canvas, @NonNull View view) {
        int i = this.f41004p;
        int i2 = (i & 16777215) | (((int) ((((-16777216) & i) >>> 24) * this.f41003o)) << 24);
        int i3 = this.f41007s;
        if ((i3 & 1) != 0) {
            canvas.clipRect(0, 0, view.getLeft(), getHeight());
        } else if ((i3 & 2) != 0) {
            canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
        } else if ((i3 & 8) != 0) {
            canvas.clipRect(view.getLeft(), view.getBottom(), getRight(), getHeight());
        }
        canvas.drawColor(i2);
    }

    /* renamed from: a */
    public void m3629a(@NonNull Activity activity) {
        this.f40992d = activity;
        TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{16842836});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup2.setBackgroundResource(resourceId);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2);
        setContentView(viewGroup2);
        m3626a(new SwipeBackListenerActivityAdapter(activity));
        viewGroup.addView(this);
    }
}
