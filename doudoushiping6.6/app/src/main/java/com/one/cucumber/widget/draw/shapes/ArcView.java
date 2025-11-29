package com.one.cucumber.widget.draw.shapes;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import com.one.cucumber.C8607R;
import com.one.cucumber.widget.draw.ShapeOfView;
import com.one.cucumber.widget.draw.p305a.C11033b;

/* loaded from: classes4.dex */
public class ArcView extends ShapeOfView {

    /* renamed from: d */
    public static final int f37785d = 1;

    /* renamed from: e */
    public static final int f37786e = 2;

    /* renamed from: f */
    public static final int f37787f = 3;

    /* renamed from: g */
    public static final int f37788g = 4;

    /* renamed from: h */
    public static final int f37789h = 1;

    /* renamed from: i */
    public static final int f37790i = 2;
    @AbstractC11036a

    /* renamed from: j */
    private int f37791j = 2;

    /* renamed from: k */
    private float f37792k = 0.0f;

    /* renamed from: com.one.cucumber.widget.draw.shapes.ArcView$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC11036a {
    }

    /* renamed from: com.one.cucumber.widget.draw.shapes.ArcView$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC11037b {
    }

    public ArcView(@AbstractC0208af Context context) {
        super(context);
        m34906a(context, (AttributeSet) null);
    }

    public ArcView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34906a(context, attributeSet);
    }

    public ArcView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m34906a(context, attributeSet);
    }

    /* renamed from: a */
    private void m34906a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.ArcView);
            this.f37792k = obtainStyledAttributes.getDimensionPixelSize(C8607R.styleable.ArcView_shape_arc_height, (int) this.f37792k);
            this.f37791j = obtainStyledAttributes.getInteger(C8607R.styleable.ArcView_shape_arc_position, this.f37791j);
            obtainStyledAttributes.recycle();
        }
        super.setClipPathCreator(new C11033b.AbstractC11034a() { // from class: com.one.cucumber.widget.draw.shapes.ArcView.1
            @Override // com.one.cucumber.widget.draw.p305a.C11033b.AbstractC11034a
            /* renamed from: a */
            public boolean mo34903a() {
                return false;
            }

            @Override // com.one.cucumber.widget.draw.p305a.C11033b.AbstractC11034a
            /* renamed from: a */
            public Path mo34902a(int i, int i2) {
                Path path = new Path();
                boolean z = ArcView.this.getCropDirection() == 1;
                float abs = Math.abs(ArcView.this.f37792k);
                int i3 = ArcView.this.f37791j;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                if (z) {
                                    path.moveTo(0.0f, 0.0f);
                                    float f = i;
                                    path.lineTo(f, 0.0f);
                                    float f2 = i2;
                                    path.quadTo(f - (abs * 2.0f), i2 / 2, f, f2);
                                    path.lineTo(0.0f, f2);
                                    path.close();
                                } else {
                                    path.moveTo(0.0f, 0.0f);
                                    float f3 = i;
                                    float f4 = f3 - abs;
                                    path.lineTo(f4, 0.0f);
                                    float f5 = i2;
                                    path.quadTo(f3 + abs, i2 / 2, f4, f5);
                                    path.lineTo(0.0f, f5);
                                    path.close();
                                }
                            }
                        } else if (z) {
                            float f6 = i;
                            path.moveTo(f6, 0.0f);
                            path.lineTo(0.0f, 0.0f);
                            float f7 = i2;
                            path.quadTo(abs * 2.0f, i2 / 2, 0.0f, f7);
                            path.lineTo(f6, f7);
                            path.close();
                        } else {
                            float f8 = i;
                            path.moveTo(f8, 0.0f);
                            path.lineTo(abs, 0.0f);
                            float f9 = i2;
                            path.quadTo(-abs, i2 / 2, abs, f9);
                            path.lineTo(f8, f9);
                            path.close();
                        }
                    } else if (z) {
                        float f10 = i2;
                        path.moveTo(0.0f, f10);
                        path.lineTo(0.0f, 0.0f);
                        float f11 = i;
                        path.quadTo(i / 2, abs * 2.0f, f11, 0.0f);
                        path.lineTo(f11, f10);
                        path.close();
                    } else {
                        path.moveTo(0.0f, abs);
                        float f12 = i;
                        path.quadTo(i / 2, -abs, f12, abs);
                        float f13 = i2;
                        path.lineTo(f12, f13);
                        path.lineTo(0.0f, f13);
                        path.close();
                    }
                } else if (z) {
                    path.moveTo(0.0f, 0.0f);
                    float f14 = i2;
                    path.lineTo(0.0f, f14);
                    float f15 = i;
                    path.quadTo(i / 2, f14 - (abs * 2.0f), f15, f14);
                    path.lineTo(f15, 0.0f);
                    path.close();
                } else {
                    path.moveTo(0.0f, 0.0f);
                    float f16 = i2;
                    float f17 = f16 - abs;
                    path.lineTo(0.0f, f17);
                    float f18 = i;
                    path.quadTo(i / 2, f16 + abs, f18, f17);
                    path.lineTo(f18, 0.0f);
                    path.close();
                }
                return path;
            }
        });
    }

    public int getArcPosition() {
        return this.f37791j;
    }

    public void setArcPosition(@AbstractC11036a int i) {
        this.f37791j = i;
        m34920a();
    }

    public int getCropDirection() {
        return this.f37792k > 0.0f ? 2 : 1;
    }

    public float getArcHeight() {
        return this.f37792k;
    }

    public void setArcHeight(float f) {
        this.f37792k = f;
        m34920a();
    }

    public float getArcHeightDp() {
        return m34914b(this.f37792k);
    }

    public void setArcHeightDp(float f) {
        setArcHeight(m34919a(f));
    }
}
