package bin.mt.signature.killer;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import com.lingrui.app.base.BaseApplication;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes.dex */
public class HookApplication9937 extends BaseApplication implements InvocationHandler {
    private static final int GET_SIGNATURES = 64;
    private String appPkgName = "";
    private Object base;
    private byte[][] sign;

    private void hook(Context context) {
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode("AQAABUcwggVDMIIEK6ADAgECAgRl5SjrMA0GCSqGSIb3DQEBCwUAMIIBUDFlMGMGA1UEBgxcKO+/\nve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/\nve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/vSkxQTA/BgNVBAgMOCjvv73vv73vv73vv73v\nv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv70pMUowSAYDVQQHDEEo77+9\n77+977+977+977+977+977+977+977+977+977+977+977+977+977+977+977+977+977+977+9\n77+9KTEPMA0GA1UEChMGKGxya2opMQ0wCwYDVQQLEwQob3UpMTgwNgYDVQQDDC8o77+977+977+9\n77+977+977+977+977+977+977+977+977+977+977+977+9KTAeFw0yMjA2MTAwNzU3MDRaFw00\nOTEwMjYwNzU3MDRaMIIBUDFlMGMGA1UEBgxcKO+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/\nve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/ve+/\nve+/vSkxQTA/BgNVBAgMOCjvv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv73vv73v\nv73vv73vv73vv73vv70pMUowSAYDVQQHDEEo77+977+977+977+977+977+977+977+977+977+9\n77+977+977+977+977+977+977+977+977+977+977+9KTEPMA0GA1UEChMGKGxya2opMQ0wCwYD\nVQQLEwQob3UpMTgwNgYDVQQDDC8o77+977+977+977+977+977+977+977+977+977+977+977+9\n77+977+977+9KTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAL4+8nIiDVDnozxRiBM2\na1Z4rXJW3k76XLMHYaQXjYSsso97TUbq7d5FaQRvU4J50s2D/nxNuwanRIod7e0fVcOLuEPds8TR\nMxiZBnfX6pJ9gISVljFLGhowD9DlLnV7rzwhyguMavOGSjHi4mcRLt6b9wPkGVp6Fc6Hq7vkiACq\nW1NKMmswpYdavpt1dGFIdfYidjGROyP205vaolty8VjcT3T124DsPcRR0SvAT52wIHlV+WSvvVCc\np2z1KMb65+n4wytMJaVl5Q9/eTYgv2bk6QOJQG/bYPu17CZLLg7hZYew4yDvAuUa/Ug2Nw/ZBYFS\nAhk8LqR5w00sCql7Y20CAwEAAaMhMB8wHQYDVR0OBBYEFKzBDWGVS7xLanti0oIrqTwD2+5lMA0G\nCSqGSIb3DQEBCwUAA4IBAQArhrgR8JUEOsMsxEvvpEG5grpHzwOSWjwfSst+wnU9MEno48nEE14e\nyQ6uK55XdwCiX4IHgF5O+U/Nsl5759zvKUlGggfyGP59DMbRpMRcgXEqIDVisggREzKxD4El65VE\ngaamQWGak+OK1NODHPBt3i8LdjjwxfElaLpkyQbyOBjBLi0+YAdBYr9wyXELtsBnVc8YqvdcZKG1\nrwsdBOQGXV1DAOMd7+Vngcpc3CDk6aQsaYHTyLyUIqAyIpSrusySCV84EaUsUQPXQ4S7IEBtm2C3\nXm14WToS4+iFnWvFUFdodva/HnSfDlXulQPc6/8/jCLs33lncHLFunOjTMdx\n", 0)));
            byte[][] bArr = new byte[dataInputStream.read() & 255];
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = new byte[dataInputStream.readInt()];
                dataInputStream.readFully(bArr[i]);
            }
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object invoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("sPackageManager");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(invoke);
            Class<?> cls2 = Class.forName("android.content.pm.IPackageManager");
            this.base = obj;
            this.sign = bArr;
            this.appPkgName = context.getPackageName();
            Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, this);
            declaredField.set(invoke, newProxyInstance);
            PackageManager packageManager = context.getPackageManager();
            Field declaredField2 = packageManager.getClass().getDeclaredField("mPM");
            declaredField2.setAccessible(true);
            declaredField2.set(packageManager, newProxyInstance);
            System.out.println("PmsHook success.");
        } catch (Exception e) {
            System.err.println("PmsHook failed.");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        hook(context);
        super.attachBaseContext(context);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if ("getPackageInfo".equals(method.getName())) {
            String str = (String) objArr[0];
            if ((((Integer) objArr[1]).intValue() & 64) != 0 && this.appPkgName.equals(str)) {
                PackageInfo packageInfo = (PackageInfo) method.invoke(this.base, objArr);
                packageInfo.signatures = new Signature[this.sign.length];
                for (int i = 0; i < packageInfo.signatures.length; i++) {
                    packageInfo.signatures[i] = new Signature(this.sign[i]);
                }
                return packageInfo;
            }
        }
        return method.invoke(this.base, objArr);
    }
}
