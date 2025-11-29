package okio.internal;

import com.alibaba.android.arouter.utils.Consts;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Path;

/* compiled from: Path.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\u001a\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0081\b\u001a\u0017\u0010\n\u001a\u00020\u000b*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0081\b\u001a\r\u0010\r\u001a\u00020\u0007*\u00020\bH\u0081\b\u001a\r\u0010\u000e\u001a\u00020\u000b*\u00020\bH\u0081\b\u001a\r\u0010\u000f\u001a\u00020\u000b*\u00020\bH\u0081\b\u001a\r\u0010\u0010\u001a\u00020\u000b*\u00020\bH\u0081\b\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\bH\u0081\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0081\b\u001a\u000f\u0010\u0014\u001a\u0004\u0018\u00010\b*\u00020\bH\u0081\b\u001a\u0015\u0010\u0015\u001a\u00020\b*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0012H\u0081\b\u001a\u0015\u0010\u0015\u001a\u00020\b*\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0081\b\u001a\u0018\u0010\u0017\u001a\u00020\b*\u00020\u00122\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0007\u001a\r\u0010\u0019\u001a\u00020\u0012*\u00020\bH\u0081\b\u001a\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b*\u00020\bH\u0081\b¢\u0006\u0002\u0010\u001c\u001a\f\u0010\u001d\u001a\u00020\u000b*\u00020\bH\u0003\u001a\u0014\u0010\u001e\u001a\u00020\u000b*\u00020\u001f2\u0006\u0010 \u001a\u00020\u0001H\u0002\u001a\u0018\u0010!\u001a\u00020\b*\u00020\u001f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0001\u001a\f\u0010\"\u001a\u00020\u0001*\u00020#H\u0002\u001a\f\u0010\"\u001a\u00020\u0001*\u00020\u0012H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"ANY_SLASH", "Lokio/ByteString;", "BACKSLASH", "DOT", "DOT_DOT", "SLASH", "commonCompareTo", "", "Lokio/Path;", "other", "commonEquals", "", "", "commonHashCode", "commonIsAbsolute", "commonIsRelative", "commonIsRoot", "commonName", "", "commonNameBytes", "commonParent", "commonResolve", "child", "commonToPath", "directorySeparator", "commonToString", "commonVolumeLetter", "", "(Lokio/Path;)Ljava/lang/Character;", "lastSegmentIsDotDot", "startsWithVolumeLetterAndColon", "Lokio/Buffer;", "slash", "toPath", "toSlash", "", "okio"}, k = 2, mv = {1, 4, 1})
/* loaded from: classes5.dex */
public final class PathKt {
    private static final ByteString SLASH = ByteString.Companion.encodeUtf8("/");
    private static final ByteString BACKSLASH = ByteString.Companion.encodeUtf8("\\");
    private static final ByteString ANY_SLASH = ByteString.Companion.encodeUtf8("/\\");
    private static final ByteString DOT = ByteString.Companion.encodeUtf8(Consts.DOT);
    private static final ByteString DOT_DOT = ByteString.Companion.encodeUtf8("..");

    public static final /* synthetic */ ByteString access$getBACKSLASH$p() {
        return BACKSLASH;
    }

    public static final /* synthetic */ ByteString access$getDOT$p() {
        return DOT;
    }

    public static final /* synthetic */ boolean access$lastSegmentIsDotDot(Path path) {
        return lastSegmentIsDotDot(path);
    }

    public static final boolean commonIsAbsolute(Path commonIsAbsolute) {
        Intrinsics.checkNotNullParameter(commonIsAbsolute, "$this$commonIsAbsolute");
        return commonIsAbsolute.getBytes$okio().startsWith(commonIsAbsolute.getSlash$okio()) || (commonIsAbsolute.volumeLetter() != null && commonIsAbsolute.getBytes$okio().size() > 2 && commonIsAbsolute.getBytes$okio().getByte(2) == ((byte) 92));
    }

    public static final boolean commonIsRelative(Path commonIsRelative) {
        Intrinsics.checkNotNullParameter(commonIsRelative, "$this$commonIsRelative");
        return !commonIsRelative.isAbsolute();
    }

    public static final Character commonVolumeLetter(Path commonVolumeLetter) {
        Intrinsics.checkNotNullParameter(commonVolumeLetter, "$this$commonVolumeLetter");
        if (!(!Intrinsics.areEqual(commonVolumeLetter.getSlash$okio(), BACKSLASH)) && commonVolumeLetter.getBytes$okio().size() >= 2 && commonVolumeLetter.getBytes$okio().getByte(1) == ((byte) 58)) {
            char c = (char) commonVolumeLetter.getBytes$okio().getByte(0);
            if (('a' <= c && 'z' >= c) || ('A' <= c && 'Z' >= c)) {
                return Character.valueOf(c);
            }
            return null;
        }
        return null;
    }

