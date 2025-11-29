package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.a.a.ey */
/* loaded from: classes.dex */
public class IndoorFloorSwitchView extends ScrollView {

    /* renamed from: a */
    public static final String f9506a = "ey";

    /* renamed from: c */
    private Context f9508c;

    /* renamed from: d */
    private LinearLayout f9509d;

    /* renamed from: f */
    private List<String> f9511f;

    /* renamed from: h */
    private int f9513h;

    /* renamed from: n */
    private int f9519n;

    /* renamed from: o */
    private int f9520o;

    /* renamed from: p */
    private Runnable f9521p;

    /* renamed from: r */
    private AbstractC2061a f9523r;

    /* renamed from: e */
    private int f9510e = 0;

    /* renamed from: g */
    private int f9512g = -1;

    /* renamed from: i */
    private Bitmap f9514i = null;

    /* renamed from: j */
    private int f9515j = Color.parseColor("#eeffffff");

    /* renamed from: k */
    private int f9516k = Color.parseColor("#44383838");

    /* renamed from: l */
    private int f9517l = 4;

    /* renamed from: m */
    private int f9518m = 1;

    /* renamed from: b */
    int f9507b = 1;

    /* renamed from: q */
    private int f9522q = 50;

    /* compiled from: IndoorFloorSwitchView.java */
    /* renamed from: com.amap.api.a.a.ey$a */
    /* loaded from: classes.dex */
    public interface AbstractC2061a {
        /* renamed from: a */
        void mo15254a(int i);
    }

    public IndoorFloorSwitchView(Context context) {
        super(context);
        m15285a(context);
    }

