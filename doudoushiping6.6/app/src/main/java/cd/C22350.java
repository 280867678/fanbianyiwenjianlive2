package cd;

import com.cloudinject.feature.ann.Dex2C;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̖̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22350 {
    private String name;

    /* renamed from: ̖̖̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private String f67918;

    /* renamed from: ̙̖̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    private C22322 f67919;

    public C22350(C22322 r1) {
        this.f67919 = r1;
    }

    /* renamed from: ̖̙̙̙  reason: not valid java name and contains not printable characters */
    public int m72637(String str) {
        this.f67918 = CryptoBox.decrypt("2F0A0BCC6FB35D89");
        this.name = str;
        return get();
    }

    /* renamed from: ̖̙̖̗  reason: not valid java name and contains not printable characters */
    public int m72636(String str) {
        this.f67918 = CryptoBox.decrypt("33BE3EC2A3180786");
        this.name = str;
        return get();
    }

    /* renamed from: ̖̖̖̗  reason: not valid java name and contains not printable characters */
    public int m72635(String str) {
        this.f67918 = CryptoBox.decrypt("E51FE2F45839D91A64B0D33F33957725");
        this.name = str;
        return get();
    }

    /* renamed from: ̙̖̙̙  reason: not valid java name and contains not printable characters */
    public int m72638(String str) {
        this.f67918 = CryptoBox.decrypt("10D944CCF97A2E04");
        this.name = str;
        return get();
    }

    private int get() {
        return this.f67919.m72613().getIdentifier(this.name, this.f67918, this.f67919.m72610());
    }
}
