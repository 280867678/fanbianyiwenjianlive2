package kotlin;

import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19148ah(m14484a = "1.1")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003J\u001e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m10020e = {"Lkotlin/KotlinVersion;", "", "major", "", "minor", "(II)V", "patch", "(III)V", "getMajor", "()I", "getMinor", "getPatch", "version", "compareTo", "other", "equals", "", "", "hashCode", "isAtLeast", "toString", "", "versionOf", "Companion", "kotlin-stdlib"})
/* renamed from: kotlin.m */
/* loaded from: classes.dex */
public final class C19636m implements Comparable<C19636m> {

    /* renamed from: a */
    public static final int f60198a = 255;

    /* renamed from: d */
    private final int f60201d;

    /* renamed from: e */
    private final int f60202e;

    /* renamed from: f */
    private final int f60203f;

    /* renamed from: g */
    private final int f60204g;

    /* renamed from: c */
    public static final C19637a f60200c = new C19637a(null);
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: b */
    public static final C19636m f60199b = new C19636m(1, 3, 50);

    public C19636m(int i, int i2, int i3) {
        this.f60202e = i;
        this.f60203f = i2;
        this.f60204g = i3;
        this.f60201d = m10409b(this.f60202e, this.f60203f, this.f60204g);
    }

    /* renamed from: a */
    public final int m10414a() {
        return this.f60202e;
    }

    /* renamed from: b */
    public final int m10410b() {
        return this.f60203f;
    }

    /* renamed from: c */
    public final int m10408c() {
        return this.f60204g;
    }

    public C19636m(int i, int i2) {
        this(i, i2, 0);
    }

    /* renamed from: b */
    private final int m10409b(int i, int i2, int i3) {
        if (i >= 0 && 255 >= i && i2 >= 0 && 255 >= i2 && i3 >= 0 && 255 >= i3) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @AbstractC21186d
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f60202e);
        sb.append('.');
        sb.append(this.f60203f);
        sb.append('.');
        sb.append(this.f60204g);
        return sb.toString();
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19636m)) {
            obj = null;
        }
        C19636m mVar = (C19636m) obj;
        return mVar != null && this.f60201d == mVar.f60201d;
    }

    public int hashCode() {
        return this.f60201d;
    }

    /* renamed from: a */
    public int compareTo(@AbstractC21186d C19636m other) {
        C19563ae.m10736f(other, "other");
        return this.f60201d - other.f60201d;
    }

    /* renamed from: a */
    public final boolean m10413a(int i, int i2) {
        int i3 = this.f60202e;
        return i3 > i || (i3 == i && this.f60203f >= i2);
    }

    /* renamed from: a */
    public final boolean m10412a(int i, int i2, int i3) {
        int i4;
        int i5 = this.f60202e;
        return i5 > i || (i5 == i && ((i4 = this.f60203f) > i2 || (i4 == i2 && this.f60204g >= i3)));
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m10020e = {"Lkotlin/KotlinVersion$Companion;", "", "()V", "CURRENT", "Lkotlin/KotlinVersion;", "MAX_COMPONENT_VALUE", "", "kotlin-stdlib"})
    /* renamed from: kotlin.m$a */
    /* loaded from: classes.dex */
    public static final class C19637a {
        private C19637a() {
        }

        public /* synthetic */ C19637a(C19599u uVar) {
            this();
        }
    }
}
