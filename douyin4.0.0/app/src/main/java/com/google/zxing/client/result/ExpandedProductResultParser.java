package com.google.zxing.client.result;

/* renamed from: com.google.zxing.client.result.l */
/* loaded from: classes2.dex */
public final class ExpandedProductResultParser extends ResultParser {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x027b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0207 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.client.result.ExpandedProductParsedResult mo15723b(com.google.zxing.Result r25) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.client.result.ExpandedProductResultParser.mo15723b(com.google.zxing.k):com.google.zxing.client.result.k");
    }

    /* renamed from: a */
    private static String m15769a(int i, String str) {
        if (str.charAt(i) != '(') {
            return null;
        }
        String substring = str.substring(i + 1);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < substring.length(); i2++) {
            char charAt = substring.charAt(i2);
            if (charAt == ')') {
                return sb.toString();
            }
            if (charAt < '0' || charAt > '9') {
                return null;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static String m15767b(int i, String str) {
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(i);
        for (int i2 = 0; i2 < substring.length(); i2++) {
            char charAt = substring.charAt(i2);
            if (charAt == '(') {
                if (m15769a(i2, substring) != null) {
                    break;
                }
                sb.append('(');
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }
}
