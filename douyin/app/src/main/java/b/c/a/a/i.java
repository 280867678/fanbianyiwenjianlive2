package b.c.a.a;

import androidx.constraintlayout.motion.widget.u;

/* compiled from: VelocityMatrix.java */
/* loaded from: classes.dex */
public class i {
    private static String g = "VelocityMatrix";

    /* renamed from: a  reason: collision with root package name */
    float f2482a;

    /* renamed from: b  reason: collision with root package name */
    float f2483b;

    /* renamed from: c  reason: collision with root package name */
    float f2484c;

    /* renamed from: d  reason: collision with root package name */
    float f2485d;
    float e;
    float f;

    public void a() {
        this.e = 0.0f;
        this.f2485d = 0.0f;
        this.f2484c = 0.0f;
        this.f2483b = 0.0f;
        this.f2482a = 0.0f;
    }

    public void b(u uVar, u uVar2, float f) {
        if (uVar != null) {
            this.f2484c = uVar.b(f);
        }
        if (uVar2 != null) {
            this.f2485d = uVar2.b(f);
        }
    }

    public void a(u uVar, float f) {
        if (uVar != null) {
            this.e = uVar.b(f);
            this.f = uVar.a(f);
        }
    }

    public void b(androidx.constraintlayout.motion.widget.i iVar, androidx.constraintlayout.motion.widget.i iVar2, float f) {
        if (iVar != null) {
            this.f2484c = iVar.b(f);
        }
        if (iVar2 != null) {
            this.f2485d = iVar2.b(f);
        }
    }

    public void a(u uVar, u uVar2, float f) {
        if (uVar != null) {
            this.f2482a = uVar.b(f);
        }
        if (uVar2 != null) {
            this.f2483b = uVar2.b(f);
        }
    }

    public void a(androidx.constraintlayout.motion.widget.i iVar, float f) {
        if (iVar != null) {
            this.e = iVar.b(f);
        }
    }

    public void a(androidx.constraintlayout.motion.widget.i iVar, androidx.constraintlayout.motion.widget.i iVar2, float f) {
        if (iVar != null || iVar2 != null) {
            if (iVar == null) {
                this.f2482a = iVar.b(f);
            }
            if (iVar2 == null) {
                this.f2483b = iVar2.b(f);
            }
        }
    }

    public void a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f2484c;
        float f8 = f5 + this.f2485d;
        float f9 = f7 + (this.f2482a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.f2483b * f6);
        float radians = (float) Math.toRadians(this.e);
        double radians2 = (float) Math.toRadians(this.f);
        double d2 = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d2))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d2 * Math.sin(radians2)))));
    }
}
