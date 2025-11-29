package com.airbnb.lottie.p048a.p049a;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

@TargetApi(19)
/* renamed from: com.airbnb.lottie.a.a.k */
/* loaded from: classes2.dex */
public class C2440k implements AbstractC2438i, AbstractC2443m {

    /* renamed from: d */
    private final String f4667d;

    /* renamed from: f */
    private final MergePaths f4669f;

    /* renamed from: a */
    private final Path f4664a = new Path();

    /* renamed from: b */
    private final Path f4665b = new Path();

    /* renamed from: c */
    private final Path f4666c = new Path();

    /* renamed from: e */
    private final List<AbstractC2443m> f4668e = new ArrayList();

    public C2440k(MergePaths mergePaths) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f4667d = mergePaths.m67350a();
            this.f4669f = mergePaths;
            return;
        }
        throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2438i
    /* renamed from: a */
    public void mo67706a(ListIterator<AbstractC2431b> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            AbstractC2431b previous = listIterator.previous();
            if (previous instanceof AbstractC2443m) {
                this.f4668e.add((AbstractC2443m) previous);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: a */
    public void mo67228a(List<AbstractC2431b> list, List<AbstractC2431b> list2) {
        for (int i = 0; i < this.f4668e.size(); i++) {
            this.f4668e.get(i).mo67228a(list, list2);
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2443m
    /* renamed from: e */
    public Path mo67704e() {
        this.f4666c.reset();
        int i = C24411.f4670a[this.f4669f.m67349b().ordinal()];
        if (i == 1) {
            m67712a();
        } else if (i == 2) {
            m67711a(Path.Op.UNION);
        } else if (i == 3) {
            m67711a(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            m67711a(Path.Op.INTERSECT);
        } else if (i == 5) {
            m67711a(Path.Op.XOR);
        }
        return this.f4666c;
    }

    /* renamed from: com.airbnb.lottie.a.a.k$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C24411 {

        /* renamed from: a */
        static final /* synthetic */ int[] f4670a = new int[MergePaths.MergePathsMode.values().length];

        static {
            try {
                f4670a[MergePaths.MergePathsMode.Merge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4670a[MergePaths.MergePathsMode.Add.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4670a[MergePaths.MergePathsMode.Subtract.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4670a[MergePaths.MergePathsMode.Intersect.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4670a[MergePaths.MergePathsMode.ExcludeIntersections.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.airbnb.lottie.p048a.p049a.AbstractC2431b
    /* renamed from: b */
    public String mo67226b() {
        return this.f4667d;
    }

    /* renamed from: a */
    private void m67712a() {
        for (int i = 0; i < this.f4668e.size(); i++) {
            this.f4666c.addPath(this.f4668e.get(i).mo67704e());
        }
    }

    @TargetApi(19)
    /* renamed from: a */
    private void m67711a(Path.Op op) {
        this.f4665b.reset();
        this.f4664a.reset();
        for (int size = this.f4668e.size() - 1; size >= 1; size--) {
            AbstractC2443m mVar = this.f4668e.get(size);
            if (mVar instanceof C2432c) {
                C2432c cVar = (C2432c) mVar;
                List<AbstractC2443m> c = cVar.m67721c();
                for (int size2 = c.size() - 1; size2 >= 0; size2--) {
                    Path e = c.get(size2).mo67704e();
                    e.transform(cVar.m67720d());
                    this.f4665b.addPath(e);
                }
            } else {
                this.f4665b.addPath(mVar.mo67704e());
            }
        }
        AbstractC2443m mVar2 = this.f4668e.get(0);
        if (mVar2 instanceof C2432c) {
            C2432c cVar2 = (C2432c) mVar2;
            List<AbstractC2443m> c2 = cVar2.m67721c();
            for (int i = 0; i < c2.size(); i++) {
                Path e2 = c2.get(i).mo67704e();
                e2.transform(cVar2.m67720d());
                this.f4664a.addPath(e2);
            }
        } else {
            this.f4664a.set(mVar2.mo67704e());
        }
        this.f4666c.op(this.f4664a, this.f4665b, op);
    }
}
