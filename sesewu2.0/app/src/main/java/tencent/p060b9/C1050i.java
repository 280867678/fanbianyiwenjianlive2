package tencent.p060b9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p060b9.CharMatcher;

/* compiled from: Splitter.java */
/* renamed from: tencent.b9.i */
/* loaded from: classes.dex */
public final class C1050i {

    /* renamed from: a */
    public final CharMatcher f5981a;

    /* renamed from: b */
    public final AbstractC1052b f5982b;

    /* renamed from: c */
    public final int f5983c = Integer.MAX_VALUE;

    /* compiled from: Splitter.java */
    /* renamed from: tencent.b9.i$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1051a extends AbstractIterator<String> {

        /* renamed from: c */
        public final CharSequence f5984c;

        /* renamed from: d */
        public final CharMatcher f5985d;

        /* renamed from: g */
        public int f5988g;

        /* renamed from: f */
        public int f5987f = 0;

        /* renamed from: e */
        public final boolean f5986e = false;

        public AbstractC1051a(C1050i iVar, CharSequence charSequence) {
            this.f5985d = iVar.f5981a;
            this.f5988g = iVar.f5983c;
            this.f5984c = charSequence;
        }
    }

    /* compiled from: Splitter.java */
    /* renamed from: tencent.b9.i$b */
    /* loaded from: classes.dex */
    public interface AbstractC1052b {
    }

    public C1050i(AbstractC1052b bVar) {
        CharMatcher.C1047d dVar = CharMatcher.C1047d.f5973b;
        this.f5982b = bVar;
        this.f5981a = dVar;
    }

    /* renamed from: a */
    public List<String> m9706a(CharSequence charSequence) {
        Objects.requireNonNull(charSequence);
        C1049h hVar = (C1049h) this.f5982b;
        Objects.requireNonNull(hVar);
        Splitter gVar = new Splitter(hVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (gVar.hasNext()) {
            arrayList.add(gVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
