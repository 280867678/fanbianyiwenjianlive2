package com.umeng.analytics;

import java.util.Locale;

/* loaded from: classes2.dex */
public enum Gender {
    Male(1) { // from class: com.umeng.analytics.Gender.1
        @Override // java.lang.Enum
        public String toString() {
            return String.format(Locale.US, "Male:%d", Integer.valueOf(this.f34032e));
        }
    },
    Female(2) { // from class: com.umeng.analytics.Gender.2
        @Override // java.lang.Enum
        public String toString() {
            return String.format(Locale.US, "Female:%d", Integer.valueOf(this.f34032e));
        }
    },
    Unknown(0) { // from class: com.umeng.analytics.Gender.3
        @Override // java.lang.Enum
        public String toString() {
            return String.format(Locale.US, "Unknown:%d", Integer.valueOf(this.f34032e));
        }
    };
    

    /* renamed from: e */
    public int f34032e;

    /* renamed from: com.umeng.analytics.Gender$4 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C49454 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34033a = new int[Gender.values().length];

        static {
            try {
                f34033a[Gender.Male.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34033a[Gender.Female.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34033a[Gender.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    Gender(int i) {
        this.f34032e = i;
    }
}
