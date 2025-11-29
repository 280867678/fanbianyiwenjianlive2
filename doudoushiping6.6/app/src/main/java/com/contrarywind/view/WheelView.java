package com.contrarywind.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.contrarywind.p132a.AbstractC4102a;
import com.contrarywind.p133b.AbstractC4103a;
import com.contrarywind.p134c.AbstractC4105b;
import com.contrarywind.p134c.C4104a;
import com.contrarywind.p135d.C4106a;
import com.contrarywind.p135d.C4108c;
import com.contrarywind.p135d.HandlerC4107b;
import com.youdao.sdk.app.other.AbstractC17353t;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class WheelView extends View {

    /* renamed from: P */
    private static final int f11921P = 5;

    /* renamed from: U */
    private static final float f11922U = 0.8f;

    /* renamed from: a */
    private static final String[] f11923a = {AbstractC17353t.f55153h, AbstractC17353t.f55154i, "02", AbstractC17353t.f55155j, "04", "05", "06", "07", "08", "09"};

    /* renamed from: A */
    private boolean f11924A;

    /* renamed from: B */
    private float f11925B;

    /* renamed from: C */
    private float f11926C;

    /* renamed from: D */
    private float f11927D;

    /* renamed from: E */
    private float f11928E;

    /* renamed from: F */
    private int f11929F;

    /* renamed from: G */
    private int f11930G;

    /* renamed from: H */
    private int f11931H;

    /* renamed from: I */
    private int f11932I;

    /* renamed from: J */
    private int f11933J;

    /* renamed from: K */
    private int f11934K;

    /* renamed from: L */
    private int f11935L;

    /* renamed from: M */
    private int f11936M;

    /* renamed from: N */
    private float f11937N;

    /* renamed from: O */
    private long f11938O;

    /* renamed from: Q */
    private int f11939Q;

    /* renamed from: R */
    private int f11940R;

    /* renamed from: S */
    private int f11941S;

    /* renamed from: T */
    private int f11942T;

    /* renamed from: V */
    private float f11943V;

    /* renamed from: W */
    private boolean f11944W;

    /* renamed from: b */
    private DividerType f11945b;

    /* renamed from: c */
    private Context f11946c;

    /* renamed from: d */
    private Handler f11947d;

    /* renamed from: e */
    private GestureDetector f11948e;

    /* renamed from: f */
    private AbstractC4105b f11949f;

    /* renamed from: g */
    private boolean f11950g;

    /* renamed from: h */
    private boolean f11951h;

    /* renamed from: i */
    private ScheduledExecutorService f11952i;

    /* renamed from: j */
    private ScheduledFuture<?> f11953j;

    /* renamed from: k */
    private Paint f11954k;

    /* renamed from: l */
    private Paint f11955l;

    /* renamed from: m */
    private Paint f11956m;

    /* renamed from: n */
    private AbstractC4102a f11957n;

    /* renamed from: o */
    private String f11958o;

    /* renamed from: p */
    private int f11959p;

    /* renamed from: q */
    private int f11960q;

    /* renamed from: r */
    private int f11961r;

    /* renamed from: s */
    private int f11962s;

    /* renamed from: t */
    private float f11963t;

    /* renamed from: u */
    private Typeface f11964u;

    /* renamed from: v */
    private int f11965v;

    /* renamed from: w */
    private int f11966w;

    /* renamed from: x */
    private int f11967x;

    /* renamed from: y */
    private int f11968y;

    /* renamed from: z */
    private float f11969z;

    /* loaded from: classes2.dex */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* loaded from: classes2.dex */
    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    public WheelView(Context context) {
        this(context, null);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11950g = false;
        this.f11951h = true;
        this.f11952i = Executors.newSingleThreadScheduledExecutor();
        this.f11964u = Typeface.MONOSPACE;
        this.f11969z = 1.6f;
        this.f11932I = 11;
        this.f11936M = 0;
        this.f11937N = 0.0f;
        this.f11938O = 0L;
        this.f11940R = 17;
        this.f11941S = 0;
        this.f11942T = 0;
        this.f11944W = false;
        this.f11959p = getResources().getDimensionPixelSize(C4109R.dimen.pickerview_textsize);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.f11943V = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.f11943V = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.f11943V = 6.0f;
        } else if (f >= 3.0f) {
            this.f11943V = f * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4109R.styleable.pickerview, 0, 0);
            this.f11940R = obtainStyledAttributes.getInt(C4109R.styleable.pickerview_wheelview_gravity, 17);
            this.f11965v = obtainStyledAttributes.getColor(C4109R.styleable.pickerview_wheelview_textColorOut, -5723992);
            this.f11966w = obtainStyledAttributes.getColor(C4109R.styleable.pickerview_wheelview_textColorCenter, -14013910);
            this.f11967x = obtainStyledAttributes.getColor(C4109R.styleable.pickerview_wheelview_dividerColor, -2763307);
            this.f11968y = obtainStyledAttributes.getDimensionPixelSize(C4109R.styleable.pickerview_wheelview_dividerWidth, 2);
            this.f11959p = obtainStyledAttributes.getDimensionPixelOffset(C4109R.styleable.pickerview_wheelview_textSize, this.f11959p);
            this.f11969z = obtainStyledAttributes.getFloat(C4109R.styleable.pickerview_wheelview_lineSpacingMultiplier, this.f11969z);
            obtainStyledAttributes.recycle();
        }
        m56888d();
        m56900a(context);
    }

    /* renamed from: d */
    private void m56888d() {
        float f = this.f11969z;
        if (f < 1.0f) {
            this.f11969z = 1.0f;
        } else if (f > 4.0f) {
            this.f11969z = 4.0f;
        }
    }

    /* renamed from: a */
    private void m56900a(Context context) {
        this.f11946c = context;
        this.f11947d = new HandlerC4107b(this);
        this.f11948e = new GestureDetector(context, new C4104a(this));
        this.f11948e.setIsLongpressEnabled(false);
        this.f11924A = true;
        this.f11928E = 0.0f;
        this.f11929F = -1;
        m56887e();
    }

    /* renamed from: e */
    private void m56887e() {
        this.f11954k = new Paint();
        this.f11954k.setColor(this.f11965v);
        this.f11954k.setAntiAlias(true);
        this.f11954k.setTypeface(this.f11964u);
        this.f11954k.setTextSize(this.f11959p);
        this.f11955l = new Paint();
        this.f11955l.setColor(this.f11966w);
        this.f11955l.setAntiAlias(true);
        this.f11955l.setTextScaleX(1.1f);
        this.f11955l.setTypeface(this.f11964u);
        this.f11955l.setTextSize(this.f11959p);
        this.f11956m = new Paint();
        this.f11956m.setColor(this.f11967x);
        this.f11956m.setAntiAlias(true);
        setLayerType(1, null);
    }

    /* renamed from: f */
    private void m56886f() {
        if (this.f11957n != null) {
            m56885g();
            int i = (int) (this.f11963t * (this.f11932I - 1));
            double d = i * 2;
            Double.isNaN(d);
            this.f11933J = (int) (d / 3.141592653589793d);
            double d2 = i;
            Double.isNaN(d2);
            this.f11935L = (int) (d2 / 3.141592653589793d);
            this.f11934K = View.MeasureSpec.getSize(this.f11939Q);
            int i2 = this.f11933J;
            float f = this.f11963t;
            this.f11925B = (i2 - f) / 2.0f;
            this.f11926C = (i2 + f) / 2.0f;
            this.f11927D = (this.f11926C - ((f - this.f11961r) / 2.0f)) - this.f11943V;
            if (this.f11929F == -1) {
                if (this.f11924A) {
                    this.f11929F = (this.f11957n.mo56908a() + 1) / 2;
                } else {
                    this.f11929F = 0;
                }
            }
            this.f11931H = this.f11929F;
        }
    }

    /* renamed from: g */
    private void m56885g() {
        Rect rect = new Rect();
        for (int i = 0; i < this.f11957n.mo56908a(); i++) {
            String a = m56896a(this.f11957n.mo56907a(i));
            this.f11955l.getTextBounds(a, 0, a.length(), rect);
            int width = rect.width();
            if (width > this.f11960q) {
                this.f11960q = width;
            }
        }
        this.f11955l.getTextBounds("星期", 0, 2, rect);
        this.f11961r = rect.height() + 2;
        this.f11963t = this.f11969z * this.f11961r;
    }

    /* renamed from: a */
    public void m56898a(ACTION action) {
        m56904a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.f11928E;
            float f2 = this.f11963t;
            this.f11936M = (int) (((f % f2) + f2) % f2);
            int i = this.f11936M;
            if (i > f2 / 2.0f) {
                this.f11936M = (int) (f2 - i);
            } else {
                this.f11936M = -i;
            }
        }
        this.f11953j = this.f11952i.scheduleWithFixedDelay(new C4108c(this, this.f11936M), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public final void m56903a(float f) {
        m56904a();
        this.f11953j = this.f11952i.scheduleWithFixedDelay(new C4106a(this, f), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m56904a() {
        ScheduledFuture<?> scheduledFuture = this.f11953j;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.f11953j.cancel(true);
            this.f11953j = null;
        }
    }

    public final void setCyclic(boolean z) {
        this.f11924A = z;
    }

    public final void setTypeface(Typeface typeface) {
        this.f11964u = typeface;
        this.f11954k.setTypeface(this.f11964u);
        this.f11955l.setTypeface(this.f11964u);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            this.f11959p = (int) (this.f11946c.getResources().getDisplayMetrics().density * f);
            this.f11954k.setTextSize(this.f11959p);
            this.f11955l.setTextSize(this.f11959p);
        }
    }

    public final void setCurrentItem(int i) {
        this.f11930G = i;
        this.f11929F = i;
        this.f11928E = 0.0f;
        invalidate();
    }

    public final void setOnItemSelectedListener(AbstractC4105b bVar) {
        this.f11949f = bVar;
    }

    public final void setAdapter(AbstractC4102a aVar) {
        this.f11957n = aVar;
        m56886f();
        invalidate();
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.f11932I = i + 2;
    }

    public void setAlphaGradient(boolean z) {
        this.f11944W = z;
    }

    public final AbstractC4102a getAdapter() {
        return this.f11957n;
    }

    public final int getCurrentItem() {
        int i;
        AbstractC4102a aVar = this.f11957n;
        if (aVar == null) {
            return 0;
        }
        if (!this.f11924A || ((i = this.f11930G) >= 0 && i < aVar.mo56908a())) {
            return Math.max(0, Math.min(this.f11930G, this.f11957n.mo56908a() - 1));
        }
        return Math.max(0, Math.min(Math.abs(Math.abs(this.f11930G) - this.f11957n.mo56908a()), this.f11957n.mo56908a() - 1));
    }

    /* renamed from: b */
    public final void m56893b() {
        if (this.f11949f != null) {
            postDelayed(new Runnable() { // from class: com.contrarywind.view.WheelView.1
                @Override // java.lang.Runnable
                public void run() {
                    WheelView.this.f11949f.mo56905a(WheelView.this.getCurrentItem());
                }
            }, 200L);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        String str;
        if (this.f11957n != null) {
            this.f11929F = Math.min(Math.max(0, this.f11929F), this.f11957n.mo56908a() - 1);
            try {
                this.f11931H = this.f11929F + (((int) (this.f11928E / this.f11963t)) % this.f11957n.mo56908a());
            } catch (ArithmeticException unused) {
                Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
            }
            if (!this.f11924A) {
                if (this.f11931H < 0) {
                    this.f11931H = 0;
                }
                if (this.f11931H > this.f11957n.mo56908a() - 1) {
                    this.f11931H = this.f11957n.mo56908a() - 1;
                }
            } else {
                if (this.f11931H < 0) {
                    this.f11931H = this.f11957n.mo56908a() + this.f11931H;
                }
                if (this.f11931H > this.f11957n.mo56908a() - 1) {
                    this.f11931H -= this.f11957n.mo56908a();
                }
            }
            float f2 = this.f11928E % this.f11963t;
            if (this.f11945b == DividerType.WRAP) {
                float f3 = (TextUtils.isEmpty(this.f11958o) ? (this.f11934K - this.f11960q) / 2 : (this.f11934K - this.f11960q) / 4) - 12;
                float f4 = f3 <= 0.0f ? 10.0f : f3;
                float f5 = this.f11934K - f4;
                float f6 = this.f11925B;
                float f7 = f4;
                canvas.drawLine(f7, f6, f5, f6, this.f11956m);
                float f8 = this.f11926C;
                canvas.drawLine(f7, f8, f5, f8, this.f11956m);
            } else if (this.f11945b == DividerType.CIRCLE) {
                this.f11956m.setStyle(Paint.Style.STROKE);
                this.f11956m.setStrokeWidth(this.f11968y);
                float f9 = (TextUtils.isEmpty(this.f11958o) ? (this.f11934K - this.f11960q) / 2.0f : (this.f11934K - this.f11960q) / 4.0f) - 12.0f;
                if (f9 <= 0.0f) {
                    f9 = 10.0f;
                }
                canvas.drawCircle(this.f11934K / 2.0f, this.f11933J / 2.0f, Math.max((this.f11934K - f9) - f9, this.f11963t) / 1.8f, this.f11956m);
            } else {
                float f10 = this.f11925B;
                canvas.drawLine(0.0f, f10, this.f11934K, f10, this.f11956m);
                float f11 = this.f11926C;
                canvas.drawLine(0.0f, f11, this.f11934K, f11, this.f11956m);
            }
            if (!TextUtils.isEmpty(this.f11958o) && this.f11951h) {
                canvas.drawText(this.f11958o, (this.f11934K - m56899a(this.f11955l, this.f11958o)) - this.f11943V, this.f11927D, this.f11955l);
            }
            int i = 0;
            while (true) {
                int i2 = this.f11932I;
                if (i < i2) {
                    int i3 = this.f11931H - ((i2 / 2) - i);
                    Object obj = "";
                    if (this.f11924A) {
                        obj = this.f11957n.mo56907a(m56901a(i3));
                    } else if (i3 >= 0 && i3 <= this.f11957n.mo56908a() - 1) {
                        obj = this.f11957n.mo56907a(i3);
                    }
                    canvas.save();
                    double d = ((this.f11963t * i) - f2) / this.f11935L;
                    Double.isNaN(d);
                    float f12 = (float) (90.0d - ((d / 3.141592653589793d) * 180.0d));
                    if (f12 > 90.0f || f12 < -90.0f) {
                        f = f2;
                        canvas.restore();
                    } else {
                        if (this.f11951h || TextUtils.isEmpty(this.f11958o) || TextUtils.isEmpty(m56896a(obj))) {
                            str = m56896a(obj);
                        } else {
                            str = m56896a(obj) + this.f11958o;
                        }
                        float pow = (float) Math.pow(Math.abs(f12) / 90.0f, 2.2d);
                        m56895a(str);
                        m56891b(str);
                        m56889c(str);
                        double d2 = this.f11935L;
                        double cos = Math.cos(d);
                        f = f2;
                        double d3 = this.f11935L;
                        Double.isNaN(d3);
                        Double.isNaN(d2);
                        double d4 = d2 - (cos * d3);
                        double sin = Math.sin(d);
                        double d5 = this.f11961r;
                        Double.isNaN(d5);
                        float f13 = (float) (d4 - ((sin * d5) / 2.0d));
                        canvas.translate(0.0f, f13);
                        float f14 = this.f11925B;
                        if (f13 > f14 || this.f11961r + f13 < f14) {
                            float f15 = this.f11926C;
                            if (f13 > f15 || this.f11961r + f13 < f15) {
                                if (f13 >= this.f11925B) {
                                    int i4 = this.f11961r;
                                    if (i4 + f13 <= this.f11926C) {
                                        canvas.drawText(str, this.f11941S, i4 - this.f11943V, this.f11955l);
                                        this.f11930G = this.f11931H - ((this.f11932I / 2) - i);
                                    }
                                }
                                canvas.save();
                                canvas.clipRect(0, 0, this.f11934K, (int) this.f11963t);
                                canvas.scale(1.0f, ((float) Math.sin(d)) * f11922U);
                                m56902a(pow, f12);
                                canvas.drawText(str, this.f11942T + (this.f11962s * pow), this.f11961r, this.f11954k);
                                canvas.restore();
                                canvas.restore();
                                this.f11955l.setTextSize(this.f11959p);
                            } else {
                                canvas.save();
                                canvas.clipRect(0.0f, 0.0f, this.f11934K, this.f11926C - f13);
                                canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                                canvas.drawText(str, this.f11941S, this.f11961r - this.f11943V, this.f11955l);
                                canvas.restore();
                                canvas.save();
                                canvas.clipRect(0.0f, this.f11926C - f13, this.f11934K, (int) this.f11963t);
                                canvas.scale(1.0f, ((float) Math.sin(d)) * f11922U);
                                m56902a(pow, f12);
                                canvas.drawText(str, this.f11942T, this.f11961r, this.f11954k);
                                canvas.restore();
                            }
                        } else {
                            canvas.save();
                            canvas.clipRect(0.0f, 0.0f, this.f11934K, this.f11925B - f13);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * f11922U);
                            m56902a(pow, f12);
                            canvas.drawText(str, this.f11942T, this.f11961r, this.f11954k);
                            canvas.restore();
                            canvas.save();
                            canvas.clipRect(0.0f, this.f11925B - f13, this.f11934K, (int) this.f11963t);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                            canvas.drawText(str, this.f11941S, this.f11961r - this.f11943V, this.f11955l);
                            canvas.restore();
                        }
                        canvas.restore();
                        this.f11955l.setTextSize(this.f11959p);
                    }
                    i++;
                    f2 = f;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m56902a(float f, float f2) {
        int i = this.f11962s;
        int i2 = -1;
        int i3 = i > 0 ? 1 : i < 0 ? -1 : 0;
        Paint paint = this.f11954k;
        if (f2 <= 0.0f) {
            i2 = 1;
        }
        paint.setTextSkewX(i3 * i2 * 0.5f * f);
        this.f11954k.setAlpha(this.f11944W ? (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f) : 255);
    }

    /* renamed from: a */
    private void m56895a(String str) {
        Rect rect = new Rect();
        this.f11955l.getTextBounds(str, 0, str.length(), rect);
        int i = this.f11959p;
        for (int width = rect.width(); width > this.f11934K; width = rect.width()) {
            i--;
            this.f11955l.setTextSize(i);
            this.f11955l.getTextBounds(str, 0, str.length(), rect);
        }
        this.f11954k.setTextSize(i);
    }

    /* renamed from: a */
    private int m56901a(int i) {
        if (i < 0) {
            return m56901a(i + this.f11957n.mo56908a());
        }
        return i > this.f11957n.mo56908a() + (-1) ? m56901a(i - this.f11957n.mo56908a()) : i;
    }

    /* renamed from: a */
    private String m56896a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof AbstractC4103a) {
            return ((AbstractC4103a) obj).getPickerViewText();
        }
        if (obj instanceof Integer) {
            return m56892b(((Integer) obj).intValue());
        }
        return obj.toString();
    }

    /* renamed from: b */
    private String m56892b(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : f11923a[i];
    }

    /* renamed from: b */
    private void m56891b(String str) {
        String str2;
        Rect rect = new Rect();
        this.f11955l.getTextBounds(str, 0, str.length(), rect);
        int i = this.f11940R;
        if (i == 3) {
            this.f11941S = 0;
        } else if (i == 5) {
            this.f11941S = (this.f11934K - rect.width()) - ((int) this.f11943V);
        } else if (i == 17) {
            if (this.f11950g || (str2 = this.f11958o) == null || str2.equals("") || !this.f11951h) {
                double width = this.f11934K - rect.width();
                Double.isNaN(width);
                this.f11941S = (int) (width * 0.5d);
                return;
            }
            double width2 = this.f11934K - rect.width();
            Double.isNaN(width2);
            this.f11941S = (int) (width2 * 0.25d);
        }
    }

    /* renamed from: c */
    private void m56889c(String str) {
        String str2;
        Rect rect = new Rect();
        this.f11954k.getTextBounds(str, 0, str.length(), rect);
        int i = this.f11940R;
        if (i == 3) {
            this.f11942T = 0;
        } else if (i == 5) {
            this.f11942T = (this.f11934K - rect.width()) - ((int) this.f11943V);
        } else if (i == 17) {
            if (this.f11950g || (str2 = this.f11958o) == null || str2.equals("") || !this.f11951h) {
                double width = this.f11934K - rect.width();
                Double.isNaN(width);
                this.f11942T = (int) (width * 0.5d);
                return;
            }
            double width2 = this.f11934K - rect.width();
            Double.isNaN(width2);
            this.f11942T = (int) (width2 * 0.25d);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.f11939Q = i;
        m56886f();
        setMeasuredDimension(this.f11934K, this.f11933J);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        double d;
        boolean onTouchEvent = this.f11948e.onTouchEvent(motionEvent);
        float f = (-this.f11929F) * this.f11963t;
        float a = ((this.f11957n.mo56908a() - 1) - this.f11929F) * this.f11963t;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f11938O = System.currentTimeMillis();
            m56904a();
            this.f11937N = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.f11937N - motionEvent.getRawY();
            this.f11937N = motionEvent.getRawY();
            this.f11928E += rawY;
            if (!this.f11924A && ((this.f11928E - (this.f11963t * 0.25f) < f && rawY < 0.0f) || (this.f11928E + (this.f11963t * 0.25f) > a && rawY > 0.0f))) {
                this.f11928E -= rawY;
                z = true;
            }
        } else if (!onTouchEvent) {
            float y = motionEvent.getY();
            int i = this.f11935L;
            double acos = Math.acos((i - y) / i);
            double d2 = this.f11935L;
            Double.isNaN(d2);
            double d3 = acos * d2;
            float f2 = this.f11963t;
            double d4 = f2 / 2.0f;
            Double.isNaN(d4);
            double d5 = d3 + d4;
            Double.isNaN(f2);
            this.f11936M = (int) (((((int) (d5 / d)) - (this.f11932I / 2)) * f2) - (((this.f11928E % f2) + f2) % f2));
            if (System.currentTimeMillis() - this.f11938O > 120) {
                m56898a(ACTION.DAGGLE);
            } else {
                m56898a(ACTION.CLICK);
            }
        }
        if (!z && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public int getItemsCount() {
        AbstractC4102a aVar = this.f11957n;
        if (aVar != null) {
            return aVar.mo56908a();
        }
        return 0;
    }

    public void setLabel(String str) {
        this.f11958o = str;
    }

    /* renamed from: a */
    public void m56894a(boolean z) {
        this.f11951h = z;
    }

    public void setGravity(int i) {
        this.f11940R = i;
    }

    /* renamed from: a */
    public int m56899a(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        float[] fArr = new float[length];
        paint.getTextWidths(str, fArr);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i += (int) Math.ceil(fArr[i2]);
        }
        return i;
    }

    public void setIsOptions(boolean z) {
        this.f11950g = z;
    }

    public void setTextColorOut(int i) {
        this.f11965v = i;
        this.f11954k.setColor(this.f11965v);
    }

    public void setTextColorCenter(int i) {
        this.f11966w = i;
        this.f11955l.setColor(this.f11966w);
    }

    public void setTextXOffset(int i) {
        this.f11962s = i;
        if (i != 0) {
            this.f11955l.setTextScaleX(1.0f);
        }
    }

    public void setDividerWidth(int i) {
        this.f11968y = i;
        this.f11956m.setStrokeWidth(i);
    }

    public void setDividerColor(int i) {
        this.f11967x = i;
        this.f11956m.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.f11945b = dividerType;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.f11969z = f;
            m56888d();
        }
    }

    /* renamed from: c */
    public boolean m56890c() {
        return this.f11924A;
    }

    public float getTotalScrollY() {
        return this.f11928E;
    }

    public void setTotalScrollY(float f) {
        this.f11928E = f;
    }

    public float getItemHeight() {
        return this.f11963t;
    }

    public int getInitPosition() {
        return this.f11929F;
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f11947d;
    }
}
