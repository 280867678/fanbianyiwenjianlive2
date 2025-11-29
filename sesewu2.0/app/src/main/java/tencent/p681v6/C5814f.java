package tencent.p681v6;

import java.util.Comparator;
import tencent.p681v6.SpannedToHtmlConverter;

/* compiled from: lambda */
/* renamed from: tencent.v6.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5814f implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C5814f f22348a = new C5814f();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SpannedToHtmlConverter.C5823c cVar = (SpannedToHtmlConverter.C5823c) obj;
        SpannedToHtmlConverter.C5823c cVar2 = (SpannedToHtmlConverter.C5823c) obj2;
        int compare = Integer.compare(cVar2.f22376a, cVar.f22376a);
        if (compare != 0) {
            return compare;
        }
        int compareTo = cVar2.f22378c.compareTo(cVar.f22378c);
        return compareTo != 0 ? compareTo : cVar2.f22379d.compareTo(cVar.f22379d);
    }
}
