package org.seamless.util.p597c;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.StreamHandler;

/* renamed from: org.seamless.util.c.b */
/* loaded from: classes.dex */
public class C21471b extends StreamHandler {
    public C21471b() {
        super(System.out, new C21472a());
        setLevel(Level.ALL);
    }

    @Override // java.util.logging.StreamHandler, java.util.logging.Handler
    public void close() {
        flush();
    }

    @Override // java.util.logging.StreamHandler, java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        super.publish(logRecord);
        flush();
    }

    /* renamed from: org.seamless.util.c.b$a */
    /* loaded from: classes.dex */
    public static class C21472a extends Formatter {
        @Override // java.util.logging.Formatter
        public String format(LogRecord logRecord) {
            StringBuffer stringBuffer = new StringBuffer(180);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("kk:mm:ss,SS");
            stringBuffer.append("[");
            stringBuffer.append(m1315a(Thread.currentThread().getName(), 32));
            stringBuffer.append("] ");
            stringBuffer.append(m1315a(logRecord.getLevel().toString(), 12));
            stringBuffer.append(" - ");
            stringBuffer.append(m1315a(simpleDateFormat.format(new Date(logRecord.getMillis())), 24));
            stringBuffer.append(" - ");
            stringBuffer.append(m1314b(logRecord.getSourceClassName(), 30));
            stringBuffer.append('#');
            stringBuffer.append(logRecord.getSourceMethodName());
            stringBuffer.append(": ");
            stringBuffer.append(formatMessage(logRecord));
            stringBuffer.append("\n");
            Throwable thrown = logRecord.getThrown();
            if (thrown != null) {
                StringWriter stringWriter = new StringWriter();
                thrown.printStackTrace(new PrintWriter((Writer) stringWriter, true));
                stringBuffer.append(stringWriter.toString());
            }
            return stringBuffer.toString();
        }

        /* renamed from: a */
        public String m1315a(String str, int i) {
            if (str.length() < i) {
                for (int length = str.length(); length < i - str.length(); length++) {
                    str = str + ConstantUtils.PLACEHOLDER_STR_ONE;
                }
            }
            return str;
        }

        /* renamed from: b */
        public String m1314b(String str, int i) {
            return str.length() > i ? str.substring(str.length() - i) : str;
        }
    }
}
