package tencent.p236gq;

import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import tencent.p314jb.C2640a;

/* renamed from: tencent.gq.c */
/* loaded from: classes.dex */
public class ShimmerViewHelper {

    /* renamed from: a */
    public View f9998a;

    /* renamed from: b */
    public Paint f9999b;

    /* renamed from: c */
    public float f10000c;

    /* renamed from: d */
    public LinearGradient f10001d;

    /* renamed from: e */
    public Matrix f10002e;

    /* renamed from: f */
    public int f10003f;

    /* renamed from: g */
    public int f10004g;

    /* renamed from: h */
    public boolean f10005h;

    /* renamed from: i */
    public boolean f10006i;

    /* renamed from: j */
    public AbstractC2214a f10007j;

    /* compiled from: ShimmerViewHelper.java */
    /* renamed from: tencent.gq.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC2214a {
        /* renamed from: a */
        void m8391a(View view);
    }

    public ShimmerViewHelper(View view, Paint paint, AttributeSet attributeSet) {
        this.f9998a = view;
        this.f9999b = paint;
        this.f10004g = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C2640a.f11763d, 0, 0);
            try {
                if (obtainStyledAttributes != null) {
                    try {
                        this.f10004g = obtainStyledAttributes.getColor(0, -1);
                    } catch (Exception e) {
                        Log.e("ShimmerTextView", "Error while creating the view:", e);
                    }
                }
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f10002e = new Matrix();
    }

    /* renamed from: a */
    public final void m8392a() {
        int i = this.f10003f;
        LinearGradient linearGradient = new LinearGradient(-this.f9998a.getWidth(), 0.0f, 0.0f, 0.0f, new int[]{i, this.f10004g, i}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.f10001d = linearGradient;
        this.f9999b.setShader(linearGradient);
    }
}
