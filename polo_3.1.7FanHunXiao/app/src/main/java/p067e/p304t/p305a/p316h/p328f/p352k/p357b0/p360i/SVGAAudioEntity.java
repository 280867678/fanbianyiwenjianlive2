package p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i;

import com.slzhibo.library.p018ui.view.widget.svga.proto.AudioEntity;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.i.a */
/* loaded from: classes2.dex */
public final class SVGAAudioEntity {

    /* renamed from: a */
    public final int f19115a;

    /* renamed from: b */
    public final int f19116b;

    /* renamed from: c */
    public Integer f19117c;

    /* renamed from: d */
    public Integer f19118d;

    public SVGAAudioEntity(AudioEntity audioEntity) {
        Intrinsics.m373b(audioEntity, "audioItem");
        String str = audioEntity.audioKey;
        Integer num = audioEntity.startFrame;
        int i = 0;
        this.f19115a = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.endFrame;
        this.f19116b = num2 != null ? num2.intValue() : i;
        Integer num3 = audioEntity.startTime;
        if (num3 != null) {
            num3.intValue();
        }
        Integer num4 = audioEntity.totalTime;
        if (num4 != null) {
            num4.intValue();
        }
    }

    /* renamed from: a */
    public final int m2773a() {
        return this.f19116b;
    }

    /* renamed from: b */
    public final void m2770b(Integer num) {
        this.f19117c = num;
    }

    /* renamed from: c */
    public final Integer m2769c() {
        return this.f19117c;
    }

    /* renamed from: d */
    public final int m2768d() {
        return this.f19115a;
    }

    /* renamed from: a */
    public final void m2772a(Integer num) {
        this.f19118d = num;
    }

    /* renamed from: b */
    public final Integer m2771b() {
        return this.f19118d;
    }
}