    /* renamed from: a */
    private void m15285a(Context context) {
        this.f9508c = context;
        setVerticalScrollBarEnabled(false);
        try {
            if (this.f9514i == null) {
                InputStream open = ResourcesUtil.m15467a(context).open("map_indoor_select.png");
                this.f9514i = BitmapFactory.decodeStream(open);
                open.close();
            }
        } catch (Throwable unused) {
        }
        this.f9509d = new LinearLayout(context);
        this.f9509d.setOrientation(1);
        addView(this.f9509d);
        this.f9521p = new Runnable() { // from class: com.amap.api.a.a.ey.1
            @Override // java.lang.Runnable
            public void run() {
                if (IndoorFloorSwitchView.this.f9520o - IndoorFloorSwitchView.this.getScrollY() != 0) {
                    IndoorFloorSwitchView eyVar = IndoorFloorSwitchView.this;
                    eyVar.f9520o = eyVar.getScrollY();
                    IndoorFloorSwitchView eyVar2 = IndoorFloorSwitchView.this;
                    eyVar2.postDelayed(eyVar2.f9521p, IndoorFloorSwitchView.this.f9522q);
                } else if (IndoorFloorSwitchView.this.f9510e != 0) {
                    final int i = IndoorFloorSwitchView.this.f9520o % IndoorFloorSwitchView.this.f9510e;
                    final int i2 = IndoorFloorSwitchView.this.f9520o / IndoorFloorSwitchView.this.f9510e;
                    if (i == 0) {
                        IndoorFloorSwitchView eyVar3 = IndoorFloorSwitchView.this;
                        eyVar3.f9507b = i2 + eyVar3.f9518m;
                        IndoorFloorSwitchView.this.m15264g();
                    } else if (i > IndoorFloorSwitchView.this.f9510e / 2) {
                        IndoorFloorSwitchView.this.post(new Runnable() { // from class: com.amap.api.a.a.ey.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                IndoorFloorSwitchView.this.smoothScrollTo(0, (IndoorFloorSwitchView.this.f9520o - i) + IndoorFloorSwitchView.this.f9510e);
                                IndoorFloorSwitchView.this.f9507b = i2 + IndoorFloorSwitchView.this.f9518m + 1;
                                IndoorFloorSwitchView.this.m15264g();
                            }
                        });
                    } else {
                        IndoorFloorSwitchView.this.post(new Runnable() { // from class: com.amap.api.a.a.ey.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                IndoorFloorSwitchView.this.smoothScrollTo(0, IndoorFloorSwitchView.this.f9520o - i);
                                IndoorFloorSwitchView.this.f9507b = i2 + IndoorFloorSwitchView.this.f9518m;
                                IndoorFloorSwitchView.this.m15264g();
                            }
                        });
                    }
                }
            }
        };
    }

    /* renamed from: a */
    public void m15287a() {
        this.f9520o = getScrollY();
        postDelayed(this.f9521p, this.f9522q);
    }

    /* renamed from: e */
    private void m15268e() {
        List<String> list = this.f9511f;
        if (!(list == null || list.size() == 0)) {
            this.f9509d.removeAllViews();
            this.f9519n = (this.f9518m * 2) + 1;
            for (int size = this.f9511f.size() - 1; size >= 0; size--) {
                this.f9509d.addView(m15273b(this.f9511f.get(size)));
            }
            m15286a(0);
        }
    }

    /* renamed from: b */
    private TextView m15273b(String str) {
        TextView textView = new TextView(this.f9508c);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        textView.setSingleLine(true);
        textView.setTextSize(2, 16.0f);
        textView.setText(str);
        textView.setGravity(17);
        textView.getPaint().setFakeBoldText(true);
        int a = m15284a(this.f9508c, 8.0f);
        int a2 = m15284a(this.f9508c, 6.0f);
        textView.setPadding(a, a2, a, a2);
        if (this.f9510e == 0) {
            this.f9510e = m15283a(textView);
            this.f9509d.setLayoutParams(new FrameLayout.LayoutParams(-2, this.f9510e * this.f9519n));
            setLayoutParams(new LinearLayout.LayoutParams(-2, this.f9510e * this.f9519n));
        }
        return textView;
    }

    /* renamed from: a */
    private void m15286a(int i) {
        int i2 = this.f9510e;
        if (i2 != 0) {
            int i3 = this.f9518m;
            int i4 = (i / i2) + i3;
            int i5 = i % i2;
            int i6 = i / i2;
            if (i5 == 0) {
                i4 = i6 + i3;
            } else if (i5 > i2 / 2) {
                i4 = i6 + i3 + 1;
            }
            int childCount = this.f9509d.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                TextView textView = (TextView) this.f9509d.getChildAt(i7);
                if (textView != null) {
                    if (i4 == i7) {
                        textView.setTextColor(Color.parseColor("#0288ce"));
                    } else {
                        textView.setTextColor(Color.parseColor("#bbbbbb"));
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m15277a(String[] strArr) {
        if (this.f9511f == null) {
            this.f9511f = new ArrayList();
        }
        this.f9511f.clear();
        for (String str : strArr) {
            this.f9511f.add(str);
        }
        for (int i = 0; i < this.f9518m; i++) {
            this.f9511f.add(0, "");
            this.f9511f.add("");
        }
        m15268e();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f9515j = i;
    }

    /* renamed from: b */
    public void m15276b() {
        Bitmap bitmap = this.f9514i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f9514i.recycle();
            this.f9514i = null;
        }
        if (this.f9523r != null) {
            this.f9523r = null;
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f9513h == 0) {
            try {
                WindowManager windowManager = (WindowManager) this.f9508c.getSystemService("window");
                if (windowManager != null) {
                    this.f9513h = windowManager.getDefaultDisplay().getWidth();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        super.setBackgroundDrawable(new Drawable() { // from class: com.amap.api.a.a.ey.2
            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                try {
                    m15257a(canvas);
                    m15256b(canvas);
                    m15255c(canvas);
                } catch (Throwable unused) {
                }
            }

            /* renamed from: a */
            private void m15257a(Canvas canvas) {
                canvas.drawColor(IndoorFloorSwitchView.this.f9515j);
            }

            /* renamed from: b */
            private void m15256b(Canvas canvas) {
                Paint paint = new Paint();
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                rect.left = 0;
                rect.top = 0;
                rect.right = IndoorFloorSwitchView.this.f9514i.getWidth() + 0;
                rect.bottom = IndoorFloorSwitchView.this.f9514i.getHeight() + 0;
                rect2.left = 0;
                rect2.top = IndoorFloorSwitchView.this.m15266f()[0];
                rect2.right = IndoorFloorSwitchView.this.f9513h + 0;
                rect2.bottom = IndoorFloorSwitchView.this.m15266f()[1];
                canvas.drawBitmap(IndoorFloorSwitchView.this.f9514i, rect, rect2, paint);
            }

            /* renamed from: c */
            private void m15255c(Canvas canvas) {
                Paint paint = new Paint();
                Rect clipBounds = canvas.getClipBounds();
                paint.setColor(IndoorFloorSwitchView.this.f9516k);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(IndoorFloorSwitchView.this.f9517l);
                canvas.drawRect(clipBounds, paint);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int[] m15266f() {
        int i = this.f9510e;
        int i2 = this.f9518m;
        return new int[]{i * i2, i * (i2 + 1)};
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f9513h = i;
        try {
            setBackgroundDrawable(null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        m15286a(i2);
        if (i2 > i4) {
            this.f9512g = 1;
        } else {
            this.f9512g = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m15264g() {
        AbstractC2061a aVar = this.f9523r;
        if (aVar != null) {
            try {
                aVar.mo15254a(m15272c());
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m15279a(String str) {
        List<String> list = this.f9511f;
        if (list != null && list.size() != 0) {
            int indexOf = this.f9511f.indexOf(str);
            int size = this.f9511f.size();
            int i = this.f9518m;
            final int i2 = ((size - i) - 1) - indexOf;
            this.f9507b = i + i2;
            post(new Runnable() { // from class: com.amap.api.a.a.ey.3
                @Override // java.lang.Runnable
                public void run() {
                    IndoorFloorSwitchView eyVar = IndoorFloorSwitchView.this;
                    eyVar.smoothScrollTo(0, i2 * eyVar.f9510e);
                }
            });
        }
    }

    /* renamed from: c */
    public int m15272c() {
        List<String> list = this.f9511f;
        if (list == null || list.size() == 0) {
            return 0;
        }
        return Math.min(this.f9511f.size() - (this.f9518m * 2), Math.max(0, ((this.f9511f.size() - 1) - this.f9507b) - this.f9518m));
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        super.fling(i / 3);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            m15287a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public void m15282a(AbstractC2061a aVar) {
        this.f9523r = aVar;
    }

    /* renamed from: a */
    public static int m15284a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static int m15283a(View view) {
        m15275b(view);
        return view.getMeasuredHeight();
    }

    /* renamed from: b */
    public static void m15275b(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    /* renamed from: a */
    public void m15278a(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    /* renamed from: d */
    public boolean m15270d() {
        return getVisibility() == 0;
    }
}
