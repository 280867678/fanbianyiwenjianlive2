package androidx.room;

import androidx.annotation.RequiresApi;

/* loaded from: classes.dex */
public class FtsOptions {

    /* renamed from: a */
    public static final String f8098a = "simple";

    /* renamed from: b */
    public static final String f8099b = "porter";

    /* renamed from: c */
    public static final String f8100c = "icu";
    @RequiresApi(21)

    /* renamed from: d */
    public static final String f8101d = "unicode61";

    /* loaded from: classes.dex */
    public enum MatchInfo {
        FTS3,
        FTS4
    }

    /* loaded from: classes.dex */
    public enum Order {
        ASC,
        DESC
    }

    private FtsOptions() {
    }
}
