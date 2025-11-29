package org.bouncycastle.i18n;

import com.amazonaws.services.s3.internal.Constants;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.text.Format;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.TimeZone;
import org.bouncycastle.i18n.filter.Filter;
import org.bouncycastle.i18n.filter.TrustedInput;
import org.bouncycastle.i18n.filter.UntrustedInput;
import org.bouncycastle.i18n.filter.UntrustedUrlInput;

public class LocalizedMessage {
    public static final String DEFAULT_ENCODING = "ISO-8859-1";
    protected FilteredArguments arguments;
    protected String encoding = "ISO-8859-1";
    protected FilteredArguments extraArgs = null;
    protected Filter filter = null;
    protected final String id;
    protected ClassLoader loader = null;
    protected final String resource;

    protected class FilteredArguments {
        protected static final int FILTER = 1;
        protected static final int FILTER_URL = 2;
        protected static final int NO_FILTER = 0;
        protected int[] argFilterType;
        protected Object[] arguments;
        protected Filter filter;
        protected Object[] filteredArgs;
        protected boolean[] isLocaleSpecific;
        protected Object[] unpackedArgs;

        FilteredArguments(LocalizedMessage localizedMessage) {
            this(new Object[0]);
        }

        FilteredArguments(Object[] objArr) {
            this.filter = null;
            this.arguments = objArr;
            this.unpackedArgs = new Object[objArr.length];
            this.filteredArgs = new Object[objArr.length];
            this.isLocaleSpecific = new boolean[objArr.length];
            this.argFilterType = new int[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                if (objArr[i] instanceof TrustedInput) {
                    this.unpackedArgs[i] = ((TrustedInput) objArr[i]).getInput();
                    this.argFilterType[i] = 0;
                } else if (objArr[i] instanceof UntrustedInput) {
                    this.unpackedArgs[i] = ((UntrustedInput) objArr[i]).getInput();
                    if (objArr[i] instanceof UntrustedUrlInput) {
                        this.argFilterType[i] = 2;
                    } else {
                        this.argFilterType[i] = 1;
                    }
                } else {
                    this.unpackedArgs[i] = objArr[i];
                    this.argFilterType[i] = 1;
                }
                this.isLocaleSpecific[i] = this.unpackedArgs[i] instanceof LocaleString;
            }
        }

        private Object filter(int i, Object obj) {
            if (this.filter != null) {
                if (obj == null) {
                    obj = Constants.NULL_VERSION_ID;
                }
                if (i != 0) {
                    return i != 1 ? i != 2 ? null : this.filter.doFilterUrl(obj.toString()) : this.filter.doFilter(obj.toString());
                }
            }
            return obj;
        }

        public Object[] getArguments() {
            return this.arguments;
        }

        public Filter getFilter() {
            return this.filter;
        }

        public Object[] getFilteredArgs(Locale locale) {
            Object[] objArr = new Object[this.unpackedArgs.length];
            int i = 0;
            while (true) {
                Object[] objArr2 = this.unpackedArgs;
                if (i >= objArr2.length) {
                    return objArr;
                }
                Object obj;
                Object[] objArr3 = this.filteredArgs;
                if (objArr3[i] != null) {
                    obj = objArr3[i];
                } else {
                    obj = objArr2[i];
                    if (this.isLocaleSpecific[i]) {
                        obj = filter(this.argFilterType[i], ((LocaleString) obj).getLocaleString(locale));
                    } else {
                        obj = filter(this.argFilterType[i], obj);
                        this.filteredArgs[i] = obj;
                    }
                }
                objArr[i] = obj;
                i++;
            }
        }

        public boolean isEmpty() {
            return this.unpackedArgs.length == 0;
        }

        public void setFilter(Filter filter) {
            if (filter != this.filter) {
                for (int i = 0; i < this.unpackedArgs.length; i++) {
                    this.filteredArgs[i] = null;
                }
            }
            this.filter = filter;
        }
    }

    public LocalizedMessage(String str, String str2) throws NullPointerException {
        if (str == null || str2 == null) {
            throw new NullPointerException();
        }
        this.id = str2;
        this.resource = str;
        this.arguments = new FilteredArguments(this);
    }

    public LocalizedMessage(String str, String str2, String str3) throws NullPointerException, UnsupportedEncodingException {
        if (str == null || str2 == null) {
            throw new NullPointerException();
        }
        this.id = str2;
        this.resource = str;
        this.arguments = new FilteredArguments(this);
        if (Charset.isSupported(str3)) {
            this.encoding = str3;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The encoding \"");
        stringBuilder.append(str3);
        stringBuilder.append("\" is not supported.");
        throw new UnsupportedEncodingException(stringBuilder.toString());
    }

    public LocalizedMessage(String str, String str2, String str3, Object[] objArr) throws NullPointerException, UnsupportedEncodingException {
        if (str == null || str2 == null || objArr == null) {
            throw new NullPointerException();
        }
        this.id = str2;
        this.resource = str;
        this.arguments = new FilteredArguments(objArr);
        if (Charset.isSupported(str3)) {
            this.encoding = str3;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The encoding \"");
        stringBuilder.append(str3);
        stringBuilder.append("\" is not supported.");
        throw new UnsupportedEncodingException(stringBuilder.toString());
    }

    public LocalizedMessage(String str, String str2, Object[] objArr) throws NullPointerException {
        if (str == null || str2 == null || objArr == null) {
            throw new NullPointerException();
        }
        this.id = str2;
        this.resource = str;
        this.arguments = new FilteredArguments(objArr);
    }

