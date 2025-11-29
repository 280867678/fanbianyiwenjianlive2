package defpackage;

import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsMasterPlaylist.java */
/* renamed from: pe  reason: default package */
/* loaded from: classes.dex */
public final class pe extends re {
    public final List<a> b;
    public final List<a> c;
    public final List<a> d;
    public final Format e;
    public final List<Format> f;

    /* compiled from: HlsMasterPlaylist.java */
    /* renamed from: pe$a */
    /* loaded from: classes.dex */
    public static final class a {
        public final Format a;

        public a(String str, Format format) {
            this.a = format;
        }
    }

    public pe(String str, List<String> list, List<a> list2, List<a> list3, List<a> list4, Format format, List<Format> list5) {
        super(str, list);
        this.b = Collections.unmodifiableList(list2);
        this.c = Collections.unmodifiableList(list3);
        this.d = Collections.unmodifiableList(list4);
        this.e = format;
        this.f = list5 != null ? Collections.unmodifiableList(list5) : null;
    }
}
