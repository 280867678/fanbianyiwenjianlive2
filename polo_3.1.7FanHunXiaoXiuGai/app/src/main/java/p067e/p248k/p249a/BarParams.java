package p067e.p248k.p249a;

import android.support.annotation.ColorInt;
import android.support.annotation.FloatRange;
import android.view.View;
import com.gyf.immersionbar.BarHide;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: e.k.a.b */
/* loaded from: classes.dex */
public class BarParams implements Cloneable {

    /* renamed from: A */
    public View f17040A;

    /* renamed from: B */
    public View f17041B;
    @ColorInt

    /* renamed from: D */
    public int f17043D;
    @ColorInt

    /* renamed from: E */
    public int f17044E;

    /* renamed from: M */
    public OnKeyboardListener f17052M;

    /* renamed from: N */
    public OnNavigationBarListener f17053N;

    /* renamed from: O */
    public OnBarListener f17054O;
    @ColorInt

    /* renamed from: b */
    public int f17055b = 0;
    @ColorInt

    /* renamed from: c */
    public int f17056c = -16777216;

    /* renamed from: d */
    public int f17057d = -16777216;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: e */
    public float f17058e = 0.0f;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: f */
    public float f17059f = 0.0f;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: g */
    public float f17060g = 0.0f;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: h */
    public float f17061h = 0.0f;

    /* renamed from: i */
    public boolean f17062i = false;

    /* renamed from: j */
    public boolean f17063j = false;

    /* renamed from: k */
    public BarHide f17064k = BarHide.FLAG_SHOW_BAR;

    /* renamed from: l */
    public boolean f17065l = false;

    /* renamed from: m */
    public boolean f17066m = false;

    /* renamed from: n */
    public boolean f17067n = false;

    /* renamed from: o */
    public boolean f17068o = false;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: p */
    public float f17069p = 0.0f;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: q */
    public float f17070q = 0.0f;

    /* renamed from: r */
    public boolean f17071r = true;
    @ColorInt

    /* renamed from: s */
    public int f17072s = -16777216;
    @ColorInt

    /* renamed from: t */
    public int f17073t = -16777216;

    /* renamed from: u */
    public Map<View, Map<Integer, Integer>> f17074u = new HashMap();
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: v */
    public float f17075v = 0.0f;
    @ColorInt

    /* renamed from: w */
    public int f17076w = 0;
    @ColorInt

    /* renamed from: x */
    public int f17077x = -16777216;
    @FloatRange(from = 0.0d, m21587to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)

    /* renamed from: y */
    public float f17078y = 0.0f;

    /* renamed from: z */
    public boolean f17079z = false;

    /* renamed from: C */
    public boolean f17042C = true;

    /* renamed from: F */
    public boolean f17045F = false;

    /* renamed from: G */
    public boolean f17046G = false;

    /* renamed from: H */
    public int f17047H = 18;

    /* renamed from: I */
    public boolean f17048I = true;

    /* renamed from: J */
    public boolean f17049J = true;

    /* renamed from: K */
    public boolean f17050K = true;

    /* renamed from: L */
    public boolean f17051L = true;

    public BarParams clone() {
        try {
            return (BarParams) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
