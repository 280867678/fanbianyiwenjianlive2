package tencent.p679v4;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.e1 */
/* loaded from: classes.dex */
public final class MediaMetadata {

    /* renamed from: s */
    public static final MediaMetadata f21783s = new C5728b().m2840a();

    /* renamed from: t */
    public static final Bundleable<MediaMetadata> f21784t = C5788z.f22258a;

    /* renamed from: a */
    public final CharSequence f21785a;

    /* renamed from: b */
    public final CharSequence f21786b;

    /* renamed from: c */
    public final CharSequence f21787c;

    /* renamed from: d */
    public final CharSequence f21788d;

    /* renamed from: e */
    public final CharSequence f21789e;

    /* renamed from: f */
    public final CharSequence f21790f;

    /* renamed from: g */
    public final CharSequence f21791g;

    /* renamed from: h */
    public final Uri f21792h;

    /* renamed from: i */
    public final Rating f21793i;

    /* renamed from: j */
    public final Rating f21794j;

    /* renamed from: k */
    public final byte[] f21795k;

    /* renamed from: l */
    public final Uri f21796l;

    /* renamed from: m */
    public final Integer f21797m;

    /* renamed from: n */
    public final Integer f21798n;

    /* renamed from: o */
    public final Integer f21799o;

    /* renamed from: p */
    public final Boolean f21800p;

    /* renamed from: q */
    public final Integer f21801q;

    /* renamed from: r */
    public final Bundle f21802r;

    /* compiled from: MediaMetadata.java */
    /* renamed from: tencent.v4.e1$b */
    /* loaded from: classes.dex */
    public static final class C5728b {

        /* renamed from: a */
        public CharSequence f21803a;

        /* renamed from: b */
        public CharSequence f21804b;

        /* renamed from: c */
        public CharSequence f21805c;

        /* renamed from: d */
        public CharSequence f21806d;

        /* renamed from: e */
        public CharSequence f21807e;

        /* renamed from: f */
        public CharSequence f21808f;

        /* renamed from: g */
        public CharSequence f21809g;

        /* renamed from: h */
        public Uri f21810h;

        /* renamed from: i */
        public Rating f21811i;

        /* renamed from: j */
        public Rating f21812j;

        /* renamed from: k */
        public byte[] f21813k;

        /* renamed from: l */
        public Uri f21814l;

        /* renamed from: m */
        public Integer f21815m;

        /* renamed from: n */
        public Integer f21816n;

        /* renamed from: o */
        public Integer f21817o;

        /* renamed from: p */
        public Boolean f21818p;

        /* renamed from: q */
        public Integer f21819q;

        /* renamed from: r */
        public Bundle f21820r;

        public C5728b() {
        }

        /* renamed from: a */
        public MediaMetadata m2840a() {
            return new MediaMetadata(this, null);
        }

        public C5728b(MediaMetadata e1Var, C5727a aVar) {
            this.f21803a = e1Var.f21785a;
            this.f21804b = e1Var.f21786b;
            this.f21805c = e1Var.f21787c;
            this.f21806d = e1Var.f21788d;
            this.f21807e = e1Var.f21789e;
            this.f21808f = e1Var.f21790f;
            this.f21809g = e1Var.f21791g;
            this.f21810h = e1Var.f21792h;
            this.f21811i = e1Var.f21793i;
            this.f21812j = e1Var.f21794j;
            this.f21813k = e1Var.f21795k;
            this.f21814l = e1Var.f21796l;
            this.f21815m = e1Var.f21797m;
            this.f21816n = e1Var.f21798n;
            this.f21817o = e1Var.f21799o;
            this.f21818p = e1Var.f21800p;
            this.f21819q = e1Var.f21801q;
            this.f21820r = e1Var.f21802r;
        }
    }

    public MediaMetadata(C5728b bVar, C5727a aVar) {
        this.f21785a = bVar.f21803a;
        this.f21786b = bVar.f21804b;
        this.f21787c = bVar.f21805c;
        this.f21788d = bVar.f21806d;
        this.f21789e = bVar.f21807e;
        this.f21790f = bVar.f21808f;
        this.f21791g = bVar.f21809g;
        this.f21792h = bVar.f21810h;
        this.f21793i = bVar.f21811i;
        this.f21794j = bVar.f21812j;
        this.f21795k = bVar.f21813k;
        this.f21796l = bVar.f21814l;
        this.f21797m = bVar.f21815m;
        this.f21798n = bVar.f21816n;
        this.f21799o = bVar.f21817o;
        this.f21800p = bVar.f21818p;
        this.f21801q = bVar.f21819q;
        this.f21802r = bVar.f21820r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaMetadata.class != obj.getClass()) {
            return false;
        }
        MediaMetadata e1Var = (MediaMetadata) obj;
        return C6958m0.m628a(this.f21785a, e1Var.f21785a) && C6958m0.m628a(this.f21786b, e1Var.f21786b) && C6958m0.m628a(this.f21787c, e1Var.f21787c) && C6958m0.m628a(this.f21788d, e1Var.f21788d) && C6958m0.m628a(this.f21789e, e1Var.f21789e) && C6958m0.m628a(this.f21790f, e1Var.f21790f) && C6958m0.m628a(this.f21791g, e1Var.f21791g) && C6958m0.m628a(this.f21792h, e1Var.f21792h) && C6958m0.m628a(this.f21793i, e1Var.f21793i) && C6958m0.m628a(this.f21794j, e1Var.f21794j) && Arrays.equals(this.f21795k, e1Var.f21795k) && C6958m0.m628a(this.f21796l, e1Var.f21796l) && C6958m0.m628a(this.f21797m, e1Var.f21797m) && C6958m0.m628a(this.f21798n, e1Var.f21798n) && C6958m0.m628a(this.f21799o, e1Var.f21799o) && C6958m0.m628a(this.f21800p, e1Var.f21800p) && C6958m0.m628a(this.f21801q, e1Var.f21801q);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21785a, this.f21786b, this.f21787c, this.f21788d, this.f21789e, this.f21790f, this.f21791g, this.f21792h, this.f21793i, this.f21794j, Integer.valueOf(Arrays.hashCode(this.f21795k)), this.f21796l, this.f21797m, this.f21798n, this.f21799o, this.f21800p, this.f21801q});
    }
}
