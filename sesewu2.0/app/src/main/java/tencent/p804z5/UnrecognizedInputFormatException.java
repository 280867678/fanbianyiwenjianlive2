package tencent.p804z5;

import android.net.Uri;
import tencent.p679v4.ParserException;

/* renamed from: tencent.z5.s0 */
/* loaded from: classes.dex */
public class UnrecognizedInputFormatException extends ParserException {
    public final Uri uri;

    public UnrecognizedInputFormatException(String str, Uri uri) {
        super(str);
        this.uri = uri;
    }
}
