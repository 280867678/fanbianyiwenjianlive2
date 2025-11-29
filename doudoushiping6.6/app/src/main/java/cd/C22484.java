package cd;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22484 implements InvocationHandler {
    private static final int GET_SIGNATURES = 64;
    private Object object;

    /* renamed from: ̖̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private byte[][] f68194;

    /* renamed from: ̙̖̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private String f68195;

    public C22484(Object obj, byte[][] bArr, String str) {
        this.f68195 = "";
        this.object = obj;
        this.f68194 = bArr;
        this.f68195 = str;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (CryptoBox.decrypt("E731AA7AECD3C689F73354747331524A").equals(method.getName())) {
            String str = (String) objArr[0];
            if ((((Integer) objArr[1]).intValue() & 64) != 0 && this.f68195.equals(str)) {
                PackageInfo packageInfo = (PackageInfo) method.invoke(this.object, objArr);
                packageInfo.signatures = new Signature[this.f68194.length];
                for (int i = 0; i < packageInfo.signatures.length; i++) {
                    packageInfo.signatures[i] = new Signature(this.f68194[i]);
                }
                return packageInfo;
            }
        }
        return method.invoke(this.object, objArr);
    }
}