    protected String addExtraArgs(String str, Locale locale) {
        if (this.extraArgs == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        Object[] filteredArgs = this.extraArgs.getFilteredArgs(locale);
        for (Object append : filteredArgs) {
            stringBuffer.append(append);
        }
        return stringBuffer.toString();
    }

    protected String formatWithTimeZone(String str, Object[] objArr, Locale locale, TimeZone timeZone) {
        MessageFormat messageFormat = new MessageFormat(ConstantUtils.PLACEHOLDER_STR_ONE);
        messageFormat.setLocale(locale);
        messageFormat.applyPattern(str);
        if (!timeZone.equals(TimeZone.getDefault())) {
            Format[] formats = messageFormat.getFormats();
            for (int i = 0; i < formats.length; i++) {
                if (formats[i] instanceof DateFormat) {
                    DateFormat dateFormat = (DateFormat) formats[i];
                    dateFormat.setTimeZone(timeZone);
                    messageFormat.setFormat(i, dateFormat);
                }
            }
        }
        return messageFormat.format(objArr);
    }

    public Object[] getArguments() {
        return this.arguments.getArguments();
    }

    public ClassLoader getClassLoader() {
        return this.loader;
    }

    public java.lang.String getEntry(java.lang.String r1, java.util.Locale r2, java.util.TimeZone r3) throws org.bouncycastle.i18n.MissingEntryException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.i18n.LocalizedMessage.getEntry(java.lang.String, java.util.Locale, java.util.TimeZone):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "ISO-8859-1";
        r1 = r9.id;
        r2 = ".";
        if (r10 == 0) goto L_0x001a;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r3.append(r1);
        r3.append(r2);
        r3.append(r10);
        r1 = r3.toString();
        r6 = r1;
        r10 = r9.loader;
        if (r10 != 0) goto L_0x0026;
        r10 = r9.resource;
        r10 = java.util.ResourceBundle.getBundle(r10, r11);
        goto L_0x002e;
        r10 = r9.resource;
        r1 = r9.loader;
        r10 = java.util.ResourceBundle.getBundle(r10, r11, r1);
        r10 = r10.getString(r6);
        r1 = r9.encoding;
        r1 = r1.equals(r0);
        if (r1 != 0) goto L_0x0046;
        r1 = new java.lang.String;
        r10 = r10.getBytes(r0);
        r0 = r9.encoding;
        r1.<init>(r10, r0);
        r10 = r1;
        r0 = r9.arguments;
        r0 = r0.isEmpty();
        if (r0 != 0) goto L_0x0058;
        r0 = r9.arguments;
        r0 = r0.getFilteredArgs(r11);
        r10 = r9.formatWithTimeZone(r10, r0, r11, r12);
        r10 = r9.addExtraArgs(r10, r11);
        return r10;
        r10 = move-exception;
        r11 = new java.lang.RuntimeException;
        r11.<init>(r10);
        throw r11;
        r10 = new org.bouncycastle.i18n.MissingEntryException;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r0 = "Can't find entry ";
        r12.append(r0);
        r12.append(r6);
        r0 = " in resource file ";
        r12.append(r0);
        r0 = r9.resource;
        r12.append(r0);
        r12.append(r2);
        r4 = r12.toString();
        r5 = r9.resource;
        r12 = r9.loader;
        if (r12 == 0) goto L_0x008c;
        goto L_0x0090;
        r12 = r9.getClassLoader();
        r8 = r12;
        r3 = r10;
        r7 = r11;
        r3.<init>(r4, r5, r6, r7, r8);
        throw r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.i18n.LocalizedMessage.getEntry(java.lang.String, java.util.Locale, java.util.TimeZone):java.lang.String");
    }

    public Object[] getExtraArgs() {
        FilteredArguments filteredArguments = this.extraArgs;
        return filteredArguments == null ? null : filteredArguments.getArguments();
    }

    public Filter getFilter() {
        return this.filter;
    }

    public String getId() {
        return this.id;
    }

    public String getResource() {
        return this.resource;
    }

    public void setClassLoader(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public void setExtraArgument(Object obj) {
        setExtraArguments(new Object[]{obj});
    }

    public void setExtraArguments(Object[] objArr) {
        if (objArr != null) {
            this.extraArgs = new FilteredArguments(objArr);
            this.extraArgs.setFilter(this.filter);
            return;
        }
        this.extraArgs = null;
    }

    public void setFilter(Filter filter) {
        this.arguments.setFilter(filter);
        FilteredArguments filteredArguments = this.extraArgs;
        if (filteredArguments != null) {
            filteredArguments.setFilter(filter);
        }
        this.filter = filter;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Resource: \"");
        stringBuffer.append(this.resource);
        stringBuffer.append("\" Id: \"");
        stringBuffer.append(this.id);
        stringBuffer.append("\"");
        stringBuffer.append(" Arguments: ");
        stringBuffer.append(this.arguments.getArguments().length);
        stringBuffer.append(" normal");
        FilteredArguments filteredArguments = this.extraArgs;
        if (filteredArguments != null && filteredArguments.getArguments().length > 0) {
            stringBuffer.append(", ");
            stringBuffer.append(this.extraArgs.getArguments().length);
            stringBuffer.append(" extra");
        }
        stringBuffer.append(" Encoding: ");
        stringBuffer.append(this.encoding);
        stringBuffer.append(" ClassLoader: ");
        stringBuffer.append(this.loader);
        return stringBuffer.toString();
    }
}
