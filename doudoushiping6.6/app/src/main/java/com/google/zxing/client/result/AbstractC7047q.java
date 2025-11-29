package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.q */
/* loaded from: classes4.dex */
public abstract class AbstractC7047q {

    /* renamed from: a */
    private final ParsedResultType f23189a;

    /* renamed from: q */
    public abstract String mo46829q();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7047q(ParsedResultType parsedResultType) {
        this.f23189a = parsedResultType;
    }

    /* renamed from: r */
    public final ParsedResultType m46860r() {
        return this.f23189a;
    }

    public final String toString() {
        return mo46829q();
    }

    /* renamed from: a */
    public static void m46862a(String str, StringBuilder sb) {
        if (str != null && !str.isEmpty()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(str);
        }
    }

    /* renamed from: a */
    public static void m46861a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                m46862a(str, sb);
            }
        }
    }
}
