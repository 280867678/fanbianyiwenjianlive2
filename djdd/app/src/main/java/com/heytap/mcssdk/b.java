package com.heytap.mcssdk;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.c.c;
import com.heytap.mcssdk.h.a;
import com.heytap.mcssdk.n.d;
import com.heytap.mcssdk.o.e;
import com.heytap.mcssdk.o.i;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class b {
    public static void a(Context context, Intent intent, a aVar) {
        String intern;
        if (context == null) {
            intern = m4332("虙﹘⏨ﾋ號﹏⏲\uffdf虓﹄⎦ﾑ虏﹛⏪\uffdf蘖︗\u23f6ﾓ號﹖\u23f5ﾚ蘚﹔⏮ﾚ虙﹜⎦ﾏ虛﹅⏧ﾒ蘚﹘⏠\uffdf虊﹖\u23f4ﾌ號ﹾ⏨ﾋ號﹙⏲ￗ蘓").intern();
        } else if (intent == null) {
            intern = m4332("虓﹙⏲ﾚ虔﹃⎦ﾖ虉︗⏨ﾊ虖﹛⎦ￓ蘚﹇⏪ﾚ虛﹄⏣\uffdf虙﹟⏣ﾜ虑︗\u23f6ﾞ虈﹖⏫\uffdf處﹑⎦ﾏ虛﹅\u23f5ﾚ虳﹙⏲ﾚ虔﹃⎮ￖ").intern();
        } else if (aVar == null) {
            intern = m4332("虙﹖⏪ﾓ虘﹖⏥ﾔ蘚﹞\u23f5\uffdf虔﹂⏪ﾓ蘚\ufe1b⎦ﾏ虖﹒⏧ﾌ號︗⏥ﾗ號﹔⏭\uffdf虊﹖\u23f4ﾞ虗︗⏩ﾙ蘚﹇⏧ﾍ虉﹒⏏ﾑ虎﹒⏨ﾋ蘒\ufe1e").intern();
        } else {
            for (d dVar : c.a(context, intent)) {
                if (dVar != null) {
                    for (com.heytap.mcssdk.e.c cVar : a.w().o()) {
                        if (cVar != null) {
                            cVar.a(context, dVar, aVar);
                        }
                    }
                }
            }
            return;
        }
        e.b(intern);
    }

    public static void a(Context context, com.heytap.mcssdk.n.b bVar, a aVar) {
        if (context == null) {
            e.b(m4332("虙﹘⏨ﾋ號﹏⏲\uffdf虓﹄⎦ﾑ虏﹛⏪\uffdf蘖︗\u23f6ﾓ號﹖\u23f5ﾚ蘚﹔⏮ﾚ虙﹜⎦ﾏ虛﹅⏧ﾒ蘚﹘⏠\uffdf虊﹖\u23f4ﾌ號ﹴ⏩ﾒ虗﹖⏨ﾛ虷﹒\u23f5ﾌ虛﹐⏣ￗ蘈\ufe1e").intern());
        } else if (bVar == null) {
            e.b(m4332("虗﹒\u23f5ﾌ虛﹐⏣\uffdf虓﹄⎦ﾑ虏﹛⏪\uffdf蘖︗\u23f6ﾓ號﹖\u23f5ﾚ蘚﹔⏮ﾚ虙﹜⎦ﾏ虛﹅⏧ﾒ蘚﹘⏠\uffdf虊﹖\u23f4ﾌ號ﹴ⏩ﾒ虗﹖⏨ﾛ虷﹒\u23f5ﾌ虛﹐⏣ￗ蘈\ufe1e").intern());
        } else if (aVar == null) {
            e.b(m4332("虊﹂\u23f5ﾗ虷﹖⏨ﾞ虝﹒\u23f4\uffdf虓﹄⎦ﾑ虏﹛⏪\uffdf蘖︗\u23f6ﾓ號﹖\u23f5ﾚ蘚﹔⏮ﾚ虙﹜⎦ﾏ虛﹅⏧ﾒ蘚﹘⏠\uffdf虊﹖\u23f4ﾌ號ﹴ⏩ﾒ虗﹖⏨ﾛ虷﹒\u23f5ﾌ虛﹐⏣ￗ蘈\ufe1e").intern());
        } else if (aVar.p() == null) {
            e.b(m4332("虊﹂\u23f5ﾗ虷﹖⏨ﾞ虝﹒\u23f4\uffd1虝﹒⏲ﾯ虏﹄⏮ﾼ虛﹛⏪ﾝ虛﹔⏭ￗ蘓︗⏯ﾌ蘚﹙⏳ﾓ虖︗⎪\uffdf虊﹛⏣ﾞ虉﹒⎦ﾜ虒﹒⏥ﾔ蘚﹇⏧ﾍ虛﹚⎦ﾐ虜︗\u23f6ﾞ虈﹄⏣ﾼ處﹚⏫ﾞ虔\ufe53⏋ﾚ虉﹄⏧ﾘ號\ufe1f⎴ￖ").intern());
        } else {
            int g2 = bVar.g();
            String intern = m4332("虛﹔⏥ﾐ虏﹙⏲ﾱ虛﹚⏣").intern();
            String intern2 = m4332("虛﹔⏥ﾐ虏﹙⏲ﾶ虞").intern();
            String intern3 = m4332("虎﹖⏡ﾱ虛﹚⏣").intern();
            String intern4 = m4332("虎﹖⏡ﾶ虞").intern();
            String intern5 = m4332("虛﹛⏯ﾞ虉ﹹ⏧ﾒ號").intern();
            String intern6 = m4332("虛﹛⏯ﾞ虉ﹾ⏢").intern();
            String intern7 = m4332("虛﹛⏯ﾞ虉").intern();
            String intern8 = m4332("虎﹖⏡ﾌ").intern();
            switch (g2) {
                case com.heytap.mcssdk.n.b.COMMAND_REGISTER /* 12289 */:
                    if (bVar.k() == 0) {
                        aVar.c(bVar.h());
                    }
                    aVar.p().b(bVar.k(), bVar.h());
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNREGISTER /* 12290 */:
                    aVar.p().a(bVar.k());
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_STATISTIC /* 12291 */:
                case com.heytap.mcssdk.n.b.COMMAND_PAUSE_PUSH /* 12299 */:
                case com.heytap.mcssdk.n.b.COMMAND_RESUME_PUSH /* 12300 */:
                case com.heytap.mcssdk.n.b.COMMAND_CLEAR_NOTIFICATION /* 12304 */:
                case com.heytap.mcssdk.n.b.COMMAND_CLEAR_ALL_NOTIFICATION /* 12305 */:
                case com.heytap.mcssdk.n.b.COMMAND_SET_NOTIFICATION_TYPE /* 12307 */:
                case com.heytap.mcssdk.n.b.COMMAND_CLEAR_NOTIFICATION_TYPE /* 12308 */:
                default:
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_ALIAS /* 12292 */:
                    aVar.p().b(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern7, intern6, intern5));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_ALIAS /* 12293 */:
                    aVar.p().d(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern7, intern6, intern5));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNSET_ALIAS /* 12294 */:
                    aVar.p().e(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern7, intern6, intern5));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_TAGS /* 12295 */:
                    aVar.p().h(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern4, intern3));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_TAGS /* 12296 */:
                    aVar.p().f(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern4, intern3));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNSET_TAGS /* 12297 */:
                    aVar.p().i(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern4, intern3));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_PUSH_TIME /* 12298 */:
                    aVar.p().a(bVar.k(), bVar.h());
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_ACCOUNTS /* 12301 */:
                    aVar.p().c(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern2, intern));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_ACCOUNTS /* 12302 */:
                    aVar.p().g(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern2, intern));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNSET_ACCOUNTS /* 12303 */:
                    aVar.p().a(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern2, intern));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_PUSH_STATUS /* 12306 */:
                    aVar.p().b(bVar.k(), i.a(bVar.h()));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_NOTIFICATION_STATUS /* 12309 */:
                    aVar.p().a(bVar.k(), i.a(bVar.h()));
                    return;
            }
        }
    }

    public static void a(Context context, com.heytap.mcssdk.n.b bVar, com.heytap.mcssdk.h.c cVar) {
        if (context == null) {
            e.b(m4332("虙﹘⏨ﾋ號﹏⏲\uffdf虓﹄⎦ﾑ虏﹛⏪\uffdf蘖︗\u23f6ﾓ號﹖\u23f5ﾚ蘚﹔⏮ﾚ虙﹜⎦ﾏ虛﹅⏧ﾒ蘚﹘⏠\uffdf虊﹖\u23f4ﾌ號ﹴ⏩ﾒ虗﹖⏨ﾛ虷﹒\u23f5ﾌ虛﹐⏣ￗ蘓").intern());
        } else if (bVar == null) {
            e.b(m4332("虗﹒\u23f5ﾌ虛﹐⏣\uffdf虓﹄⎦ﾑ虏﹛⏪\uffdf蘖︗\u23f6ﾓ號﹖\u23f5ﾚ蘚﹔⏮ﾚ虙﹜⎦ﾏ虛﹅⏧ﾒ蘚﹘⏠\uffdf虊﹖\u23f4ﾌ號ﹴ⏩ﾒ虗﹖⏨ﾛ虷﹒\u23f5ﾌ虛﹐⏣ￗ蘓").intern());
        } else if (cVar == null) {
            e.b(m4332("虙﹖⏪ﾓ虘﹖⏥ﾔ蘚﹞\u23f5\uffdf虔﹂⏪ﾓ蘚\ufe1b⎦ﾏ虖﹒⏧ﾌ號︗⏥ﾗ號﹔⏭\uffdf虊﹖\u23f4ﾞ虗︗⏩ﾙ蘚﹇⏧ﾍ虉﹒⏅ﾐ虗﹚⏧ﾑ虞ﹺ⏣ﾌ虉﹖⏡ﾚ蘒\ufe1e").intern());
        } else {
            int g2 = bVar.g();
            String intern = m4332("虛﹔⏥ﾐ虏﹙⏲ﾱ虛﹚⏣").intern();
            String intern2 = m4332("虛﹔⏥ﾐ虏﹙⏲ﾶ虞").intern();
            String intern3 = m4332("虎﹖⏡ﾱ虛﹚⏣").intern();
            String intern4 = m4332("虎﹖⏡ﾶ虞").intern();
            String intern5 = m4332("虛﹛⏯ﾞ虉ﹹ⏧ﾒ號").intern();
            String intern6 = m4332("虛﹛⏯ﾞ虉ﹾ⏢").intern();
            String intern7 = m4332("虛﹛⏯ﾞ虉").intern();
            String intern8 = m4332("虎﹖⏡ﾌ").intern();
            switch (g2) {
                case com.heytap.mcssdk.n.b.COMMAND_REGISTER /* 12289 */:
                    if (bVar.k() == 0) {
                        a.w().c(bVar.h());
                    }
                    cVar.b(bVar.k(), bVar.h());
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNREGISTER /* 12290 */:
                    cVar.a(bVar.k());
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_STATISTIC /* 12291 */:
                case com.heytap.mcssdk.n.b.COMMAND_PAUSE_PUSH /* 12299 */:
                case com.heytap.mcssdk.n.b.COMMAND_RESUME_PUSH /* 12300 */:
                case com.heytap.mcssdk.n.b.COMMAND_CLEAR_NOTIFICATION /* 12304 */:
                case com.heytap.mcssdk.n.b.COMMAND_CLEAR_ALL_NOTIFICATION /* 12305 */:
                case com.heytap.mcssdk.n.b.COMMAND_SET_NOTIFICATION_TYPE /* 12307 */:
                case com.heytap.mcssdk.n.b.COMMAND_CLEAR_NOTIFICATION_TYPE /* 12308 */:
                default:
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_ALIAS /* 12292 */:
                    cVar.b(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern7, intern6, intern5));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_ALIAS /* 12293 */:
                    cVar.d(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern7, intern6, intern5));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNSET_ALIAS /* 12294 */:
                    cVar.e(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern7, intern6, intern5));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_TAGS /* 12295 */:
                    cVar.h(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern4, intern3));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_TAGS /* 12296 */:
                    cVar.f(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern4, intern3));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNSET_TAGS /* 12297 */:
                    cVar.i(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern4, intern3));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_PUSH_TIME /* 12298 */:
                    cVar.a(bVar.k(), bVar.h());
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_SET_ACCOUNTS /* 12301 */:
                    cVar.c(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern2, intern));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_ACCOUNTS /* 12302 */:
                    cVar.g(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern2, intern));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_UNSET_ACCOUNTS /* 12303 */:
                    cVar.a(bVar.k(), com.heytap.mcssdk.n.b.a(bVar.h(), intern8, intern2, intern));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_PUSH_STATUS /* 12306 */:
                    cVar.b(bVar.k(), i.a(bVar.h()));
                    return;
                case com.heytap.mcssdk.n.b.COMMAND_GET_NOTIFICATION_STATUS /* 12309 */:
                    cVar.a(bVar.k(), i.a(bVar.h()));
                    return;
            }
        }
    }

    /* renamed from: ًٍٍٍََََََِِِِّٕٕٖٟٜٜٕٖٟٙٓٝٓٔٛ٘ٝٗٝ٘ٛٓٔٛٞ  reason: not valid java name and contains not printable characters */
    private static int m4331(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-700656061);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍٍٍََََِِّْْٟٟٕٖٖٖٜٞٗٙٚٙٔٓٔٞٚٛٝٞٙٔٙٞ  reason: not valid java name and contains not printable characters */
    private static String m4332(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34362));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65079));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9094));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
