package p067e.slzhibo.library.ui.view.widget.heard.animation;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.view.View;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$styleable;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.slzhibo.library.utils.SystemUtils;

/* renamed from: e.t.a.h.f.k.r.a.b */
/* loaded from: classes2.dex */
public abstract class RxAbstractPathAnimator {

    /* renamed from: a */
    public final C5894a f19629a;

    /* renamed from: b */
    public final Random f19630b = new Random();

    public RxAbstractPathAnimator(C5894a aVar) {
        this.f19629a = aVar;
    }

    /* renamed from: a */
    public float m2128a() {
        return (this.f19630b.nextFloat() * 28.6f) - 14.3f;
    }

    /* renamed from: a */
    public Path m2127a(AtomicInteger atomicInteger, View view, int i) {
        int i2;
        Random random = this.f19630b;
        int nextInt = random.nextInt(this.f19629a.f19633c);
        int nextInt2 = random.nextInt(this.f19629a.f19633c);
        int i3 = this.f19629a.f19632b;
        C5894a aVar = this.f19629a;
        int intValue = (atomicInteger.intValue() * 15) + (aVar.f19637g * i) + random.nextInt(aVar.f19634d);
        C5894a aVar2 = this.f19629a;
        int i4 = intValue / aVar2.f19635e;
        int i5 = aVar2.f19636f;
        int i6 = nextInt + i5;
        int i7 = i5 + nextInt2;
        int i8 = i3 - intValue;
        Path path = new Path();
        C5894a aVar3 = this.f19629a;
        path.moveTo(aVar3.f19631a, aVar3.f19632b);
        float f = i6;
        float f2 = i3 - (intValue / 2);
        path.cubicTo(this.f19629a.f19631a, i3 - i4, f, i2 + i4, f, f2);
        path.moveTo(f, f2);
        float f3 = i7;
        path.cubicTo(f, i2 - i4, f3, i4 + i8, f3, i8);
        return path;
    }

    /* compiled from: RxAbstractPathAnimator.java */
    /* renamed from: e.t.a.h.f.k.r.a.b$a */
    /* loaded from: classes2.dex */
    public static class C5894a {

        /* renamed from: a */
        public int f19631a;

        /* renamed from: b */
        public int f19632b;

        /* renamed from: c */
        public int f19633c;

        /* renamed from: d */
        public int f19634d;

        /* renamed from: e */
        public int f19635e;

        /* renamed from: f */
        public int f19636f;

        /* renamed from: g */
        public int f19637g;

        /* renamed from: h */
        public int f19638h;

        /* renamed from: i */
        public int f19639i;

        /* renamed from: j */
        public int f19640j;

        /* renamed from: a */
        public static C5894a m2126a(int i, int i2) {
            C5894a aVar = new C5894a();
            aVar.f19631a = i;
            aVar.f19632b = i2;
            aVar.f19633c = (int) SystemUtils.m1600a(40.0f);
            aVar.f19637g = (int) SystemUtils.m1600a(100.0f);
            aVar.f19634d = (int) SystemUtils.m1600a(150.0f);
            aVar.f19635e = 6;
            aVar.f19636f = (int) SystemUtils.m1600a(30.0f);
            aVar.f19638h = (int) SystemUtils.m1600a(30.0f);
            aVar.f19639i = (int) SystemUtils.m1600a(30.0f);
            aVar.f19640j = 3000;
            return aVar;
        }

        /* renamed from: a */
        public static C5894a m2125a(TypedArray typedArray) {
            C5894a aVar = new C5894a();
            Resources resources = typedArray.getResources();
            aVar.f19631a = (int) typedArray.getDimension(R$styleable.RxHeartLayout_initX, resources.getDimensionPixelOffset(R$dimen.heart_anim_init_x));
            aVar.f19632b = (int) typedArray.getDimension(R$styleable.RxHeartLayout_initY, resources.getDimensionPixelOffset(R$dimen.heart_anim_init_y));
            aVar.f19633c = (int) typedArray.getDimension(R$styleable.RxHeartLayout_xRand, resources.getDimensionPixelOffset(R$dimen.heart_anim_bezier_x_rand));
            aVar.f19637g = (int) typedArray.getDimension(R$styleable.RxHeartLayout_animLength, resources.getDimensionPixelOffset(R$dimen.heart_anim_length));
            aVar.f19634d = (int) typedArray.getDimension(R$styleable.RxHeartLayout_animLengthRand, resources.getDimensionPixelOffset(R$dimen.heart_anim_length_rand));
            aVar.f19635e = typedArray.getInteger(R$styleable.RxHeartLayout_bezierFactor, 6);
            aVar.f19636f = (int) typedArray.getDimension(R$styleable.RxHeartLayout_xPointFactor, resources.getDimensionPixelOffset(R$dimen.heart_anim_x_point_factor));
            aVar.f19638h = (int) typedArray.getDimension(R$styleable.RxHeartLayout_heart_width, resources.getDimensionPixelOffset(R$dimen.heart_size_width));
            aVar.f19639i = (int) typedArray.getDimension(R$styleable.RxHeartLayout_heart_height, resources.getDimensionPixelOffset(R$dimen.heart_size_height));
            aVar.f19640j = typedArray.getInteger(R$styleable.RxHeartLayout_anim_duration, 3000);
            return aVar;
        }
    }
}
