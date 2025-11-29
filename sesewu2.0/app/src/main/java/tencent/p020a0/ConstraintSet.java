package tencent.p020a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.Guideline;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import tencent.p581s.C5249a;
import tencent.p583s1.outline;
import tencent.p674v.Easing;
import tv.danmaku.ijk.media.exo2.C7298R;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.a0.c */
/* loaded from: classes.dex */
public class ConstraintSet {

    /* renamed from: d */
    public static final int[] f5154d = {0, 4, 8};

    /* renamed from: e */
    public static SparseIntArray f5155e;

    /* renamed from: a */
    public HashMap<String, ConstraintAttribute> f5156a = new HashMap<>();

    /* renamed from: b */
    public boolean f5157b = true;

    /* renamed from: c */
    public HashMap<Integer, C0814a> f5158c = new HashMap<>();

    /* compiled from: ConstraintSet.java */
    /* renamed from: tencent.a0.c$a */
    /* loaded from: classes.dex */
    public static class C0814a {

        /* renamed from: a */
        public int f5159a;

        /* renamed from: b */
        public final C0817d f5160b = new C0817d();

        /* renamed from: c */
        public final C0816c f5161c = new C0816c();

        /* renamed from: d */
        public final C0815b f5162d = new C0815b();

        /* renamed from: e */
        public final C0818e f5163e = new C0818e();

        /* renamed from: f */
        public HashMap<String, ConstraintAttribute> f5164f = new HashMap<>();

        /* renamed from: a */
        public void m9939a(ConstraintLayout.C0102a aVar) {
            C0815b bVar = this.f5162d;
            aVar.f735d = bVar.f5206h;
            aVar.f737e = bVar.f5208i;
            aVar.f739f = bVar.f5210j;
            aVar.f741g = bVar.f5212k;
            aVar.f743h = bVar.f5213l;
            aVar.f745i = bVar.f5214m;
            aVar.f747j = bVar.f5215n;
            aVar.f749k = bVar.f5216o;
            aVar.f751l = bVar.f5217p;
            aVar.f756p = bVar.f5218q;
            aVar.f757q = bVar.f5219r;
            aVar.f758r = bVar.f5220s;
            aVar.f759s = bVar.f5221t;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = bVar.f5169D;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = bVar.f5170E;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = bVar.f5171F;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = bVar.f5172G;
            aVar.f764x = bVar.f5180O;
            aVar.f765y = bVar.f5179N;
            aVar.f761u = bVar.f5176K;
            aVar.f763w = bVar.f5178M;
            aVar.f766z = bVar.f5222u;
            aVar.f703A = bVar.f5223v;
            aVar.f753m = bVar.f5225x;
            aVar.f754n = bVar.f5226y;
            C0815b bVar2 = this.f5162d;
            aVar.f755o = bVar2.f5227z;
            aVar.f704B = bVar2.f5224w;
            aVar.f718P = bVar2.f5166A;
            aVar.f719Q = bVar2.f5167B;
            aVar.f707E = bVar2.f5181P;
            aVar.f706D = bVar2.f5182Q;
            aVar.f709G = bVar2.f5184S;
            aVar.f708F = bVar2.f5183R;
            aVar.f721S = bVar2.f5207h0;
            aVar.f722T = bVar2.f5209i0;
            aVar.f710H = bVar2.f5185T;
            aVar.f711I = bVar2.f5186U;
            aVar.f714L = bVar2.f5187V;
            aVar.f715M = bVar2.f5188W;
            aVar.f712J = bVar2.f5189X;
            aVar.f713K = bVar2.f5190Y;
            aVar.f716N = bVar2.f5191Z;
            aVar.f717O = bVar2.f5193a0;
            aVar.f720R = bVar2.f5168C;
            aVar.f733c = bVar2.f5204g;
            aVar.f729a = bVar2.f5200e;
            aVar.f731b = bVar2.f5202f;
            ((ViewGroup.MarginLayoutParams) aVar).width = bVar2.f5196c;
            ((ViewGroup.MarginLayoutParams) aVar).height = bVar2.f5198d;
            String str = bVar2.f5205g0;
            if (str != null) {
                aVar.f723U = str;
            }
            aVar.setMarginStart(this.f5162d.f5174I);
            aVar.setMarginEnd(this.f5162d.f5173H);
            aVar.m12367a();
        }

        /* renamed from: b */
        public final void m9938b(int i, ConstraintLayout.C0102a aVar) {
            this.f5159a = i;
            C0815b bVar = this.f5162d;
            bVar.f5206h = aVar.f735d;
            bVar.f5208i = aVar.f737e;
            bVar.f5210j = aVar.f739f;
            bVar.f5212k = aVar.f741g;
            bVar.f5213l = aVar.f743h;
            bVar.f5214m = aVar.f745i;
            bVar.f5215n = aVar.f747j;
            bVar.f5216o = aVar.f749k;
            bVar.f5217p = aVar.f751l;
            bVar.f5218q = aVar.f756p;
            bVar.f5219r = aVar.f757q;
            bVar.f5220s = aVar.f758r;
            bVar.f5221t = aVar.f759s;
            bVar.f5222u = aVar.f766z;
            bVar.f5223v = aVar.f703A;
            bVar.f5224w = aVar.f704B;
            bVar.f5225x = aVar.f753m;
            bVar.f5226y = aVar.f754n;
            bVar.f5227z = aVar.f755o;
            bVar.f5166A = aVar.f718P;
            bVar.f5167B = aVar.f719Q;
            bVar.f5168C = aVar.f720R;
            bVar.f5204g = aVar.f733c;
            bVar.f5200e = aVar.f729a;
            bVar.f5202f = aVar.f731b;
            C0815b bVar2 = this.f5162d;
            bVar2.f5196c = ((ViewGroup.MarginLayoutParams) aVar).width;
            bVar2.f5198d = ((ViewGroup.MarginLayoutParams) aVar).height;
            bVar2.f5169D = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            bVar2.f5170E = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            bVar2.f5171F = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            bVar2.f5172G = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            bVar2.f5181P = aVar.f707E;
            bVar2.f5182Q = aVar.f706D;
            bVar2.f5184S = aVar.f709G;
            bVar2.f5183R = aVar.f708F;
            bVar2.f5207h0 = aVar.f721S;
            bVar2.f5209i0 = aVar.f722T;
            bVar2.f5185T = aVar.f710H;
            bVar2.f5186U = aVar.f711I;
            bVar2.f5187V = aVar.f714L;
            bVar2.f5188W = aVar.f715M;
            bVar2.f5189X = aVar.f712J;
            bVar2.f5190Y = aVar.f713K;
            bVar2.f5191Z = aVar.f716N;
            bVar2.f5193a0 = aVar.f717O;
            bVar2.f5205g0 = aVar.f723U;
            bVar2.f5176K = aVar.f761u;
            bVar2.f5178M = aVar.f763w;
            bVar2.f5175J = aVar.f760t;
            bVar2.f5177L = aVar.f762v;
            C0815b bVar3 = this.f5162d;
            bVar3.f5180O = aVar.f764x;
            bVar3.f5179N = aVar.f765y;
            bVar3.f5173H = aVar.getMarginEnd();
            this.f5162d.f5174I = aVar.getMarginStart();
        }

        /* renamed from: c */
        public final void m9937c(int i, Constraints.C0105a aVar) {
            m9938b(i, aVar);
            this.f5160b.f5239d = aVar.f776m0;
            C0818e eVar = this.f5163e;
            eVar.f5243b = aVar.f779p0;
            eVar.f5244c = aVar.f780q0;
            eVar.f5245d = aVar.f781r0;
            eVar.f5246e = aVar.f782s0;
            eVar.f5247f = aVar.f783t0;
            eVar.f5248g = aVar.f784u0;
            eVar.f5249h = aVar.f785v0;
            eVar.f5250i = aVar.f786w0;
            eVar.f5251j = aVar.f787x0;
            eVar.f5252k = aVar.f788y0;
            eVar.f5254m = aVar.f778o0;
            eVar.f5253l = aVar.f777n0;
        }

