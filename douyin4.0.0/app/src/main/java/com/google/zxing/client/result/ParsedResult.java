package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.q */
/* loaded from: classes2.dex */
public abstract class ParsedResult {

    /* renamed from: a */
    private final ParsedResultType f25862a;

    /* renamed from: q */
    public abstract String mo15725q();

    /* JADX INFO: Access modifiers changed from: protected */
    public ParsedResult(ParsedResultType parsedResultType) {
        this.f25862a = parsedResultType;
    }

    /* renamed from: r */
    public final ParsedResultType m15756r() {
        return this.f25862a;
    }

    public final String toString() {
        return mo15725q();
    }

    /* renamed from: a */
    public static void m15758a(String str, StringBuilder sb) {
        if (str != null && !str.isEmpty()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(str);
        }
    }

    /* renamed from: a */
    public static void m15757a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                m15758a(str, sb);
            }
        }
    }
}
