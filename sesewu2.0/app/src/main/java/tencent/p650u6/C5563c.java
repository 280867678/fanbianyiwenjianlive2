package tencent.p650u6;

import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: tencent.u6.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C5563c implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C5563c f21055a = new C5563c();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        int[] iArr = DefaultTrackSelector.f21078f;
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }
}
