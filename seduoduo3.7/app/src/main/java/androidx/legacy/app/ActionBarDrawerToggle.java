package androidx.legacy.app;

import android.app.ActionBar;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

@Deprecated
/* loaded from: classes.dex */
public class ActionBarDrawerToggle implements DrawerLayout.DrawerListener {

    /* renamed from: a */
    public static final int[] f4571a = {16843531};

    /* renamed from: b */
    public final Activity f4572b;

    /* renamed from: c */
    public final Delegate f4573c;

    /* renamed from: d */
    public boolean f4574d;

    /* renamed from: e */
    public SlideDrawable f4575e;

    /* renamed from: f */
    public final int f4576f;

    /* renamed from: g */
    public final int f4577g;

    /* renamed from: h */
    public SetIndicatorInfo f4578h;

    @Deprecated
    /* loaded from: classes.dex */
    public interface Delegate {
        /* renamed from: a */
        void m38271a(@StringRes int i);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface DelegateProvider {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SetIndicatorInfo {

        /* renamed from: a */
        public Method f4579a;

        /* renamed from: b */
        public Method f4580b;

        /* renamed from: c */
        public ImageView f4581c;

        public SetIndicatorInfo(Activity activity) {
            try {
                this.f4579a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f4580b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View findViewById = activity.findViewById(16908332);
                if (findViewById != null) {
                    ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                    if (viewGroup.getChildCount() == 2) {
                        View childAt = viewGroup.getChildAt(0);
                        View childAt2 = childAt.getId() != 16908332 ? childAt : viewGroup.getChildAt(1);
                        if (childAt2 instanceof ImageView) {
                            this.f4581c = (ImageView) childAt2;
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: a */
    public void mo38276a(int i) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: a */
    public void mo38274a(View view, float f) {
        float f2;
        float a = this.f4575e.m38270a();
        if (f > 0.5f) {
            f2 = Math.max(a, Math.max(0.0f, f - 0.5f) * 2.0f);
        } else {
            f2 = Math.min(a, f * 2.0f);
        }
        this.f4575e.m38269a(f2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: b */
    public void mo38272b(View view) {
        this.f4575e.m38269a(0.0f);
        if (this.f4574d) {
            m38273b(this.f4576f);
        }
    }

    /* loaded from: classes.dex */
    private class SlideDrawable extends InsetDrawable implements Drawable.Callback {

        /* renamed from: a */
        public final boolean f4582a;

        /* renamed from: b */
        public final Rect f4583b;

        /* renamed from: c */
        public float f4584c;

        /* renamed from: d */
        public float f4585d;
        public final /* synthetic */ ActionBarDrawerToggle this$0;

        /* renamed from: a */
        public void m38269a(float f) {
            this.f4584c = f;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            copyBounds(this.f4583b);
            canvas.save();
            int i = 1;
            boolean z = ViewCompat.m39591r(this.this$0.f4572b.getWindow().getDecorView()) == 1;
            if (z) {
                i = -1;
            }
            float width = this.f4583b.width();
            canvas.translate((-this.f4585d) * width * this.f4584c * i, 0.0f);
            if (z && !this.f4582a) {
                canvas.translate(width, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }

        /* renamed from: a */
        public float m38270a() {
            return this.f4584c;
        }
    }

    /* renamed from: b */
    public final void m38273b(int i) {
        Delegate delegate = this.f4573c;
        if (delegate != null) {
            delegate.m38271a(i);
        } else if (Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar = this.f4572b.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        } else {
            if (this.f4578h == null) {
                this.f4578h = new SetIndicatorInfo(this.f4572b);
            }
            if (this.f4578h.f4579a != null) {
                try {
                    ActionBar actionBar2 = this.f4572b.getActionBar();
                    this.f4578h.f4580b.invoke(actionBar2, Integer.valueOf(i));
                    actionBar2.setSubtitle(actionBar2.getSubtitle());
                } catch (Exception e) {
                    Log.w("ActionBarDrawerToggle", "Couldn't set content description via JB-MR2 API", e);
                }
            }
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    /* renamed from: a */
    public void mo38275a(View view) {
        this.f4575e.m38269a(1.0f);
        if (this.f4574d) {
            m38273b(this.f4577g);
        }
    }
}
