package kotlin.p507io;

import com.fasterxml.jackson.core.C4781d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.text.C19769o;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000<\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a(\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u001a(\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u001a8\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u001a&\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u001a\n\u0010\u0019\u001a\u00020\u000f*\u00020\u0002\u001a\u0012\u0010\u001a\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002\u001a\u0012\u0010\u001a\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001\u001a\n\u0010\u001c\u001a\u00020\u0002*\u00020\u0002\u001a\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d*\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0002¢\u0006\u0002\b\u001e\u001a\u0011\u0010\u001c\u001a\u00020\u001f*\u00020\u001fH\u0002¢\u0006\u0002\b\u001e\u001a\u0012\u0010 \u001a\u00020\u0002*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u0014\u0010\"\u001a\u0004\u0018\u00010\u0002*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u0012\u0010#\u001a\u00020\u0002*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u0012\u0010$\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0002\u001a\u0012\u0010$\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0001\u001a\u0012\u0010&\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0002\u001a\u0012\u0010&\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0001\u001a\u0012\u0010'\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002\u001a\u0012\u0010'\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001\u001a\u0012\u0010(\u001a\u00020\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u001b\u0010)\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0002\b*\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006+"}, m10020e = {"extension", "", "Ljava/io/File;", "getExtension", "(Ljava/io/File;)Ljava/lang/String;", "invariantSeparatorsPath", "getInvariantSeparatorsPath", "nameWithoutExtension", "getNameWithoutExtension", "createTempDir", "prefix", "suffix", "directory", "createTempFile", "copyRecursively", "", "target", "overwrite", "onError", "Lkotlin/Function2;", "Ljava/io/IOException;", "Lkotlin/io/OnErrorAction;", "copyTo", "bufferSize", "", "deleteRecursively", "endsWith", "other", "normalize", "", "normalize$FilesKt__UtilsKt", "Lkotlin/io/FilePathComponents;", "relativeTo", "base", "relativeToOrNull", "relativeToOrSelf", "resolve", "relative", "resolveSibling", "startsWith", "toRelativeString", "toRelativeStringOrNull", "toRelativeStringOrNull$FilesKt__UtilsKt", "kotlin-stdlib"}, m10019f = "kotlin/io/FilesKt", m10017h = 1)
/* renamed from: kotlin.io.m */
/* loaded from: classes.dex */
class C19508m extends C19507l {
    /* renamed from: a */
    public static /* synthetic */ File m10838a(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "tmp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return C19504i.m10839a(str, str2, file);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final File m10839a(@AbstractC21186d String prefix, @AbstractC21187e String str, @AbstractC21187e File file) {
        C19563ae.m10736f(prefix, "prefix");
        File dir = File.createTempFile(prefix, str, file);
        dir.delete();
        if (dir.mkdir()) {
            C19563ae.m10749b(dir, "dir");
            return dir;
        }
        throw new IOException("Unable to create temporary directory " + dir + '.');
    }

