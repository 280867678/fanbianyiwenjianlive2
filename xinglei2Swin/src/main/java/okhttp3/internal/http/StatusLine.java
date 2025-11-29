package okhttp3.internal.http;

import com.seven.movie.commonsdk.core.EventBusHub.RED;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.Response;
import org.eclipse.jetty.http.HttpVersions;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/http/StatusLine;", "", "protocol", "Lokhttp3/Protocol;", "code", "", "message", "", "(Lokhttp3/Protocol;ILjava/lang/String;)V", "toString", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class StatusLine {
    public static final Companion Companion = new Companion();
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_PERM_REDIRECT = 308;
    public static final int HTTP_TEMP_REDIRECT = 307;
    @JvmField
    public final int code;
    @NotNull
    @JvmField
    public final String message;
    @NotNull
    @JvmField
    public final Protocol protocol;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http/StatusLine$Companion;", "", "()V", "HTTP_CONTINUE", "", "HTTP_PERM_REDIRECT", "HTTP_TEMP_REDIRECT", "get", "Lokhttp3/internal/http/StatusLine;", "response", "Lokhttp3/Response;", "parse", "statusLine", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final StatusLine get(@NotNull Response response) {
            Intrinsics.checkParameterIsNotNull(response, "response");
            return new StatusLine(response.protocol(), response.code(), response.message());
        }

        @org.jetbrains.annotations.NotNull
        public final okhttp3.internal.http.StatusLine parse(@org.jetbrains.annotations.NotNull java.lang.String r9) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r8 = this;
            r0 = "statusLine";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0);
            r0 = 0;
            r1 = 2;
            r2 = 0;
            r3 = "HTTP/1.";
            r3 = kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r9, r3, r2, r1, r0);
            r4 = 32;
            r5 = 4;
            r6 = 9;
            r7 = "Unexpected status line: ";
            if (r3 == 0) goto L_0x0061;
        L_0x0017:
            r0 = r9.length();
            if (r0 < r6) goto L_0x004c;
        L_0x001d:
            r0 = 8;
            r0 = r9.charAt(r0);
            if (r0 != r4) goto L_0x004c;
        L_0x0025:
            r0 = 7;
            r0 = r9.charAt(r0);
            r0 = r0 + -48;
            if (r0 != 0) goto L_0x0031;
        L_0x002e:
            r0 = okhttp3.Protocol.HTTP_1_0;
            goto L_0x006c;
        L_0x0031:
            r1 = 1;
            if (r0 != r1) goto L_0x0037;
        L_0x0034:
            r0 = okhttp3.Protocol.HTTP_1_1;
            goto L_0x006c;
        L_0x0037:
            r0 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r1.append(r7);
            r1.append(r9);
            r9 = r1.toString();
            r0.<init>(r9);
            throw r0;
        L_0x004c:
            r0 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r1.append(r7);
            r1.append(r9);
            r9 = r1.toString();
            r0.<init>(r9);
            throw r0;
        L_0x0061:
            r3 = "ICY ";
            r0 = kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r9, r3, r2, r1, r0);
            if (r0 == 0) goto L_0x00df;
        L_0x0069:
            r0 = okhttp3.Protocol.HTTP_1_0;
            r6 = 4;
        L_0x006c:
            r1 = r9.length();
            r2 = r6 + 3;
            if (r1 < r2) goto L_0x00ca;
        L_0x0074:
            r1 = r9.substring(r6, r2);	 Catch:{ NumberFormatException -> 0x00b5 }
            r3 = "(this as java.lang.Strin…ing(startIndex, endIndex)";	 Catch:{ NumberFormatException -> 0x00b5 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3);	 Catch:{ NumberFormatException -> 0x00b5 }
            r1 = java.lang.Integer.parseInt(r1);	 Catch:{ NumberFormatException -> 0x00b5 }
            r3 = r9.length();
            if (r3 <= r2) goto L_0x00ad;
        L_0x0087:
            r2 = r9.charAt(r2);
            if (r2 != r4) goto L_0x0098;
        L_0x008d:
            r6 = r6 + r5;
            r9 = r9.substring(r6);
            r2 = "(this as java.lang.String).substring(startIndex)";
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r9, r2);
            goto L_0x00af;
        L_0x0098:
            r0 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r1.append(r7);
            r1.append(r9);
            r9 = r1.toString();
            r0.<init>(r9);
            throw r0;
        L_0x00ad:
            r9 = "";
        L_0x00af:
            r2 = new okhttp3.internal.http.StatusLine;
            r2.<init>(r0, r1, r9);
            return r2;
        L_0x00b5:
            r0 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r1.append(r7);
            r1.append(r9);
            r9 = r1.toString();
            r0.<init>(r9);
            throw r0;
        L_0x00ca:
            r0 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r1.append(r7);
            r1.append(r9);
            r9 = r1.toString();
            r0.<init>(r9);
            throw r0;
        L_0x00df:
            r0 = new java.net.ProtocolException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r1.append(r7);
            r1.append(r9);
            r9 = r1.toString();
            r0.<init>(r9);
            throw r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.StatusLine.Companion.parse(java.lang.String):okhttp3.internal.http.StatusLine");
        }
    }

    public StatusLine(@NotNull Protocol protocol, int i, @NotNull String str) {
        Intrinsics.checkParameterIsNotNull(protocol, "protocol");
        Intrinsics.checkParameterIsNotNull(str, RED.MESSAGE);
        this.protocol = protocol;
        this.code = i;
        this.message = str;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.protocol == Protocol.HTTP_1_0) {
            stringBuilder.append(HttpVersions.HTTP_1_0);
        } else {
            stringBuilder.append(HttpVersions.HTTP_1_1);
        }
        stringBuilder.append(' ');
        stringBuilder.append(this.code);
        stringBuilder.append(' ');
        stringBuilder.append(this.message);
        String stringBuilder2 = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(stringBuilder2, "StringBuilder().apply(builderAction).toString()");
        return stringBuilder2;
    }
}
