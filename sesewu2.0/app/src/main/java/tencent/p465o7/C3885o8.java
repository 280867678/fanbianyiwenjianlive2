package tencent.p465o7;

import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.o8 */
/* loaded from: classes.dex */
public final class C3885o8 implements AbstractC3781h9 {

    /* renamed from: b */
    public static final AbstractC3975u8 f15985b = new C3840l8();

    /* renamed from: a */
    public final AbstractC3975u8 f15986a;

    public C3885o8() {
        AbstractC3975u8 u8Var;
        AbstractC3975u8[] u8VarArr = new AbstractC3975u8[2];
        u8VarArr[0] = C3899p7.f16008a;
        try {
            u8Var = (AbstractC3975u8) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            u8Var = f15985b;
        }
        u8VarArr[1] = u8Var;
        C3870n8 n8Var = new C3870n8(u8VarArr);
        Charset charset = C3675a8.f15512a;
        this.f15986a = n8Var;
    }
}
