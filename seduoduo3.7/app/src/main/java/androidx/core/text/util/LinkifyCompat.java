package androidx.core.text.util;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class LinkifyCompat {

    /* renamed from: a */
    public static final String[] f3510a = new String[0];

    /* renamed from: b */
    public static final Comparator<LinkSpec> f3511b = new Comparator<LinkSpec>() { // from class: androidx.core.text.util.LinkifyCompat.1
        /* renamed from: a */
        public int compare(LinkSpec linkSpec, LinkSpec linkSpec2) {
            int i;
            int i2;
            int i3 = linkSpec.f3512a;
            int i4 = linkSpec2.f3512a;
            if (i3 < i4) {
                return -1;
            }
            if (i3 <= i4 && (i = linkSpec.f3513b) >= (i2 = linkSpec2.f3513b)) {
                return i > i2 ? -1 : 0;
            }
            return 1;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LinkSpec {

        /* renamed from: a */
        public int f3512a;

        /* renamed from: b */
        public int f3513b;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LinkifyMask {
    }
}
