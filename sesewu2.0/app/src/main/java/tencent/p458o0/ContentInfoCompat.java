package tencent.p458o0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.o0.c */
/* loaded from: classes.dex */
public final class ContentInfoCompat {

    /* renamed from: a */
    public final ClipData f15258a;

    /* renamed from: b */
    public final int f15259b;

    /* renamed from: c */
    public final int f15260c;

    /* renamed from: d */
    public final Uri f15261d;

    /* renamed from: e */
    public final Bundle f15262e;

    /* compiled from: ContentInfoCompat.java */
    /* renamed from: tencent.o0.c$a */
    /* loaded from: classes.dex */
    public static final class C3598a {

        /* renamed from: a */
        public ClipData f15263a;

        /* renamed from: b */
        public int f15264b;

        /* renamed from: c */
        public int f15265c;

        /* renamed from: d */
        public Uri f15266d;

        /* renamed from: e */
        public Bundle f15267e;

        public C3598a(ClipData clipData, int i) {
            this.f15263a = clipData;
            this.f15264b = i;
        }
    }

    public ContentInfoCompat(C3598a aVar) {
        ClipData clipData = aVar.f15263a;
        Objects.requireNonNull(clipData);
        this.f15258a = clipData;
        int i = aVar.f15264b;
        if (i < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 3));
        } else if (i <= 3) {
            this.f15259b = i;
            int i2 = aVar.f15265c;
            if ((i2 & 1) == i2) {
                this.f15260c = i2;
                this.f15261d = aVar.f15266d;
                this.f15262e = aVar.f15267e;
                return;
            }
            StringBuilder T = outline.m3646T("Requested flags 0x");
            T.append(Integer.toHexString(i2));
            T.append(", but only 0x");
            T.append(Integer.toHexString(1));
            T.append(" are allowed");
            throw new IllegalArgumentException(T.toString());
        } else {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 3));
        }
    }

    public String toString() {
        String str;
        StringBuilder T = outline.m3646T("ContentInfoCompat{clip=");
        T.append(this.f15258a);
        T.append(", source=");
        int i = this.f15259b;
        if (i == 0) {
            str = "SOURCE_APP";
        } else if (i == 1) {
            str = "SOURCE_CLIPBOARD";
        } else if (i != 2) {
            str = i != 3 ? String.valueOf(i) : "SOURCE_DRAG_AND_DROP";
        } else {
            str = "SOURCE_INPUT_METHOD";
        }
        T.append(str);
        T.append(", flags=");
        int i2 = this.f15260c;
        T.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
        T.append(", linkUri=");
        T.append(this.f15261d);
        T.append(", extras=");
        T.append(this.f15262e);
        T.append("}");
        return T.toString();
    }
}
