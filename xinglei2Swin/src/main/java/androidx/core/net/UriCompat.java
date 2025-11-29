package androidx.core.net;

import android.net.Uri;
import androidx.annotation.NonNull;

public final class UriCompat {
    private UriCompat() {
    }

    @NonNull
    public static String toSafeString(@NonNull Uri uri) {
        String scheme = uri.getScheme();
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        if (scheme != null) {
            if (!(scheme.equalsIgnoreCase("tel") || scheme.equalsIgnoreCase("sip") || scheme.equalsIgnoreCase("sms") || scheme.equalsIgnoreCase("smsto") || scheme.equalsIgnoreCase("mailto"))) {
                if (!scheme.equalsIgnoreCase("nfc")) {
                    if (scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https") || scheme.equalsIgnoreCase("ftp") || scheme.equalsIgnoreCase("rtsp")) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("//");
                        String str = "";
                        stringBuilder.append(uri.getHost() != null ? uri.getHost() : str);
                        if (uri.getPort() != -1) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(":");
                            stringBuilder2.append(uri.getPort());
                            str = stringBuilder2.toString();
                        }
                        stringBuilder.append(str);
                        stringBuilder.append("/...");
                        schemeSpecificPart = stringBuilder.toString();
                    }
                }
            }
            uri = new StringBuilder(64);
            uri.append(scheme);
            uri.append(':');
            if (schemeSpecificPart != null) {
                for (int i = 0; i < schemeSpecificPart.length(); i++) {
                    char charAt = schemeSpecificPart.charAt(i);
                    if (!(charAt == '-' || charAt == '@')) {
                        if (charAt != '.') {
                            uri.append('x');
                        }
                    }
                    uri.append(charAt);
                }
            }
            return uri.toString();
        }
        uri = new StringBuilder(64);
        if (scheme != null) {
            uri.append(scheme);
            uri.append(':');
        }
        if (schemeSpecificPart != null) {
            uri.append(schemeSpecificPart);
        }
        return uri.toString();
    }
}
