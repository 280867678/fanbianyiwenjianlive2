package com.google.zxing.client.result;

/* compiled from: ParsedResult.java */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    private final ParsedResultType f7337a;

    /* JADX INFO: Access modifiers changed from: protected */
    public q(ParsedResultType parsedResultType) {
        this.f7337a = parsedResultType;
    }

    public static void a(String str, StringBuilder sb) {
        if (str != null && !str.isEmpty()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(str);
        }
    }

    public abstract String a();

    public final ParsedResultType b() {
        return this.f7337a;
    }

    public final String toString() {
        return a();
    }

    public static void a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                a(str, sb);
            }
        }
    }
}
