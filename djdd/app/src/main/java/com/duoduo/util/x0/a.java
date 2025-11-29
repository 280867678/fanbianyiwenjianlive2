package com.duoduo.util.x0;

import a.b.a.g0;
import a.b.a.j;
import a.b.a.k;
import a.b.a.p;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: Toasty.java */
@SuppressLint({"InflateParams"})
/* loaded from: classes.dex */
public class a {
    @k

    /* renamed from: a  reason: collision with root package name */
    private static int f5100a = Color.parseColor(m4197("욶벞\ua7d6ﾹ웓벞\ua7d6").intern());
    @k

    /* renamed from: b  reason: collision with root package name */
    private static int f5101b = Color.parseColor(m4197("욶벜ꞥￏ욥볨Ꞡ").intern());
    @k

    /* renamed from: c  reason: collision with root package name */
    private static int f5102c = Color.parseColor(m4197("욶볫\ua7d6ￊ욤벚ꞥ").intern());
    @k

    /* renamed from: d  reason: collision with root package name */
    private static int f5103d = Color.parseColor(m4197("욶볫Ꞩￇ원볫\ua7d3").intern());
    @k

    /* renamed from: e  reason: collision with root package name */
    private static int f5104e = Color.parseColor(m4197("욶벞\ua7d6ﾾ욬볨Ꞡ").intern());
    @k

    /* renamed from: f  reason: collision with root package name */
    private static int f5105f = Color.parseColor(m4197("욶볫ꞥￌ월볫\ua7d5").intern());

    /* renamed from: g  reason: collision with root package name */
    private static final Typeface f5106g = Typeface.create(m4197("웦벹ꟾﾌ울벫\ua7f5ﾍ웼벾\ua7bdﾜ웺벶\ua7f4ﾚ웻벫\ua7f5ﾛ").intern(), 0);

    /* renamed from: h  reason: collision with root package name */
    private static Typeface f5107h = f5106g;

    /* renamed from: i  reason: collision with root package name */
    private static int f5108i = 16;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f5109j = true;

    /* compiled from: Toasty.java */
    /* renamed from: com.duoduo.util.x0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0117a {
        @k

        /* renamed from: a  reason: collision with root package name */
        private int f5110a = a.f5100a;
        @k

        /* renamed from: b  reason: collision with root package name */
        private int f5111b = a.f5101b;
        @k

        /* renamed from: c  reason: collision with root package name */
        private int f5112c = a.f5102c;
        @k

        /* renamed from: d  reason: collision with root package name */
        private int f5113d = a.f5103d;
        @k

        /* renamed from: e  reason: collision with root package name */
        private int f5114e = a.f5104e;

        /* renamed from: f  reason: collision with root package name */
        private Typeface f5115f = a.f5107h;

        /* renamed from: g  reason: collision with root package name */
        private int f5116g = a.f5108i;

        /* renamed from: h  reason: collision with root package name */
        private boolean f5117h = a.f5109j;

        private C0117a() {
        }

        @j
        public static C0117a b() {
            return new C0117a();
        }

        public static void c() {
            int unused = a.f5100a = Color.parseColor(m4199("祽렆됆ﾹ礘렆됆").intern());
            int unused2 = a.f5101b = Color.parseColor(m4199("祽렄둵ￏ祮롰둰").intern());
            int unused3 = a.f5102c = Color.parseColor(m4199("祽롳됆ￊ祯렂둵").intern());
            int unused4 = a.f5103d = Color.parseColor(m4199("祽롳둸ￇ礛롳됃").intern());
            int unused5 = a.f5104e = Color.parseColor(m4199("祽렆됆ﾾ祧롰둰").intern());
            Typeface unused6 = a.f5107h = a.f5106g;
            int unused7 = a.f5108i = 16;
            boolean unused8 = a.f5109j = true;
        }

