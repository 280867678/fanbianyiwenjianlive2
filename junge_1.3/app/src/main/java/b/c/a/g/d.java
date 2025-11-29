package b.c.a.g;

import b.c.a.e.a;
import de.robv.android.xposed.XC_MethodHook;
import java.nio.ByteBuffer;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public class d extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f2646b;

    public d(e eVar) {
        this.f2646b = eVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Object obj = methodHookParam.thisObject;
            Cipher cipher = (Cipher) obj;
            a aVar = this.f2646b.f2647a.get(Integer.valueOf(System.identityHashCode(obj)));
            byte[] bArr = new byte[0];
            byte[] bArr2 = new byte[0];
            Object[] objArr = methodHookParam.args;
            int length = objArr.length;
            if (length == 1) {
                bArr = (byte[]) objArr[0];
                bArr2 = (byte[]) methodHookParam.getResult();
            } else if (length == 2) {
                bArr = ((ByteBuffer) objArr[0]).array();
                bArr2 = ((ByteBuffer) objArr[2]).array();
            } else if (length == 3) {
                int intValue = ((Integer) objArr[1]).intValue();
                int intValue2 = ((Integer) methodHookParam.args[2]).intValue();
                bArr2 = (byte[]) methodHookParam.getResult();
                bArr = new byte[intValue2];
                System.arraycopy((byte[]) objArr[0], intValue, bArr, 0, intValue2);
            } else if (length == 4) {
                int intValue3 = ((Integer) objArr[1]).intValue();
                int intValue4 = ((Integer) methodHookParam.args[2]).intValue();
                bArr2 = (byte[]) methodHookParam.args[3];
                bArr = new byte[intValue4];
                System.arraycopy((byte[]) objArr[0], intValue3, bArr, 0, intValue4);
            } else if (length == 5) {
                int intValue5 = ((Integer) objArr[1]).intValue();
                int intValue6 = ((Integer) methodHookParam.args[2]).intValue();
                Object[] objArr2 = methodHookParam.args;
                byte[] bArr3 = (byte[]) objArr2[3];
                int intValue7 = ((Integer) objArr2[4]).intValue();
                byte[] bArr4 = new byte[bArr3.length - intValue7];
                byte[] bArr5 = new byte[intValue6];
                System.arraycopy((byte[]) objArr[0], intValue5, bArr5, 0, intValue6);
                System.arraycopy(bArr3, intValue7, bArr4, 0, bArr3.length - intValue7);
                bArr2 = bArr4;
                bArr = bArr5;
            }
            aVar.f2624d.write(bArr);
            aVar.f2622b.write(bArr2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
