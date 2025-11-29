package com.wasai.apk.view.banner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import cn.jpush.android.helper.Logger;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;
import com.wasai.apk.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class ScrollBanner extends FrameLayout {

    /* renamed from: b */
    private GestureDetector$OnGestureListenerC6118c f23330b;

    /* renamed from: c */
    private LinearLayout f23331c;

    /* renamed from: d */
    private LinearLayout f23332d;

    /* renamed from: e */
    private Scroller f23333e;

    /* renamed from: f */
    private Context f23334f;

    /* renamed from: g */
    private AbstractC6119d f23335g;

    /* renamed from: k */
    private Drawable f23339k;

    /* renamed from: l */
    private Drawable f23340l;

    /* renamed from: m */
    private Bitmap f23341m;

    /* renamed from: n */
    private int f23342n;

    /* renamed from: o */
    private int f23343o;

    /* renamed from: p */
    private int f23344p;

    /* renamed from: h */
    private List<View> f23336h = new ArrayList();

    /* renamed from: i */
    private List<C6116a> f23337i = new ArrayList();

    /* renamed from: j */
    private List<ImageView> f23338j = new ArrayList();

    /* renamed from: q */
    private int f23345q = 0;

    /* renamed from: r */
    private int f23346r = 4;

    /* renamed from: s */
    private boolean f23347s = true;

    /* renamed from: t */
    private boolean f23348t = true;

    /* renamed from: u */
    private boolean f23349u = false;

    /* renamed from: v */
    private boolean f23350v = false;

    /* renamed from: w */
    private int f23351w = 0;

    /* renamed from: a */
    final Timer f23329a = new Timer();

    /* renamed from: x */
    private TimerTask f23352x = new TimerTask() { // from class: com.wasai.apk.view.banner.ScrollBanner.1
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ScrollBanner.this.f23348t && !ScrollBanner.this.f23349u) {
                ScrollBanner.this.f23353y.sendEmptyMessage(1);
            }
            ScrollBanner.this.f23349u = false;
        }
    };
    @SuppressLint({"HandlerLeak"})

    /* renamed from: y */
    private Handler f23353y = new Handler() { // from class: com.wasai.apk.view.banner.ScrollBanner.2
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (ScrollBanner.this.f23336h != null && ScrollBanner.this.f23338j != null && ScrollBanner.this.f23337i != null && ScrollBanner.this.f23334f != null) {
                switch (message.what) {
                    case 1:
                        if (ScrollBanner.this.f23345q == ScrollBanner.this.f23346r - 1) {
                            ScrollBanner.this.f23347s = false;
                        } else if (ScrollBanner.this.f23345q == 0) {
                            ScrollBanner.this.f23347s = true;
                        }
                        if (ScrollBanner.this.f23347s) {
                            ScrollBanner.m3567k(ScrollBanner.this);
                        } else {
                            ScrollBanner.m3566l(ScrollBanner.this);
                        }
                        ScrollBanner.this.f23330b.m3557a(ScrollBanner.this.f23345q);
                        return;
                    case 2:
                        int size = ScrollBanner.this.f23337i.size() - ScrollBanner.this.f23346r;
                        if (ScrollBanner.this.f23337i.size() > 0) {
                            ScrollBanner.this.m3586a(true);
                        }
                        if (size > 0) {
                            for (int i = 0; i < size; i++) {
                                ScrollBanner.this.m3573f();
                            }
                        }
                        ScrollBanner.this.m3577d();
                        return;
                    default:
                        return;
                }
            }
        }
    };

    /* renamed from: com.wasai.apk.view.banner.ScrollBanner$a */
    /* loaded from: classes2.dex */
    public static class C6116a {

        /* renamed from: a */
        public int f23356a = -1;

        /* renamed from: b */
        public int f23357b = -1;

        /* renamed from: c */
        public String f23358c = "";

        /* renamed from: d */
        public String f23359d = "";

        /* renamed from: e */
        public String f23360e = "";

        /* renamed from: f */
        public String f23361f = "";

        /* renamed from: g */
        public String f23362g = "";
    }

    /* renamed from: com.wasai.apk.view.banner.ScrollBanner$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6119d {
        /* renamed from: a */
        void m3556a(C6117b bVar);
    }

    /* renamed from: k */
    static /* synthetic */ int m3567k(ScrollBanner scrollBanner) {
        int i = scrollBanner.f23345q;
        scrollBanner.f23345q = i + 1;
        return i;
    }

    /* renamed from: l */
    static /* synthetic */ int m3566l(ScrollBanner scrollBanner) {
        int i = scrollBanner.f23345q;
        scrollBanner.f23345q = i - 1;
        return i;
    }

    public ScrollBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23334f = context;
        m3591a(ScreenUtil.getScreenWidth(context), TIMGroupMemberRoleType.ROLE_TYPE_OWNER);
    }

    /* renamed from: a */
    public void m3593a() {
        m3581c();
        m3585b();
    }

    public void setOnBannerClickListener(AbstractC6119d dVar) {
        this.f23335g = dVar;
    }

    /* renamed from: a */
    public void m3591a(int i, int i2) {
        int round = i2 == -1 ? (int) (i * 0.3125f) : Math.round(TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics()));
        this.f23342n = i;
        this.f23343o = round;
        setLayoutParams(new FrameLayout.LayoutParams(i, round));
        m3575e();
    }

    public int getHeightPixels() {
        return this.f23343o;
    }

    public void setOverScrollMode(boolean z) {
        this.f23350v = z;
        if (!z) {
            this.f23351w = 0;
        }
    }

    /* renamed from: b */
    private void m3585b() {
        this.f23353y.sendEmptyMessage(2);
    }

    /* renamed from: c */
    private void m3581c() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = 2;
        this.f23341m = BitmapFactory.decodeResource(this.f23334f.getResources(), R.drawable.logo_sign, options);
        for (int i = 0; i < this.f23346r; i++) {
            this.f23337i.add(i, null);
        }
        setBannerImages(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3577d() {
        if (this.f23337i != null) {
            for (int i = 0; i < this.f23337i.size(); i++) {
                setBannerImages(i);
            }
        }
    }

    private void setBannerImages(int i) {
        List<View> list = this.f23336h;
        if (list != null) {
            int[] iArr = {-65536, -65281, -256, -16776961};
            if (i >= 0 && i < this.f23346r) {
                list.get(i).setBackgroundColor(iArr[i]);
            }
        }
    }

    /* renamed from: a */
    public void m3586a(boolean z) {
        if (z) {
            setVisibility(0);
            this.f23348t = true;
            return;
        }
        setVisibility(8);
        this.f23348t = false;
    }

    protected void setScreenCount(int i) {
        this.f23346r = i;
    }

    protected void setOverScrollDistance(int i) {
        if (i < 0) {
            i = 0;
        }
        if (!this.f23350v) {
            i = 0;
        }
        this.f23351w = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3592a(int i) {
        if (!(this.f23339k == null || this.f23340l == null)) {
            List<ImageView> list = this.f23338j;
            int size = list != null ? list.size() : 0;
            if (i < size && i >= 0 && size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    this.f23338j.get(i2).setImageDrawable(this.f23339k);
                }
                this.f23338j.get(i).setImageDrawable(this.f23340l);
            }
        }
    }

    /* renamed from: e */
    private void m3575e() {
        setLayoutParams(new FrameLayout.LayoutParams(this.f23342n, this.f23343o));
        this.f23331c = new LinearLayout(this.f23334f);
        this.f23331c.setBackgroundColor(-1);
        this.f23331c.setOrientation(0);
        int i = 8;
        try {
            i = Integer.valueOf(Build.VERSION.SDK).intValue();
            Logger.m18398d("ScrollBanner", "sdk version=" + i);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (i <= 5) {
            this.f23331c.setBaselineAligned(false);
        }
        for (int i2 = 0; i2 < this.f23346r; i2++) {
            LinearLayout linearLayout = new LinearLayout(this.f23334f);
            linearLayout.setOrientation(1);
            this.f23331c.addView(linearLayout, new FrameLayout.LayoutParams(this.f23342n, -1));
            this.f23336h.add(i2, linearLayout);
        }
        RelativeLayout relativeLayout = new RelativeLayout(this.f23334f);
        relativeLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.f23332d = new LinearLayout(this.f23334f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = 2;
        layoutParams.rightMargin = 2;
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        this.f23332d.setLayoutParams(layoutParams);
        this.f23332d.setOrientation(0);
        this.f23332d.setHorizontalGravity(17);
        this.f23332d.setVerticalGravity(17);
        this.f23339k = getResources().getDrawable(R.drawable.banner_white_radius);
        this.f23340l = getResources().getDrawable(R.drawable.banner_gray_radius);
        for (int i3 = 0; i3 < this.f23346r; i3++) {
            ImageView imageView = new ImageView(this.f23334f);
            imageView.setImageDrawable(this.f23339k);
            this.f23338j.add(i3, imageView);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.rightMargin = 5;
            this.f23332d.addView(imageView, layoutParams2);
        }
        this.f23338j.get(0).setImageDrawable(this.f23340l);
        relativeLayout.addView(this.f23332d);
        this.f23330b = new GestureDetector$OnGestureListenerC6118c(this.f23334f, null, this.f23335g);
        this.f23330b.setLayoutParams(new FrameLayout.LayoutParams(this.f23342n * this.f23346r, -1));
        this.f23330b.addView(this.f23331c, new FrameLayout.LayoutParams(-1, -1));
        this.f23330b.setHorizontalScrollBarEnabled(false);
        this.f23330b.setHorizontalFadingEdgeEnabled(false);
        addView(this.f23330b);
        addView(relativeLayout);
        this.f23329a.schedule(this.f23352x, 5000L, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m3573f() {
        if (this.f23336h != null && this.f23338j != null && this.f23334f != null) {
            this.f23346r++;
            this.f23330b.getLayoutParams().width = this.f23342n * this.f23346r;
            if (this.f23341m == null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                options.inSampleSize = 2;
                this.f23341m = BitmapFactory.decodeResource(this.f23334f.getResources(), R.drawable.banner_gray_radius, options);
            }
            this.f23337i.add(null);
            LinearLayout linearLayout = new LinearLayout(this.f23334f);
            linearLayout.setOrientation(1);
            linearLayout.setBackgroundColor(-65281);
            this.f23331c.addView(linearLayout, new FrameLayout.LayoutParams(this.f23342n, -1));
            this.f23336h.add(linearLayout);
            ImageView imageView = new ImageView(this.f23334f);
            imageView.setImageDrawable(this.f23339k);
            this.f23338j.add(imageView);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.rightMargin = 5;
            this.f23332d.addView(imageView, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wasai.apk.view.banner.ScrollBanner$c */
    /* loaded from: classes2.dex */
    public class GestureDetector$OnGestureListenerC6118c extends ViewGroup implements GestureDetector.OnGestureListener {

        /* renamed from: b */
        private GestureDetector f23370b = new GestureDetector(this);

        /* renamed from: c */
        private int f23371c;

        public GestureDetector$OnGestureListenerC6118c(Context context, AttributeSet attributeSet, AbstractC6119d dVar) {
            super(context, attributeSet);
            this.f23370b.setIsLongpressEnabled(false);
            ScrollBanner.this.f23333e = new Scroller(context);
        }

        /* renamed from: a */
        public void m3557a(int i) {
            if (ScrollBanner.this.f23336h != null) {
                boolean z = true;
                if (i < 0) {
                    i = 0;
                } else if (i >= ScrollBanner.this.f23346r) {
                    i = ScrollBanner.this.f23346r - 1;
                }
                Logger.m18392i("ScrollBanner", "switch view to " + i);
                int scrollX = (ScrollBanner.this.f23342n * i) - getScrollX();
                ScrollBanner.this.f23333e.startScroll(getScrollX(), 0, scrollX, 0, Math.abs(scrollX) * 3);
                invalidate();
                ScrollBanner scrollBanner = ScrollBanner.this;
                if (scrollX <= 0) {
                    z = false;
                }
                scrollBanner.f23347s = z;
                this.f23371c = i;
                ScrollBanner.this.f23345q = i;
                ScrollBanner.this.m3592a(this.f23371c);
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            Logger.m18392i("MyGesture", "onDown");
            ScrollBanner.this.f23344p = getScrollX();
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            Logger.m18392i("MyGesture", "onShowPress");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            C6116a aVar;
            Logger.m18392i("MyGesture", "onSingleTapUp");
            if (!(ScrollBanner.this.f23337i == null || ScrollBanner.this.f23337i.size() <= this.f23371c || (aVar = (C6116a) ScrollBanner.this.f23337i.get(this.f23371c)) == null)) {
                ScrollBanner.this.f23335g.m3556a(new C6117b(this.f23371c, aVar.f23357b, aVar.f23358c, aVar.f23360e, aVar.f23361f, aVar.f23362g));
            }
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Logger.m18392i("MyGesture", "onFling velocityX=" + f);
            this.f23371c = f > 0.0f ? this.f23371c - 1 : this.f23371c + 1;
            m3557a(this.f23371c);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Logger.m18392i("MyGesture", "onScroll");
            if (!ScrollBanner.this.f23350v) {
                float x = motionEvent.getX();
                float x2 = motionEvent2.getX();
                if (this.f23371c == 0 && x < x2) {
                    return false;
                }
                if (this.f23371c == ScrollBanner.this.f23346r - 1 && x > x2) {
                    return false;
                }
            }
            int abs = Math.abs(getScrollX() - (this.f23371c * ScrollBanner.this.f23342n));
            int i = this.f23371c;
            if ((i == 0 || i == ScrollBanner.this.f23346r - 1) && abs > ScrollBanner.this.f23351w) {
                return false;
            }
            scrollBy((int) f, 0);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            Logger.m18392i("MyGesture", "onLongPress");
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                ScrollBanner.this.f23348t = false;
                if (!ScrollBanner.this.f23333e.isFinished()) {
                    ScrollBanner.this.f23333e.abortAnimation();
                }
            } else if (motionEvent.getAction() == 1) {
                ScrollBanner.this.f23348t = true;
                ScrollBanner.this.f23349u = true;
            }
            boolean onTouchEvent = this.f23370b.onTouchEvent(motionEvent);
            if (!onTouchEvent && motionEvent.getAction() == 1) {
                m3557a((getScrollX() + (ScrollBanner.this.f23342n / 2)) / ScrollBanner.this.f23342n);
            }
            return onTouchEvent;
        }

        @Override // android.view.View
        public void computeScroll() {
            if (ScrollBanner.this.f23333e.computeScrollOffset()) {
                scrollTo(ScrollBanner.this.f23333e.getCurrX(), ScrollBanner.this.f23333e.getCurrY());
                postInvalidate();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            if (z) {
                int childCount = getChildCount();
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8) {
                        int measuredWidth = childAt.getMeasuredWidth() + i5;
                        childAt.layout(i5, 0, measuredWidth, childAt.getMeasuredHeight());
                        i5 = measuredWidth;
                    }
                }
            }
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            View.MeasureSpec.getSize(i);
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                getChildAt(i3).measure(i, i2);
            }
            scrollTo(ScrollBanner.this.f23345q * ScrollBanner.this.f23342n, 0);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = this.f23342n;
        layoutParams.height = this.f23343o;
        super.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f23348t = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f23348t = false;
    }

    /* renamed from: com.wasai.apk.view.banner.ScrollBanner$b */
    /* loaded from: classes2.dex */
    public static class C6117b {

        /* renamed from: a */
        private int f23363a;

        /* renamed from: b */
        private String f23364b;

        /* renamed from: c */
        private int f23365c;

        /* renamed from: d */
        private String f23366d;

        /* renamed from: e */
        private String f23367e;

        /* renamed from: f */
        private String f23368f;

        public C6117b(int i, int i2, String str, String str2, String str3, String str4) {
            this.f23363a = -1;
            this.f23364b = "";
            this.f23365c = -1;
            this.f23366d = "";
            this.f23367e = "";
            this.f23368f = "";
            this.f23363a = i;
            this.f23365c = i2;
            this.f23364b = str;
            this.f23366d = str2;
            this.f23367e = str3;
            this.f23368f = str4;
        }

        @SuppressLint({"DefaultLocale"})
        public String toString() {
            return String.format("BannerMotionEvent { index=%d, action=%d, responseUrl=%s, gameId=%s, gameType=%s, title=%s }", Integer.valueOf(this.f23363a), Integer.valueOf(this.f23365c), this.f23364b, this.f23366d, this.f23367e, this.f23368f);
        }
    }
}
