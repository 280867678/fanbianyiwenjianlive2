package cd;

import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22890 {

    /* renamed from: ̗̗̖̖  reason: not valid java name and contains not printable characters */
    private static final String f69538 = "android.arch.lifecycle.ViewModelProvider.DefaultKey";
    private final C22917 mViewModelStore;

    /* renamed from: ̗̗̗̗  reason: not valid java name and contains not printable characters */
    private final AbstractC22864 f69539;

    public C22890(@AbstractC22905 AbstractC22904 r1, @AbstractC22905 AbstractC22864 r2) {
        this(r1.getViewModelStore(), r2);
    }

    public C22890(@AbstractC22905 C22917 r1, @AbstractC22905 AbstractC22864 r2) {
        this.f69539 = r2;
        this.mViewModelStore = r1;
    }

    @AbstractC22905
    /* renamed from: ̙̖ */
    public <T extends AbstractC22824> T m68818(@AbstractC22905 Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m68819(CryptoBox.decrypt("F955D6CD6E76262ABEC0401043274C59D33F9F85CFF2A967A6143A2B7182B431A29A465F5AB7FAC5A5EE14EDBDA846706E4F8BA46EE6E77D") + canonicalName, cls);
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("B8DA03F411FFCFC97C68017AB0F9A7BED66FEB9474B17C8226744FB5EE7CB43ADA2F8A04D3178DD8332CF98CFAF150FF39AE5EB3817EEC04"));
    }

    @AbstractC22624
    @AbstractC22905
    /* renamed from: ̗ */
    public <T extends AbstractC22824> T m68819(@AbstractC22905 String str, @AbstractC22905 Class<T> cls) {
        T t = (T) this.mViewModelStore.m68789(str);
        if (cls.isInstance(t)) {
            return t;
        }
        T t2 = (T) this.f69539.create(cls);
        this.mViewModelStore.m68788(str, t2);
        return t2;
    }
}
