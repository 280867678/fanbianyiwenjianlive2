package com.squareup.okhttp;

import com.squareup.okhttp.internal.Util;
import java.net.URLEncoder;
import kotlin.text.Typography;

public final class FormEncodingBuilder {
    private static final MediaType CONTENT_TYPE = MediaType.parse("application/x-www-form-urlencoded");
    private final StringBuilder content = new StringBuilder();

    public FormEncodingBuilder add(String str, String str2) {
        String str3 = "UTF-8";
        if (this.content.length() > 0) {
            this.content.append(Typography.amp);
        }
        try {
            StringBuilder stringBuilder = this.content;
            stringBuilder.append(URLEncoder.encode(str, str3));
            stringBuilder.append('=');
            stringBuilder.append(URLEncoder.encode(str2, str3));
            return this;
        } catch (String str4) {
            throw new AssertionError(str4);
        }
    }

    public RequestBody build() {
        if (this.content.length() != 0) {
            return RequestBody.create(CONTENT_TYPE, this.content.toString().getBytes(Util.UTF_8));
        }
        throw new IllegalStateException("Form encoded body must have at least one part.");
    }
}
