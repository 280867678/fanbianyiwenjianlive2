package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.q */
/* loaded from: classes.dex */
public abstract class ParsedResult {

    /* renamed from: a */
    private final ParsedResultType f23836a;

    /* renamed from: q */
    public abstract String mo13140q();

    /* JADX INFO: Access modifiers changed from: protected */
    public ParsedResult(ParsedResultType parsedResultType) {
        this.f23836a = parsedResultType;
    }

    /* renamed from: r */
    public final ParsedResultType m13171r() {
        return this.f23836a;
    }

    public final String toString() {
        return mo13140q();
    }

    /* renamed from: a */
    public static void m13173a(String str, StringBuilder sb) {
        if (str != null && !str.isEmpty()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(str);
        }
    }

    /* renamed from: a */
    public static void m13172a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                m13173a(str, sb);
            }
        }
    }
}
