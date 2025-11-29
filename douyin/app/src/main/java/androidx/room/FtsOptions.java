package androidx.room;

import androidx.annotation.RequiresApi;

/* loaded from: classes.dex */
public class FtsOptions {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1790a = "simple";

    /* renamed from: b  reason: collision with root package name */
    public static final String f1791b = "porter";

    /* renamed from: c  reason: collision with root package name */
    public static final String f1792c = "icu";
    @RequiresApi(21)

    /* renamed from: d  reason: collision with root package name */
    public static final String f1793d = "unicode61";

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
