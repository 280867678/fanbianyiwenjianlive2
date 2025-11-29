package b.c.a.g;

import android.util.Log;
import b.c.a.e.c;
import de.robv.android.xposed.XC_MethodHook;
import java.nio.ByteBuffer;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public class j extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2652b;

    public j(k kVar) {
        this.f2652b = kVar;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            Log.e(this.f2652b.f2654b, "Hmac update");
            Object obj = methodHookParam.thisObject;
            Mac mac = (Mac) obj;
            c cVar = this.f2652b.f2653a.get(Integer.valueOf(System.identityHashCode(obj)));
            byte[] bArr = new byte[0];
            Object[] objArr = methodHookParam.args;
            int length = objArr.length;
            if (length == 1) {
                String name = objArr[0].getClass().getName();
                if (name.contains("ByteBuffer")) {
                    bArr = ((ByteBuffer) methodHookParam.args[0]).array();
                } else if (name.equals("[B")) {
                    bArr = (byte[]) methodHookParam.args[0];
                } else {
                    bArr[0] = ((Byte) methodHookParam.args[0]).byteValue();
                }
            } else if (length == 3) {
                int intValue = ((Integer) objArr[1]).intValue();
                int intValue2 = ((Integer) methodHookParam.args[2]).intValue();
                byte[] bArr2 = new byte[intValue2];
                System.arraycopy((byte[]) objArr[0], intValue, bArr2, 0, intValue2);
                bArr = bArr2;
            }
            cVar.f2637d.write(bArr);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
