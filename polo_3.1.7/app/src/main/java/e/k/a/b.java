package e.k.a;

import android.support.annotation.ColorInt;
import android.support.annotation.FloatRange;
import android.view.View;
import com.gyf.immersionbar.BarHide;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BarParams.java */
/* loaded from: classes.dex */
public class b implements Cloneable {
    public View A;
    public View B;
    @ColorInt
    public int D;
    @ColorInt
    public int E;
    public n M;
    public o N;
    public m O;
    @ColorInt

    /* renamed from: b  reason: collision with root package name */
    public int f11396b = 0;
    @ColorInt

    /* renamed from: c  reason: collision with root package name */
    public int f11397c = -16777216;

    /* renamed from: d  reason: collision with root package name */
    public int f11398d = -16777216;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: e  reason: collision with root package name */
    public float f11399e = 0.0f;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: f  reason: collision with root package name */
    public float f11400f = 0.0f;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: g  reason: collision with root package name */
    public float f11401g = 0.0f;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: h  reason: collision with root package name */
    public float f11402h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11403i = false;
    public boolean j = false;
    public BarHide k = BarHide.FLAG_SHOW_BAR;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float p = 0.0f;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float q = 0.0f;
    public boolean r = true;
    @ColorInt
    public int s = -16777216;
    @ColorInt
    public int t = -16777216;
    public Map<View, Map<Integer, Integer>> u = new HashMap();
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float v = 0.0f;
    @ColorInt
    public int w = 0;
    @ColorInt
    public int x = -16777216;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float y = 0.0f;
    public boolean z = false;
    public boolean C = true;
    public boolean F = false;
    public boolean G = false;
    public int H = 18;
    public boolean I = true;
    public boolean J = true;
    public boolean K = true;
    public boolean L = true;

    public b clone() {
        try {
            return (b) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