    /* renamed from: b */
    public static /* synthetic */ File m10832b(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "tmp";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return C19504i.m10833b(str, str2, file);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final File m10833b(@AbstractC21186d String prefix, @AbstractC21187e String str, @AbstractC21187e File file) {
        C19563ae.m10736f(prefix, "prefix");
        File createTempFile = File.createTempFile(prefix, str, file);
        C19563ae.m10749b(createTempFile, "File.createTempFile(prefix, suffix, directory)");
        return createTempFile;
    }

    @AbstractC21186d
    /* renamed from: h */
    public static final String m10824h(@AbstractC21186d File extension) {
        C19563ae.m10736f(extension, "$this$extension");
        String name = extension.getName();
        C19563ae.m10749b(name, "name");
        return C19769o.m9605d(name, '.', "");
    }

    @AbstractC21186d
    /* renamed from: i */
    public static final String m10822i(@AbstractC21186d File invariantSeparatorsPath) {
        C19563ae.m10736f(invariantSeparatorsPath, "$this$invariantSeparatorsPath");
        if (File.separatorChar != '/') {
            String path = invariantSeparatorsPath.getPath();
            C19563ae.m10749b(path, "path");
            return C19769o.m9808a(path, File.separatorChar, (char) C4781d.f14060a, false, 4, (Object) null);
        }
        String path2 = invariantSeparatorsPath.getPath();
        C19563ae.m10749b(path2, "path");
        return path2;
    }

    @AbstractC21186d
    /* renamed from: j */
    public static final String m10820j(@AbstractC21186d File nameWithoutExtension) {
        C19563ae.m10736f(nameWithoutExtension, "$this$nameWithoutExtension");
        String name = nameWithoutExtension.getName();
        C19563ae.m10749b(name, "name");
        return C19769o.m9600d(name, ".", (String) null, 2, (Object) null);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m10845a(@AbstractC21186d File toRelativeString, @AbstractC21186d File base) {
        C19563ae.m10736f(toRelativeString, "$this$toRelativeString");
        C19563ae.m10736f(base, "base");
        String i = m10821i(toRelativeString, base);
        if (i != null) {
            return i;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + toRelativeString + " and " + base + '.');
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final File m10835b(@AbstractC21186d File relativeTo, @AbstractC21186d File base) {
        C19563ae.m10736f(relativeTo, "$this$relativeTo");
        C19563ae.m10736f(base, "base");
        return new File(C19504i.m10845a(relativeTo, base));
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final File m10831c(@AbstractC21186d File relativeToOrSelf, @AbstractC21186d File base) {
        C19563ae.m10736f(relativeToOrSelf, "$this$relativeToOrSelf");
        C19563ae.m10736f(base, "base");
        String i = m10821i(relativeToOrSelf, base);
        return i != null ? new File(i) : relativeToOrSelf;
    }

    @AbstractC21187e
    /* renamed from: d */
    public static final File m10829d(@AbstractC21186d File relativeToOrNull, @AbstractC21186d File base) {
        C19563ae.m10736f(relativeToOrNull, "$this$relativeToOrNull");
        C19563ae.m10736f(base, "base");
        String i = m10821i(relativeToOrNull, base);
        if (i != null) {
            return new File(i);
        }
        return null;
    }

    /* renamed from: i */
    private static final String m10821i(@AbstractC21186d File file, File file2) {
        C19495f a = m10836a(C19504i.m10879d(file));
        C19495f a2 = m10836a(C19504i.m10879d(file2));
        if (!C19563ae.m10758a(a.m10902d(), a2.m10902d())) {
            return null;
        }
        int c = a2.m10903c();
        int c2 = a.m10903c();
        int i = 0;
        int min = Math.min(c2, c);
        while (i < min && C19563ae.m10758a(a.m10901e().get(i), a2.m10901e().get(i))) {
            i++;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = c - 1;
        if (i2 >= i) {
            while (!C19563ae.m10758a((Object) a2.m10901e().get(i2).getName(), (Object) "..")) {
                sb.append("..");
                if (i2 != i) {
                    sb.append(File.separatorChar);
                }
                if (i2 != i) {
                    i2--;
                }
            }
            return null;
        }
        if (i < c2) {
            if (i < c) {
                sb.append(File.separatorChar);
            }
            String str = File.separator;
            C19563ae.m10749b(str, "File.separator");
            C19309u.m13970a(C19309u.m13909d((Iterable) a.m10901e(), i), sb, (r14 & 2) != 0 ? ", " : str, (r14 & 4) != 0 ? "" : null, (r14 & 8) != 0 ? "" : null, (r14 & 16) != 0 ? -1 : 0, (r14 & 32) != 0 ? "..." : null, (r14 & 64) != 0 ? null : null);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static /* synthetic */ File m10843a(File file, File file2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 8192;
        }
        return C19504i.m10844a(file, file2, z, i);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final File m10844a(@AbstractC21186d File copyTo, @AbstractC21186d File target, boolean z, int i) {
        C19563ae.m10736f(copyTo, "$this$copyTo");
        C19563ae.m10736f(target, "target");
        if (copyTo.exists()) {
            if (target.exists()) {
                boolean z2 = true;
                if (z && target.delete()) {
                    z2 = false;
                }
                if (z2) {
                    throw new FileAlreadyExistsException(copyTo, target, "The destination file already exists.");
                }
            }
            if (!copyTo.isDirectory()) {
                File parentFile = target.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                th = null;
                try {
                    FileInputStream fileInputStream = new FileInputStream(copyTo);
                    FileOutputStream fileOutputStream = new FileOutputStream(target);
                    Throwable th = null;
                    C19489a.m10965a(fileInputStream, fileOutputStream, i);
                    C19491b.m10940a(fileOutputStream, th);
                } finally {
                    try {
                    } finally {
                    }
                }
            } else if (!target.mkdirs()) {
                throw new FileSystemException(copyTo, target, "Failed to create target directory.");
            }
            return target;
        }
        throw new NoSuchFileException(copyTo, null, "The source file doesn't exist.", 2, null);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m10841a(File file, File file2, boolean z, AbstractC19529m mVar, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            mVar = FilesKt__UtilsKt$copyRecursively$1.INSTANCE;
        }
        return C19504i.m10842a(file, file2, z, mVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m10842a(@org.jetbrains.annotations.AbstractC21186d java.io.File r11, @org.jetbrains.annotations.AbstractC21186d java.io.File r12, boolean r13, @org.jetbrains.annotations.AbstractC21186d kotlin.jvm.p509a.AbstractC19529m<? super java.io.File, ? super java.io.IOException, ? extends kotlin.p507io.OnErrorAction> r14) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.p507io.C19508m.m10842a(java.io.File, java.io.File, boolean, kotlin.jvm.a.m):boolean");
    }

    /* renamed from: k */
    public static final boolean m10819k(@AbstractC21186d File deleteRecursively) {
        C19563ae.m10736f(deleteRecursively, "$this$deleteRecursively");
        Iterator<File> a = C19504i.m10846g(deleteRecursively).mo9448a();
        while (true) {
            boolean z = true;
            while (a.hasNext()) {
                File next = a.next();
                if (next.delete() || !next.exists()) {
                    if (z) {
                        break;
                    }
                }
                z = false;
            }
            return z;
        }
    }

    /* renamed from: e */
    public static final boolean m10827e(@AbstractC21186d File startsWith, @AbstractC21186d File other) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        C19563ae.m10736f(other, "other");
        C19495f d = C19504i.m10879d(startsWith);
        C19495f d2 = C19504i.m10879d(other);
        if (!(!C19563ae.m10758a(d.m10902d(), d2.m10902d())) && d.m10903c() >= d2.m10903c()) {
            return d.m10901e().subList(0, d2.m10903c()).equals(d2.m10901e());
        }
        return false;
    }

    /* renamed from: a */
    public static final boolean m10840a(@AbstractC21186d File startsWith, @AbstractC21186d String other) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        C19563ae.m10736f(other, "other");
        return C19504i.m10827e(startsWith, new File(other));
    }

    /* renamed from: f */
    public static final boolean m10826f(@AbstractC21186d File endsWith, @AbstractC21186d File other) {
        C19563ae.m10736f(endsWith, "$this$endsWith");
        C19563ae.m10736f(other, "other");
        C19495f d = C19504i.m10879d(endsWith);
        C19495f d2 = C19504i.m10879d(other);
        if (d2.m10904b()) {
            return C19563ae.m10758a(endsWith, other);
        }
        int c = d.m10903c() - d2.m10903c();
        if (c < 0) {
            return false;
        }
        return d.m10901e().subList(c, d.m10903c()).equals(d2.m10901e());
    }

    /* renamed from: b */
    public static final boolean m10834b(@AbstractC21186d File endsWith, @AbstractC21186d String other) {
        C19563ae.m10736f(endsWith, "$this$endsWith");
        C19563ae.m10736f(other, "other");
        return C19504i.m10826f(endsWith, new File(other));
    }

    @AbstractC21186d
    /* renamed from: l */
    public static final File m10818l(@AbstractC21186d File normalize) {
        C19563ae.m10736f(normalize, "$this$normalize");
        C19495f d = C19504i.m10879d(normalize);
        File d2 = d.m10902d();
        List<File> a = m10837a(d.m10901e());
        String str = File.separator;
        C19563ae.m10749b(str, "File.separator");
        return C19504i.m10830c(d2, C19309u.m13967a(a, str, null, null, 0, null, null, 62, null));
    }

    /* renamed from: a */
    private static final C19495f m10836a(@AbstractC21186d C19495f fVar) {
        return new C19495f(fVar.m10902d(), m10837a(fVar.m10901e()));
    }

    /* renamed from: a */
    private static final List<File> m10837a(@AbstractC21186d List<? extends File> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (name != null) {
                int hashCode = name.hashCode();
                if (hashCode != 46) {
                    if (hashCode == 1472 && name.equals("..")) {
                        if (arrayList.isEmpty() || !(!C19563ae.m10758a((Object) ((File) C19309u.m13862i((List<? extends Object>) arrayList)).getName(), (Object) ".."))) {
                            arrayList.add(file);
                        } else {
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                } else if (name.equals(".")) {
                }
            }
            arrayList.add(file);
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: g */
    public static final File m10825g(@AbstractC21186d File resolve, @AbstractC21186d File relative) {
        C19563ae.m10736f(resolve, "$this$resolve");
        C19563ae.m10736f(relative, "relative");
        if (C19504i.m10880c(relative)) {
            return relative;
        }
        String file = resolve.toString();
        C19563ae.m10749b(file, "this.toString()");
        String str = file;
        if ((str.length() == 0) || C19769o.m9674b((CharSequence) str, File.separatorChar, false, 2, (Object) null)) {
            return new File(file + relative);
        }
        return new File(file + File.separatorChar + relative);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final File m10830c(@AbstractC21186d File resolve, @AbstractC21186d String relative) {
        C19563ae.m10736f(resolve, "$this$resolve");
        C19563ae.m10736f(relative, "relative");
        return C19504i.m10825g(resolve, new File(relative));
    }

    @AbstractC21186d
    /* renamed from: h */
    public static final File m10823h(@AbstractC21186d File resolveSibling, @AbstractC21186d File relative) {
        C19563ae.m10736f(resolveSibling, "$this$resolveSibling");
        C19563ae.m10736f(relative, "relative");
        C19495f d = C19504i.m10879d(resolveSibling);
        return C19504i.m10825g(C19504i.m10825g(d.m10902d(), d.m10903c() == 0 ? new File("..") : d.m10907a(0, d.m10903c() - 1)), relative);
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final File m10828d(@AbstractC21186d File resolveSibling, @AbstractC21186d String relative) {
        C19563ae.m10736f(resolveSibling, "$this$resolveSibling");
        C19563ae.m10736f(relative, "relative");
        return C19504i.m10823h(resolveSibling, new File(relative));
    }
}