    public static final ByteString commonNameBytes(Path commonNameBytes) {
        Intrinsics.checkNotNullParameter(commonNameBytes, "$this$commonNameBytes");
        int lastIndexOf$default = ByteString.lastIndexOf$default(commonNameBytes.getBytes$okio(), commonNameBytes.getSlash$okio(), 0, 2, (Object) null);
        if (lastIndexOf$default != -1) {
            return ByteString.substring$default(commonNameBytes.getBytes$okio(), lastIndexOf$default + 1, 0, 2, null);
        }
        return (commonNameBytes.volumeLetter() == null || commonNameBytes.getBytes$okio().size() != 2) ? commonNameBytes.getBytes$okio() : ByteString.EMPTY;
    }

    public static final String commonName(Path commonName) {
        Intrinsics.checkNotNullParameter(commonName, "$this$commonName");
        return commonName.nameBytes().utf8();
    }

    public static final Path commonParent(Path commonParent) {
        Intrinsics.checkNotNullParameter(commonParent, "$this$commonParent");
        if (Intrinsics.areEqual(commonParent.getBytes$okio(), DOT) || Intrinsics.areEqual(commonParent.getBytes$okio(), commonParent.getSlash$okio()) || lastSegmentIsDotDot(commonParent)) {
            return null;
        }
        int lastIndexOf$default = ByteString.lastIndexOf$default(commonParent.getBytes$okio(), commonParent.getSlash$okio(), 0, 2, (Object) null);
        if (lastIndexOf$default != 2 || commonParent.volumeLetter() == null) {
            if (lastIndexOf$default == 1 && commonParent.getBytes$okio().startsWith(BACKSLASH)) {
                return null;
            }
            if (lastIndexOf$default == -1 && commonParent.volumeLetter() != null) {
                if (commonParent.getBytes$okio().size() != 2) {
                    return new Path(commonParent.getSlash$okio(), ByteString.substring$default(commonParent.getBytes$okio(), 0, 2, 1, null));
                }
                return null;
            } else if (lastIndexOf$default == -1) {
                return new Path(commonParent.getSlash$okio(), DOT);
            } else {
                if (lastIndexOf$default == 0) {
                    return new Path(commonParent.getSlash$okio(), ByteString.substring$default(commonParent.getBytes$okio(), 0, 1, 1, null));
                }
                return new Path(commonParent.getSlash$okio(), ByteString.substring$default(commonParent.getBytes$okio(), 0, lastIndexOf$default, 1, null));
            }
        } else if (commonParent.getBytes$okio().size() != 3) {
            return new Path(commonParent.getSlash$okio(), ByteString.substring$default(commonParent.getBytes$okio(), 0, 3, 1, null));
        } else {
            return null;
        }
    }

    public static final boolean lastSegmentIsDotDot(Path path) {
        return path.getBytes$okio().endsWith(DOT_DOT) && (path.getBytes$okio().size() == 2 || path.getBytes$okio().rangeEquals(path.getBytes$okio().size() + (-3), path.getSlash$okio(), 0, 1));
    }

    public static final boolean commonIsRoot(Path commonIsRoot) {
        Intrinsics.checkNotNullParameter(commonIsRoot, "$this$commonIsRoot");
        return commonIsRoot.parent() == null && commonIsRoot.isAbsolute();
    }

    public static final Path commonResolve(Path commonResolve, String child) {
        Intrinsics.checkNotNullParameter(commonResolve, "$this$commonResolve");
        Intrinsics.checkNotNullParameter(child, "child");
        return commonResolve.resolve(toPath(new Buffer().mo3833writeUtf8(child), commonResolve.getSlash$okio()));
    }

