package com.yanzhenjie.permission.bridge;

import a.b.a.g0;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yanzhenjie.permission.p.d;

/* loaded from: classes.dex */
public final class BridgeActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6115a = "KEY_TYPE";

    /* renamed from: b  reason: collision with root package name */
    private static final String f6116b = "KEY_PERMISSIONS";

    static {
        StubApp.interface11(9867);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(d dVar, String[] strArr) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 2);
        intent.putExtra(m5371("블刍\ufe1fﾠ븏刍︔ﾲ븖创︕ﾶ븐分︕").intern(), strArr);
        dVar.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 1);
        dVar.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 3);
        dVar.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 7);
        dVar.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 6);
        dVar.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 4);
        dVar.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 8);
        dVar.a(intent);
    }

    /* renamed from: ًًًٌٌٌٌٌٍََُِّْٖٖٖٕٟٖٖٟٖٞٓٞٙٚٛٓٛٓٛٓٙٔٙٞٝ  reason: not valid java name and contains not printable characters */
    private static int m5370(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 946600590;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍََََُُِْْْٕٕٖٜٟٕٕٜٜٚ٘ٗٝٙٛٗٔٓٗ٘ٙٞٝٙٝٔ  reason: not valid java name and contains not printable characters */
    private static String m5371(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48735));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21064));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65094));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        b.a(this);
        finish();
    }

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            return true;
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i2, @g0 String[] strArr, @g0 int[] iArr);

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i2) {
        super.startActivityForResult(intent, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(d dVar) {
        Intent intent = new Intent(dVar.f(), BridgeActivity.class);
        intent.putExtra(m5371("블刍\ufe1fﾠ븋刑︖ﾺ").intern(), 5);
        dVar.a(intent);
    }
}
