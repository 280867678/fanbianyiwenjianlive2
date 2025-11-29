package tencent.p681v6;

import java.util.Comparator;
import tencent.p681v6.SpannedToHtmlConverter;

/* compiled from: lambda */
/* renamed from: tencent.v6.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C5813e implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C5813e f22341a = new C5813e();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SpannedToHtmlConverter.C5823c cVar = (SpannedToHtmlConverter.C5823c) obj;
        SpannedToHtmlConverter.C5823c cVar2 = (SpannedToHtmlConverter.C5823c) obj2;
        int compare = Integer.compare(cVar2.f22377b, cVar.f22377b);
        if (compare != 0) {
            return compare;
        }
        int compareTo = cVar.f22378c.compareTo(cVar2.f22378c);
        return compareTo != 0 ? compareTo : cVar.f22379d.compareTo(cVar2.f22379d);
    }
}
