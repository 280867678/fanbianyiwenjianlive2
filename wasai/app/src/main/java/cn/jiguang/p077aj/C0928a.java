package cn.jiguang.p077aj;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.security.MessageDigest;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: cn.jiguang.aj.a */
/* loaded from: classes.dex */
public class C0928a implements IInterface {

    /* renamed from: a */
    private IBinder f5237a;

    /* renamed from: b */
    private String f5238b;

    /* renamed from: c */
    private String f5239c = C1232d.m19086h("bFWKQsRzI9d+ktdqxw44MA==");

    /* renamed from: d */
    private String f5240d = C1232d.m19086h("vWw3rdN6/HN94yy83HO8Lw==");

    /* renamed from: e */
    private String f5241e = C1232d.m19086h("Ha7IUc4OlbRIQFpw3FJeZw==");

    /* renamed from: f */
    private String f5242f = C1232d.m19086h("qFFOesfckPwVmbfqzGl5oBCLe9WD17E04n+Ic7C9fCw=");

    public C0928a(IBinder iBinder) {
        this.f5237a = iBinder;
    }

    /* renamed from: a */
    private String m20826a(String str, String str2, String str3) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(this.f5242f);
            obtain.writeString(str);
            obtain.writeString(str2);
            obtain.writeString(str3);
            this.f5237a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } catch (Throwable th) {
            try {
                C0972a.m20675e("OppoAdvertisingInterface", "getIdByType error: " + th.getMessage());
                obtain2.recycle();
                obtain.recycle();
                return "";
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    /* renamed from: b */
    private String m20825b(Context context) {
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(this.f5238b)) {
            Signature[] signatureArr = null;
            try {
                signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures;
            } catch (PackageManager.NameNotFoundException e) {
                C0972a.m20675e("OppoAdvertisingInterface", "packageName: " + packageName + " getPackageInfo error: " + e.getMessage());
            }
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest instance = MessageDigest.getInstance("SHA1");
                    if (instance != null) {
                        byte[] digest = instance.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | 256).substring(1, 3));
                        }
                        this.f5238b = sb.toString();
                    }
                } catch (Throwable th) {
                    C0972a.m20675e("OppoAdvertisingInterface", "package sign error: " + th.getMessage());
                }
            }
        }
        return this.f5238b;
    }

    /* renamed from: a */
    public String m20827a(Context context) {
        return context == null ? "" : m20826a(context.getPackageName(), m20825b(context), this.f5239c);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }
}
