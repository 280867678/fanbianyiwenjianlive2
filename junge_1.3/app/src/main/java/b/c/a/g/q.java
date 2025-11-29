package b.c.a.g;

import de.robv.android.xposed.XC_MethodHook;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class q extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f2668b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ s f2669c;

    public q(s sVar, long j) {
        this.f2669c = sVar;
        this.f2668b = j;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            int identityHashCode = System.identityHashCode(methodHookParam.thisObject);
            ByteArrayOutputStream byteArrayOutputStream = this.f2669c.f2672a.get(Integer.valueOf(identityHashCode));
            if (byteArrayOutputStream == null) {
                byteArrayOutputStream = new ByteArrayOutputStream();
            }
            byte[] bArr = (byte[]) methodHookParam.args[0];
            if (bArr != null && bArr.length <= this.f2668b && bArr.length + byteArrayOutputStream.size() <= this.f2668b) {
                byteArrayOutputStream.write(bArr);
                this.f2669c.f2672a.put(Integer.valueOf(identityHashCode), byteArrayOutputStream);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
