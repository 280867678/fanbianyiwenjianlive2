package com.crashlytics.android.answers;

import android.os.Bundle;
import com.crashlytics.android.answers.SessionEvent;
import com.one.cucumber.constants.C8911g;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.LogConstants;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.crashlytics.android.answers.v */
/* loaded from: classes2.dex */
public class C4172v {

    /* renamed from: a */
    private static final String f12211a = "success";

    /* renamed from: b */
    private static final String f12212b = "level_name";

    /* renamed from: c */
    private static final String f12213c = "rating";

    /* renamed from: d */
    private static final String f12214d = "method";

    /* renamed from: e */
    private static final Set<String> f12215e = new HashSet(Arrays.asList("app_clear_data", "app_exception", "app_remove", "app_upgrade", "app_install", "app_update", "firebase_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "user_engagement", "ad_exposure", "adunit_exposure", "ad_query", "ad_activeview", "ad_impression", C8911g.f29003M, "screen_view", "firebase_extra_parameter"));

    /* renamed from: a */
    public C4171u m56737a(SessionEvent sessionEvent) {
        Bundle bundle;
        String str;
        boolean z = true;
        boolean z2 = SessionEvent.Type.CUSTOM.equals(sessionEvent.f12009g) && sessionEvent.f12011i != null;
        boolean z3 = SessionEvent.Type.PREDEFINED.equals(sessionEvent.f12009g) && sessionEvent.f12013k != null;
        if (!z2 && !z3) {
            return null;
        }
        if (z3) {
            bundle = m56733b(sessionEvent);
        } else {
            bundle = new Bundle();
            if (sessionEvent.f12012j != null) {
                m56738a(bundle, sessionEvent.f12012j);
            }
        }
        if (z3) {
            String str2 = (String) sessionEvent.f12014l.get("success");
            if (str2 == null || Boolean.parseBoolean(str2)) {
                z = false;
            }
            str = m56734a(sessionEvent.f12013k, z);
        } else {
            str = m56735a(sessionEvent.f12011i);
        }
        C17558d.m18063i().mo18001a(C4144b.f12116a, "Logging event into firebase...");
        return new C4171u(str, bundle);
    }

    /* renamed from: a */
    private String m56735a(String str) {
        if (str == null || str.length() == 0) {
            return "fabric_unnamed_event";
        }
        if (f12215e.contains(str)) {
            return "fabric_" + str;
        }
        String replaceAll = str.replaceAll("[^\\p{Alnum}_]+", AbstractC17582d.f55805a);
        if (replaceAll.startsWith("ga_") || replaceAll.startsWith("google_") || replaceAll.startsWith("firebase_") || !Character.isLetter(replaceAll.charAt(0))) {
            replaceAll = "fabric_" + replaceAll;
        }
        return replaceAll.length() > 40 ? replaceAll.substring(0, 40) : replaceAll;
    }

    /* renamed from: b */
    private String m56731b(String str) {
        if (str == null || str.length() == 0) {
            return "fabric_unnamed_parameter";
        }
        String replaceAll = str.replaceAll("[^\\p{Alnum}_]+", AbstractC17582d.f55805a);
        if (replaceAll.startsWith("ga_") || replaceAll.startsWith("google_") || replaceAll.startsWith("firebase_") || !Character.isLetter(replaceAll.charAt(0))) {
            replaceAll = "fabric_" + replaceAll;
        }
        return replaceAll.length() > 40 ? replaceAll.substring(0, 40) : replaceAll;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
        if (r11.equals("purchase") != false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m56734a(java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crashlytics.android.answers.C4172v.m56734a(java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: b */
    private Bundle m56733b(SessionEvent sessionEvent) {
        Bundle bundle = new Bundle();
        if ("purchase".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "item_id", (String) sessionEvent.f12014l.get("itemId"));
            m56739a(bundle, "item_name", (String) sessionEvent.f12014l.get("itemName"));
            m56739a(bundle, "item_category", (String) sessionEvent.f12014l.get("itemType"));
            m56742a(bundle, "value", m56732b(sessionEvent.f12014l.get("itemPrice")));
            m56739a(bundle, "currency", (String) sessionEvent.f12014l.get("currency"));
        } else if ("addToCart".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "item_id", (String) sessionEvent.f12014l.get("itemId"));
            m56739a(bundle, "item_name", (String) sessionEvent.f12014l.get("itemName"));
            m56739a(bundle, "item_category", (String) sessionEvent.f12014l.get("itemType"));
            m56742a(bundle, "price", m56732b(sessionEvent.f12014l.get("itemPrice")));
            m56742a(bundle, "value", m56732b(sessionEvent.f12014l.get("itemPrice")));
            m56739a(bundle, "currency", (String) sessionEvent.f12014l.get("currency"));
            bundle.putLong("quantity", 1L);
        } else if ("startCheckout".equals(sessionEvent.f12013k)) {
            m56740a(bundle, "quantity", Long.valueOf(((Integer) sessionEvent.f12014l.get("itemCount")).intValue()));
            m56742a(bundle, "value", m56732b(sessionEvent.f12014l.get("totalPrice")));
            m56739a(bundle, "currency", (String) sessionEvent.f12014l.get("currency"));
        } else if ("contentView".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "content_type", (String) sessionEvent.f12014l.get("contentType"));
            m56739a(bundle, "item_id", (String) sessionEvent.f12014l.get(LogConstants.CONTENT_ID));
            m56739a(bundle, "item_name", (String) sessionEvent.f12014l.get("contentName"));
        } else if (ConstantUtils.ROUTER_TYPE_SEARCH.equals(sessionEvent.f12013k)) {
            m56739a(bundle, "search_term", (String) sessionEvent.f12014l.get("query"));
        } else if ("share".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "method", (String) sessionEvent.f12014l.get("method"));
            m56739a(bundle, "content_type", (String) sessionEvent.f12014l.get("contentType"));
            m56739a(bundle, "item_id", (String) sessionEvent.f12014l.get(LogConstants.CONTENT_ID));
            m56739a(bundle, "item_name", (String) sessionEvent.f12014l.get("contentName"));
        } else if (f12213c.equals(sessionEvent.f12013k)) {
            m56739a(bundle, f12213c, String.valueOf(sessionEvent.f12014l.get(f12213c)));
            m56739a(bundle, "content_type", (String) sessionEvent.f12014l.get("contentType"));
            m56739a(bundle, "item_id", (String) sessionEvent.f12014l.get(LogConstants.CONTENT_ID));
            m56739a(bundle, "item_name", (String) sessionEvent.f12014l.get("contentName"));
        } else if ("signUp".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "method", (String) sessionEvent.f12014l.get("method"));
        } else if ("login".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "method", (String) sessionEvent.f12014l.get("method"));
        } else if ("invite".equals(sessionEvent.f12013k)) {
            m56739a(bundle, "method", (String) sessionEvent.f12014l.get("method"));
        } else if ("levelStart".equals(sessionEvent.f12013k)) {
            m56739a(bundle, f12212b, (String) sessionEvent.f12014l.get("levelName"));
        } else if ("levelEnd".equals(sessionEvent.f12013k)) {
            m56742a(bundle, "score", m56736a(sessionEvent.f12014l.get("score")));
            m56739a(bundle, f12212b, (String) sessionEvent.f12014l.get("levelName"));
            m56741a(bundle, "success", m56730c((String) sessionEvent.f12014l.get("success")));
        }
        m56738a(bundle, sessionEvent.f12012j);
        return bundle;
    }

