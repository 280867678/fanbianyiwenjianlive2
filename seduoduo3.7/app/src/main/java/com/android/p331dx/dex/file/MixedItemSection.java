package com.android.p331dx.dex.file;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.util.AnnotatedOutput;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.android.dx.dex.file.MixedItemSection */
/* loaded from: classes.dex */
public final class MixedItemSection extends Section {

    /* renamed from: f */
    public static final Comparator<OffsettedItem> f10117f = new Comparator<OffsettedItem>() { // from class: com.android.dx.dex.file.MixedItemSection.1
        /* renamed from: a */
        public int compare(OffsettedItem offsettedItem, OffsettedItem offsettedItem2) {
            return offsettedItem.mo34109a().compareTo(offsettedItem2.mo34109a());
        }
    };

    /* renamed from: i */
    public final SortType f10120i;

    /* renamed from: g */
    public final ArrayList<OffsettedItem> f10118g = new ArrayList<>(100);

    /* renamed from: h */
    public final HashMap<OffsettedItem, OffsettedItem> f10119h = new HashMap<>(100);

    /* renamed from: j */
    public int f10121j = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.dex.file.MixedItemSection$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C27242 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10122a = new int[SortType.values().length];

        static {
            try {
                f10122a[SortType.INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10122a[SortType.TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.dex.file.MixedItemSection$SortType */
    /* loaded from: classes.dex */
    public enum SortType {
        NONE,
        TYPE,
        INSTANCE
    }

    public MixedItemSection(String str, DexFile dexFile, int i, SortType sortType) {
        super(str, dexFile, i);
        this.f10120i = sortType;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: a */
    public int mo34114a(Item item) {
        return ((OffsettedItem) item).m34165e();
    }

    /* renamed from: b */
    public synchronized <T extends OffsettedItem> T m34172b(T t) {
        m34141h();
        T t2 = (T) this.f10119h.get(t);
        if (t2 != null) {
            return t2;
        }
        m34174a((OffsettedItem) t);
        this.f10119h.put(t, t);
        return t;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: c */
    public void mo34113c(AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        DexFile b = m34148b();
        Iterator<OffsettedItem> it = this.f10118g.iterator();
        int i = 0;
        boolean z = true;
        while (it.hasNext()) {
            OffsettedItem next = it.next();
            if (e) {
                if (z) {
                    z = false;
                } else {
                    annotatedOutput.mo33342a(0, "\n");
                }
            }
            int f = next.m34164f() - 1;
            int i2 = (~f) & (i + f);
            if (i != i2) {
                annotatedOutput.mo33269a(i2 - i);
                i = i2;
            }
            next.mo34125a(b, annotatedOutput);
            i += next.mo34124d();
        }
        if (i != this.f10121j) {
            throw new RuntimeException("output size mismatch");
        }
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: d */
    public Collection<? extends Item> mo34118d() {
        return this.f10118g;
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: f */
    public void mo34112f() {
        DexFile b = m34148b();
        int i = 0;
        while (true) {
            int size = this.f10118g.size();
            if (i < size) {
                while (i < size) {
                    this.f10118g.get(i).mo34108a(b);
                    i++;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.android.p331dx.dex.file.Section
    /* renamed from: i */
    public int mo34111i() {
        m34142g();
        return this.f10121j;
    }

    /* renamed from: j */
    public void m34171j() {
        m34142g();
        int i = C27242.f10122a[this.f10120i.ordinal()];
        if (i == 1) {
            Collections.sort(this.f10118g);
        } else if (i == 2) {
            Collections.sort(this.f10118g, f10117f);
        }
        int size = this.f10118g.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            OffsettedItem offsettedItem = this.f10118g.get(i3);
            try {
                int a = offsettedItem.m34167a(this, i2);
                if (a >= i2) {
                    i2 = offsettedItem.mo34124d() + a;
                } else {
                    throw new RuntimeException("bogus place() result for " + offsettedItem);
                }
            } catch (RuntimeException e) {
                throw ExceptionWithContext.m35147a(e, "...while placing " + offsettedItem);
            }
        }
        this.f10121j = i2;
    }

    /* renamed from: a */
    public void m34174a(OffsettedItem offsettedItem) {
        m34141h();
        try {
            if (offsettedItem.m34164f() <= m34151a()) {
                this.f10118g.add(offsettedItem);
                return;
            }
            throw new IllegalArgumentException("incompatible item alignment");
        } catch (NullPointerException unused) {
            throw new NullPointerException("item == null");
        }
    }

    /* renamed from: a */
    public void m34173a(AnnotatedOutput annotatedOutput, ItemType itemType, String str) {
        m34142g();
        TreeMap treeMap = new TreeMap();
        Iterator<OffsettedItem> it = this.f10118g.iterator();
        while (it.hasNext()) {
            OffsettedItem next = it.next();
            if (next.mo34109a() == itemType) {
                treeMap.put(next.mo34103h(), next);
            }
        }
        if (treeMap.size() != 0) {
            annotatedOutput.mo33342a(0, str);
            for (Map.Entry entry : treeMap.entrySet()) {
                annotatedOutput.mo33342a(0, ((OffsettedItem) entry.getValue()).m34163g() + ' ' + ((String) entry.getKey()) + '\n');
            }
        }
    }
}
