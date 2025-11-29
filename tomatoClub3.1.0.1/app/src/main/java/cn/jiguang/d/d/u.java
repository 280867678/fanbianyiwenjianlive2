package cn.jiguang.d.d;

import java.util.Comparator;

/* loaded from: classes.dex */
final class u implements Comparator<n> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(n nVar, n nVar2) {
        return (int) (nVar.c().lastModified() - nVar2.c().lastModified());
    }
}
