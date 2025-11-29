package com.bytedance.pangle.e.a;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public String f919a;

    /* renamed from: b  reason: collision with root package name */
    public int f920b;

    public e(String str, int i) {
        this.f919a = str;
        this.f920b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0000, code lost:
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e1648608942817dc(String str) {
        while (true) {
            char c = 'I';
            char c2 = '`';
            while (true) {
                switch (c) {
                    case 'H':
                        c = 'J';
                        c2 = '7';
                    case 'I':
                        switch (c2) {
                            case '_':
                            case '`':
                                c = 'J';
                                c2 = '7';
                        }
                        break;
                    case 'J':
                        break;
                    default:
                        c = 'H';
                }
                switch (c2) {
                    case '7':
                        char[] charArray = str.toCharArray();
                        for (int i = 0; i < charArray.length; i++) {
                            charArray[i] = (char) (charArray[i] ^ i);
                        }
                        return new String(charArray);
                }
            }
        }
    }
}
