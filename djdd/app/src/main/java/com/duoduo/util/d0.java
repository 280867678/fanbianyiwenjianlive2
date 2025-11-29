package com.duoduo.util;

import android.app.Activity;
import android.content.Context;
import com.duoduo.ui.widgets.m;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.f.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: PermissionUtils.java */
/* loaded from: classes.dex */
public class d0 {
    public static final String EVENT_ID = "Permission";
    public static final String PHONE_STATE_DENIED = "PhoneState_Denied";
    public static final String PHONE_STATE_GRANTED = "PhoneState_Granted";
    public static final String SDCARD_DENIED = "SDCard_Denied";
    public static final String SDCARD_GRANTED = "SDCard_Granted";

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f4801a = {m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▸ृ䰟ﾺ▯ॕ䰊ﾳ▢ै䰟ﾰ▯ग़䰌ﾺ").intern(), m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾨ▯॒䰟ﾺ▢फ़䰓ﾫ▸ॉ䰅ﾾ▱ॄ䰘ﾫ▲ॉ䰊ﾸ▸").intern()};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public static class b implements m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f4803a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f4804b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String[] f4805c;

        b(Activity activity, g gVar, String[] strArr) {
            this.f4803a = activity;
            this.f4804b = gVar;
            this.f4805c = strArr;
        }

        /* renamed from: ٌٌٌٍٍََُُُِِْٟٟٕٖٜٕٕٖٕ٘ٛٚٛٞٛ٘ٔٔٚٛ٘ٛ٘ٚٚٛٚ  reason: not valid java name and contains not printable characters */
        private static int m3911(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-835228997);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٌٍٍَُِِّّّّْْْٟٜٜٜٟٜٖٙٓٝٚٓٚٚٙٔٝ٘ٞٙٔٛٗ  reason: not valid java name and contains not printable characters */
        private static String m3912(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16674));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49240));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 54403));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.ui.widgets.m.e
        public void a() {
            d0.c(this.f4803a, this.f4804b, this.f4805c);
        }

        @Override // com.duoduo.ui.widgets.m.e
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public static class c implements com.yanzhenjie.permission.a<List<String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f4806a;

        c(g gVar) {
            this.f4806a = gVar;
        }

        /* renamed from: ًًًًٌٌٌٍٍََُِِْْٜٜٜٕٟٜٟٔٛٛٚٚٓٝٛٝٛٙٚٞٔٙٙٔ  reason: not valid java name and contains not printable characters */
        private static String m3913(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 50866));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37018));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32189));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍٍََََََُِْْٜٟٖٕٜٕٜٛٚٓٔ٘ٔٙ٘ٞٞٗٓٔٔ٘  reason: not valid java name and contains not printable characters */
        private static int m3914(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-175948436);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(List<String> list) {
            g gVar = this.f4806a;
            if (gVar != null) {
                gVar.a(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public static class d implements com.yanzhenjie.permission.a<List<String>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f4807a;

        d(g gVar) {
            this.f4807a = gVar;
        }

        /* renamed from: ًًٌٌََُُِِّّّْْْٖٜٖٗ٘ٚٞٚٓٝٝٞٓٔٛٛ٘٘ٛٗٓٛ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m3915(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59522));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30491));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15843));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍٍٍٍٍََََََُُِّّْْْْٜٕٖٟٖٕٗٛٞٛٗٝٓٚٛٛٚٛ٘  reason: not valid java name and contains not printable characters */
        private static int m3916(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 819773698;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(List<String> list) {
            g gVar = this.f4807a;
            if (gVar != null) {
                gVar.a(list, true);
            }
        }
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    static class e implements m.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f4808a;

        e(Activity activity) {
            this.f4808a = activity;
        }

        /* renamed from: ٌٌٌٍٍٍََُُّْْٖٜٖٕٟٕٟٟٗٞٛٗٝٛٝ٘ٚ٘ٝٞٞٝٛٝٚٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3917(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65055));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64616));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40681));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍٍََُِّّْٕٕٟٜٟٖٖٜٜٜٖٟٟٞٗٗٔٙٝٔٞٓٗٚٔ  reason: not valid java name and contains not printable characters */
        private static int m3918(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 81053642;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.ui.widgets.m.e
        public void a() {
            com.yanzhenjie.permission.b.a(this.f4808a).d().a().a(1);
        }

        @Override // com.duoduo.ui.widgets.m.e
        public void onCancel() {
        }
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface f {
        /* renamed from: ًًٌٌٌٍٍٍَِّّّْٖٖٕٕٙٞٚٔٛٙ٘ٝٛٞٝ٘ٛٓ٘ٓٛٙٞٙٞٓ  reason: not valid java name and contains not printable characters */
        private static String m3919(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23489));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23559));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38735));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍَُُّّْْْْْٟٕٕٕٖٟٟٞٞٙٛٚٔٓٛٛٞٗٙٞٔٓٔ  reason: not valid java name and contains not printable characters */
        private static int m3920(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1699836210;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void onGranted();
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface g {
        /* renamed from: ًٌٌٌٍٍُُِْْْْٖٕٕٖٝٙٗٞٛٚٓ٘ٔٛٗٔٝٞٞٛٛ٘ٙٞٚٙٞ  reason: not valid java name and contains not printable characters */
        private static String m3921(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 31293));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49827));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1416));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌَُِِِِِّْْْٟٜٟٕٖٕٖٕٜٖٖٖٕٟٝٛٙٓٓٔٗٗ٘ٙٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3922(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-203656979);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(List<String> list);

        void a(List<String> list, boolean z);
    }

    public static List<String> b(Context context, String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (android.support.v4.content.c.a(context, str) == -1) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Activity activity, g gVar, String... strArr) {
        com.yanzhenjie.permission.b.a(activity).d().a(strArr).a(new d(gVar)).b(new c(gVar)).start();
    }

    public static void d(List<String> list) {
        boolean contains = list.contains(m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▸ृ䰟ﾺ▯ॕ䰊ﾳ▢ै䰟ﾰ▯ग़䰌ﾺ").intern());
        String intern = m3908("▭ॾ䰹ﾒ▔२䰸ﾖ▒ॵ").intern();
        if (contains) {
            o0.d(intern, m3908("▮य़䰈ﾞ▏ॿ䰔ﾸ▏ॺ䰥ﾋ▘ॿ").intern());
        }
        if (list.contains(m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▭॓䰄ﾱ▸ॄ䰘ﾫ▼ॏ䰎").intern())) {
            o0.d(intern, m3908("▭ॳ䰤ﾑ▘ै䰿ﾞ▉ॾ䰔ﾸ▏ॺ䰥ﾋ▘ॿ").intern());
        }
        String intern2 = m3908("►३䰪ﾑ▉ॾ䰯").intern();
        p0.a(intern2, intern2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(List<String> list) {
        if (list.contains(m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▸ृ䰟ﾺ▯ॕ䰊ﾳ▢ै䰟ﾰ▯ग़䰌ﾺ").intern())) {
            o0.d(m3908("▭ॾ䰹ﾒ▔२䰸ﾖ▒ॵ").intern(), m3908("▮य़䰈ﾞ▏ॿ䰔ﾻ▘ॵ䰢ﾚ▙").intern());
            p0.a(m3908("▹ॾ䰥ﾖ▘ॿ").intern());
        }
    }

    public static void f(List<String> list) {
        if (list.contains(m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▸ृ䰟ﾺ▯ॕ䰊ﾳ▢ै䰟ﾰ▯ग़䰌ﾺ").intern())) {
            o0.d(m3908("▭ॾ䰹ﾒ▔२䰸ﾖ▒ॵ").intern(), m3908("▮य़䰈ﾞ▏ॿ䰔ﾸ▏ॺ䰥ﾋ▘ॿ").intern());
            p0.a(m3908("►३䰪ﾑ▉ॾ䰯").intern());
        }
    }

    /* renamed from: ًًٌٌٍٍَََُُِِّّّْْْٟٖٖٟٕٟٕٟٛٚ٘ٝٔٙٔٚٛٙٙ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m3907(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 232566486;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍُُّّْٖٕٟٜٟٕٕٞٞٚٙٗٛٓٛٞٞٗٝٗٚٔٝٞ٘ٚٚ  reason: not valid java name and contains not printable characters */
    private static String m3908(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9725));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2331));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19531));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f4802a;

        a(f fVar) {
            this.f4802a = fVar;
        }

        /* renamed from: ًًًًًًًٍٍٍٍٍََُُُِّٕٜٟٜٖٗٛٝٓٛٚٓٓٛٚٓٚٔٚٓٙ  reason: not valid java name and contains not printable characters */
        private static String m3909(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41454));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18361));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53192));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌََََُِِّّْٜٜٖٕٜٞٙٞٙٞٚٙٚ٘ٞٗٙٗٙٛٛٓٓٝٗٗ  reason: not valid java name and contains not printable characters */
        private static int m3910(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 31241142;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list, boolean z) {
            i.b.a.c.e().c(new o(list));
            f fVar = this.f4802a;
            if (fVar != null) {
                fVar.onGranted();
            }
            d0.f(list);
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list) {
            f fVar = this.f4802a;
            if (fVar != null) {
                fVar.a();
            }
            d0.e(list);
        }
    }

    public static boolean a(Context context) {
        return a(context, f4801a);
    }

    public static boolean a(Context context, String... strArr) {
        for (String str : strArr) {
            if (android.support.v4.content.c.a(context, str) == -1) {
                return false;
            }
        }
        return true;
    }

    public static void b(Activity activity, g gVar, String... strArr) {
        a(activity, false, gVar, null, strArr);
    }

    public static void a(Activity activity, f fVar) {
        a(activity, fVar, (String) null);
    }

    public static void b(Activity activity, List<String> list) {
        List<String> a2 = a(activity, list);
        if (a2.size() != 0) {
            List<String> a3 = com.yanzhenjie.permission.n.e.a(activity, a2);
            if (b(a3)) {
                m mVar = new m();
                mVar.a(a3);
                mVar.a(new e(activity));
                mVar.show(activity.getFragmentManager(), m3908("▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ").intern());
            }
        }
    }

    public static void c(List<String> list) {
        String intern = m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▭॓䰄ﾱ▸ॄ䰘ﾫ▼ॏ䰎").intern();
        boolean contains = list.contains(intern);
        String intern2 = m3908("▜ॵ䰯ﾍ▒ॲ䰯\uffd1▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ䱥ﾭ▸ग़䰏ﾠ▸ृ䰟ﾺ▯ॕ䰊ﾳ▢ै䰟ﾰ▯ग़䰌ﾺ").intern();
        if (contains || list.contains(intern2)) {
            boolean contains2 = list.contains(intern);
            String intern3 = m3908("▭ॳ䰤ﾑ▘ै䰿ﾞ▉ॾ䰔ﾻ▘ॵ䰢ﾚ▙").intern();
            String intern4 = m3908("▮य़䰈ﾞ▏ॿ䰔ﾻ▘ॵ䰢ﾚ▙").intern();
            String intern5 = m3908("▹ॾ䰥ﾖ▘ॿ").intern();
            String intern6 = m3908("▭ॾ䰹ﾒ▔२䰸ﾖ▒ॵ").intern();
            if (!contains2 || !list.contains(intern2)) {
                boolean contains3 = list.contains(intern2);
                String intern7 = m3908("►३䰪ﾑ▉ॾ䰯").intern();
                if (contains3 && !list.contains(intern)) {
                    o0.d(intern6, intern4);
                    o0.d(intern6, m3908("▭ॳ䰤ﾑ▘ै䰿ﾞ▉ॾ䰔ﾸ▏ॺ䰥ﾋ▘ॿ").intern());
                    p0.a(intern5, intern7);
                } else if (!list.contains(intern2) && list.contains(intern)) {
                    o0.d(intern6, m3908("▮य़䰈ﾞ▏ॿ䰔ﾸ▏ॺ䰥ﾋ▘ॿ").intern());
                    o0.d(intern6, intern3);
                    p0.a(intern7, intern5);
                }
            } else {
                o0.d(intern6, intern4);
                o0.d(intern6, intern3);
                p0.a(intern5, intern5);
            }
        }
    }

    public static void a(Activity activity, f fVar, String str) {
        if (!a(activity)) {
            HashMap hashMap = null;
            if (!k0.e(str)) {
                hashMap = new HashMap();
                hashMap.put(m3908("纥妳㘱樋").intern(), str);
            }
            a(activity, new a(fVar), hashMap, f4801a);
        } else if (fVar != null) {
            fVar.onGranted();
        }
    }

    public static void a(Activity activity, boolean z, g gVar, HashMap<String, String> hashMap, String... strArr) {
        if (a(activity, strArr)) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, strArr);
            if (gVar != null) {
                gVar.a(arrayList, false);
            }
        } else if (z) {
            a(activity, gVar, hashMap, strArr);
        } else {
            c(activity, gVar, strArr);
        }
    }

    private static boolean b(List<String> list) {
        Iterator<String> it = list.iterator();
        String intern = m3908("▎ॳ䰤ﾈ▢").intern();
        while (it.hasNext()) {
            intern = intern + it.next();
        }
        boolean a2 = f0.a(intern, false);
        f0.b(intern, true);
        return a2;
    }

    private static void a(Activity activity, g gVar, HashMap<String, String> hashMap, String... strArr) {
        List<String> a2 = com.yanzhenjie.permission.n.e.a(activity, b(activity, strArr));
        m mVar = new m();
        mVar.a(a2);
        mVar.a(hashMap);
        mVar.setCancelable(false);
        mVar.a(new b(activity, gVar, strArr));
        mVar.show(activity.getFragmentManager(), m3908("▍ॾ䰹ﾒ▔२䰸ﾖ▒ॵ").intern());
    }

    public static List<String> a(Activity activity, List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!android.support.v4.app.b.a(activity, list.get(i2))) {
                arrayList.add(list.get(i2));
            }
        }
        return arrayList;
    }
}
