package kotlin.io;

import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a(\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u001a(\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u001a8\u0010\u000e\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u001a&\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u001a\n\u0010\u0019\u001a\u00020\u000f*\u00020\u0002\u001a\u0012\u0010\u001a\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002\u001a\u0012\u0010\u001a\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001\u001a\n\u0010\u001c\u001a\u00020\u0002*\u00020\u0002\u001a\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001d*\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0002¢\u0006\u0002\b\u001e\u001a\u0011\u0010\u001c\u001a\u00020\u001f*\u00020\u001fH\u0002¢\u0006\u0002\b\u001e\u001a\u0012\u0010 \u001a\u00020\u0002*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u0014\u0010\"\u001a\u0004\u0018\u00010\u0002*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u0012\u0010#\u001a\u00020\u0002*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u0012\u0010$\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0002\u001a\u0012\u0010$\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0001\u001a\u0012\u0010&\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0002\u001a\u0012\u0010&\u001a\u00020\u0002*\u00020\u00022\u0006\u0010%\u001a\u00020\u0001\u001a\u0012\u0010'\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002\u001a\u0012\u0010'\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0001\u001a\u0012\u0010(\u001a\u00020\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002\u001a\u001b\u0010)\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0002\b*\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006+"}, d2 = {"extension", "", "Ljava/io/File;", "getExtension", "(Ljava/io/File;)Ljava/lang/String;", "invariantSeparatorsPath", "getInvariantSeparatorsPath", "nameWithoutExtension", "getNameWithoutExtension", "createTempDir", "prefix", "suffix", "directory", "createTempFile", "copyRecursively", "", "target", "overwrite", "onError", "Lkotlin/Function2;", "Ljava/io/IOException;", "Lkotlin/io/OnErrorAction;", "copyTo", "bufferSize", "", "deleteRecursively", "endsWith", "other", "normalize", "", "normalize$FilesKt__UtilsKt", "Lkotlin/io/FilePathComponents;", "relativeTo", "base", "relativeToOrNull", "relativeToOrSelf", "resolve", "relative", "resolveSibling", "startsWith", "toRelativeString", "toRelativeStringOrNull", "toRelativeStringOrNull$FilesKt__UtilsKt", "kotlin-stdlib"}, k = 5, mv = {1, 4, 0}, xi = 1, xs = "kotlin/io/FilesKt")
class FilesKt__UtilsKt extends FilesKt__FileTreeWalkKt {
    public static /* synthetic */ File createTempDir$default(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != null) {
            str = "tmp";
        }
        if ((i & 2) != null) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return createTempDir(str, str2, file);
    }

    @NotNull
    public static final File createTempDir(@NotNull String str, @Nullable String str2, @Nullable File file) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        str = File.createTempFile(str, str2, file);
        str.delete();
        if (str.mkdir() != null) {
            Intrinsics.checkNotNullExpressionValue(str, "dir");
            return str;
        }
        file = new StringBuilder();
        file.append("Unable to create temporary directory ");
        file.append(str);
        file.append('.');
        throw new IOException(file.toString());
    }

    public static /* synthetic */ File createTempFile$default(String str, String str2, File file, int i, Object obj) {
        if ((i & 1) != null) {
            str = "tmp";
        }
        if ((i & 2) != null) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        return createTempFile(str, str2, file);
    }

    @NotNull
    public static final File createTempFile(@NotNull String str, @Nullable String str2, @Nullable File file) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        str = File.createTempFile(str, str2, file);
        Intrinsics.checkNotNullExpressionValue(str, "File.createTempFile(prefix, suffix, directory)");
        return str;
    }

    @NotNull
    public static final String getExtension(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "$this$extension");
        file = file.getName();
        Intrinsics.checkNotNullExpressionValue(file, "name");
        return StringsKt__StringsKt.substringAfterLast((String) file, '.', "");
    }

    @NotNull
    public static final String getInvariantSeparatorsPath(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "$this$invariantSeparatorsPath");
        String str = "path";
        if (File.separatorChar != IOUtils.DIR_SEPARATOR_UNIX) {
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, str);
            return StringsKt__StringsJVMKt.replace$default(path, File.separatorChar, (char) IOUtils.DIR_SEPARATOR_UNIX, false, 4, null);
        }
        file = file.getPath();
        Intrinsics.checkNotNullExpressionValue(file, str);
        return file;
    }

    @NotNull
    public static final String getNameWithoutExtension(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "$this$nameWithoutExtension");
        file = file.getName();
        Intrinsics.checkNotNullExpressionValue(file, "name");
        return StringsKt__StringsKt.substringBeforeLast$default((String) file, ".", null, 2, null);
    }

    @NotNull
    public static final String toRelativeString(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$toRelativeString");
        Intrinsics.checkNotNullParameter(file2, "base");
        String toRelativeStringOrNull$FilesKt__UtilsKt = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        if (toRelativeStringOrNull$FilesKt__UtilsKt != null) {
            return toRelativeStringOrNull$FilesKt__UtilsKt;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("this and base files have different roots: ");
        stringBuilder.append(file);
        stringBuilder.append(" and ");
        stringBuilder.append(file2);
        stringBuilder.append('.');
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @NotNull
    public static final File relativeTo(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$relativeTo");
        Intrinsics.checkNotNullParameter(file2, "base");
        return new File(toRelativeString(file, file2));
    }

    @NotNull
    public static final File relativeToOrSelf(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$relativeToOrSelf");
        Intrinsics.checkNotNullParameter(file2, "base");
        file2 = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        return file2 != null ? new File(file2) : file;
    }

    @Nullable
    public static final File relativeToOrNull(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$relativeToOrNull");
        Intrinsics.checkNotNullParameter(file2, "base");
        file = toRelativeStringOrNull$FilesKt__UtilsKt(file, file2);
        return file != null ? new File(file) : null;
    }

    private static final String toRelativeStringOrNull$FilesKt__UtilsKt(File file, File file2) {
        FilePathComponents normalize$FilesKt__UtilsKt = normalize$FilesKt__UtilsKt(FilesKt__FilePathComponentsKt.toComponents(file));
        FilePathComponents normalize$FilesKt__UtilsKt2 = normalize$FilesKt__UtilsKt(FilesKt__FilePathComponentsKt.toComponents(file2));
        if ((Intrinsics.areEqual(normalize$FilesKt__UtilsKt.getRoot(), normalize$FilesKt__UtilsKt2.getRoot()) ^ 1) != 0) {
            return null;
        }
        int size = normalize$FilesKt__UtilsKt2.getSize();
        int size2 = normalize$FilesKt__UtilsKt.getSize();
        int i = 0;
        int min = Math.min(size2, size);
        while (i < min && Intrinsics.areEqual((File) normalize$FilesKt__UtilsKt.getSegments().get(i), (File) normalize$FilesKt__UtilsKt2.getSegments().get(i))) {
            i++;
        }
        Appendable stringBuilder = new StringBuilder();
        int i2 = size - 1;
        if (i2 >= i) {
            while (true) {
                Object obj = "..";
                if (!Intrinsics.areEqual(((File) normalize$FilesKt__UtilsKt2.getSegments().get(i2)).getName(), obj)) {
                    stringBuilder.append(obj);
                    if (i2 != i) {
                        stringBuilder.append(File.separatorChar);
                    }
                    if (i2 == i) {
                        break;
                    }
                    i2--;
                } else {
                    return null;
                }
            }
        }
        if (i < size2) {
            if (i < size) {
                stringBuilder.append(File.separatorChar);
            }
            Iterable drop = CollectionsKt___CollectionsKt.drop(normalize$FilesKt__UtilsKt.getSegments(), i);
            CharSequence charSequence = File.separator;
            Intrinsics.checkNotNullExpressionValue(charSequence, "File.separator");
            CollectionsKt___CollectionsKt.joinTo$default(drop, stringBuilder, charSequence, null, null, 0, null, null, 124, null);
        }
        return stringBuilder.toString();
    }

    public static /* synthetic */ File copyTo$default(File file, File file2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != null) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 8192;
        }
        return copyTo(file, file2, z, i);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public static final java.io.File copyTo(@org.jetbrains.annotations.NotNull java.io.File r6, @org.jetbrains.annotations.NotNull java.io.File r7, boolean r8, int r9) {
        /*
        r0 = "$this$copyTo";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0);
        r0 = "target";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0);
        r0 = r6.exists();
        if (r0 == 0) goto L_0x0070;
    L_0x0010:
        r0 = r7.exists();
        if (r0 == 0) goto L_0x002f;
    L_0x0016:
        if (r8 == 0) goto L_0x0027;
    L_0x0018:
        r8 = r7.delete();
        if (r8 == 0) goto L_0x001f;
    L_0x001e:
        goto L_0x002f;
    L_0x001f:
        r8 = new kotlin.io.FileAlreadyExistsException;
        r9 = "Tried to overwrite the destination, but failed to delete it.";
        r8.<init>(r6, r7, r9);
        throw r8;
    L_0x0027:
        r8 = new kotlin.io.FileAlreadyExistsException;
        r9 = "The destination file already exists.";
        r8.<init>(r6, r7, r9);
        throw r8;
    L_0x002f:
        r8 = r6.isDirectory();
        if (r8 == 0) goto L_0x0044;
    L_0x0035:
        r8 = r7.mkdirs();
        if (r8 == 0) goto L_0x003c;
    L_0x003b:
        goto L_0x0061;
    L_0x003c:
        r8 = new kotlin.io.FileSystemException;
        r9 = "Failed to create target directory.";
        r8.<init>(r6, r7, r9);
        throw r8;
    L_0x0044:
        r8 = r7.getParentFile();
        if (r8 == 0) goto L_0x004d;
    L_0x004a:
        r8.mkdirs();
    L_0x004d:
        r8 = new java.io.FileInputStream;
        r8.<init>(r6);
        r6 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0069 }
        r6.<init>(r7);	 Catch:{ all -> 0x0069 }
        kotlin.io.ByteStreamsKt.copyTo(r8, r6, r9);	 Catch:{ all -> 0x0062 }
        r9 = 0;
        kotlin.io.CloseableKt.closeFinally(r6, r9);	 Catch:{ all -> 0x0069 }
        kotlin.io.CloseableKt.closeFinally(r8, r9);
    L_0x0061:
        return r7;
    L_0x0062:
        r7 = move-exception;
        throw r7;	 Catch:{ all -> 0x0064 }
    L_0x0064:
        r9 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r6, r7);	 Catch:{ all -> 0x0069 }
        throw r9;	 Catch:{ all -> 0x0069 }
    L_0x0069:
        r6 = move-exception;
        throw r6;	 Catch:{ all -> 0x006b }
    L_0x006b:
        r7 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r8, r6);
        throw r7;
    L_0x0070:
        r7 = new kotlin.io.NoSuchFileException;
        r2 = 0;
        r4 = 2;
        r5 = 0;
        r3 = "The source file doesn't exist.";
        r0 = r7;
        r1 = r6;
        r0.<init>(r1, r2, r3, r4, r5);
        throw r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__UtilsKt.copyTo(java.io.File, java.io.File, boolean, int):java.io.File");
    }

    public static /* synthetic */ boolean copyRecursively$default(File file, File file2, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 2) != null) {
            z = false;
        }
        if ((i & 4) != 0) {
            function2 = FilesKt__UtilsKt$copyRecursively$1.INSTANCE;
        }
        return copyRecursively(file, file2, z, function2);
    }

    public static final boolean copyRecursively(@org.jetbrains.annotations.NotNull java.io.File r11, @org.jetbrains.annotations.NotNull java.io.File r12, boolean r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.io.File, ? super java.io.IOException, ? extends kotlin.io.OnErrorAction> r14) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "$this$copyRecursively";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0);
        r0 = "target";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0);
        r0 = "onError";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0);
        r0 = r11.exists();
        r1 = 1;
        r2 = 0;
        if (r0 != 0) goto L_0x0030;
    L_0x0017:
        r12 = new kotlin.io.NoSuchFileException;
        r5 = 0;
        r7 = 2;
        r8 = 0;
        r6 = "The source file doesn't exist.";
        r3 = r12;
        r4 = r11;
        r3.<init>(r4, r5, r6, r7, r8);
        r11 = r14.invoke(r11, r12);
        r11 = (kotlin.io.OnErrorAction) r11;
        r12 = kotlin.io.OnErrorAction.TERMINATE;
        if (r11 == r12) goto L_0x002e;
    L_0x002d:
        goto L_0x002f;
    L_0x002e:
        r1 = 0;
    L_0x002f:
        return r1;
    L_0x0030:
        r0 = kotlin.io.FilesKt__FileTreeWalkKt.walkTopDown(r11);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = new kotlin.io.FilesKt__UtilsKt$copyRecursively$2;	 Catch:{ TerminateException -> 0x00e4 }
        r3.<init>(r14);	 Catch:{ TerminateException -> 0x00e4 }
        r0 = r0.onFail(r3);	 Catch:{ TerminateException -> 0x00e4 }
        r0 = r0.iterator();	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0041:
        r3 = r0.hasNext();	 Catch:{ TerminateException -> 0x00e4 }
        if (r3 == 0) goto L_0x00e3;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0047:
        r3 = r0.next();	 Catch:{ TerminateException -> 0x00e4 }
        r3 = (java.io.File) r3;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = r3.exists();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 != 0) goto L_0x006a;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0053:
        r10 = new kotlin.io.NoSuchFileException;	 Catch:{ TerminateException -> 0x00e4 }
        r6 = 0;	 Catch:{ TerminateException -> 0x00e4 }
        r7 = "The source file doesn't exist.";	 Catch:{ TerminateException -> 0x00e4 }
        r8 = 2;	 Catch:{ TerminateException -> 0x00e4 }
        r9 = 0;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = r10;	 Catch:{ TerminateException -> 0x00e4 }
        r5 = r3;	 Catch:{ TerminateException -> 0x00e4 }
        r4.<init>(r5, r6, r7, r8, r9);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = r14.invoke(r3, r10);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = (kotlin.io.OnErrorAction) r3;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = kotlin.io.OnErrorAction.TERMINATE;	 Catch:{ TerminateException -> 0x00e4 }
        if (r3 != r4) goto L_0x0041;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0069:
        return r2;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x006a:
        r4 = toRelativeString(r3, r11);	 Catch:{ TerminateException -> 0x00e4 }
        r5 = new java.io.File;	 Catch:{ TerminateException -> 0x00e4 }
        r5.<init>(r12, r4);	 Catch:{ TerminateException -> 0x00e4 }
        r4 = r5.exists();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 == 0) goto L_0x00b2;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0079:
        r4 = r3.isDirectory();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 == 0) goto L_0x0085;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x007f:
        r4 = r5.isDirectory();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 != 0) goto L_0x00b2;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0085:
        if (r13 != 0) goto L_0x0089;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0087:
        r4 = 1;	 Catch:{ TerminateException -> 0x00e4 }
        goto L_0x009e;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0089:
        r4 = r5.isDirectory();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 == 0) goto L_0x0096;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x008f:
        r4 = deleteRecursively(r5);	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 != 0) goto L_0x009d;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0095:
        goto L_0x0087;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x0096:
        r4 = r5.delete();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 != 0) goto L_0x009d;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x009c:
        goto L_0x0087;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x009d:
        r4 = 0;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x009e:
        if (r4 == 0) goto L_0x00b2;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x00a0:
        r4 = new kotlin.io.FileAlreadyExistsException;	 Catch:{ TerminateException -> 0x00e4 }
        r6 = "The destination file already exists.";	 Catch:{ TerminateException -> 0x00e4 }
        r4.<init>(r3, r5, r6);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = r14.invoke(r5, r4);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = (kotlin.io.OnErrorAction) r3;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = kotlin.io.OnErrorAction.TERMINATE;	 Catch:{ TerminateException -> 0x00e4 }
        if (r3 != r4) goto L_0x0041;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x00b1:
        return r2;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x00b2:
        r4 = r3.isDirectory();	 Catch:{ TerminateException -> 0x00e4 }
        if (r4 == 0) goto L_0x00bc;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x00b8:
        r5.mkdirs();	 Catch:{ TerminateException -> 0x00e4 }
        goto L_0x0041;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x00bc:
        r7 = 0;	 Catch:{ TerminateException -> 0x00e4 }
        r8 = 4;	 Catch:{ TerminateException -> 0x00e4 }
        r9 = 0;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = r3;	 Catch:{ TerminateException -> 0x00e4 }
        r6 = r13;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = copyTo$default(r4, r5, r6, r7, r8, r9);	 Catch:{ TerminateException -> 0x00e4 }
        r4 = r4.length();	 Catch:{ TerminateException -> 0x00e4 }
        r6 = r3.length();	 Catch:{ TerminateException -> 0x00e4 }
        r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1));	 Catch:{ TerminateException -> 0x00e4 }
        if (r8 == 0) goto L_0x0041;	 Catch:{ TerminateException -> 0x00e4 }
    L_0x00d1:
        r4 = new java.io.IOException;	 Catch:{ TerminateException -> 0x00e4 }
        r5 = "Source file wasn't copied completely, length of destination file differs.";	 Catch:{ TerminateException -> 0x00e4 }
        r4.<init>(r5);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = r14.invoke(r3, r4);	 Catch:{ TerminateException -> 0x00e4 }
        r3 = (kotlin.io.OnErrorAction) r3;	 Catch:{ TerminateException -> 0x00e4 }
        r4 = kotlin.io.OnErrorAction.TERMINATE;	 Catch:{ TerminateException -> 0x00e4 }
        if (r3 != r4) goto L_0x0041;
    L_0x00e2:
        return r2;
    L_0x00e3:
        return r1;
    L_0x00e4:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__UtilsKt.copyRecursively(java.io.File, java.io.File, boolean, kotlin.jvm.functions.Function2):boolean");
    }

    public static final boolean deleteRecursively(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "$this$deleteRecursively");
        while (true) {
            boolean z = true;
            for (File file2 : FilesKt__FileTreeWalkKt.walkBottomUp(file)) {
                if ((!file2.delete() && file2.exists()) || !z) {
                    z = false;
                }
            }
            return z;
        }
    }

    public static final boolean startsWith(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$startsWith");
        Intrinsics.checkNotNullParameter(file2, SEARCH_RESULT.OTHER);
        file = FilesKt__FilePathComponentsKt.toComponents(file);
        file2 = FilesKt__FilePathComponentsKt.toComponents(file2);
        boolean z = false;
        if ((Intrinsics.areEqual(file.getRoot(), file2.getRoot()) ^ 1) != 0) {
            return false;
        }
        if (file.getSize() >= file2.getSize()) {
            z = file.getSegments().subList(0, file2.getSize()).equals(file2.getSegments());
        }
        return z;
    }

    public static final boolean startsWith(@NotNull File file, @NotNull String str) {
        Intrinsics.checkNotNullParameter(file, "$this$startsWith");
        Intrinsics.checkNotNullParameter(str, SEARCH_RESULT.OTHER);
        return startsWith(file, new File(str));
    }

    public static final boolean endsWith(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$endsWith");
        Intrinsics.checkNotNullParameter(file2, SEARCH_RESULT.OTHER);
        FilePathComponents toComponents = FilesKt__FilePathComponentsKt.toComponents(file);
        FilePathComponents toComponents2 = FilesKt__FilePathComponentsKt.toComponents(file2);
        if (toComponents2.isRooted()) {
            return Intrinsics.areEqual((Object) file, (Object) file2);
        }
        file = toComponents.getSize() - toComponents2.getSize();
        if (file < null) {
            file = null;
        } else {
            file = toComponents.getSegments().subList(file, toComponents.getSize()).equals(toComponents2.getSegments());
        }
        return file;
    }

    public static final boolean endsWith(@NotNull File file, @NotNull String str) {
        Intrinsics.checkNotNullParameter(file, "$this$endsWith");
        Intrinsics.checkNotNullParameter(str, SEARCH_RESULT.OTHER);
        return endsWith(file, new File(str));
    }

    @NotNull
    public static final File normalize(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "$this$normalize");
        file = FilesKt__FilePathComponentsKt.toComponents(file);
        File root = file.getRoot();
        Iterable normalize$FilesKt__UtilsKt = normalize$FilesKt__UtilsKt(file.getSegments());
        CharSequence charSequence = File.separator;
        Intrinsics.checkNotNullExpressionValue(charSequence, "File.separator");
        return resolve(root, CollectionsKt___CollectionsKt.joinToString$default(normalize$FilesKt__UtilsKt, charSequence, null, null, 0, null, null, 62, null));
    }

    private static final FilePathComponents normalize$FilesKt__UtilsKt(FilePathComponents filePathComponents) {
        return new FilePathComponents(filePathComponents.getRoot(), normalize$FilesKt__UtilsKt(filePathComponents.getSegments()));
    }

    private static final List<File> normalize$FilesKt__UtilsKt(List<? extends File> list) {
        List arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (name != null) {
                int hashCode = name.hashCode();
                if (hashCode != 46) {
                    if (hashCode == 1472) {
                        Object obj = "..";
                        if (name.equals(obj)) {
                            if (arrayList.isEmpty() || (Intrinsics.areEqual(((File) CollectionsKt___CollectionsKt.last(arrayList)).getName(), obj) ^ 1) == 0) {
                                arrayList.add(file);
                            } else {
                                arrayList.remove(arrayList.size() - 1);
                            }
                        }
                    }
                } else if (name.equals(".")) {
                }
            }
            arrayList.add(file);
        }
        return arrayList;
    }

    @NotNull
    public static final File resolve(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$resolve");
        Intrinsics.checkNotNullParameter(file2, "relative");
        if (FilesKt__FilePathComponentsKt.isRooted(file2)) {
            return file2;
        }
        StringBuilder stringBuilder;
        File file3;
        CharSequence file4 = file.toString();
        Intrinsics.checkNotNullExpressionValue(file4, "this.toString()");
        if ((file4.length() == 0 ? 1 : null) == null) {
            if (!StringsKt__StringsKt.endsWith$default(file4, File.separatorChar, false, 2, null)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(file4);
                stringBuilder.append(File.separatorChar);
                stringBuilder.append(file2);
                file3 = new File(stringBuilder.toString());
                return file3;
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(file4);
        stringBuilder.append(file2);
        file3 = new File(stringBuilder.toString());
        return file3;
    }

    @NotNull
    public static final File resolve(@NotNull File file, @NotNull String str) {
        Intrinsics.checkNotNullParameter(file, "$this$resolve");
        Intrinsics.checkNotNullParameter(str, "relative");
        return resolve(file, new File(str));
    }

    @NotNull
    public static final File resolveSibling(@NotNull File file, @NotNull File file2) {
        Intrinsics.checkNotNullParameter(file, "$this$resolveSibling");
        Intrinsics.checkNotNullParameter(file2, "relative");
        file = FilesKt__FilePathComponentsKt.toComponents(file);
        return resolve(resolve(file.getRoot(), file.getSize() == 0 ? new File("..") : file.subPath(0, file.getSize() - 1)), file2);
    }

    @NotNull
    public static final File resolveSibling(@NotNull File file, @NotNull String str) {
        Intrinsics.checkNotNullParameter(file, "$this$resolveSibling");
        Intrinsics.checkNotNullParameter(str, "relative");
        return resolveSibling(file, new File(str));
    }
}
