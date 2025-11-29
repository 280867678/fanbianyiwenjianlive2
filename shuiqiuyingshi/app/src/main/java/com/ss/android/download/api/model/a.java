package com.ss.android.download.api.model;

/* compiled from: AppInfo.java */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f4125a;

    /* renamed from: b  reason: collision with root package name */
    public String f4126b;
    public String c;
    public String d;
    public String e;

    public a(C0349a c0349a) {
        this.f4126b = "";
        this.f4125a = c0349a.f4127a;
        this.f4126b = c0349a.f4128b;
        this.c = c0349a.c;
        this.d = c0349a.d;
        this.e = c0349a.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a1648608942790dc(String str) {
        while (true) {
            char c = 'J';
            char c2 = '7';
            while (true) {
                switch (c) {
                    case 'H':
                        break;
                    case 'I':
                        switch (c2) {
                            case '^':
                                break;
                            case '_':
                            case '`':
                                break;
                            default:
                                switch (c2) {
                                }
                        }
                        c = 'I';
                        c2 = '`';
                        break;
                    case 'J':
                        switch (c2) {
                        }
                        c = 'I';
                        c2 = '`';
                        break;
                    default:
                        c = 'H';
                }
            }
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ i);
        }
        return new String(charArray);
    }

    /* compiled from: AppInfo.java */
    /* renamed from: com.ss.android.download.api.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0349a {

        /* renamed from: a  reason: collision with root package name */
        private String f4127a;

        /* renamed from: b  reason: collision with root package name */
        private String f4128b;
        private String c;
        private String d;
        private String e;

        public C0349a a(String str) {
            this.f4127a = str;
            return this;
        }

        public C0349a b(String str) {
            this.f4128b = str;
            return this;
        }

        public C0349a c(String str) {
            this.d = str;
            return this;
        }

        public C0349a d(String str) {
            this.e = str;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }
}
