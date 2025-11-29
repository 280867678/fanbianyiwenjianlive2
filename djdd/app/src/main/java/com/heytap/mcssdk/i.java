package com.heytap.mcssdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.heytap.mcssdk.o.e;
import com.pgl.sys.ces.out.ISdkLite;
import d.h.a.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Intent f5323a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f5324b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(a aVar, Intent intent) {
        this.f5324b = aVar;
        this.f5323a = intent;
    }

    /* renamed from: ًًٌٌٌٍٍٍٍَُُُُِّّْْٜٜٕٕٖٕٕٜ٘٘ٛٛٔٞٛٞٙٞٞ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m4363(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53487));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2956));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍَََُُُُِِّّٖٟٕٜٜٖٖٕٕٟٕٟٛٛٓٛٔٞٞ٘ٔٗٓ  reason: not valid java name and contains not printable characters */
    private static int m4364(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1452254712);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Context context;
        Bundle bundle = new Bundle();
        bundle.putAll(this.f5323a.getExtras());
        try {
            b.a(iBinder).b(bundle);
        } catch (Exception e2) {
            e.a(m4363("킍\u0be5ﾑﾛ킢௯ﾌﾬ킊\u0bfeﾉﾖ킌௩\uffdfﾚ킗௯ﾚﾏ킛\u0be5ﾐﾑ탕").intern() + e2);
        }
        context = this.f5324b.f5310b;
        context.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
