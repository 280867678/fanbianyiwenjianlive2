package com.airbnb.lottie.model.layer;

import android.support.annotation.AbstractC0209ag;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.AbstractC2579b;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2569j;
import com.airbnb.lottie.model.p055a.C2570k;
import com.airbnb.lottie.model.p055a.C2571l;
import com.airbnb.lottie.p054e.C2523a;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class Layer {

    /* renamed from: a */
    private final List<AbstractC2579b> f5051a;

    /* renamed from: b */
    private final C2535f f5052b;

    /* renamed from: c */
    private final String f5053c;

    /* renamed from: d */
    private final long f5054d;

    /* renamed from: e */
    private final LayerType f5055e;

    /* renamed from: f */
    private final long f5056f;
    @AbstractC0209ag

    /* renamed from: g */
    private final String f5057g;

    /* renamed from: h */
    private final List<Mask> f5058h;

    /* renamed from: i */
    private final C2571l f5059i;

    /* renamed from: j */
    private final int f5060j;

    /* renamed from: k */
    private final int f5061k;

    /* renamed from: l */
    private final int f5062l;

    /* renamed from: m */
    private final float f5063m;

    /* renamed from: n */
    private final float f5064n;

    /* renamed from: o */
    private final int f5065o;

    /* renamed from: p */
    private final int f5066p;
    @AbstractC0209ag

    /* renamed from: q */
    private final C2569j f5067q;
    @AbstractC0209ag

    /* renamed from: r */
    private final C2570k f5068r;
    @AbstractC0209ag

    /* renamed from: s */
    private final C2561b f5069s;

    /* renamed from: t */
    private final List<C2523a<Float>> f5070t;

    /* renamed from: u */
    private final MatteType f5071u;

    /* loaded from: classes2.dex */
    public enum LayerType {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown
    }

    /* loaded from: classes2.dex */
    public enum MatteType {
        None,
        Add,
        Invert,
        Unknown
    }

    public Layer(List<AbstractC2579b> list, C2535f fVar, String str, long j, LayerType layerType, long j2, @AbstractC0209ag String str2, List<Mask> list2, C2571l lVar, int i, int i2, int i3, float f, float f2, int i4, int i5, @AbstractC0209ag C2569j jVar, @AbstractC0209ag C2570k kVar, List<C2523a<Float>> list3, MatteType matteType, @AbstractC0209ag C2561b bVar) {
        this.f5051a = list;
        this.f5052b = fVar;
        this.f5053c = str;
        this.f5054d = j;
        this.f5055e = layerType;
        this.f5056f = j2;
        this.f5057g = str2;
        this.f5058h = list2;
        this.f5059i = lVar;
        this.f5060j = i;
        this.f5061k = i2;
        this.f5062l = i3;
        this.f5063m = f;
        this.f5064n = f2;
        this.f5065o = i4;
        this.f5066p = i5;
        this.f5067q = jVar;
        this.f5068r = kVar;
        this.f5070t = list3;
        this.f5071u = matteType;
        this.f5069s = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2535f m67259a() {
        return this.f5052b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m67257b() {
        return this.f5063m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m67256c() {
        return this.f5064n / this.f5052b.m67476m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public List<C2523a<Float>> m67255d() {
        return this.f5070t;
    }

    /* renamed from: e */
    public long m67254e() {
        return this.f5054d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public String m67253f() {
        return this.f5053c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: g */
    public String m67252g() {
        return this.f5057g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m67251h() {
        return this.f5065o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m67250i() {
        return this.f5066p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public List<Mask> m67249j() {
        return this.f5058h;
    }

    /* renamed from: k */
    public LayerType m67248k() {
        return this.f5055e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public MatteType m67247l() {
        return this.f5071u;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public long m67246m() {
        return this.f5056f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public List<AbstractC2579b> m67245n() {
        return this.f5051a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public C2571l m67244o() {
        return this.f5059i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public int m67243p() {
        return this.f5062l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public int m67242q() {
        return this.f5061k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public int m67241r() {
        return this.f5060j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: s */
    public C2569j m67240s() {
        return this.f5067q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: t */
    public C2570k m67239t() {
        return this.f5068r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0209ag
    /* renamed from: u */
    public C2561b m67238u() {
        return this.f5069s;
    }

    public String toString() {
        return m67258a("");
    }

    /* renamed from: a */
    public String m67258a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(m67253f());
        sb.append("\n");
        Layer a = this.f5052b.m67492a(m67246m());
        if (a != null) {
            sb.append("\t\tParents: ");
            sb.append(a.m67253f());
            Layer a2 = this.f5052b.m67492a(a.m67246m());
            while (a2 != null) {
                sb.append("->");
                sb.append(a2.m67253f());
                a2 = this.f5052b.m67492a(a2.m67246m());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m67249j().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m67249j().size());
            sb.append("\n");
        }
        if (!(m67241r() == 0 || m67242q() == 0)) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m67241r()), Integer.valueOf(m67242q()), Integer.valueOf(m67243p())));
        }
        if (!this.f5051a.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (AbstractC2579b bVar : this.f5051a) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(bVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
