package p013c.p017b.p018a.p019a.p048k.p049a;

import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: c.b.a.a.k.a.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0957a implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C0957a f6879a = new C0957a();

    private /* synthetic */ C0957a() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = Integer.compare(((Cea708Decoder.Cea708CueInfo) obj2).f18116c, ((Cea708Decoder.Cea708CueInfo) obj).f18116c);
        return compare;
    }
}
