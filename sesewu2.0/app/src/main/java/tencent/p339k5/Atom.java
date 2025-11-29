package tencent.p339k5;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.k5.d */
/* loaded from: classes.dex */
public abstract class Atom {

    /* renamed from: a */
    public final int f12411a;

    /* compiled from: Atom.java */
    /* renamed from: tencent.k5.d$a */
    /* loaded from: classes.dex */
    public static final class C2832a extends Atom {

        /* renamed from: b */
        public final long f12412b;

        /* renamed from: c */
        public final List<C2833b> f12413c = new ArrayList();

        /* renamed from: d */
        public final List<C2832a> f12414d = new ArrayList();

        public C2832a(int i, long j) {
            super(i);
            this.f12412b = j;
        }

        /* renamed from: b */
        public C2832a m7491b(int i) {
            int size = this.f12414d.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2832a aVar = this.f12414d.get(i2);
                if (aVar.f12411a == i) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: c */
        public C2833b m7490c(int i) {
            int size = this.f12413c.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2833b bVar = this.f12413c.get(i2);
                if (bVar.f12411a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // tencent.p339k5.Atom
        public String toString() {
            String a = Atom.m7492a(this.f12411a);
            String arrays = Arrays.toString(this.f12413c.toArray());
            String arrays2 = Arrays.toString(this.f12414d.toArray());
            StringBuilder R = outline.m3648R(outline.m3657I(arrays2, outline.m3657I(arrays, outline.m3657I(a, 22))), a, " leaves: ", arrays, " containers: ");
            R.append(arrays2);
            return R.toString();
        }
    }

    /* compiled from: Atom.java */
    /* renamed from: tencent.k5.d$b */
    /* loaded from: classes.dex */
    public static final class C2833b extends Atom {

        /* renamed from: b */
        public final ParsableByteArray f12415b;

        public C2833b(int i, ParsableByteArray b0Var) {
            super(i);
            this.f12415b = b0Var;
        }
    }

    public Atom(int i) {
        this.f12411a = i;
    }

    /* renamed from: a */
    public static String m7492a(int i) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i >> 24) & NeuQuant.maxnetpos));
        sb.append((char) ((i >> 16) & NeuQuant.maxnetpos));
        sb.append((char) ((i >> 8) & NeuQuant.maxnetpos));
        sb.append((char) (i & NeuQuant.maxnetpos));
        return sb.toString();
    }

    public String toString() {
        return m7492a(this.f12411a);
    }
}
