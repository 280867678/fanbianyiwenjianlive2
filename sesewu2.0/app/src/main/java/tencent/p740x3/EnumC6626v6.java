package tencent.p740x3;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: tencent.x3.v6 */
/* loaded from: classes.dex */
public enum EnumC6626v6 {
    UNKNOWN(0),
    FLUSH_FRAME(1),
    FRAME_COUNTER(2),
    SESSION_ID(RecyclerView.AbstractC0155d0.FLAG_IGNORE),
    APP_STATE(132),
    APP_INFO(133),
    ANALYTICS_EVENT(134),
    ANALYTICS_ERROR(137),
    DEVICE_PROPERTIES(139),
    REPORTED_ID(140),
    SESSION_INFO(141),
    SERVER_COOKIES(142),
    DYNAMIC_SESSION_INFO(143),
    REFERRER(145),
    USER_ID(146),
    SESSION_ORIGIN(147),
    LOCALE(148),
    NETWORK(149),
    LOCATION(150),
    PAGE_VIEW(152),
    SESSION_PROPERTIES(153),
    LAUNCH_OPTIONS(155),
    APP_ORIENTATION(156),
    SESSION_PROPERTIES_PARAMS(157),
    NOTIFICATION(158),
    ORIGIN_ATTRIBUTE(160),
    TIMEZONE(162),
    VARIANT_IDS(163),
    REPORTING(164),
    PREVIOUS_SUCCESSFUL_REPORT(166),
    NUM_ERRORS(167),
    GENDER(168),
    BIRTHDATE(169),
    EVENTS_SUMMARY(170),
    USER_PROPERTY(171),
    CONSENT(172),
    CCPA_OPTOUT(174),
    CCPA_DELETION(175),
    EOF(190);
    

    /* renamed from: N */
    public final int f24761N;

    EnumC6626v6(int i) {
        this.f24761N = i;
    }

    /* renamed from: a */
    public static EnumC6626v6 m1507a(int i) {
        EnumC6626v6[] values = values();
        for (int i2 = 0; i2 < 39; i2++) {
            EnumC6626v6 v6Var = values[i2];
            if (i == v6Var.f24761N) {
                return v6Var;
            }
        }
        return UNKNOWN;
    }
}
