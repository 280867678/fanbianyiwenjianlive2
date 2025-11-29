package b.c.a.g;

import android.util.Base64;
import b.c.a.e.d;
import com.junge.algorithmAide.bean.MessageDigestData;
import com.junge.algorithmAide.hook.Tools;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class r extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f2670b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s f2671c;

    public r(s sVar, long j) {
        this.f2671c = sVar;
        this.f2670b = j;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj;
        int identityHashCode;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        byte[] bArr2;
        try {
            obj = methodHookParam.thisObject;
            identityHashCode = System.identityHashCode(obj);
            byteArrayOutputStream = this.f2671c.f2672a.get(Integer.valueOf(identityHashCode));
        } catch (Exception e2) {
            e2.printStackTrace();
            return;
        }
        if (byteArrayOutputStream == null) {
            Object[] objArr = methodHookParam.args;
            if (objArr == null || objArr.length != 3) {
                if (objArr != null && objArr.length == 1) {
                    bArr = (byte[]) objArr[0];
                }
                bArr = new byte[0];
            } else {
                int intValue = ((Integer) objArr[1]).intValue();
                int intValue2 = ((Integer) methodHookParam.args[2]).intValue();
                if (intValue >= 0 && intValue2 > 0) {
                    bArr = new byte[intValue2];
                    System.arraycopy(methodHookParam.args[0], intValue, bArr, 0, intValue2);
                }
                bArr = new byte[0];
            }
            e2.printStackTrace();
            return;
        }
        bArr = byteArrayOutputStream.toByteArray();
        if (bArr.length <= this.f2670b && bArr.length != 0) {
            String obj2 = XposedHelpers.getObjectField(obj, "algorithm").toString();
            try {
                bArr2 = (byte[]) methodHookParam.getResult();
            } catch (Exception unused) {
                bArr2 = null;
            }
            String e3 = Tools.e();
            if (!(bArr2 == null || d.f2641a == null)) {
                d.f2641a.insert(new MessageDigestData(obj2, new String(bArr), Base64.encodeToString(bArr, 0), Tools.b(bArr2), e3));
            }
            this.f2671c.f2672a.remove(Integer.valueOf(identityHashCode));
        }
    }
}
