package okhttp3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.http.DatesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0018\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0000J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0000J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokhttp3/Cookie$Builder;", "", "()V", "domain", "", "expiresAt", "", "hostOnly", "", "httpOnly", "name", "path", "persistent", "secure", "value", "build", "Lokhttp3/Cookie;", "hostOnlyDomain", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Cookie$Builder {
    private String domain;
    private long expiresAt = DatesKt.MAX_DATE;
    private boolean hostOnly;
    private boolean httpOnly;
    private String name;
    private String path = "/";
    private boolean persistent;
    private boolean secure;
    private String value;

    @NotNull
    public final Cookie$Builder name(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) str).toString(), (Object) str)) {
            this.name = str;
            return this;
        }
        throw new IllegalArgumentException("name is not trimmed".toString());
    }

    @NotNull
    public final Cookie$Builder value(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "value");
        if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) str).toString(), (Object) str)) {
            this.value = str;
            return this;
        }
        throw new IllegalArgumentException("value is not trimmed".toString());
    }

    @NotNull
    public final Cookie$Builder expiresAt(long j) {
        if (j <= 0) {
            j = Long.MIN_VALUE;
        }
        if (j > DatesKt.MAX_DATE) {
            j = DatesKt.MAX_DATE;
        }
        this.expiresAt = j;
        this.persistent = 1;
        return this;
    }

    @NotNull
    public final Cookie$Builder domain(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "domain");
        return domain(str, false);
    }

    @NotNull
    public final Cookie$Builder hostOnlyDomain(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "domain");
        return domain(str, true);
    }

    private final Cookie$Builder domain(String str, boolean z) {
        String toCanonicalHost = HostnamesKt.toCanonicalHost(str);
        if (toCanonicalHost != null) {
            this.domain = toCanonicalHost;
            this.hostOnly = z;
            return this;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unexpected domain: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @NotNull
    public final Cookie$Builder path(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "path");
        if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            this.path = str;
            return this;
        }
        throw new IllegalArgumentException("path must start with '/'".toString());
    }

    @NotNull
    public final Cookie$Builder secure() {
        this.secure = true;
        return this;
    }

    @NotNull
    public final Cookie$Builder httpOnly() {
        this.httpOnly = true;
        return this;
    }

    @NotNull
    public final Cookie build() {
        String str = this.name;
        if (str != null) {
            String str2 = this.value;
            if (str2 != null) {
                long j = this.expiresAt;
                String str3 = this.domain;
                if (str3 != null) {
                    return new Cookie(str, str2, j, str3, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, null);
                }
                throw new NullPointerException("builder.domain == null");
            }
            throw new NullPointerException("builder.value == null");
        }
        throw new NullPointerException("builder.name == null");
    }
}
