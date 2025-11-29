package tencent.p321ji;

import android.util.Base64;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.request.ManManLuXPackagerequest;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p228gi.ManManLuApi;
import tencent.p455ns.Unit;
import tencent.p507pi.ManManLuXpackageUtil;
import tencent.p686vb.GsonUtil;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ji.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C2739j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2739j f11927a = new C2739j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        String str;
        int i = ManManLuLaunchFragment.f11933j0;
        C5964j.m2153e((Unit) obj, "it");
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar = ManManLuApi.C2165a.f9902b;
        C5964j.m2155c(aVar);
        aVar.m8409i().m3713b();
        ManManLuApi aVar2 = ManManLuApi.C2165a.f9902b;
        C5964j.m2155c(aVar2);
        String c = GsonUtil.m2229c(new ManManLuXPackagerequest(null, 0, null, 0L, 15, null));
        byte[] bArr = ManManLuXpackageUtil.f17260a;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(ManManLuXpackageUtil.f17260a, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(ManManLuXpackageUtil.f17261b);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            byte[] bytes = c.getBytes(StandardCharsets.UTF_8);
            int length = ManManLuXpackageUtil.f17261b.length + bytes.length;
            byte[] bArr2 = new byte[length];
            int i2 = 0;
            while (i2 < length) {
                byte[] bArr3 = ManManLuXpackageUtil.f17261b;
                bArr2[i2] = i2 >= bArr3.length ? bytes[i2 - bArr3.length] : bArr3[i2];
                i2++;
            }
            str = Base64.encodeToString(cipher.doFinal(bArr2), 2);
        } catch (Exception unused) {
            str = "";
        }
        String replace = str.replace("+", "-").replace("/", "_");
        C5964j.m2154d(replace, "encrypt(\n               …                        )");
        aVar2.m8414d(replace).m3713b();
        Objects.requireNonNull(ManManLuApi.f9900a);
        ManManLuApi aVar3 = ManManLuApi.C2165a.f9902b;
        C5964j.m2155c(aVar3);
        return aVar3.m8407k(2).m3713b();
    }
}