    public static final Path commonResolve(Path commonResolve, Path child) {
        Intrinsics.checkNotNullParameter(commonResolve, "$this$commonResolve");
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.isAbsolute() || child.volumeLetter() != null) {
            return child;
        }
        Buffer buffer = new Buffer();
        buffer.mo3817write(commonResolve.getBytes$okio());
        if (buffer.size() > 0) {
            buffer.mo3817write(commonResolve.getSlash$okio());
        }
        buffer.mo3817write(child.getBytes$okio());
        return toPath(buffer, commonResolve.getSlash$okio());
    }

    public static final int commonCompareTo(Path commonCompareTo, Path other) {
        Intrinsics.checkNotNullParameter(commonCompareTo, "$this$commonCompareTo");
        Intrinsics.checkNotNullParameter(other, "other");
        int compareTo = commonCompareTo.getBytes$okio().compareTo(other.getBytes$okio());
        return compareTo != 0 ? compareTo : commonCompareTo.getSlash$okio().compareTo(other.getSlash$okio());
    }

    public static final boolean commonEquals(Path commonEquals, Object obj) {
        Intrinsics.checkNotNullParameter(commonEquals, "$this$commonEquals");
        if (obj instanceof Path) {
            Path path = (Path) obj;
            if (Intrinsics.areEqual(path.getBytes$okio(), commonEquals.getBytes$okio()) && Intrinsics.areEqual(path.getSlash$okio(), commonEquals.getSlash$okio())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonHashCode(Path commonHashCode) {
        Intrinsics.checkNotNullParameter(commonHashCode, "$this$commonHashCode");
        return commonHashCode.getSlash$okio().hashCode() ^ commonHashCode.getBytes$okio().hashCode();
    }

    public static final String commonToString(Path commonToString) {
        Intrinsics.checkNotNullParameter(commonToString, "$this$commonToString");
        return commonToString.getBytes$okio().utf8();
    }

    public static /* synthetic */ Path commonToPath$default(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = null;
        }
        return commonToPath(str, str2);
    }

    public static final Path commonToPath(String commonToPath, String str) {
        Intrinsics.checkNotNullParameter(commonToPath, "$this$commonToPath");
        return toPath(new Buffer().mo3833writeUtf8(commonToPath), str != null ? toSlash(str) : null);
    }

    public static /* synthetic */ Path toPath$default(Buffer buffer, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            byteString = null;
        }
        return toPath(buffer, byteString);
    }

    public static final Path toPath(Buffer toPath, ByteString byteString) {
        ByteString byteString2;
        ByteString readByteString;
        Intrinsics.checkNotNullParameter(toPath, "$this$toPath");
        Buffer buffer = new Buffer();
        int i = 0;
        while (true) {
            if (!toPath.rangeEquals(0L, SLASH)) {
                byteString2 = BACKSLASH;
                if (!toPath.rangeEquals(0L, byteString2)) {
                    break;
                }
            }
            byte readByte = toPath.readByte();
            if (byteString == null) {
                byteString = toSlash(readByte);
            }
            i++;
        }
        if (i >= 2 && Intrinsics.areEqual(byteString, byteString2)) {
            buffer.mo3817write(byteString);
            buffer.mo3817write(byteString);
        } else if (i > 0) {
            Intrinsics.checkNotNull(byteString);
            buffer.mo3817write(byteString);
        } else {
            long indexOfElement = toPath.indexOfElement(ANY_SLASH);
            if (byteString == null) {
                if (indexOfElement == -1) {
                    byteString = toSlash(Path.DIRECTORY_SEPARATOR);
                } else {
                    byteString = toSlash(toPath.getByte(indexOfElement));
                }
            }
            if (startsWithVolumeLetterAndColon(toPath, byteString)) {
                if (indexOfElement == 2) {
                    buffer.write(toPath, 3L);
                } else {
                    buffer.write(toPath, 2L);
                }
            }
        }
        boolean z = buffer.size() > 0;
        ArrayList arrayList = new ArrayList();
        while (!toPath.exhausted()) {
            long indexOfElement2 = toPath.indexOfElement(ANY_SLASH);
            if (indexOfElement2 == -1) {
                readByteString = toPath.readByteString();
            } else {
                readByteString = toPath.readByteString(indexOfElement2);
                toPath.readByte();
            }
            ByteString byteString3 = DOT_DOT;
            if (Intrinsics.areEqual(readByteString, byteString3)) {
                if (!z && (arrayList.isEmpty() || Intrinsics.areEqual((ByteString) CollectionsKt.last((List<? extends Object>) arrayList), byteString3))) {
                    arrayList.add(readByteString);
                } else {
                    CollectionsKt.removeLastOrNull(arrayList);
                }
            } else if ((!Intrinsics.areEqual(readByteString, DOT)) && (!Intrinsics.areEqual(readByteString, ByteString.EMPTY))) {
                arrayList.add(readByteString);
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                buffer.mo3817write(byteString);
            }
            buffer.mo3817write((ByteString) arrayList.get(i2));
        }
        if (buffer.size() == 0) {
            buffer.mo3817write(DOT);
        }
        return new Path(byteString, buffer.readByteString());
    }

    private static final ByteString toSlash(String str) {
        int hashCode = str.hashCode();
        if (hashCode == 47) {
            if (str.equals("/")) {
                return SLASH;
            }
        } else if (hashCode == 92 && str.equals("\\")) {
            return BACKSLASH;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }

    private static final ByteString toSlash(byte b2) {
        if (b2 != 47) {
            if (b2 == 92) {
                return BACKSLASH;
            }
            throw new IllegalArgumentException("not a directory separator: " + ((int) b2));
        }
        return SLASH;
    }

    private static final boolean startsWithVolumeLetterAndColon(Buffer buffer, ByteString byteString) {
        if (!(!Intrinsics.areEqual(byteString, BACKSLASH)) && buffer.size() >= 2 && buffer.getByte(1L) == ((byte) 58)) {
            char c = (char) buffer.getByte(0L);
            if ('a' <= c && 'z' >= c) {
                return true;
            }
            return 'A' <= c && 'Z' >= c;
        }
        return false;
    }
}
