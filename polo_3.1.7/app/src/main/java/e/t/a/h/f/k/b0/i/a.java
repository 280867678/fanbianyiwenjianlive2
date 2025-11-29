package e.t.a.h.f.k.b0.i;

import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;
import g.i.b.d;

/* compiled from: SVGAAudioEntity.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f13190a;

    /* renamed from: b  reason: collision with root package name */
    public final int f13191b;

    /* renamed from: c  reason: collision with root package name */
    public Integer f13192c;

    /* renamed from: d  reason: collision with root package name */
    public Integer f13193d;

    public a(AudioEntity audioEntity) {
        d.b(audioEntity, "audioItem");
        String str = audioEntity.audioKey;
        Integer num = audioEntity.startFrame;
        int i2 = 0;
        this.f13190a = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.endFrame;
        this.f13191b = num2 != null ? num2.intValue() : i2;
        Integer num3 = audioEntity.startTime;
        if (num3 != null) {
            num3.intValue();
        }
        Integer num4 = audioEntity.totalTime;
        if (num4 != null) {
            num4.intValue();
        }
    }

    public final int a() {
        return this.f13191b;
    }

    public final void b(Integer num) {
        this.f13192c = num;
    }

    public final Integer c() {
        return this.f13192c;
    }

    public final int d() {
        return this.f13190a;
    }

    public final void a(Integer num) {
        this.f13193d = num;
    }

    public final Integer b() {
        return this.f13193d;
    }
}
