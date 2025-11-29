package org.eclipse.jetty.servlet;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.Arrays;
import okhttp3.HttpUrl;

public class ServletMapping {
    private boolean _default;
    private String[] _pathSpecs;
    private String _servletName;

    public String[] getPathSpecs() {
        return this._pathSpecs;
    }

    public String getServletName() {
        return this._servletName;
    }

    public void setPathSpecs(String[] strArr) {
        this._pathSpecs = strArr;
    }

    public void setPathSpec(String str) {
        this._pathSpecs = new String[]{str};
    }

    public void setServletName(String str) {
        this._servletName = str;
    }

    public boolean isDefault() {
        return this._default;
    }

    public void setDefault(boolean z) {
        this._default = z;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String[] strArr = this._pathSpecs;
        stringBuilder.append(strArr == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : Arrays.asList(strArr).toString());
        stringBuilder.append("=>");
        stringBuilder.append(this._servletName);
        return stringBuilder.toString();
    }

    public void dump(Appendable appendable, String str) throws IOException {
        appendable.append(String.valueOf(this)).append(IOUtils.LINE_SEPARATOR_UNIX);
    }
}