    /* renamed from: a */
    private void m56740a(Bundle bundle, String str, Long l) {
        if (l != null) {
            bundle.putLong(str, l.longValue());
        }
    }

    /* renamed from: a */
    private void m56741a(Bundle bundle, String str, Integer num) {
        if (num != null) {
            bundle.putInt(str, num.intValue());
        }
    }

    /* renamed from: a */
    private void m56739a(Bundle bundle, String str, String str2) {
        if (str2 != null) {
            bundle.putString(str, str2);
        }
    }

    /* renamed from: a */
    private void m56742a(Bundle bundle, String str, Double d) {
        Double a = m56736a(d);
        if (a != null) {
            bundle.putDouble(str, a.doubleValue());
        }
    }

    /* renamed from: a */
    private Double m56736a(Object obj) {
        String valueOf = String.valueOf(obj);
        if (valueOf == null) {
            return null;
        }
        return Double.valueOf(valueOf);
    }

    /* renamed from: c */
    private Integer m56730c(String str) {
        if (str == null) {
            return null;
        }
        return Integer.valueOf(str.equals("true") ? 1 : 0);
    }

    /* renamed from: b */
    private Double m56732b(Object obj) {
        Long l = (Long) obj;
        if (l == null) {
            return null;
        }
        return Double.valueOf(new BigDecimal(l.longValue()).divide(C4124a.f12025b).doubleValue());
    }

    /* renamed from: a */
    private void m56738a(Bundle bundle, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String b = m56731b(entry.getKey());
            if (value instanceof String) {
                bundle.putString(b, entry.getValue().toString());
            } else if (value instanceof Double) {
                bundle.putDouble(b, ((Double) entry.getValue()).doubleValue());
            } else if (value instanceof Long) {
                bundle.putLong(b, ((Long) entry.getValue()).longValue());
            } else if (value instanceof Integer) {
                bundle.putInt(b, ((Integer) entry.getValue()).intValue());
            }
        }
    }
}
