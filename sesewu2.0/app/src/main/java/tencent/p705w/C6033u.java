package tencent.p705w;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import org.xmlpull.v1.XmlPullParser;
import tencent.p020a0.C0820f;

/* compiled from: TouchResponse.java */
/* renamed from: tencent.w.u */
/* loaded from: classes.dex */
public class C6033u {

    /* renamed from: v */
    public static final float[][] f23069v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: w */
    public static final float[][] f23070w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: a */
    public int f23071a;

    /* renamed from: b */
    public int f23072b;

    /* renamed from: c */
    public int f23073c;

    /* renamed from: d */
    public int f23074d;

    /* renamed from: e */
    public int f23075e;

    /* renamed from: f */
    public int f23076f;

    /* renamed from: g */
    public float f23077g;

    /* renamed from: h */
    public float f23078h;

    /* renamed from: i */
    public float f23079i;

    /* renamed from: j */
    public float f23080j;

    /* renamed from: k */
    public boolean f23081k = false;

    /* renamed from: l */
    public float[] f23082l = new float[2];

    /* renamed from: m */
    public float f23083m;

    /* renamed from: n */
    public float f23084n;

    /* renamed from: o */
    public final MotionLayout f23085o;

    /* renamed from: p */
    public float f23086p;

    /* renamed from: q */
    public float f23087q;

    /* renamed from: r */
    public boolean f23088r;

    /* renamed from: s */
    public float f23089s;

    /* renamed from: t */
    public int f23090t;

    /* renamed from: u */
    public float f23091u;

    public C6033u(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f23071a = 0;
        this.f23072b = 0;
        this.f23073c = 0;
        this.f23074d = -1;
        this.f23075e = -1;
        this.f23076f = -1;
        this.f23077g = 0.5f;
        this.f23078h = 0.5f;
        this.f23079i = 0.0f;
        this.f23080j = 1.0f;
        this.f23086p = 4.0f;
        this.f23087q = 1.2f;
        this.f23088r = true;
        this.f23089s = 1.0f;
        this.f23090t = 0;
        this.f23091u = 10.0f;
        this.f23085o = motionLayout;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C0820f.f5274t);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == 9) {
                this.f23074d = obtainStyledAttributes.getResourceId(index, this.f23074d);
            } else if (index == 10) {
                int i2 = obtainStyledAttributes.getInt(index, this.f23071a);
                this.f23071a = i2;
                float[][] fArr = f23069v;
                this.f23078h = fArr[i2][0];
                this.f23077g = fArr[i2][1];
            } else if (index == 0) {
                int i3 = obtainStyledAttributes.getInt(index, this.f23072b);
                this.f23072b = i3;
                float[][] fArr2 = f23070w;
                this.f23079i = fArr2[i3][0];
                this.f23080j = fArr2[i3][1];
            } else if (index == 5) {
                this.f23086p = obtainStyledAttributes.getFloat(index, this.f23086p);
            } else if (index == 4) {
                this.f23087q = obtainStyledAttributes.getFloat(index, this.f23087q);
            } else if (index == 6) {
                this.f23088r = obtainStyledAttributes.getBoolean(index, this.f23088r);
            } else if (index == 1) {
                this.f23089s = obtainStyledAttributes.getFloat(index, this.f23089s);
            } else if (index == 2) {
                this.f23091u = obtainStyledAttributes.getFloat(index, this.f23091u);
            } else if (index == 11) {
                this.f23075e = obtainStyledAttributes.getResourceId(index, this.f23075e);
            } else if (index == 8) {
                this.f23073c = obtainStyledAttributes.getInt(index, this.f23073c);
            } else if (index == 7) {
                this.f23090t = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 3) {
                this.f23076f = obtainStyledAttributes.getResourceId(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public RectF m1981a(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f23075e;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: b */
    public void m1980b(boolean z) {
        if (z) {
            float[][] fArr = f23070w;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f23069v;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f23070w;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f23069v;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[][] fArr5 = f23069v;
        int i = this.f23071a;
        this.f23078h = fArr5[i][0];
        this.f23077g = fArr5[i][1];
        float[][] fArr6 = f23070w;
        int i2 = this.f23072b;
        this.f23079i = fArr6[i2][0];
        this.f23080j = fArr6[i2][1];
    }

    public String toString() {
        return this.f23079i + " , " + this.f23080j;
    }
}
