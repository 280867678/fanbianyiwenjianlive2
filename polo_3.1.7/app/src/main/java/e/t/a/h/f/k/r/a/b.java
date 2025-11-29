package e.t.a.h.f.k.r.a;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.view.View;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$styleable;
import e.t.a.i.e0;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RxAbstractPathAnimator.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final a f13562a;

    /* renamed from: b  reason: collision with root package name */
    public final Random f13563b = new Random();

    public b(a aVar) {
        this.f13562a = aVar;
    }

    public float a() {
        return (this.f13563b.nextFloat() * 28.6f) - 14.3f;
    }

    public Path a(AtomicInteger atomicInteger, View view, int i2) {
        int i3;
        Random random = this.f13563b;
        int nextInt = random.nextInt(this.f13562a.f13566c);
        int nextInt2 = random.nextInt(this.f13562a.f13566c);
        int i4 = this.f13562a.f13565b;
        a aVar = this.f13562a;
        int intValue = (atomicInteger.intValue() * 15) + (aVar.f13570g * i2) + random.nextInt(aVar.f13567d);
        a aVar2 = this.f13562a;
        int i5 = intValue / aVar2.f13568e;
        int i6 = aVar2.f13569f;
        int i7 = nextInt + i6;
        int i8 = i6 + nextInt2;
        int i9 = i4 - intValue;
        Path path = new Path();
        a aVar3 = this.f13562a;
        path.moveTo(aVar3.f13564a, aVar3.f13565b);
        float f2 = i7;
        float f3 = i4 - (intValue / 2);
        path.cubicTo(this.f13562a.f13564a, i4 - i5, f2, i3 + i5, f2, f3);
        path.moveTo(f2, f3);
        float f4 = i8;
        path.cubicTo(f2, i3 - i5, f4, i5 + i9, f4, i9);
        return path;
    }

    /* compiled from: RxAbstractPathAnimator.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f13564a;

        /* renamed from: b  reason: collision with root package name */
        public int f13565b;

        /* renamed from: c  reason: collision with root package name */
        public int f13566c;

        /* renamed from: d  reason: collision with root package name */
        public int f13567d;

        /* renamed from: e  reason: collision with root package name */
        public int f13568e;

        /* renamed from: f  reason: collision with root package name */
        public int f13569f;

        /* renamed from: g  reason: collision with root package name */
        public int f13570g;

        /* renamed from: h  reason: collision with root package name */
        public int f13571h;

        /* renamed from: i  reason: collision with root package name */
        public int f13572i;
        public int j;

        public static a a(int i2, int i3) {
            a aVar = new a();
            aVar.f13564a = i2;
            aVar.f13565b = i3;
            aVar.f13566c = (int) e0.a(40.0f);
            aVar.f13570g = (int) e0.a(100.0f);
            aVar.f13567d = (int) e0.a(150.0f);
            aVar.f13568e = 6;
            aVar.f13569f = (int) e0.a(30.0f);
            aVar.f13571h = (int) e0.a(30.0f);
            aVar.f13572i = (int) e0.a(30.0f);
            aVar.j = 3000;
            return aVar;
        }

        public static a a(TypedArray typedArray) {
            a aVar = new a();
            Resources resources = typedArray.getResources();
            aVar.f13564a = (int) typedArray.getDimension(R$styleable.RxHeartLayout_initX, resources.getDimensionPixelOffset(R$dimen.heart_anim_init_x));
            aVar.f13565b = (int) typedArray.getDimension(R$styleable.RxHeartLayout_initY, resources.getDimensionPixelOffset(R$dimen.heart_anim_init_y));
            aVar.f13566c = (int) typedArray.getDimension(R$styleable.RxHeartLayout_xRand, resources.getDimensionPixelOffset(R$dimen.heart_anim_bezier_x_rand));
            aVar.f13570g = (int) typedArray.getDimension(R$styleable.RxHeartLayout_animLength, resources.getDimensionPixelOffset(R$dimen.heart_anim_length));
            aVar.f13567d = (int) typedArray.getDimension(R$styleable.RxHeartLayout_animLengthRand, resources.getDimensionPixelOffset(R$dimen.heart_anim_length_rand));
            aVar.f13568e = typedArray.getInteger(R$styleable.RxHeartLayout_bezierFactor, 6);
            aVar.f13569f = (int) typedArray.getDimension(R$styleable.RxHeartLayout_xPointFactor, resources.getDimensionPixelOffset(R$dimen.heart_anim_x_point_factor));
            aVar.f13571h = (int) typedArray.getDimension(R$styleable.RxHeartLayout_heart_width, resources.getDimensionPixelOffset(R$dimen.heart_size_width));
            aVar.f13572i = (int) typedArray.getDimension(R$styleable.RxHeartLayout_heart_height, resources.getDimensionPixelOffset(R$dimen.heart_size_height));
            aVar.j = typedArray.getInteger(R$styleable.RxHeartLayout_anim_duration, 3000);
            return aVar;
        }
    }
}
