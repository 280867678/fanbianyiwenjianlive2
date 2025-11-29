package p067e.slzhibo.library.ui.view.widget.pickView.configure;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import java.util.Calendar;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.CustomListener;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectChangeListener;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectListener;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectChangeListener;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;

/* renamed from: e.t.a.h.f.k.x.c.a */
/* loaded from: classes2.dex */
public class PickerOptions {

    /* renamed from: B */
    public String f19751B;

    /* renamed from: C */
    public String f19752C;

    /* renamed from: D */
    public String f19753D;

    /* renamed from: E */
    public String f19754E;

    /* renamed from: F */
    public String f19755F;

    /* renamed from: G */
    public String f19756G;

    /* renamed from: H */
    public int f19757H;

    /* renamed from: I */
    public int f19758I;

    /* renamed from: J */
    public int f19759J;

    /* renamed from: K */
    public int f19760K;

    /* renamed from: L */
    public int f19761L;

    /* renamed from: M */
    public int f19762M;

    /* renamed from: N */
    public int f19763N;

    /* renamed from: O */
    public ViewGroup f19764O;

    /* renamed from: Q */
    public Context f19766Q;

    /* renamed from: R */
    public String f19767R;

    /* renamed from: S */
    public String f19768S;

    /* renamed from: T */
    public String f19769T;

    /* renamed from: a */
    public OnOptionsSelectListener f19776a;

    /* renamed from: b */
    public OnTimeSelectListener f19778b;

    /* renamed from: c */
    public View.OnClickListener f19780c;

    /* renamed from: d */
    public OnTimeSelectChangeListener f19782d;

    /* renamed from: e */
    public OnOptionsSelectChangeListener f19784e;

    /* renamed from: f */
    public CustomListener f19786f;

    /* renamed from: g */
    public String f19788g;

    /* renamed from: h */
    public String f19790h;

    /* renamed from: h0 */
    public boolean f19791h0;

    /* renamed from: i */
    public String f19792i;

    /* renamed from: j */
    public int f19794j;

    /* renamed from: k */
    public int f19796k;

    /* renamed from: l */
    public int f19798l;

    /* renamed from: m */
    public int f19800m;

    /* renamed from: n */
    public int f19802n;

    /* renamed from: o */
    public int f19804o;

    /* renamed from: u */
    public Calendar f19810u;

    /* renamed from: v */
    public Calendar f19811v;

    /* renamed from: w */
    public Calendar f19812w;

    /* renamed from: x */
    public int f19813x;

    /* renamed from: y */
    public int f19814y;

    /* renamed from: p */
    public boolean f19805p = false;

    /* renamed from: q */
    public boolean f19806q = false;

    /* renamed from: r */
    public boolean f19807r = false;

    /* renamed from: s */
    public boolean f19808s = false;

    /* renamed from: t */
    public boolean[] f19809t = {true, true, true, false, false, false};

    /* renamed from: z */
    public boolean f19815z = false;

    /* renamed from: A */
    public boolean f19750A = false;

    /* renamed from: P */
    public int f19765P = 17;

    /* renamed from: U */
    public int f19770U = -16417281;

    /* renamed from: V */
    public int f19771V = -16417281;

    /* renamed from: W */
    public int f19772W = -16777216;

    /* renamed from: X */
    public int f19773X = -1;

    /* renamed from: Y */
    public int f19774Y = -657931;

    /* renamed from: Z */
    public int f19775Z = 17;

    /* renamed from: a0 */
    public int f19777a0 = 18;

    /* renamed from: b0 */
    public int f19779b0 = 18;

    /* renamed from: c0 */
    public int f19781c0 = -5723992;

    /* renamed from: d0 */
    public int f19783d0 = -14013910;

    /* renamed from: e0 */
    public int f19785e0 = -2763307;

    /* renamed from: f0 */
    public int f19787f0 = -1;

    /* renamed from: g0 */
    public float f19789g0 = 1.6f;

    /* renamed from: i0 */
    public boolean f19793i0 = true;

    /* renamed from: j0 */
    public boolean f19795j0 = false;

    /* renamed from: k0 */
    public Typeface f19797k0 = Typeface.MONOSPACE;

    /* renamed from: l0 */
    public WheelView.DividerType f19799l0 = WheelView.DividerType.FILL;

    /* renamed from: m0 */
    public int f19801m0 = 9;

    /* renamed from: n0 */
    public boolean f19803n0 = false;

    public PickerOptions(int i) {
        if (i == 1) {
            this.f19763N = R$layout.fq_base_pickerview_options;
        } else {
            this.f19763N = R$layout.fq_pickerview_time;
        }
    }
}
