package androidx.core.net;

import android.net.Uri;
import com.google.android.exoplayer2.util.C1907tw;
import java.io.File;

/* loaded from: classes3.dex */
public final class UriKt {
    public static final File toFile(Uri uri) {
        C1907tw.OooO0o0(uri, "<this>");
        if (C1907tw.OooO00o(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path != null) {
                return new File(path);
            }
            throw new IllegalArgumentException(C1907tw.OooOO0o("Uri path is null: ", uri).toString());
        }
        throw new IllegalArgumentException(C1907tw.OooOO0o("Uri lacks 'file' scheme: ", uri).toString());
    }

    public static final Uri toUri(String str) {
        C1907tw.OooO0o0(str, "<this>");
        Uri parse = Uri.parse(str);
        C1907tw.OooO0Oo(parse, "parse(this)");
        return parse;
    }

    public static final Uri toUri(File file) {
        C1907tw.OooO0o0(file, "<this>");
        Uri fromFile = Uri.fromFile(file);
        C1907tw.OooO0Oo(fromFile, "fromFile(this)");
        return fromFile;
    }
}