        public Object clone() {
            C0814a aVar = new C0814a();
            aVar.f5162d.m9936a(this.f5162d);
            aVar.f5161c.m9934a(this.f5161c);
            aVar.f5160b.m9932a(this.f5160b);
            aVar.f5163e.m9930a(this.f5163e);
            aVar.f5159a = this.f5159a;
            return aVar;
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: tencent.a0.c$b */
    /* loaded from: classes.dex */
    public static class C0815b {

        /* renamed from: k0 */
        public static SparseIntArray f5165k0;

        /* renamed from: c */
        public int f5196c;

        /* renamed from: d */
        public int f5198d;

        /* renamed from: e0 */
        public int[] f5201e0;

        /* renamed from: f0 */
        public String f5203f0;

        /* renamed from: g0 */
        public String f5205g0;

        /* renamed from: a */
        public boolean f5192a = false;

        /* renamed from: b */
        public boolean f5194b = false;

        /* renamed from: e */
        public int f5200e = -1;

        /* renamed from: f */
        public int f5202f = -1;

        /* renamed from: g */
        public float f5204g = -1.0f;

        /* renamed from: h */
        public int f5206h = -1;

        /* renamed from: i */
        public int f5208i = -1;

        /* renamed from: j */
        public int f5210j = -1;

        /* renamed from: k */
        public int f5212k = -1;

        /* renamed from: l */
        public int f5213l = -1;

        /* renamed from: m */
        public int f5214m = -1;

        /* renamed from: n */
        public int f5215n = -1;

        /* renamed from: o */
        public int f5216o = -1;

        /* renamed from: p */
        public int f5217p = -1;

        /* renamed from: q */
        public int f5218q = -1;

        /* renamed from: r */
        public int f5219r = -1;

        /* renamed from: s */
        public int f5220s = -1;

        /* renamed from: t */
        public int f5221t = -1;

        /* renamed from: u */
        public float f5222u = 0.5f;

        /* renamed from: v */
        public float f5223v = 0.5f;

        /* renamed from: w */
        public String f5224w = null;

        /* renamed from: x */
        public int f5225x = -1;

        /* renamed from: y */
        public int f5226y = 0;

        /* renamed from: z */
        public float f5227z = 0.0f;

        /* renamed from: A */
        public int f5166A = -1;

        /* renamed from: B */
        public int f5167B = -1;

        /* renamed from: C */
        public int f5168C = -1;

        /* renamed from: D */
        public int f5169D = -1;

        /* renamed from: E */
        public int f5170E = -1;

        /* renamed from: F */
        public int f5171F = -1;

        /* renamed from: G */
        public int f5172G = -1;

        /* renamed from: H */
        public int f5173H = -1;

        /* renamed from: I */
        public int f5174I = -1;

        /* renamed from: J */
        public int f5175J = -1;

        /* renamed from: K */
        public int f5176K = -1;

        /* renamed from: L */
        public int f5177L = -1;

        /* renamed from: M */
        public int f5178M = -1;

        /* renamed from: N */
        public int f5179N = -1;

        /* renamed from: O */
        public int f5180O = -1;

        /* renamed from: P */
        public float f5181P = -1.0f;

        /* renamed from: Q */
        public float f5182Q = -1.0f;

        /* renamed from: R */
        public int f5183R = 0;

        /* renamed from: S */
        public int f5184S = 0;

        /* renamed from: T */
        public int f5185T = 0;

        /* renamed from: U */
        public int f5186U = 0;

        /* renamed from: V */
        public int f5187V = -1;

        /* renamed from: W */
        public int f5188W = -1;

        /* renamed from: X */
        public int f5189X = -1;

        /* renamed from: Y */
        public int f5190Y = -1;

        /* renamed from: Z */
        public float f5191Z = 1.0f;

        /* renamed from: a0 */
        public float f5193a0 = 1.0f;

        /* renamed from: b0 */
        public int f5195b0 = -1;

        /* renamed from: c0 */
        public int f5197c0 = 0;

        /* renamed from: d0 */
        public int f5199d0 = -1;

        /* renamed from: h0 */
        public boolean f5207h0 = false;

        /* renamed from: i0 */
        public boolean f5209i0 = false;

        /* renamed from: j0 */
        public boolean f5211j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5165k0 = sparseIntArray;
            sparseIntArray.append(38, 24);
            f5165k0.append(39, 25);
            f5165k0.append(41, 28);
            f5165k0.append(42, 29);
            f5165k0.append(47, 35);
            f5165k0.append(46, 34);
            f5165k0.append(20, 4);
            f5165k0.append(19, 3);
            f5165k0.append(17, 1);
            f5165k0.append(55, 6);
            f5165k0.append(56, 7);
            f5165k0.append(27, 17);
            f5165k0.append(28, 18);
            f5165k0.append(29, 19);
            f5165k0.append(0, 26);
            f5165k0.append(43, 31);
            f5165k0.append(44, 32);
            f5165k0.append(26, 10);
            f5165k0.append(25, 9);
            f5165k0.append(59, 13);
            f5165k0.append(62, 16);
            f5165k0.append(60, 14);
            f5165k0.append(57, 11);
            f5165k0.append(61, 15);
            f5165k0.append(58, 12);
            f5165k0.append(50, 38);
            f5165k0.append(36, 37);
            f5165k0.append(35, 39);
            f5165k0.append(49, 40);
            f5165k0.append(34, 20);
            f5165k0.append(48, 36);
            f5165k0.append(24, 5);
            f5165k0.append(37, 76);
            f5165k0.append(45, 76);
            f5165k0.append(40, 76);
            f5165k0.append(18, 76);
            f5165k0.append(16, 76);
            f5165k0.append(3, 23);
            f5165k0.append(5, 27);
            f5165k0.append(7, 30);
            f5165k0.append(8, 8);
            f5165k0.append(4, 33);
            f5165k0.append(6, 2);
            f5165k0.append(1, 22);
            f5165k0.append(2, 21);
            f5165k0.append(21, 61);
            f5165k0.append(23, 62);
            f5165k0.append(22, 63);
            f5165k0.append(54, 69);
            f5165k0.append(33, 70);
            f5165k0.append(12, 71);
            f5165k0.append(10, 72);
            f5165k0.append(11, 73);
            f5165k0.append(13, 74);
            f5165k0.append(9, 75);
        }

        /* renamed from: a */
        public void m9936a(C0815b bVar) {
            this.f5192a = bVar.f5192a;
            this.f5196c = bVar.f5196c;
            this.f5194b = bVar.f5194b;
            this.f5198d = bVar.f5198d;
            this.f5200e = bVar.f5200e;
            this.f5202f = bVar.f5202f;
            this.f5204g = bVar.f5204g;
            this.f5206h = bVar.f5206h;
            this.f5208i = bVar.f5208i;
            this.f5210j = bVar.f5210j;
            this.f5212k = bVar.f5212k;
            this.f5213l = bVar.f5213l;
            this.f5214m = bVar.f5214m;
            this.f5215n = bVar.f5215n;
            this.f5216o = bVar.f5216o;
            this.f5217p = bVar.f5217p;
            this.f5218q = bVar.f5218q;
            this.f5219r = bVar.f5219r;
            this.f5220s = bVar.f5220s;
            this.f5221t = bVar.f5221t;
            this.f5222u = bVar.f5222u;
            this.f5223v = bVar.f5223v;
            this.f5224w = bVar.f5224w;
            this.f5225x = bVar.f5225x;
            this.f5226y = bVar.f5226y;
            this.f5227z = bVar.f5227z;
            this.f5166A = bVar.f5166A;
            this.f5167B = bVar.f5167B;
            this.f5168C = bVar.f5168C;
            this.f5169D = bVar.f5169D;
            this.f5170E = bVar.f5170E;
            this.f5171F = bVar.f5171F;
            this.f5172G = bVar.f5172G;
            this.f5173H = bVar.f5173H;
            this.f5174I = bVar.f5174I;
            this.f5175J = bVar.f5175J;
            this.f5176K = bVar.f5176K;
            this.f5177L = bVar.f5177L;
            this.f5178M = bVar.f5178M;
            this.f5179N = bVar.f5179N;
            this.f5180O = bVar.f5180O;
            this.f5181P = bVar.f5181P;
            this.f5182Q = bVar.f5182Q;
            this.f5183R = bVar.f5183R;
            this.f5184S = bVar.f5184S;
            this.f5185T = bVar.f5185T;
            this.f5186U = bVar.f5186U;
            this.f5187V = bVar.f5187V;
            this.f5188W = bVar.f5188W;
            this.f5189X = bVar.f5189X;
            this.f5190Y = bVar.f5190Y;
            this.f5191Z = bVar.f5191Z;
            this.f5193a0 = bVar.f5193a0;
            this.f5195b0 = bVar.f5195b0;
            this.f5197c0 = bVar.f5197c0;
            this.f5199d0 = bVar.f5199d0;
            this.f5205g0 = bVar.f5205g0;
            int[] iArr = bVar.f5201e0;
            if (iArr != null) {
                this.f5201e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f5201e0 = null;
            }
            this.f5203f0 = bVar.f5203f0;
            this.f5207h0 = bVar.f5207h0;
            this.f5209i0 = bVar.f5209i0;
            this.f5211j0 = bVar.f5211j0;
        }

        /* renamed from: b */
        public void m9935b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5266l);
            this.f5194b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                int i2 = f5165k0.get(index);
                if (i2 == 80) {
                    this.f5207h0 = obtainStyledAttributes.getBoolean(index, this.f5207h0);
                } else if (i2 != 81) {
                    switch (i2) {
                        case 1:
                            int i3 = this.f5217p;
                            int[] iArr = ConstraintSet.f5154d;
                            int resourceId = obtainStyledAttributes.getResourceId(index, i3);
                            if (resourceId == -1) {
                                resourceId = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5217p = resourceId;
                            continue;
                        case 2:
                            this.f5172G = obtainStyledAttributes.getDimensionPixelSize(index, this.f5172G);
                            continue;
                        case 3:
                            int i4 = this.f5216o;
                            int[] iArr2 = ConstraintSet.f5154d;
                            int resourceId2 = obtainStyledAttributes.getResourceId(index, i4);
                            if (resourceId2 == -1) {
                                resourceId2 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5216o = resourceId2;
                            continue;
                        case 4:
                            int i5 = this.f5215n;
                            int[] iArr3 = ConstraintSet.f5154d;
                            int resourceId3 = obtainStyledAttributes.getResourceId(index, i5);
                            if (resourceId3 == -1) {
                                resourceId3 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5215n = resourceId3;
                            continue;
                        case 5:
                            this.f5224w = obtainStyledAttributes.getString(index);
                            continue;
                        case 6:
                            this.f5166A = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5166A);
                            continue;
                        case 7:
                            this.f5167B = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5167B);
                            continue;
                        case 8:
                            this.f5173H = obtainStyledAttributes.getDimensionPixelSize(index, this.f5173H);
                            continue;
                        case 9:
                            int i6 = this.f5221t;
                            int[] iArr4 = ConstraintSet.f5154d;
                            int resourceId4 = obtainStyledAttributes.getResourceId(index, i6);
                            if (resourceId4 == -1) {
                                resourceId4 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5221t = resourceId4;
                            continue;
                        case 10:
                            int i7 = this.f5220s;
                            int[] iArr5 = ConstraintSet.f5154d;
                            int resourceId5 = obtainStyledAttributes.getResourceId(index, i7);
                            if (resourceId5 == -1) {
                                resourceId5 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5220s = resourceId5;
                            continue;
                        case 11:
                            this.f5178M = obtainStyledAttributes.getDimensionPixelSize(index, this.f5178M);
                            continue;
                        case 12:
                            this.f5179N = obtainStyledAttributes.getDimensionPixelSize(index, this.f5179N);
                            continue;
                        case 13:
                            this.f5175J = obtainStyledAttributes.getDimensionPixelSize(index, this.f5175J);
                            continue;
                        case 14:
                            this.f5177L = obtainStyledAttributes.getDimensionPixelSize(index, this.f5177L);
                            continue;
                        case 15:
                            this.f5180O = obtainStyledAttributes.getDimensionPixelSize(index, this.f5180O);
                            continue;
                        case 16:
                            this.f5176K = obtainStyledAttributes.getDimensionPixelSize(index, this.f5176K);
                            continue;
                        case 17:
                            this.f5200e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5200e);
                            continue;
                        case 18:
                            this.f5202f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5202f);
                            continue;
                        case 19:
                            this.f5204g = obtainStyledAttributes.getFloat(index, this.f5204g);
                            continue;
                        case 20:
                            this.f5222u = obtainStyledAttributes.getFloat(index, this.f5222u);
                            continue;
                        case 21:
                            this.f5198d = obtainStyledAttributes.getLayoutDimension(index, this.f5198d);
                            continue;
                        case 22:
                            this.f5196c = obtainStyledAttributes.getLayoutDimension(index, this.f5196c);
                            continue;
                        case 23:
                            this.f5169D = obtainStyledAttributes.getDimensionPixelSize(index, this.f5169D);
                            continue;
                        case 24:
                            int i8 = this.f5206h;
                            int[] iArr6 = ConstraintSet.f5154d;
                            int resourceId6 = obtainStyledAttributes.getResourceId(index, i8);
                            if (resourceId6 == -1) {
                                resourceId6 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5206h = resourceId6;
                            continue;
                        case 25:
                            int i9 = this.f5208i;
                            int[] iArr7 = ConstraintSet.f5154d;
                            int resourceId7 = obtainStyledAttributes.getResourceId(index, i9);
                            if (resourceId7 == -1) {
                                resourceId7 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5208i = resourceId7;
                            continue;
                        case 26:
                            this.f5168C = obtainStyledAttributes.getInt(index, this.f5168C);
                            continue;
                        case 27:
                            this.f5170E = obtainStyledAttributes.getDimensionPixelSize(index, this.f5170E);
                            continue;
                        case 28:
                            int i10 = this.f5210j;
                            int[] iArr8 = ConstraintSet.f5154d;
                            int resourceId8 = obtainStyledAttributes.getResourceId(index, i10);
                            if (resourceId8 == -1) {
                                resourceId8 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5210j = resourceId8;
                            continue;
                        case 29:
                            int i11 = this.f5212k;
                            int[] iArr9 = ConstraintSet.f5154d;
                            int resourceId9 = obtainStyledAttributes.getResourceId(index, i11);
                            if (resourceId9 == -1) {
                                resourceId9 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5212k = resourceId9;
                            continue;
                        case 30:
                            this.f5174I = obtainStyledAttributes.getDimensionPixelSize(index, this.f5174I);
                            continue;
                        case 31:
                            int i12 = this.f5218q;
                            int[] iArr10 = ConstraintSet.f5154d;
                            int resourceId10 = obtainStyledAttributes.getResourceId(index, i12);
                            if (resourceId10 == -1) {
                                resourceId10 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5218q = resourceId10;
                            continue;
                        case 32:
                            int i13 = this.f5219r;
                            int[] iArr11 = ConstraintSet.f5154d;
                            int resourceId11 = obtainStyledAttributes.getResourceId(index, i13);
                            if (resourceId11 == -1) {
                                resourceId11 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5219r = resourceId11;
                            continue;
                        case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                            this.f5171F = obtainStyledAttributes.getDimensionPixelSize(index, this.f5171F);
                            continue;
                        case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                            int i14 = this.f5214m;
                            int[] iArr12 = ConstraintSet.f5154d;
                            int resourceId12 = obtainStyledAttributes.getResourceId(index, i14);
                            if (resourceId12 == -1) {
                                resourceId12 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5214m = resourceId12;
                            continue;
                        case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                            int i15 = this.f5213l;
                            int[] iArr13 = ConstraintSet.f5154d;
                            int resourceId13 = obtainStyledAttributes.getResourceId(index, i15);
                            if (resourceId13 == -1) {
                                resourceId13 = obtainStyledAttributes.getInt(index, -1);
                            }
                            this.f5213l = resourceId13;
                            continue;
                        case 36:
                            this.f5223v = obtainStyledAttributes.getFloat(index, this.f5223v);
                            continue;
                        case 37:
                            this.f5182Q = obtainStyledAttributes.getFloat(index, this.f5182Q);
                            continue;
                        case 38:
                            this.f5181P = obtainStyledAttributes.getFloat(index, this.f5181P);
                            continue;
                        case 39:
                            this.f5183R = obtainStyledAttributes.getInt(index, this.f5183R);
                            continue;
                        case 40:
                            this.f5184S = obtainStyledAttributes.getInt(index, this.f5184S);
                            continue;
                        default:
                            switch (i2) {
                                case 54:
                                    this.f5185T = obtainStyledAttributes.getInt(index, this.f5185T);
                                    continue;
                                case 55:
                                    this.f5186U = obtainStyledAttributes.getInt(index, this.f5186U);
                                    continue;
                                case 56:
                                    this.f5187V = obtainStyledAttributes.getDimensionPixelSize(index, this.f5187V);
                                    continue;
                                case 57:
                                    this.f5188W = obtainStyledAttributes.getDimensionPixelSize(index, this.f5188W);
                                    continue;
                                case 58:
                                    this.f5189X = obtainStyledAttributes.getDimensionPixelSize(index, this.f5189X);
                                    continue;
                                case 59:
                                    this.f5190Y = obtainStyledAttributes.getDimensionPixelSize(index, this.f5190Y);
                                    continue;
                                default:
                                    switch (i2) {
                                        case 61:
                                            int i16 = this.f5225x;
                                            int[] iArr14 = ConstraintSet.f5154d;
                                            int resourceId14 = obtainStyledAttributes.getResourceId(index, i16);
                                            if (resourceId14 == -1) {
                                                resourceId14 = obtainStyledAttributes.getInt(index, -1);
                                            }
                                            this.f5225x = resourceId14;
                                            continue;
                                        case 62:
                                            this.f5226y = obtainStyledAttributes.getDimensionPixelSize(index, this.f5226y);
                                            continue;
                                        case 63:
                                            this.f5227z = obtainStyledAttributes.getFloat(index, this.f5227z);
                                            continue;
                                        default:
                                            switch (i2) {
                                                case 69:
                                                    this.f5191Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case ModuleDescriptor.MODULE_VERSION /* 70 */:
                                                    this.f5193a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.f5195b0 = obtainStyledAttributes.getInt(index, this.f5195b0);
                                                    continue;
                                                case 73:
                                                    this.f5197c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f5197c0);
                                                    continue;
                                                case 74:
                                                    this.f5203f0 = obtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.f5211j0 = obtainStyledAttributes.getBoolean(index, this.f5211j0);
                                                    continue;
                                                case 76:
                                                    StringBuilder T = outline.m3646T("unused attribute 0x");
                                                    T.append(Integer.toHexString(index));
                                                    T.append("   ");
                                                    T.append(f5165k0.get(index));
                                                    Log.w("ConstraintSet", T.toString());
                                                    continue;
                                                case IjkMediaMeta.FF_PROFILE_H264_MAIN /* 77 */:
                                                    this.f5205g0 = obtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    StringBuilder T2 = outline.m3646T("Unknown attribute 0x");
                                                    T2.append(Integer.toHexString(index));
                                                    T2.append("   ");
                                                    T2.append(f5165k0.get(index));
                                                    Log.w("ConstraintSet", T2.toString());
                                                    continue;
                                                    continue;
                                                    continue;
                                                    continue;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f5209i0 = obtainStyledAttributes.getBoolean(index, this.f5209i0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: tencent.a0.c$c */
    /* loaded from: classes.dex */
    public static class C0816c {

        /* renamed from: h */
        public static SparseIntArray f5228h;

        /* renamed from: a */
        public boolean f5229a = false;

        /* renamed from: b */
        public int f5230b = -1;

        /* renamed from: c */
        public String f5231c = null;

        /* renamed from: d */
        public int f5232d = -1;

        /* renamed from: e */
        public int f5233e = 0;

        /* renamed from: f */
        public float f5234f = Float.NaN;

        /* renamed from: g */
        public float f5235g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5228h = sparseIntArray;
            sparseIntArray.append(2, 1);
            f5228h.append(4, 2);
            f5228h.append(5, 3);
            f5228h.append(1, 4);
            f5228h.append(0, 5);
            f5228h.append(3, 6);
        }

        /* renamed from: a */
        public void m9934a(C0816c cVar) {
            this.f5229a = cVar.f5229a;
            this.f5230b = cVar.f5230b;
            this.f5231c = cVar.f5231c;
            this.f5232d = cVar.f5232d;
            this.f5233e = cVar.f5233e;
            this.f5235g = cVar.f5235g;
            this.f5234f = cVar.f5234f;
        }

        /* renamed from: b */
        public void m9933b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5268n);
            this.f5229a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f5228h.get(index)) {
                    case 1:
                        this.f5235g = obtainStyledAttributes.getFloat(index, this.f5235g);
                        break;
                    case 2:
                        this.f5232d = obtainStyledAttributes.getInt(index, this.f5232d);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f5231c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f5231c = Easing.f21608c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f5233e = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        int i2 = this.f5230b;
                        int[] iArr = ConstraintSet.f5154d;
                        int resourceId = obtainStyledAttributes.getResourceId(index, i2);
                        if (resourceId == -1) {
                            resourceId = obtainStyledAttributes.getInt(index, -1);
                        }
                        this.f5230b = resourceId;
                        break;
                    case 6:
                        this.f5234f = obtainStyledAttributes.getFloat(index, this.f5234f);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: tencent.a0.c$d */
    /* loaded from: classes.dex */
    public static class C0817d {

        /* renamed from: a */
        public boolean f5236a = false;

        /* renamed from: b */
        public int f5237b = 0;

        /* renamed from: c */
        public int f5238c = 0;

        /* renamed from: d */
        public float f5239d = 1.0f;

        /* renamed from: e */
        public float f5240e = Float.NaN;

        /* renamed from: a */
        public void m9932a(C0817d dVar) {
            this.f5236a = dVar.f5236a;
            this.f5237b = dVar.f5237b;
            this.f5239d = dVar.f5239d;
            this.f5240e = dVar.f5240e;
            this.f5238c = dVar.f5238c;
        }

        /* renamed from: b */
        public void m9931b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5275u);
            this.f5236a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.f5239d = obtainStyledAttributes.getFloat(index, this.f5239d);
                } else if (index == 0) {
                    int i2 = obtainStyledAttributes.getInt(index, this.f5237b);
                    this.f5237b = i2;
                    int[] iArr = ConstraintSet.f5154d;
                    this.f5237b = ConstraintSet.f5154d[i2];
                } else if (index == 4) {
                    this.f5238c = obtainStyledAttributes.getInt(index, this.f5238c);
                } else if (index == 3) {
                    this.f5240e = obtainStyledAttributes.getFloat(index, this.f5240e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* compiled from: ConstraintSet.java */
    /* renamed from: tencent.a0.c$e */
    /* loaded from: classes.dex */
    public static class C0818e {

        /* renamed from: n */
        public static SparseIntArray f5241n;

        /* renamed from: a */
        public boolean f5242a = false;

        /* renamed from: b */
        public float f5243b = 0.0f;

        /* renamed from: c */
        public float f5244c = 0.0f;

        /* renamed from: d */
        public float f5245d = 0.0f;

        /* renamed from: e */
        public float f5246e = 1.0f;

        /* renamed from: f */
        public float f5247f = 1.0f;

        /* renamed from: g */
        public float f5248g = Float.NaN;

        /* renamed from: h */
        public float f5249h = Float.NaN;

        /* renamed from: i */
        public float f5250i = 0.0f;

        /* renamed from: j */
        public float f5251j = 0.0f;

        /* renamed from: k */
        public float f5252k = 0.0f;

        /* renamed from: l */
        public boolean f5253l = false;

        /* renamed from: m */
        public float f5254m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f5241n = sparseIntArray;
            sparseIntArray.append(6, 1);
            f5241n.append(7, 2);
            f5241n.append(8, 3);
            f5241n.append(4, 4);
            f5241n.append(5, 5);
            f5241n.append(0, 6);
            f5241n.append(1, 7);
            f5241n.append(2, 8);
            f5241n.append(3, 9);
            f5241n.append(9, 10);
            f5241n.append(10, 11);
        }

        /* renamed from: a */
        public void m9930a(C0818e eVar) {
            this.f5242a = eVar.f5242a;
            this.f5243b = eVar.f5243b;
            this.f5244c = eVar.f5244c;
            this.f5245d = eVar.f5245d;
            this.f5246e = eVar.f5246e;
            this.f5247f = eVar.f5247f;
            this.f5248g = eVar.f5248g;
            this.f5249h = eVar.f5249h;
            this.f5250i = eVar.f5250i;
            this.f5251j = eVar.f5251j;
            this.f5252k = eVar.f5252k;
            this.f5253l = eVar.f5253l;
            this.f5254m = eVar.f5254m;
        }

        /* renamed from: b */
        public void m9929b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5278x);
            this.f5242a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                switch (f5241n.get(index)) {
                    case 1:
                        this.f5243b = obtainStyledAttributes.getFloat(index, this.f5243b);
                        break;
                    case 2:
                        this.f5244c = obtainStyledAttributes.getFloat(index, this.f5244c);
                        break;
                    case 3:
                        this.f5245d = obtainStyledAttributes.getFloat(index, this.f5245d);
                        break;
                    case 4:
                        this.f5246e = obtainStyledAttributes.getFloat(index, this.f5246e);
                        break;
                    case 5:
                        this.f5247f = obtainStyledAttributes.getFloat(index, this.f5247f);
                        break;
                    case 6:
                        this.f5248g = obtainStyledAttributes.getDimension(index, this.f5248g);
                        break;
                    case 7:
                        this.f5249h = obtainStyledAttributes.getDimension(index, this.f5249h);
                        break;
                    case 8:
                        this.f5250i = obtainStyledAttributes.getDimension(index, this.f5250i);
                        break;
                    case 9:
                        this.f5251j = obtainStyledAttributes.getDimension(index, this.f5251j);
                        break;
                    case 10:
                        this.f5252k = obtainStyledAttributes.getDimension(index, this.f5252k);
                        break;
                    case 11:
                        this.f5253l = true;
                        this.f5254m = obtainStyledAttributes.getDimension(index, this.f5254m);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5155e = sparseIntArray;
        sparseIntArray.append(76, 25);
        f5155e.append(77, 26);
        f5155e.append(79, 29);
        f5155e.append(80, 30);
        f5155e.append(86, 36);
        f5155e.append(85, 35);
        f5155e.append(58, 4);
        f5155e.append(57, 3);
        f5155e.append(55, 1);
        f5155e.append(94, 6);
        f5155e.append(95, 7);
        f5155e.append(65, 17);
        f5155e.append(66, 18);
        f5155e.append(67, 19);
        f5155e.append(0, 27);
        f5155e.append(81, 32);
        f5155e.append(82, 33);
        f5155e.append(64, 10);
        f5155e.append(63, 9);
        f5155e.append(98, 13);
        f5155e.append(UMErrorCode.E_UM_BE_SAVE_FAILED, 16);
        f5155e.append(99, 14);
        f5155e.append(96, 11);
        f5155e.append(100, 15);
        f5155e.append(97, 12);
        f5155e.append(89, 40);
        f5155e.append(74, 39);
        f5155e.append(73, 41);
        f5155e.append(88, 42);
        f5155e.append(72, 20);
        f5155e.append(87, 37);
        f5155e.append(62, 5);
        f5155e.append(75, 82);
        f5155e.append(84, 82);
        f5155e.append(78, 82);
        f5155e.append(56, 82);
        f5155e.append(54, 82);
        f5155e.append(5, 24);
        f5155e.append(7, 28);
        f5155e.append(23, 31);
        f5155e.append(24, 8);
        f5155e.append(6, 34);
        f5155e.append(8, 2);
        f5155e.append(3, 23);
        f5155e.append(4, 21);
        f5155e.append(2, 22);
        f5155e.append(13, 43);
        f5155e.append(26, 44);
        f5155e.append(21, 45);
        f5155e.append(22, 46);
        f5155e.append(20, 60);
        f5155e.append(18, 47);
        f5155e.append(19, 48);
        f5155e.append(14, 49);
        f5155e.append(15, 50);
        f5155e.append(16, 51);
        f5155e.append(17, 52);
        f5155e.append(25, 53);
        f5155e.append(90, 54);
        f5155e.append(68, 55);
        f5155e.append(91, 56);
        f5155e.append(69, 57);
        f5155e.append(92, 58);
        f5155e.append(70, 59);
        f5155e.append(59, 61);
        f5155e.append(61, 62);
        f5155e.append(60, 63);
        f5155e.append(27, 64);
        f5155e.append(106, 65);
        f5155e.append(33, 66);
        f5155e.append(107, 67);
        f5155e.append(103, 79);
        f5155e.append(1, 38);
        f5155e.append(102, 68);
        f5155e.append(93, 69);
        f5155e.append(71, 70);
        f5155e.append(31, 71);
        f5155e.append(29, 72);
        f5155e.append(30, 73);
        f5155e.append(32, 74);
        f5155e.append(28, 75);
        f5155e.append(104, 76);
        f5155e.append(83, 77);
        f5155e.append(108, 78);
        f5155e.append(53, 80);
        f5155e.append(52, 81);
    }

    /* renamed from: a */
    public void m9948a(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f5158c.containsKey(Integer.valueOf(id))) {
                StringBuilder T = outline.m3646T("id unknown ");
                T.append(C5249a.m3671d(childAt));
                Log.v("ConstraintSet", T.toString());
            } else if (this.f5157b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (this.f5158c.containsKey(Integer.valueOf(id))) {
                ConstraintAttribute.m9954f(childAt, this.f5158c.get(Integer.valueOf(id)).f5164f);
            }
        }
    }

    /* renamed from: b */
    public void m9947b(ConstraintLayout constraintLayout) {
        m9946c(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* renamed from: c */
    public void m9946c(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f5158c.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.f5158c.containsKey(Integer.valueOf(id))) {
                StringBuilder T = outline.m3646T("id unknown ");
                T.append(C5249a.m3671d(childAt));
                Log.w("ConstraintSet", T.toString());
            } else if (this.f5157b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id != -1) {
                if (this.f5158c.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    C0814a aVar = this.f5158c.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        aVar.f5162d.f5199d0 = 1;
                    }
                    int i2 = aVar.f5162d.f5199d0;
                    if (i2 != -1 && i2 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        barrier.setType(aVar.f5162d.f5195b0);
                        barrier.setMargin(aVar.f5162d.f5197c0);
                        barrier.setAllowsGoneWidget(aVar.f5162d.f5211j0);
                        C0815b bVar = aVar.f5162d;
                        int[] iArr = bVar.f5201e0;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str = bVar.f5203f0;
                            if (str != null) {
                                bVar.f5201e0 = m9944e(barrier, str);
                                barrier.setReferencedIds(aVar.f5162d.f5201e0);
                            }
                        }
                    }
                    ConstraintLayout.C0102a aVar2 = (ConstraintLayout.C0102a) childAt.getLayoutParams();
                    aVar2.m12367a();
                    aVar.m9939a(aVar2);
                    if (z) {
                        ConstraintAttribute.m9954f(childAt, aVar.f5164f);
                    }
                    childAt.setLayoutParams(aVar2);
                    C0817d dVar = aVar.f5160b;
                    if (dVar.f5238c == 0) {
                        childAt.setVisibility(dVar.f5237b);
                    }
                    childAt.setAlpha(aVar.f5160b.f5239d);
                    childAt.setRotation(aVar.f5163e.f5243b);
                    childAt.setRotationX(aVar.f5163e.f5244c);
                    childAt.setRotationY(aVar.f5163e.f5245d);
                    childAt.setScaleX(aVar.f5163e.f5246e);
                    childAt.setScaleY(aVar.f5163e.f5247f);
                    if (!Float.isNaN(aVar.f5163e.f5248g)) {
                        childAt.setPivotX(aVar.f5163e.f5248g);
                    }
                    if (!Float.isNaN(aVar.f5163e.f5249h)) {
                        childAt.setPivotY(aVar.f5163e.f5249h);
                    }
                    childAt.setTranslationX(aVar.f5163e.f5250i);
                    childAt.setTranslationY(aVar.f5163e.f5251j);
                    childAt.setTranslationZ(aVar.f5163e.f5252k);
                    C0818e eVar = aVar.f5163e;
                    if (eVar.f5253l) {
                        childAt.setElevation(eVar.f5254m);
                    }
                } else {
                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            C0814a aVar3 = this.f5158c.get(num);
            int i3 = aVar3.f5162d.f5199d0;
            if (i3 != -1 && i3 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                C0815b bVar2 = aVar3.f5162d;
                int[] iArr2 = bVar2.f5201e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar2.f5203f0;
                    if (str2 != null) {
                        bVar2.f5201e0 = m9944e(barrier2, str2);
                        barrier2.setReferencedIds(aVar3.f5162d.f5201e0);
                    }
                }
                barrier2.setType(aVar3.f5162d.f5195b0);
                barrier2.setMargin(aVar3.f5162d.f5197c0);
                ConstraintLayout.C0102a d = constraintLayout.generateDefaultLayoutParams();
                barrier2.m12379r();
                aVar3.m9939a(d);
                constraintLayout.addView(barrier2, d);
            }
            if (aVar3.f5162d.f5192a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.C0102a d2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.m9939a(d2);
                constraintLayout.addView(guideline, d2);
            }
        }
    }

    /* renamed from: d */
    public void m9945d(ConstraintLayout constraintLayout) {
        NoSuchMethodException e;
        IllegalAccessException e2;
        InvocationTargetException e3;
        ConstraintSet cVar = this;
        int childCount = constraintLayout.getChildCount();
        cVar.f5158c.clear();
        int i = 0;
        while (i < childCount) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.C0102a aVar = (ConstraintLayout.C0102a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!cVar.f5157b || id != -1) {
                if (!cVar.f5158c.containsKey(Integer.valueOf(id))) {
                    cVar.f5158c.put(Integer.valueOf(id), new C0814a());
                }
                C0814a aVar2 = cVar.f5158c.get(Integer.valueOf(id));
                HashMap<String, ConstraintAttribute> hashMap = cVar.f5156a;
                HashMap<String, ConstraintAttribute> hashMap2 = new HashMap<>();
                Class<?> cls = childAt.getClass();
                for (String str : hashMap.keySet()) {
                    ConstraintAttribute aVar3 = hashMap.get(str);
                    try {
                    } catch (IllegalAccessException e4) {
                        e2 = e4;
                    } catch (NoSuchMethodException e5) {
                        e = e5;
                    } catch (InvocationTargetException e6) {
                        e3 = e6;
                    }
                    if (str.equals("BackgroundColor")) {
                        hashMap2.put(str, new ConstraintAttribute(aVar3, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        try {
                            hashMap2.put(str, new ConstraintAttribute(aVar3, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                        } catch (IllegalAccessException e7) {
                            e2 = e7;
                            e2.printStackTrace();
                        } catch (NoSuchMethodException e8) {
                            e = e8;
                            e.printStackTrace();
                        } catch (InvocationTargetException e9) {
                            e3 = e9;
                            e3.printStackTrace();
                        }
                    }
                }
                aVar2.f5164f = hashMap2;
                aVar2.m9938b(id, aVar);
                aVar2.f5160b.f5237b = childAt.getVisibility();
                aVar2.f5160b.f5239d = childAt.getAlpha();
                aVar2.f5163e.f5243b = childAt.getRotation();
                aVar2.f5163e.f5244c = childAt.getRotationX();
                aVar2.f5163e.f5245d = childAt.getRotationY();
                aVar2.f5163e.f5246e = childAt.getScaleX();
                aVar2.f5163e.f5247f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                    C0818e eVar = aVar2.f5163e;
                    eVar.f5248g = pivotX;
                    eVar.f5249h = pivotY;
                }
                aVar2.f5163e.f5250i = childAt.getTranslationX();
                aVar2.f5163e.f5251j = childAt.getTranslationY();
                aVar2.f5163e.f5252k = childAt.getTranslationZ();
                C0818e eVar2 = aVar2.f5163e;
                if (eVar2.f5253l) {
                    eVar2.f5254m = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    C0815b bVar = aVar2.f5162d;
                    bVar.f5211j0 = barrier.f678j.f25610F0;
                    bVar.f5201e0 = barrier.getReferencedIds();
                    aVar2.f5162d.f5195b0 = barrier.getType();
                    aVar2.f5162d.f5197c0 = barrier.getMargin();
                }
                i++;
                cVar = this;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* renamed from: e */
    public final int[] m9944e(View view, String str) {
        int i;
        Object e;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        for (String str2 : split) {
            String trim = str2.trim();
            try {
                i = C0819e.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (e = ((ConstraintLayout) view.getParent()).m12376e(0, trim)) != null && (e instanceof Integer)) {
                i = ((Integer) e).intValue();
            }
            i2++;
            iArr[i2] = i;
        }
        return i2 != split.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* renamed from: f */
    public final C0814a m9943f(Context context, AttributeSet attributeSet) {
        C0814a aVar = new C0814a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5255a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (!(index == 1 || 23 == index || 24 == index)) {
                aVar.f5161c.f5229a = true;
                aVar.f5162d.f5194b = true;
                aVar.f5160b.f5236a = true;
                aVar.f5163e.f5242a = true;
            }
            switch (f5155e.get(index)) {
                case 1:
                    C0815b bVar = aVar.f5162d;
                    int resourceId = obtainStyledAttributes.getResourceId(index, bVar.f5217p);
                    if (resourceId == -1) {
                        resourceId = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar.f5217p = resourceId;
                    break;
                case 2:
                    C0815b bVar2 = aVar.f5162d;
                    bVar2.f5172G = obtainStyledAttributes.getDimensionPixelSize(index, bVar2.f5172G);
                    break;
                case 3:
                    C0815b bVar3 = aVar.f5162d;
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, bVar3.f5216o);
                    if (resourceId2 == -1) {
                        resourceId2 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar3.f5216o = resourceId2;
                    break;
                case 4:
                    C0815b bVar4 = aVar.f5162d;
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, bVar4.f5215n);
                    if (resourceId3 == -1) {
                        resourceId3 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar4.f5215n = resourceId3;
                    break;
                case 5:
                    aVar.f5162d.f5224w = obtainStyledAttributes.getString(index);
                    break;
                case 6:
                    C0815b bVar5 = aVar.f5162d;
                    bVar5.f5166A = obtainStyledAttributes.getDimensionPixelOffset(index, bVar5.f5166A);
                    break;
                case 7:
                    C0815b bVar6 = aVar.f5162d;
                    bVar6.f5167B = obtainStyledAttributes.getDimensionPixelOffset(index, bVar6.f5167B);
                    break;
                case 8:
                    C0815b bVar7 = aVar.f5162d;
                    bVar7.f5173H = obtainStyledAttributes.getDimensionPixelSize(index, bVar7.f5173H);
                    break;
                case 9:
                    C0815b bVar8 = aVar.f5162d;
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, bVar8.f5221t);
                    if (resourceId4 == -1) {
                        resourceId4 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar8.f5221t = resourceId4;
                    break;
                case 10:
                    C0815b bVar9 = aVar.f5162d;
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, bVar9.f5220s);
                    if (resourceId5 == -1) {
                        resourceId5 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar9.f5220s = resourceId5;
                    break;
                case 11:
                    C0815b bVar10 = aVar.f5162d;
                    bVar10.f5178M = obtainStyledAttributes.getDimensionPixelSize(index, bVar10.f5178M);
                    break;
                case 12:
                    C0815b bVar11 = aVar.f5162d;
                    bVar11.f5179N = obtainStyledAttributes.getDimensionPixelSize(index, bVar11.f5179N);
                    break;
                case 13:
                    C0815b bVar12 = aVar.f5162d;
                    bVar12.f5175J = obtainStyledAttributes.getDimensionPixelSize(index, bVar12.f5175J);
                    break;
                case 14:
                    C0815b bVar13 = aVar.f5162d;
                    bVar13.f5177L = obtainStyledAttributes.getDimensionPixelSize(index, bVar13.f5177L);
                    break;
                case 15:
                    C0815b bVar14 = aVar.f5162d;
                    bVar14.f5180O = obtainStyledAttributes.getDimensionPixelSize(index, bVar14.f5180O);
                    break;
                case 16:
                    C0815b bVar15 = aVar.f5162d;
                    bVar15.f5176K = obtainStyledAttributes.getDimensionPixelSize(index, bVar15.f5176K);
                    break;
                case 17:
                    C0815b bVar16 = aVar.f5162d;
                    bVar16.f5200e = obtainStyledAttributes.getDimensionPixelOffset(index, bVar16.f5200e);
                    break;
                case 18:
                    C0815b bVar17 = aVar.f5162d;
                    bVar17.f5202f = obtainStyledAttributes.getDimensionPixelOffset(index, bVar17.f5202f);
                    break;
                case 19:
                    C0815b bVar18 = aVar.f5162d;
                    bVar18.f5204g = obtainStyledAttributes.getFloat(index, bVar18.f5204g);
                    break;
                case 20:
                    C0815b bVar19 = aVar.f5162d;
                    bVar19.f5222u = obtainStyledAttributes.getFloat(index, bVar19.f5222u);
                    break;
                case 21:
                    C0815b bVar20 = aVar.f5162d;
                    bVar20.f5198d = obtainStyledAttributes.getLayoutDimension(index, bVar20.f5198d);
                    break;
                case 22:
                    C0817d dVar = aVar.f5160b;
                    dVar.f5237b = obtainStyledAttributes.getInt(index, dVar.f5237b);
                    C0817d dVar2 = aVar.f5160b;
                    dVar2.f5237b = f5154d[dVar2.f5237b];
                    break;
                case 23:
                    C0815b bVar21 = aVar.f5162d;
                    bVar21.f5196c = obtainStyledAttributes.getLayoutDimension(index, bVar21.f5196c);
                    break;
                case 24:
                    C0815b bVar22 = aVar.f5162d;
                    bVar22.f5169D = obtainStyledAttributes.getDimensionPixelSize(index, bVar22.f5169D);
                    break;
                case 25:
                    C0815b bVar23 = aVar.f5162d;
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, bVar23.f5206h);
                    if (resourceId6 == -1) {
                        resourceId6 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar23.f5206h = resourceId6;
                    break;
                case 26:
                    C0815b bVar24 = aVar.f5162d;
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, bVar24.f5208i);
                    if (resourceId7 == -1) {
                        resourceId7 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar24.f5208i = resourceId7;
                    break;
                case 27:
                    C0815b bVar25 = aVar.f5162d;
                    bVar25.f5168C = obtainStyledAttributes.getInt(index, bVar25.f5168C);
                    break;
                case 28:
                    C0815b bVar26 = aVar.f5162d;
                    bVar26.f5170E = obtainStyledAttributes.getDimensionPixelSize(index, bVar26.f5170E);
                    break;
                case 29:
                    C0815b bVar27 = aVar.f5162d;
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, bVar27.f5210j);
                    if (resourceId8 == -1) {
                        resourceId8 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar27.f5210j = resourceId8;
                    break;
                case 30:
                    C0815b bVar28 = aVar.f5162d;
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, bVar28.f5212k);
                    if (resourceId9 == -1) {
                        resourceId9 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar28.f5212k = resourceId9;
                    break;
                case 31:
                    C0815b bVar29 = aVar.f5162d;
                    bVar29.f5174I = obtainStyledAttributes.getDimensionPixelSize(index, bVar29.f5174I);
                    break;
                case 32:
                    C0815b bVar30 = aVar.f5162d;
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, bVar30.f5218q);
                    if (resourceId10 == -1) {
                        resourceId10 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar30.f5218q = resourceId10;
                    break;
                case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                    C0815b bVar31 = aVar.f5162d;
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, bVar31.f5219r);
                    if (resourceId11 == -1) {
                        resourceId11 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar31.f5219r = resourceId11;
                    break;
                case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                    C0815b bVar32 = aVar.f5162d;
                    bVar32.f5171F = obtainStyledAttributes.getDimensionPixelSize(index, bVar32.f5171F);
                    break;
                case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                    C0815b bVar33 = aVar.f5162d;
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, bVar33.f5214m);
                    if (resourceId12 == -1) {
                        resourceId12 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar33.f5214m = resourceId12;
                    break;
                case 36:
                    C0815b bVar34 = aVar.f5162d;
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, bVar34.f5213l);
                    if (resourceId13 == -1) {
                        resourceId13 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar34.f5213l = resourceId13;
                    break;
                case 37:
                    C0815b bVar35 = aVar.f5162d;
                    bVar35.f5223v = obtainStyledAttributes.getFloat(index, bVar35.f5223v);
                    break;
                case 38:
                    aVar.f5159a = obtainStyledAttributes.getResourceId(index, aVar.f5159a);
                    break;
                case 39:
                    C0815b bVar36 = aVar.f5162d;
                    bVar36.f5182Q = obtainStyledAttributes.getFloat(index, bVar36.f5182Q);
                    break;
                case 40:
                    C0815b bVar37 = aVar.f5162d;
                    bVar37.f5181P = obtainStyledAttributes.getFloat(index, bVar37.f5181P);
                    break;
                case 41:
                    C0815b bVar38 = aVar.f5162d;
                    bVar38.f5183R = obtainStyledAttributes.getInt(index, bVar38.f5183R);
                    break;
                case 42:
                    C0815b bVar39 = aVar.f5162d;
                    bVar39.f5184S = obtainStyledAttributes.getInt(index, bVar39.f5184S);
                    break;
                case 43:
                    C0817d dVar3 = aVar.f5160b;
                    dVar3.f5239d = obtainStyledAttributes.getFloat(index, dVar3.f5239d);
                    break;
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                    C0818e eVar = aVar.f5163e;
                    eVar.f5253l = true;
                    eVar.f5254m = obtainStyledAttributes.getDimension(index, eVar.f5254m);
                    break;
                case 45:
                    C0818e eVar2 = aVar.f5163e;
                    eVar2.f5244c = obtainStyledAttributes.getFloat(index, eVar2.f5244c);
                    break;
                case 46:
                    C0818e eVar3 = aVar.f5163e;
                    eVar3.f5245d = obtainStyledAttributes.getFloat(index, eVar3.f5245d);
                    break;
                case 47:
                    C0818e eVar4 = aVar.f5163e;
                    eVar4.f5246e = obtainStyledAttributes.getFloat(index, eVar4.f5246e);
                    break;
                case 48:
                    C0818e eVar5 = aVar.f5163e;
                    eVar5.f5247f = obtainStyledAttributes.getFloat(index, eVar5.f5247f);
                    break;
                case 49:
                    C0818e eVar6 = aVar.f5163e;
                    eVar6.f5248g = obtainStyledAttributes.getDimension(index, eVar6.f5248g);
                    break;
                case 50:
                    C0818e eVar7 = aVar.f5163e;
                    eVar7.f5249h = obtainStyledAttributes.getDimension(index, eVar7.f5249h);
                    break;
                case 51:
                    C0818e eVar8 = aVar.f5163e;
                    eVar8.f5250i = obtainStyledAttributes.getDimension(index, eVar8.f5250i);
                    break;
                case 52:
                    C0818e eVar9 = aVar.f5163e;
                    eVar9.f5251j = obtainStyledAttributes.getDimension(index, eVar9.f5251j);
                    break;
                case 53:
                    C0818e eVar10 = aVar.f5163e;
                    eVar10.f5252k = obtainStyledAttributes.getDimension(index, eVar10.f5252k);
                    break;
                case 54:
                    C0815b bVar40 = aVar.f5162d;
                    bVar40.f5185T = obtainStyledAttributes.getInt(index, bVar40.f5185T);
                    break;
                case 55:
                    C0815b bVar41 = aVar.f5162d;
                    bVar41.f5186U = obtainStyledAttributes.getInt(index, bVar41.f5186U);
                    break;
                case 56:
                    C0815b bVar42 = aVar.f5162d;
                    bVar42.f5187V = obtainStyledAttributes.getDimensionPixelSize(index, bVar42.f5187V);
                    break;
                case 57:
                    C0815b bVar43 = aVar.f5162d;
                    bVar43.f5188W = obtainStyledAttributes.getDimensionPixelSize(index, bVar43.f5188W);
                    break;
                case 58:
                    C0815b bVar44 = aVar.f5162d;
                    bVar44.f5189X = obtainStyledAttributes.getDimensionPixelSize(index, bVar44.f5189X);
                    break;
                case 59:
                    C0815b bVar45 = aVar.f5162d;
                    bVar45.f5190Y = obtainStyledAttributes.getDimensionPixelSize(index, bVar45.f5190Y);
                    break;
                case 60:
                    C0818e eVar11 = aVar.f5163e;
                    eVar11.f5243b = obtainStyledAttributes.getFloat(index, eVar11.f5243b);
                    break;
                case 61:
                    C0815b bVar46 = aVar.f5162d;
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, bVar46.f5225x);
                    if (resourceId14 == -1) {
                        resourceId14 = obtainStyledAttributes.getInt(index, -1);
                    }
                    bVar46.f5225x = resourceId14;
                    break;
                case 62:
                    C0815b bVar47 = aVar.f5162d;
                    bVar47.f5226y = obtainStyledAttributes.getDimensionPixelSize(index, bVar47.f5226y);
                    break;
                case 63:
                    C0815b bVar48 = aVar.f5162d;
                    bVar48.f5227z = obtainStyledAttributes.getFloat(index, bVar48.f5227z);
                    break;
                case 64:
                    C0816c cVar = aVar.f5161c;
                    int resourceId15 = obtainStyledAttributes.getResourceId(index, cVar.f5230b);
                    if (resourceId15 == -1) {
                        resourceId15 = obtainStyledAttributes.getInt(index, -1);
                    }
                    cVar.f5230b = resourceId15;
                    break;
                case 65:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        aVar.f5161c.f5231c = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        aVar.f5161c.f5231c = Easing.f21608c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                    aVar.f5161c.f5233e = obtainStyledAttributes.getInt(index, 0);
                    break;
                case 67:
                    C0816c cVar2 = aVar.f5161c;
                    cVar2.f5235g = obtainStyledAttributes.getFloat(index, cVar2.f5235g);
                    break;
                case 68:
                    C0817d dVar4 = aVar.f5160b;
                    dVar4.f5240e = obtainStyledAttributes.getFloat(index, dVar4.f5240e);
                    break;
                case 69:
                    aVar.f5162d.f5191Z = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 70 */:
                    aVar.f5162d.f5193a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    C0815b bVar49 = aVar.f5162d;
                    bVar49.f5195b0 = obtainStyledAttributes.getInt(index, bVar49.f5195b0);
                    break;
                case 73:
                    C0815b bVar50 = aVar.f5162d;
                    bVar50.f5197c0 = obtainStyledAttributes.getDimensionPixelSize(index, bVar50.f5197c0);
                    break;
                case 74:
                    aVar.f5162d.f5203f0 = obtainStyledAttributes.getString(index);
                    break;
                case 75:
                    C0815b bVar51 = aVar.f5162d;
                    bVar51.f5211j0 = obtainStyledAttributes.getBoolean(index, bVar51.f5211j0);
                    break;
                case 76:
                    C0816c cVar3 = aVar.f5161c;
                    cVar3.f5232d = obtainStyledAttributes.getInt(index, cVar3.f5232d);
                    break;
                case IjkMediaMeta.FF_PROFILE_H264_MAIN /* 77 */:
                    aVar.f5162d.f5205g0 = obtainStyledAttributes.getString(index);
                    break;
                case 78:
                    C0817d dVar5 = aVar.f5160b;
                    dVar5.f5238c = obtainStyledAttributes.getInt(index, dVar5.f5238c);
                    break;
                case 79:
                    C0816c cVar4 = aVar.f5161c;
                    cVar4.f5234f = obtainStyledAttributes.getFloat(index, cVar4.f5234f);
                    break;
                case 80:
                    C0815b bVar52 = aVar.f5162d;
                    bVar52.f5207h0 = obtainStyledAttributes.getBoolean(index, bVar52.f5207h0);
                    break;
                case 81:
                    C0815b bVar53 = aVar.f5162d;
                    bVar53.f5209i0 = obtainStyledAttributes.getBoolean(index, bVar53.f5209i0);
                    break;
                case 82:
                    StringBuilder T = outline.m3646T("unused attribute 0x");
                    T.append(Integer.toHexString(index));
                    T.append("   ");
                    T.append(f5155e.get(index));
                    Log.w("ConstraintSet", T.toString());
                    break;
                default:
                    StringBuilder T2 = outline.m3646T("Unknown attribute 0x");
                    T2.append(Integer.toHexString(index));
                    T2.append("   ");
                    T2.append(f5155e.get(index));
                    Log.w("ConstraintSet", T2.toString());
                    break;
            }
        }
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* renamed from: g */
    public final C0814a m9942g(int i) {
        if (!this.f5158c.containsKey(Integer.valueOf(i))) {
            this.f5158c.put(Integer.valueOf(i), new C0814a());
        }
        return this.f5158c.get(Integer.valueOf(i));
    }

    /* renamed from: h */
    public void m9941h(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C0814a f = m9943f(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        f.f5162d.f5192a = true;
                    }
                    this.f5158c.put(Integer.valueOf(f.f5159a), f);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0179, code lost:
        continue;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m9940i(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p020a0.ConstraintSet.m9940i(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
