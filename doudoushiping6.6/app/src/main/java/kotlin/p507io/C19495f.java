package kotlin.p507io;

import java.io.File;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013J\t\u0010\u001f\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, m10020e = {"Lkotlin/io/FilePathComponents;", "", "root", "Ljava/io/File;", "segments", "", "(Ljava/io/File;Ljava/util/List;)V", "isRooted", "", "()Z", "getRoot", "()Ljava/io/File;", "rootName", "", "getRootName", "()Ljava/lang/String;", "getSegments", "()Ljava/util/List;", "size", "", "getSize", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "subPath", "beginIndex", "endIndex", "toString", "kotlin-stdlib"})
/* renamed from: kotlin.io.f */
/* loaded from: classes.dex */
public final class C19495f {
    @AbstractC21186d

    /* renamed from: a */
    private final File f60057a;
    @AbstractC21186d

    /* renamed from: b */
    private final List<File> f60058b;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C19495f m10905a(C19495f fVar, File file, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            file = fVar.f60057a;
        }
        if ((i & 2) != 0) {
            list = fVar.f60058b;
        }
        return fVar.m10906a(file, list);
    }

    @AbstractC21186d
    /* renamed from: a */
    public final C19495f m10906a(@AbstractC21186d File root, @AbstractC21186d List<? extends File> segments) {
        C19563ae.m10736f(root, "root");
        C19563ae.m10736f(segments, "segments");
        return new C19495f(root, segments);
    }

    public boolean equals(@AbstractC21187e Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19495f)) {
            return false;
        }
        C19495f fVar = (C19495f) obj;
        return C19563ae.m10758a(this.f60057a, fVar.f60057a) && C19563ae.m10758a(this.f60058b, fVar.f60058b);
    }

    @AbstractC21186d
    /* renamed from: f */
    public final File m10900f() {
        return this.f60057a;
    }

    @AbstractC21186d
    /* renamed from: g */
    public final List<File> m10899g() {
        return this.f60058b;
    }

    public int hashCode() {
        File file = this.f60057a;
        int i = 0;
        int hashCode = (file != null ? file.hashCode() : 0) * 31;
        List<File> list = this.f60058b;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    @AbstractC21186d
    public String toString() {
        return "FilePathComponents(root=" + this.f60057a + ", segments=" + this.f60058b + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19495f(@AbstractC21186d File root, @AbstractC21186d List<? extends File> segments) {
        C19563ae.m10736f(root, "root");
        C19563ae.m10736f(segments, "segments");
        this.f60057a = root;
        this.f60058b = segments;
    }

    @AbstractC21186d
    /* renamed from: d */
    public final File m10902d() {
        return this.f60057a;
    }

    @AbstractC21186d
    /* renamed from: e */
    public final List<File> m10901e() {
        return this.f60058b;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final String m10908a() {
        String path = this.f60057a.getPath();
        C19563ae.m10749b(path, "root.path");
        return path;
    }

    /* renamed from: b */
    public final boolean m10904b() {
        String path = this.f60057a.getPath();
        C19563ae.m10749b(path, "root.path");
        return path.length() > 0;
    }

    /* renamed from: c */
    public final int m10903c() {
        return this.f60058b.size();
    }

    @AbstractC21186d
    /* renamed from: a */
    public final File m10907a(int i, int i2) {
        if (i < 0 || i > i2 || i2 > m10903c()) {
            throw new IllegalArgumentException();
        }
        List<File> subList = this.f60058b.subList(i, i2);
        String str = File.separator;
        C19563ae.m10749b(str, "File.separator");
        return new File(C19309u.m13967a(subList, str, null, null, 0, null, null, 62, null));
    }
}