        /* renamed from: ًًًًٍٍٍَِِْٜٕٜٖٖٕٓٔٙٚ٘٘٘ٓٛٞٞٗٗٚٙٞٛٓٞٓٙٔٙ  reason: not valid java name and contains not printable characters */
        private static String m4199(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31070));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47168));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46144));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍُُُِِِّّٕٟٟٟٕٜٖٜٜٖٙ٘ٚ٘ٔٗٚٙٓٛ٘ٚ٘ٔٓٓ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m4200(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2089077092);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @j
        public C0117a a(@k int i2) {
            this.f5111b = i2;
            return this;
        }

        @j
        public C0117a d(@k int i2) {
            this.f5110a = i2;
            return this;
        }

        @j
        public C0117a e(int i2) {
            this.f5116g = i2;
            return this;
        }

        @j
        public C0117a f(@k int i2) {
            this.f5114e = i2;
            return this;
        }

        @j
        public C0117a a(@g0 Typeface typeface) {
            this.f5115f = typeface;
            return this;
        }

        @j
        public C0117a b(@k int i2) {
            this.f5112c = i2;
            return this;
        }

        @j
        public C0117a a(boolean z) {
            this.f5117h = z;
            return this;
        }

        public void a() {
            int unused = a.f5100a = this.f5110a;
            int unused2 = a.f5101b = this.f5111b;
            int unused3 = a.f5102c = this.f5112c;
            int unused4 = a.f5103d = this.f5113d;
            int unused5 = a.f5104e = this.f5114e;
            Typeface unused6 = a.f5107h = this.f5115f;
            int unused7 = a.f5108i = this.f5116g;
            boolean unused8 = a.f5109j = this.f5117h;
        }

        @j
        public C0117a c(@k int i2) {
            this.f5113d = i2;
            return this;
        }
    }

    private a() {
    }

    /* renamed from: ًًٌٍٍٍَُُّّّّْْْْٖٜٜٜٖٟٟٖٙٙٞٝٚٛٚٞٚٗٔٛٗٛٙ  reason: not valid java name and contains not printable characters */
    private static String m4197(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50837));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48344));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42896));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍٍَُُِِْٜٜٜٟٕٖٜٖٟٕٙٗٛٓٔٛٝٚٗٛٓٓٔٔ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m4198(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1986842600;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @j
    public static Toast b(@g0 Context context, @g0 CharSequence charSequence) {
        return b(context, charSequence, 0, true);
    }

    @j
    public static Toast c(@g0 Context context, @g0 CharSequence charSequence) {
        return a(context, charSequence, 0, (Drawable) null, false);
    }

    @j
    public static Toast d(@g0 Context context, @g0 CharSequence charSequence, int i2, boolean z) {
        return a(context, charSequence, b.a(context, m4198(-1746867482)), f5104e, i2, z, true);
    }

    @j
    public static Toast e(@g0 Context context, @g0 CharSequence charSequence) {
        return d(context, charSequence, 0, true);
    }

    @j
    public static Toast b(@g0 Context context, @g0 CharSequence charSequence, int i2) {
        return b(context, charSequence, i2, true);
    }

    @j
    public static Toast c(@g0 Context context, @g0 CharSequence charSequence, int i2) {
        return a(context, charSequence, i2, (Drawable) null, false);
    }

    @j
    public static Toast d(@g0 Context context, @g0 CharSequence charSequence) {
        return c(context, charSequence, 0, true);
    }

    @j
    public static Toast e(@g0 Context context, @g0 CharSequence charSequence, int i2) {
        return d(context, charSequence, i2, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, Drawable drawable) {
        return a(context, charSequence, 0, drawable, true);
    }

    @j
    public static Toast b(@g0 Context context, @g0 CharSequence charSequence, int i2, boolean z) {
        return a(context, charSequence, b.a(context, m4198(-1746867495)), f5102c, i2, z, true);
    }

    @j
    public static Toast c(@g0 Context context, @g0 CharSequence charSequence, int i2, boolean z) {
        return a(context, charSequence, b.a(context, m4198(-1746867925)), f5103d, i2, z, true);
    }

    @j
    public static Toast d(@g0 Context context, @g0 CharSequence charSequence, int i2) {
        return c(context, charSequence, i2, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, int i2, Drawable drawable) {
        return a(context, charSequence, i2, drawable, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, int i2, Drawable drawable, boolean z) {
        return a(context, charSequence, drawable, f5105f, i2, z, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence) {
        return a(context, charSequence, 0, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, int i2) {
        return a(context, charSequence, i2, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, int i2, boolean z) {
        return a(context, charSequence, b.a(context, m4198(-1746867921)), f5101b, i2, z, true);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, Drawable drawable, int i2, boolean z) {
        return a(context, charSequence, drawable, -1, i2, z, false);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, @p int i2, @k int i3, int i4, boolean z, boolean z2) {
        return a(context, charSequence, b.a(context, i2), i3, i4, z, z2);
    }

    @j
    public static Toast a(@g0 Context context, @g0 CharSequence charSequence, Drawable drawable, @k int i2, int i3, boolean z, boolean z2) {
        Drawable drawable2;
        Toast toast = new Toast(context);
        View inflate = ((LayoutInflater) context.getSystemService(m4197("웹벹\ua7e9ﾐ웠벬\ua7cfﾖ웻벾ꟼﾞ웡벽\ua7e2").intern())).inflate(m4198(-1746605632), (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.toast_icon);
        TextView textView = (TextView) inflate.findViewById(R.id.toast_text);
        if (z2) {
            drawable2 = b.b(context, i2);
        } else {
            drawable2 = b.a(context, m4198(-1746867082));
        }
        b.a(inflate, drawable2);
        if (!z) {
            imageView.setVisibility(8);
        } else if (drawable != null) {
            if (f5109j) {
                drawable = b.a(drawable, f5100a);
            }
            b.a(imageView, drawable);
        } else {
            throw new IllegalArgumentException(m4197("월벮ꟿﾖ웱본\ua7e0ﾞ웦벫ꟹﾑ웲본\ua7b7ﾖ웶벷ꟾ\uffd8욵벹\ua7e3\uffdf웻벭ꟼﾓ욵벱\ua7f6\uffdf욲벯ꟹﾋ웽벑\ua7f3ﾐ웻볿\ua7b0ﾖ웦본\ua7e3ﾚ웡본\ua7e4ﾐ욵벬\ua7e2ﾊ웰").intern());
        }
        textView.setTextColor(f5100a);
        textView.setText(charSequence);
        textView.setTypeface(f5107h);
        textView.setTextSize(2, f5108i);
        toast.setView(inflate);
        toast.setDuration(i3);
        return toast;
    }
}
